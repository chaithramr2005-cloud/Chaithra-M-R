package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

enum class StockStatus(val label: String, val badgeColorHex: Long) {
    IN_STOCK("In Stock", 0xFF0E8A42),
    LOW_STOCK("Low Stock", 0xFFD97706),
    OUT_OF_STOCK("Stockout", 0xFFDC2626),
    RESERVED_EMERGENCY("Emergency Only", 0xFF2563EB)
}

enum class InteractionSeverity(val label: String, val badgeColorHex: Long) {
    MAJOR("Major Hazard", 0xFFB91C1C),
    MODERATE("Moderate Risk", 0xFFD97706),
    MINOR("Minor / Advisory", 0xFF0284C7),
    SAFE("No Known Conflict", 0xFF15803D)
}

enum class ShortageLevel(val label: String, val badgeColorHex: Long) {
    NORMAL("Adequate Supply", 0xFF0E8A42),
    MONITOR("Supply Tight", 0xFF2563EB),
    MODERATE_SHORTAGE("Regional Shortage", 0xFFD97706),
    CRITICAL_STOCKOUT("National Crisis", 0xFFDC2626)
}

data class Medication(
    val id: String,
    val genericName: String,
    val brandNames: List<String>,
    val therapeuticClass: String,
    val dosageForms: List<String>,
    val strength: String,
    val isPrescriptionRequired: Boolean,
    val commonIndications: List<String>,
    val shortageLevel: ShortageLevel,
    val substitutes: List<String>,
    val foodAlcoholNotes: String,
    val pregnancyRiskCategory: String,
    val typicalDosage: String = "As directed by physician",
    val storageInstructions: String = "Store at 20°C to 25°C (68°F to 77°F)"
)

data class DrugInteractionResult(
    val drugA: String,
    val drugB: String,
    val severity: InteractionSeverity,
    val summary: String,
    val clinicalMechanism: String,
    val recommendedAction: String,
    val monitoringNotes: String,
    val foodAlcoholWarning: String? = null
)

data class PharmacyItemStock(
    val medicationId: String,
    val status: StockStatus,
    val quantityCount: Int,
    val priceEstimate: Double,
    val lastUpdatedMinutesAgo: Int,
    val verifiedByPharmacist: Boolean
)

data class RegionLocation(
    val id: String,
    val name: String,
    val state: String,
    val country: String = "India",
    val currencySymbol: String = "₹",
    val isPanIndia: Boolean = false,
    val pincodePrefix: String = "560",
    val pincodes: List<String> = emptyList()
)

data class Pharmacy(
    val id: String,
    val name: String,
    val chainType: String, // "Apollo Pharmacy", "MedPlus", "Wellness Forever", "Jan Aushadhi", "Independent", "Hospital Pharmacy", "CVS Pharmacy", "Walgreens", "Pan-India Hub"
    val address: String,
    val city: String,
    val state: String = "Karnataka",
    val regionId: String = "region_bengaluru",
    val pincode: String = "560001",
    val phone: String,
    val distanceKm: Double,
    val latitude: Double,
    val longitude: Double,
    val hours: String,
    val is24Hours: Boolean,
    val hasDriveThru: Boolean,
    val pharmacistBadge: Boolean,
    val confidenceScore: Int, // e.g. 98%
    val inventory: Map<String, PharmacyItemStock>
)

@Entity(tableName = "crowd_stock_reports")
data class CrowdStockReport(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationName: String,
    val pharmacyId: String,
    val pharmacyName: String,
    val status: StockStatus,
    val notes: String,
    val reporterType: String, // "Verified Pharmacist", "Community Shopper", "Prescription Patient"
    val timestamp: Long = System.currentTimeMillis(),
    val upvotes: Int = 1,
    val downvotes: Int = 0,
    val priceReported: Double = 0.0
)

@Entity(tableName = "user_prescriptions")
data class PrescriptionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationName: String,
    val dosage: String,
    val frequency: String,
    val prescriber: String,
    val refillDate: String,
    val pillsRemaining: Int = 30,
    val notes: String = "",
    val dateAdded: Long = System.currentTimeMillis()
)

@Entity(tableName = "stock_alerts")
data class StockAlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicationName: String,
    val pharmacyId: String = "ANY",
    val radiusKm: Int = 15,
    val targetStatus: String = "IN_STOCK",
    val dateCreated: Long = System.currentTimeMillis(),
    val isActive: Boolean = true,
    val notifyOnLowStock: Boolean = true
)

@Entity(tableName = "stock_notifications")
data class StockNotificationEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val alertId: Long? = null,
    val medicationId: String,
    val medicationName: String,
    val pharmacyId: String,
    val pharmacyName: String,
    val pharmacyAddress: String,
    val pharmacyCity: String,
    val pharmacyPhone: String,
    val distanceKm: Double,
    val priceEstimate: Double,
    val stockStatus: StockStatus = StockStatus.IN_STOCK,
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
    val triggerSource: String = "Live Restock"
)

data class ShortageAlertItem(
    val id: String,
    val medicationName: String,
    val classCategory: String,
    val severity: ShortageLevel,
    val reason: String,
    val affectedRegions: List<String>,
    val estResolution: String,
    val safeTherapeuticAlternatives: List<String>
)
