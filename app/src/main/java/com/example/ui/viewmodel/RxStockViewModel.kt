package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.PreloadedData
import com.example.data.model.*
import com.example.data.repository.MedicationRepository
import com.example.util.NotificationHelper
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class AppTab(val title: String) {
    HOME("Home"),
    SEARCH("Meds & Stock"),
    INTERACTIONS("Interaction Check"),
    RADAR("Pharmacy Radar"),
    CABINET("My Rx Cabinet"),
    SHORTAGES("Shortage Alerts"),
    GTM_PLAN("Strategy & GTM")
}

data class UiState(
    val currentTab: AppTab = AppTab.HOME,
    val searchQuery: String = "",
    val selectedCategory: String = "All",
    val selectedMedication: Medication? = null,
    val isMedicationDetailOpen: Boolean = false,
    
    // Region & Location State (India / Pan-India / Regional)
    val selectedRegion: RegionLocation = PreloadedData.sampleRegions.first { it.id == "region_bengaluru" },
    val isPanIndiaSearch: Boolean = false,
    val showLocationDialog: Boolean = false,
    
    // Interaction Checker State
    val selectedInteractingMeds: List<String> = listOf("Warfarin Sodium", "Ibuprofen"),
    val localInteractions: List<DrugInteractionResult> = emptyList(),
    val aiInteractionReport: String? = null,
    val isAiInteractionLoading: Boolean = false,
    val patientNotes: String = "",
    
    // Pharmacy Radar State
    val radarSelectedMedicationId: String = "med_dolo650",
    val radarStockFilter: StockStatus? = null,
    val radarChainFilter: String = "All",
    val radarDistanceMaxKm: Double = 15.0,
    val radarOnly24Hours: Boolean = false,
    
    // Alternative Finder
    val aiAlternativeReport: String? = null,
    val isAiAlternativeLoading: Boolean = false,
    
    // Prescription Scanner
    val prescriptionScanInput: String = "",
    val parsedPrescriptionResult: String? = null,
    val isPrescriptionParsing: Boolean = false,
    
    // Restock Notifications & Alerts Management
    val showNotificationCenter: Boolean = false,
    val showCreateAlertDialog: Boolean = false,
    val prefilledAlertMedication: String = "",
    val activeRestockAlertBanner: StockNotificationEntity? = null,
    
    // Modals
    val showAddPrescriptionDialog: Boolean = false,
    val showReportStockDialog: Boolean = false,
    val showScanPrescriptionDialog: Boolean = false,
    val showAddAlertConfirmDialog: Boolean = false,
    val reportingPharmacy: Pharmacy? = null,
    val userSnackbarMessage: String? = null
)

class RxStockViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = MedicationRepository(application)

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    val userPrescriptions: StateFlow<List<PrescriptionEntity>> = repository.userPrescriptions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val crowdReports: StateFlow<List<CrowdStockReport>> = repository.allCrowdReports
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userStockAlerts: StateFlow<List<StockAlertEntity>> = repository.userStockAlerts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val userStockNotifications: StateFlow<List<StockNotificationEntity>> = repository.userStockNotifications
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val unreadNotificationCount: StateFlow<Int> = repository.unreadNotificationCount
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    val allRegions: List<RegionLocation> = repository.getAllRegions()
    val allMedications: List<Medication> = repository.getAllMedications()
    val allPharmacies: List<Pharmacy> = repository.getAllPharmacies()
    val shortageAlerts: List<ShortageAlertItem> = repository.getShortageAlerts()

    init {
        // Create system notification channel
        NotificationHelper.createNotificationChannel(application)
        // Initial interaction check
        runInteractionCheck()
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun selectCategory(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
    }

    fun openMedicationDetail(medication: Medication) {
        _uiState.update { 
            it.copy(
                selectedMedication = medication,
                isMedicationDetailOpen = true,
                radarSelectedMedicationId = medication.id
            ) 
        }
    }

    fun closeMedicationDetail() {
        _uiState.update { it.copy(isMedicationDetailOpen = false) }
    }

    fun toggleMedicationForInteraction(medName: String) {
        val current = _uiState.value.selectedInteractingMeds.toMutableList()
        if (current.contains(medName)) {
            current.remove(medName)
        } else {
            if (current.size < 6) {
                current.add(medName)
            }
        }
        _uiState.update { it.copy(selectedInteractingMeds = current, aiInteractionReport = null) }
        runInteractionCheck()
    }

    fun clearInteractionsList() {
        _uiState.update { it.copy(selectedInteractingMeds = emptyList(), localInteractions = emptyList(), aiInteractionReport = null) }
    }

    fun setPatientNotes(notes: String) {
        _uiState.update { it.copy(patientNotes = notes) }
    }

    fun runInteractionCheck() {
        val meds = _uiState.value.selectedInteractingMeds
        val results = repository.checkLocalInteractions(meds)
        _uiState.update { it.copy(localInteractions = results) }
    }

    fun requestAiClinicalInteractionAnalysis() {
        val meds = _uiState.value.selectedInteractingMeds
        if (meds.isEmpty()) return

        viewModelScope.launch {
            _uiState.update { it.copy(isAiInteractionLoading = true, aiInteractionReport = null) }
            val report = repository.getAiClinicalInteractionReport(meds, _uiState.value.patientNotes)
            _uiState.update { it.copy(isAiInteractionLoading = false, aiInteractionReport = report) }
        }
    }

    // Region & Pan-India Controls
    fun setRegion(region: RegionLocation) {
        _uiState.update { it.copy(selectedRegion = region, isPanIndiaSearch = region.id == "region_all_india") }
    }

    fun togglePanIndiaSearch(isPanIndia: Boolean) {
        _uiState.update { 
            it.copy(
                isPanIndiaSearch = isPanIndia,
                selectedRegion = if (isPanIndia) PreloadedData.sampleRegions.first { r -> r.id == "region_all_india" } else it.selectedRegion
            )
        }
    }

    fun showLocationDialog(show: Boolean) {
        _uiState.update { it.copy(showLocationDialog = show) }
    }

    // Pharmacy Radar Filters
    fun setRadarMedication(medId: String) {
        _uiState.update { it.copy(radarSelectedMedicationId = medId) }
    }

    fun setRadarStockFilter(status: StockStatus?) {
        _uiState.update { it.copy(radarStockFilter = status) }
    }

    fun setRadarChainFilter(chain: String) {
        _uiState.update { it.copy(radarChainFilter = chain) }
    }

    fun setRadarDistanceMax(distanceKm: Double) {
        _uiState.update { it.copy(radarDistanceMaxKm = distanceKm) }
    }

    fun setRadarOnly24Hours(only24: Boolean) {
        _uiState.update { it.copy(radarOnly24Hours = only24) }
    }

    fun getRadarPharmacyResults(): List<Pair<Pharmacy, PharmacyItemStock?>> {
        val state = _uiState.value
        return repository.getPharmaciesForMedication(
            medicationId = state.radarSelectedMedicationId,
            regionId = state.selectedRegion.id,
            isPanIndia = state.isPanIndiaSearch || state.selectedRegion.id == "region_all_india",
            statusFilter = state.radarStockFilter,
            maxDistanceKm = if (state.isPanIndiaSearch || state.selectedRegion.id == "region_all_india") null else state.radarDistanceMaxKm,
            chainFilter = state.radarChainFilter,
            only24Hours = state.radarOnly24Hours
        )
    }

    // AI Alternative Finder
    fun findAlternativesForMed(medication: Medication) {
        viewModelScope.launch {
            _uiState.update { it.copy(isAiAlternativeLoading = true, aiAlternativeReport = null) }
            val report = repository.getAiStockoutAlternatives(
                medicationName = medication.genericName,
                dosageForm = medication.dosageForms.firstOrNull() ?: medication.strength,
                reason = "National/regional shortage stockout reported across multiple retail pharmacies"
            )
            _uiState.update { it.copy(isAiAlternativeLoading = false, aiAlternativeReport = report) }
        }
    }

    // Prescription Scanner
    fun setPrescriptionScanInput(input: String) {
        _uiState.update { it.copy(prescriptionScanInput = input) }
    }

    fun parsePrescription() {
        val raw = _uiState.value.prescriptionScanInput
        if (raw.isBlank()) return
        viewModelScope.launch {
            _uiState.update { it.copy(isPrescriptionParsing = true, parsedPrescriptionResult = null) }
            val result = repository.parsePrescriptionSlip(raw)
            _uiState.update { it.copy(isPrescriptionParsing = false, parsedPrescriptionResult = result) }
        }
    }

    // Prescriptions Management
    fun addPrescription(
        name: String,
        dosage: String,
        frequency: String,
        prescriber: String,
        refillDate: String,
        pills: Int,
        notes: String
    ) {
        viewModelScope.launch {
            repository.addPrescription(
                PrescriptionEntity(
                    medicationName = name,
                    dosage = dosage,
                    frequency = frequency,
                    prescriber = prescriber,
                    refillDate = refillDate,
                    pillsRemaining = pills,
                    notes = notes
                )
            )
            showSnackbar("Added $name to your cabinet")
            _uiState.update { it.copy(showAddPrescriptionDialog = false) }
        }
    }

    fun deletePrescription(entity: PrescriptionEntity) {
        viewModelScope.launch {
            repository.deletePrescription(entity)
            showSnackbar("Removed ${entity.medicationName}")
        }
    }

    fun checkAllPrescriptionsForInteractions(prescriptions: List<PrescriptionEntity>) {
        val names = prescriptions.map { it.medicationName }.distinct()
        _uiState.update {
            it.copy(
                selectedInteractingMeds = names,
                currentTab = AppTab.INTERACTIONS,
                aiInteractionReport = null
            )
        }
        runInteractionCheck()
    }

    // Crowdsource Stock Reporting
    fun openReportStockDialog(pharmacy: Pharmacy? = null) {
        _uiState.update { 
            it.copy(
                showReportStockDialog = true,
                reportingPharmacy = pharmacy ?: allPharmacies.firstOrNull()
            ) 
        }
    }

    fun closeReportStockDialog() {
        _uiState.update { it.copy(showReportStockDialog = false, reportingPharmacy = null) }
    }

    fun submitStockReport(
        medicationName: String,
        pharmacyId: String,
        pharmacyName: String,
        status: StockStatus,
        notes: String,
        reporterType: String,
        price: Double
    ) {
        viewModelScope.launch {
            val result = repository.submitCrowdReport(
                CrowdStockReport(
                    medicationName = medicationName,
                    pharmacyId = pharmacyId,
                    pharmacyName = pharmacyName,
                    status = status,
                    notes = notes,
                    reporterType = reporterType,
                    priceReported = price
                )
            )
            
            val generatedNotification = result.second
            if (generatedNotification != null) {
                // Dispatch system notification & banner
                NotificationHelper.showRestockNotification(getApplication(), generatedNotification)
                _uiState.update { it.copy(activeRestockAlertBanner = generatedNotification) }
            }

            showSnackbar("Stock report submitted for $pharmacyName! +25 Trust Points")
            closeReportStockDialog()
        }
    }

    fun upvoteReport(id: Long) {
        viewModelScope.launch {
            repository.upvoteReport(id)
            showSnackbar("Report verified as accurate (+1)")
        }
    }

    // Stock Alert Subscription & Watchlist
    fun subscribeToStockAlert(medicationName: String, radiusKm: Int = 15) {
        viewModelScope.launch {
            repository.addStockAlert(
                StockAlertEntity(
                    medicationName = medicationName,
                    radiusKm = radiusKm,
                    targetStatus = "IN_STOCK"
                )
            )
            showSnackbar("🔔 Watchlist Alert set for $medicationName! You'll be notified when available nearby.")
        }
    }

    fun createCustomStockAlert(medicationName: String, radiusKm: Int, notifyLowStock: Boolean) {
        viewModelScope.launch {
            repository.addStockAlert(
                StockAlertEntity(
                    medicationName = medicationName,
                    radiusKm = radiusKm,
                    targetStatus = "IN_STOCK",
                    notifyOnLowStock = notifyLowStock
                )
            )
            showSnackbar("🔔 Stock Alert created for $medicationName ($radiusKm km radius)")
            closeCreateAlertDialog()
        }
    }

    fun toggleStockAlertActive(id: Long, isActive: Boolean) {
        viewModelScope.launch {
            repository.toggleStockAlert(id, isActive)
            showSnackbar(if (isActive) "Alert resumed" else "Alert paused")
        }
    }

    fun deleteStockAlert(alert: StockAlertEntity) {
        viewModelScope.launch {
            repository.deleteStockAlert(alert)
            showSnackbar("Stock alert removed")
        }
    }

    fun deleteStockAlertById(id: Long) {
        viewModelScope.launch {
            repository.deleteStockAlertById(id)
            showSnackbar("Stock alert removed from watchlist")
        }
    }

    // Notification Center Operations
    fun toggleNotificationCenter(show: Boolean) {
        _uiState.update { it.copy(showNotificationCenter = show) }
    }

    fun openCreateAlertDialog(defaultMedName: String = "") {
        _uiState.update { 
            it.copy(
                showCreateAlertDialog = true,
                prefilledAlertMedication = defaultMedName
            )
        }
    }

    fun closeCreateAlertDialog() {
        _uiState.update { it.copy(showCreateAlertDialog = false, prefilledAlertMedication = "") }
    }

    fun markNotificationAsRead(id: Long) {
        viewModelScope.launch {
            repository.markNotificationAsRead(id)
        }
    }

    fun markAllNotificationsAsRead() {
        viewModelScope.launch {
            repository.markAllNotificationsAsRead()
            showSnackbar("All notifications marked as read")
        }
    }

    fun deleteNotification(id: Long) {
        viewModelScope.launch {
            repository.deleteNotification(id)
        }
    }

    fun clearAllNotifications() {
        viewModelScope.launch {
            repository.clearAllNotifications()
            showSnackbar("Notification history cleared")
        }
    }

    fun dismissRestockAlertBanner() {
        _uiState.update { it.copy(activeRestockAlertBanner = null) }
    }

    // Live Restock Simulator (for Testing & Demonstration)
    fun simulateRestock(medicationId: String? = null, pharmacyId: String? = null) {
        viewModelScope.launch {
            val targetMedId = medicationId ?: "med_dolo650"
            val targetPharmacyId = pharmacyId ?: allPharmacies.first().id
            val med = allMedications.find { it.id == targetMedId } ?: allMedications.first()
            val pharmacy = allPharmacies.find { it.id == targetPharmacyId } ?: allPharmacies.first()

            val notif = repository.simulateRestockEvent(
                medicationId = med.id,
                pharmacyId = pharmacy.id,
                status = StockStatus.IN_STOCK,
                price = 32.00,
                triggerSource = "Verified Distributor Restock Feed"
            )

            if (notif != null) {
                NotificationHelper.showRestockNotification(getApplication(), notif)
                _uiState.update { it.copy(activeRestockAlertBanner = notif) }
                showSnackbar("🎉 Restocked: ${med.genericName} is now In Stock at ${pharmacy.name}!")
            }
        }
    }

    fun navigateToPharmacyOnRadar(medicationId: String, pharmacyId: String) {
        _uiState.update {
            it.copy(
                radarSelectedMedicationId = medicationId,
                currentTab = AppTab.RADAR,
                showNotificationCenter = false,
                activeRestockAlertBanner = null
            )
        }
    }

    fun showSnackbar(message: String) {
        _uiState.update { it.copy(userSnackbarMessage = message) }
    }

    fun dismissSnackbar() {
        _uiState.update { it.copy(userSnackbarMessage = null) }
    }

    fun toggleAddPrescriptionDialog(show: Boolean) {
        _uiState.update { it.copy(showAddPrescriptionDialog = show) }
    }

    fun toggleScanPrescriptionDialog(show: Boolean) {
        _uiState.update { it.copy(showScanPrescriptionDialog = show) }
    }
}
