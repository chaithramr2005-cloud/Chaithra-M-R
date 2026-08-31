package com.example.data.repository

import android.content.Context
import com.example.data.api.GeminiService
import com.example.data.local.AppDatabase
import com.example.data.local.PreloadedData
import com.example.data.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class MedicationRepository(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val prescriptionDao = database.prescriptionDao()
    private val crowdReportDao = database.crowdReportDao()
    private val stockAlertDao = database.stockAlertDao()
    private val stockNotificationDao = database.stockNotificationDao()

    // Preloaded In-Memory Cache with Live State
    private val _medications = PreloadedData.sampleMedications.toMutableList()
    private val _pharmacies = PreloadedData.samplePharmacies.toMutableList()
    private val _shortageAlerts = PreloadedData.shortageAlerts.toMutableList()

    // Prescriptions Flow from Room
    val userPrescriptions: Flow<List<PrescriptionEntity>> = prescriptionDao.getAllPrescriptions()

    // Crowd Stock Reports Flow from Room combined with preloaded reports
    val allCrowdReports: Flow<List<CrowdStockReport>> = crowdReportDao.getAllReports().map { dbReports ->
        val combined = (dbReports + PreloadedData.sampleCrowdReports).distinctBy { it.id.toString() + it.medicationName + it.pharmacyId }
        combined.sortedByDescending { it.timestamp }
    }

    // Stock Alerts Flow from Room
    val userStockAlerts: Flow<List<StockAlertEntity>> = stockAlertDao.getAllAlerts()

    // Stock Restock Notifications Flow from Room
    val userStockNotifications: Flow<List<StockNotificationEntity>> = stockNotificationDao.getAllNotifications()
    val unreadNotificationCount: Flow<Int> = stockNotificationDao.getUnreadCount()

    fun getAllRegions(): List<RegionLocation> = PreloadedData.sampleRegions

    fun getAllMedications(): List<Medication> = _medications.toList()

    fun getMedicationById(id: String): Medication? = _medications.find { it.id == id }

    fun searchMedications(query: String, filterCategory: String? = null): List<Medication> {
        val trimmed = query.trim().lowercase()
        return _medications.filter { med ->
            val matchesQuery = trimmed.isEmpty() ||
                    med.genericName.lowercase().contains(trimmed) ||
                    med.brandNames.any { it.lowercase().contains(trimmed) } ||
                    med.therapeuticClass.lowercase().contains(trimmed) ||
                    med.commonIndications.any { it.lowercase().contains(trimmed) }

            val matchesCategory = filterCategory == null || filterCategory == "All" ||
                    med.therapeuticClass.equals(filterCategory, ignoreCase = true) ||
                    (filterCategory == "Shortages" && (med.shortageLevel == ShortageLevel.CRITICAL_STOCKOUT || med.shortageLevel == ShortageLevel.MODERATE_SHORTAGE)) ||
                    (filterCategory == "OTC" && !med.isPrescriptionRequired) ||
                    (filterCategory == "Rx Only" && med.isPrescriptionRequired)

            matchesQuery && matchesCategory
        }
    }

    fun getAllPharmacies(regionId: String? = null, isPanIndia: Boolean = false): List<Pharmacy> {
        return if (isPanIndia || regionId == null || regionId == "region_all_india") {
            _pharmacies.toList()
        } else {
            _pharmacies.filter { it.regionId == regionId || it.regionId == "region_all_india" }
        }
    }

    fun getPharmaciesForMedication(
        medicationId: String,
        regionId: String? = null,
        isPanIndia: Boolean = false,
        statusFilter: StockStatus? = null,
        maxDistanceKm: Double? = null,
        chainFilter: String? = null,
        only24Hours: Boolean = false
    ): List<Pair<Pharmacy, PharmacyItemStock?>> {
        return _pharmacies.mapNotNull { pharmacy ->
            // Region check
            if (!isPanIndia && regionId != null && regionId != "region_all_india") {
                if (pharmacy.regionId != regionId && pharmacy.regionId != "region_all_india") {
                    return@mapNotNull null
                }
            }

            val stock = pharmacy.inventory[medicationId]

            if (statusFilter != null && stock?.status != statusFilter) {
                return@mapNotNull null
            }
            if (maxDistanceKm != null && pharmacy.distanceKm > maxDistanceKm && !isPanIndia) {
                return@mapNotNull null
            }
            if (chainFilter != null && chainFilter != "All" && !pharmacy.chainType.equals(chainFilter, ignoreCase = true)) {
                return@mapNotNull null
            }
            if (only24Hours && !pharmacy.is24Hours) {
                return@mapNotNull null
            }

            Pair(pharmacy, stock)
        }.sortedWith(compareBy(
            { if (it.second?.status == StockStatus.IN_STOCK) 0 else if (it.second?.status == StockStatus.LOW_STOCK) 1 else 2 },
            { it.first.distanceKm }
        ))
    }

    fun checkLocalInteractions(selectedDrugNames: List<String>): List<DrugInteractionResult> {
        val results = mutableListOf<DrugInteractionResult>()
        if (selectedDrugNames.size < 2) return results

        for (i in 0 until selectedDrugNames.size) {
            for (j in i + 1 until selectedDrugNames.size) {
                val drug1 = selectedDrugNames[i].lowercase()
                val drug2 = selectedDrugNames[j].lowercase()

                val found = PreloadedData.precomputedInteractions.find { interaction ->
                    val a = interaction.drugA.lowercase()
                    val b = interaction.drugB.lowercase()
                    (drug1.contains(a) || a.contains(drug1)) && (drug2.contains(b) || b.contains(drug2)) ||
                    (drug1.contains(b) || b.contains(drug1)) && (drug2.contains(a) || a.contains(drug2))
                }

                if (found != null) {
                    results.add(found)
                } else {
                    // Generate safe rule check if no explicit conflict recorded in matrix
                    results.add(
                        DrugInteractionResult(
                            drugA = selectedDrugNames[i],
                            drugB = selectedDrugNames[j],
                            severity = InteractionSeverity.SAFE,
                            summary = "No critical contraindication recorded in primary formulary database.",
                            clinicalMechanism = "Routine co-administration permitted. Monitor standard patient response.",
                            recommendedAction = "Take with water as scheduled.",
                            monitoringNotes = "Report any unexpected dizziness or adverse reactions."
                        )
                    )
                }
            }
        }
        return results.sortedBy {
            when (it.severity) {
                InteractionSeverity.MAJOR -> 0
                InteractionSeverity.MODERATE -> 1
                InteractionSeverity.MINOR -> 2
                InteractionSeverity.SAFE -> 3
            }
        }
    }

    suspend fun getAiClinicalInteractionReport(medicationList: List<String>, patientNotes: String = ""): String {
        return GeminiService.analyzeDrugInteractions(medicationList, patientNotes)
    }

    suspend fun getAiStockoutAlternatives(medicationName: String, dosageForm: String, reason: String): String {
        return GeminiService.recommendStockoutAlternatives(medicationName, dosageForm, reason)
    }

    suspend fun parsePrescriptionSlip(rawText: String): String {
        return GeminiService.parsePrescriptionText(rawText)
    }

    fun getShortageAlerts(): List<ShortageAlertItem> = _shortageAlerts.toList()

    // Room operations
    suspend fun addPrescription(prescription: PrescriptionEntity): Long {
        return prescriptionDao.insertPrescription(prescription)
    }

    suspend fun updatePrescription(prescription: PrescriptionEntity) {
        prescriptionDao.updatePrescription(prescription)
    }

    suspend fun deletePrescription(prescription: PrescriptionEntity) {
        prescriptionDao.deletePrescription(prescription)
    }

    suspend fun submitCrowdReport(report: CrowdStockReport): Pair<Long, StockNotificationEntity?> {
        // Also update in-memory pharmacy inventory for immediate responsive UI reflection
        val pharmacyIndex = _pharmacies.indexOfFirst { it.id == report.pharmacyId }
        val med = _medications.find { 
            it.genericName.contains(report.medicationName, ignoreCase = true) || 
            report.medicationName.contains(it.genericName, ignoreCase = true) ||
            it.brandNames.any { b -> b.contains(report.medicationName, ignoreCase = true) || report.medicationName.contains(b, ignoreCase = true) }
        }
        
        var generatedNotification: StockNotificationEntity? = null

        if (pharmacyIndex != -1 && med != null) {
            val pharmacy = _pharmacies[pharmacyIndex]
            val previousStock = pharmacy.inventory[med.id]
            val wasOutOfStock = previousStock == null || previousStock.status == StockStatus.OUT_OF_STOCK

            val updatedInventory = pharmacy.inventory.toMutableMap()
            val effectivePrice = if (report.priceReported > 0) report.priceReported else (previousStock?.priceEstimate ?: 25.0)
            updatedInventory[med.id] = PharmacyItemStock(
                medicationId = med.id,
                status = report.status,
                quantityCount = if (report.status == StockStatus.IN_STOCK) 20 else if (report.status == StockStatus.LOW_STOCK) 4 else 0,
                priceEstimate = effectivePrice,
                lastUpdatedMinutesAgo = 1,
                verifiedByPharmacist = report.reporterType.contains("Pharmacist", ignoreCase = true)
            )
            _pharmacies[pharmacyIndex] = pharmacy.copy(inventory = updatedInventory)

            // Trigger notification if newly available (or low stock) from an out-of-stock state or matching active alerts
            if (report.status == StockStatus.IN_STOCK || report.status == StockStatus.LOW_STOCK) {
                val activeAlerts = stockAlertDao.getActiveAlertsSync()
                val matchingAlert = activeAlerts.find { alert ->
                    alert.medicationName.contains(med.genericName, ignoreCase = true) ||
                    med.genericName.contains(alert.medicationName, ignoreCase = true) ||
                    med.brandNames.any { b -> b.contains(alert.medicationName, ignoreCase = true) || alert.medicationName.contains(b, ignoreCase = true) }
                }

                if (matchingAlert != null || wasOutOfStock) {
                    val notif = StockNotificationEntity(
                        alertId = matchingAlert?.id,
                        medicationId = med.id,
                        medicationName = "${med.genericName} (${med.brandNames.firstOrNull() ?: med.dosageForms.firstOrNull() ?: ""})",
                        pharmacyId = pharmacy.id,
                        pharmacyName = pharmacy.name,
                        pharmacyAddress = pharmacy.address,
                        pharmacyCity = pharmacy.city,
                        pharmacyPhone = pharmacy.phone,
                        distanceKm = pharmacy.distanceKm,
                        priceEstimate = effectivePrice,
                        stockStatus = report.status,
                        timestamp = System.currentTimeMillis(),
                        triggerSource = "Community Report by ${report.reporterType}"
                    )
                    val insertedNotifId = stockNotificationDao.insertNotification(notif)
                    generatedNotification = notif.copy(id = insertedNotifId)
                }
            }
        }

        val reportId = crowdReportDao.insertReport(report)
        return Pair(reportId, generatedNotification)
    }

    suspend fun simulateRestockEvent(
        medicationId: String,
        pharmacyId: String,
        status: StockStatus = StockStatus.IN_STOCK,
        price: Double = 45.0,
        triggerSource: String = "Automated Restock Sync"
    ): StockNotificationEntity? {
        val pharmacyIndex = _pharmacies.indexOfFirst { it.id == pharmacyId }
        val med = _medications.find { it.id == medicationId } ?: _medications.firstOrNull()

        if (pharmacyIndex != -1 && med != null) {
            val pharmacy = _pharmacies[pharmacyIndex]
            val updatedInventory = pharmacy.inventory.toMutableMap()
            updatedInventory[med.id] = PharmacyItemStock(
                medicationId = med.id,
                status = status,
                quantityCount = if (status == StockStatus.IN_STOCK) 35 else 6,
                priceEstimate = price,
                lastUpdatedMinutesAgo = 1,
                verifiedByPharmacist = true
            )
            _pharmacies[pharmacyIndex] = pharmacy.copy(inventory = updatedInventory)

            val notif = StockNotificationEntity(
                alertId = null,
                medicationId = med.id,
                medicationName = "${med.genericName} (${med.brandNames.firstOrNull() ?: ""})",
                pharmacyId = pharmacy.id,
                pharmacyName = pharmacy.name,
                pharmacyAddress = pharmacy.address,
                pharmacyCity = pharmacy.city,
                pharmacyPhone = pharmacy.phone,
                distanceKm = pharmacy.distanceKm,
                priceEstimate = price,
                stockStatus = status,
                timestamp = System.currentTimeMillis(),
                triggerSource = triggerSource
            )
            val notifId = stockNotificationDao.insertNotification(notif)
            return notif.copy(id = notifId)
        }
        return null
    }

    suspend fun upvoteReport(id: Long) {
        crowdReportDao.upvoteReport(id)
    }

    suspend fun addStockAlert(alert: StockAlertEntity): Long {
        return stockAlertDao.insertAlert(alert)
    }

    suspend fun toggleStockAlert(id: Long, isActive: Boolean) {
        stockAlertDao.toggleAlertActive(id, isActive)
    }

    suspend fun deleteStockAlert(alert: StockAlertEntity) {
        stockAlertDao.deleteAlert(alert)
    }

    suspend fun deleteStockAlertById(id: Long) {
        stockAlertDao.deleteAlertById(id)
    }

    suspend fun markNotificationAsRead(id: Long) {
        stockNotificationDao.markAsRead(id)
    }

    suspend fun markAllNotificationsAsRead() {
        stockNotificationDao.markAllAsRead()
    }

    suspend fun deleteNotification(id: Long) {
        stockNotificationDao.deleteNotification(id)
    }

    suspend fun clearAllNotifications() {
        stockNotificationDao.clearAllNotifications()
    }
}
