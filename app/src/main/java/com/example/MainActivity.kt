package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.AddPrescriptionDialog
import com.example.ui.components.CreateStockAlertDialog
import com.example.ui.components.NotificationCenterDialog
import com.example.ui.components.RegionSelectionDialog
import com.example.ui.components.ReportStockDialog
import com.example.ui.components.ScanPrescriptionDialog
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.StockInStockGreen
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.RxStockViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: RxStockViewModel by viewModels()

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val uiState by viewModel.uiState.collectAsState()
                val unreadCount by viewModel.unreadNotificationCount.collectAsState()
                val userNotifications by viewModel.userStockNotifications.collectAsState()
                val snackbarHostState = remember { SnackbarHostState() }

                LaunchedEffect(uiState.userSnackbarMessage) {
                    uiState.userSnackbarMessage?.let { msg ->
                        snackbarHostState.showSnackbar(msg)
                        viewModel.dismissSnackbar()
                    }
                }

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    topBar = {
                        TopAppBar(
                            title = {
                                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.LocalPharmacy,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "RxStock",
                                        fontWeight = FontWeight.Black,
                                        style = MaterialTheme.typography.titleLarge
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Surface(
                                        color = MaterialTheme.colorScheme.primaryContainer,
                                        shape = androidx.compose.foundation.shape.RoundedCornerShape(6.dp),
                                        modifier = androidx.compose.ui.Modifier.clickable {
                                            viewModel.showLocationDialog(true)
                                        }
                                    ) {
                                        Row(
                                            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(
                                                text = if (uiState.isPanIndiaSearch || uiState.selectedRegion.id == "region_all_india") "🇮🇳 Pan-India" else "📍 ${uiState.selectedRegion.name.split(" ").first()}",
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                            Icon(
                                                Icons.Filled.ArrowDropDown,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.size(14.dp)
                                            )
                                        }
                                    }
                                }
                            },
                            actions = {
                                // Notification Center Bell with Badge
                                IconButton(
                                    onClick = { viewModel.toggleNotificationCenter(true) },
                                    modifier = Modifier.testTag("topbar_notification_bell")
                                ) {
                                    BadgedBox(
                                        badge = {
                                            if (unreadCount > 0) {
                                                Badge(
                                                    containerColor = MaterialTheme.colorScheme.error,
                                                    contentColor = androidx.compose.ui.graphics.Color.White
                                                ) {
                                                    Text("$unreadCount")
                                                }
                                            }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = if (unreadCount > 0) Icons.Filled.NotificationsActive else Icons.Outlined.Notifications,
                                            contentDescription = "Restock Alerts ($unreadCount unread)",
                                            tint = if (unreadCount > 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                IconButton(onClick = { viewModel.showLocationDialog(true) }) {
                                    Icon(
                                        imageVector = Icons.Filled.LocationOn,
                                        contentDescription = "Select Region / Pan-India",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(onClick = { viewModel.toggleScanPrescriptionDialog(true) }) {
                                    Icon(
                                        imageVector = Icons.Filled.DocumentScanner,
                                        contentDescription = "Scan Prescription",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                                IconButton(onClick = { viewModel.openReportStockDialog() }) {
                                    Icon(
                                        imageVector = Icons.Filled.AddLocationAlt,
                                        contentDescription = "Post Stock Report",
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface
                            )
                        )
                    },
                    bottomBar = {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 4.dp
                        ) {
                            val items = listOf(
                                NavigationItem(AppTab.HOME, "Home", Icons.Filled.Home, Icons.Outlined.Home),
                                NavigationItem(AppTab.SEARCH, "Meds", Icons.Filled.Search, Icons.Outlined.Search),
                                NavigationItem(AppTab.INTERACTIONS, "Safety", Icons.Filled.CompareArrows, Icons.Outlined.CompareArrows),
                                NavigationItem(AppTab.RADAR, "Radar", Icons.Filled.Radar, Icons.Outlined.Radar),
                                NavigationItem(AppTab.CABINET, "Cabinet", Icons.Filled.Medication, Icons.Outlined.Medication),
                                NavigationItem(AppTab.GTM_PLAN, "Strategy", Icons.Filled.Insights, Icons.Outlined.Insights)
                            )

                            items.forEach { item ->
                                val isSelected = uiState.currentTab == item.tab
                                NavigationBarItem(
                                    selected = isSelected,
                                    onClick = { viewModel.selectTab(item.tab) },
                                    colors = NavigationBarItemDefaults.colors(
                                        indicatorColor = com.example.ui.theme.ProfessionalPrimaryContainer,
                                        selectedIconColor = com.example.ui.theme.ProfessionalOnPrimaryContainer,
                                        selectedTextColor = com.example.ui.theme.ProfessionalPrimary,
                                        unselectedIconColor = com.example.ui.theme.ProfessionalOnSurfaceVariant,
                                        unselectedTextColor = com.example.ui.theme.ProfessionalOnSurfaceVariant
                                    ),
                                    icon = {
                                        Icon(
                                            imageVector = if (isSelected) item.selectedIcon else item.unselectedIcon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = { Text(item.label, fontSize = 10.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium) },
                                    modifier = Modifier.testTag("nav_tab_${item.tab.name.lowercase()}")
                                )
                            }
                        }
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        Column(modifier = Modifier.fillMaxSize()) {
                            // Active Restock Alert Banner (Top of Screen)
                            uiState.activeRestockAlertBanner?.let { banner ->
                                Card(
                                    colors = CardDefaults.cardColors(
                                        containerColor = StockInStockGreen
                                    ),
                                    shape = androidx.compose.foundation.shape.RoundedCornerShape(0.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .padding(horizontal = 14.dp, vertical = 10.dp)
                                            .fillMaxWidth(),
                                        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(
                                                Icons.Filled.CheckCircle,
                                                contentDescription = null,
                                                tint = androidx.compose.ui.graphics.Color.White,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Column {
                                                Text(
                                                    text = "Restocked: ${banner.medicationName} is IN STOCK!",
                                                    color = androidx.compose.ui.graphics.Color.White,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                                Text(
                                                    text = "${banner.pharmacyName} (${banner.distanceKm} km) • ₹${String.format("%.2f", banner.priceEstimate)}",
                                                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.9f),
                                                    fontSize = 11.sp
                                                )
                                            }
                                        }

                                        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                                            Button(
                                                onClick = {
                                                    viewModel.navigateToPharmacyOnRadar(banner.medicationId, banner.pharmacyId)
                                                },
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = androidx.compose.ui.graphics.Color.White,
                                                    contentColor = StockInStockGreen
                                                ),
                                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                                shape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
                                            ) {
                                                Text("View", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                            }

                                            IconButton(
                                                onClick = { viewModel.dismissRestockAlertBanner() },
                                                modifier = Modifier.size(28.dp)
                                            ) {
                                                Icon(
                                                    Icons.Filled.Close,
                                                    contentDescription = "Dismiss",
                                                    tint = androidx.compose.ui.graphics.Color.White,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
                                when (uiState.currentTab) {
                                    AppTab.HOME -> HomeScreen(viewModel = viewModel)
                                    AppTab.SEARCH -> SearchScreen(viewModel = viewModel)
                                    AppTab.INTERACTIONS -> InteractionsScreen(viewModel = viewModel)
                                    AppTab.RADAR -> RadarScreen(viewModel = viewModel)
                                    AppTab.CABINET -> CabinetScreen(viewModel = viewModel)
                                    AppTab.SHORTAGES -> ShortagesScreen(viewModel = viewModel)
                                    AppTab.GTM_PLAN -> StrategyGtmScreen()
                                }
                            }
                        }
                    }

                    // Dialogs
                    if (uiState.showNotificationCenter) {
                        NotificationCenterDialog(
                            notifications = userNotifications,
                            onDismiss = { viewModel.toggleNotificationCenter(false) },
                            onNavigateToRadar = { medId, pharmaId ->
                                viewModel.navigateToPharmacyOnRadar(medId, pharmaId)
                            },
                            onMarkAsRead = { viewModel.markNotificationAsRead(it) },
                            onMarkAllAsRead = { viewModel.markAllNotificationsAsRead() },
                            onDeleteNotification = { viewModel.deleteNotification(it) },
                            onClearAll = { viewModel.clearAllNotifications() },
                            onSimulateRestock = { viewModel.simulateRestock() }
                        )
                    }

                    if (uiState.showCreateAlertDialog) {
                        CreateStockAlertDialog(
                            initialMedicationName = uiState.prefilledAlertMedication,
                            onDismiss = { viewModel.closeCreateAlertDialog() },
                            onCreateAlert = { medName, radius, notifyLow ->
                                viewModel.createCustomStockAlert(medName, radius, notifyLow)
                            }
                        )
                    }

                    if (uiState.showAddPrescriptionDialog) {
                        AddPrescriptionDialog(
                            onDismiss = { viewModel.toggleAddPrescriptionDialog(false) },
                            onAdd = { name, dosage, freq, doc, refill, pills, notes ->
                                viewModel.addPrescription(name, dosage, freq, doc, refill, pills, notes)
                            },
                            availableMedications = viewModel.allMedications
                        )
                    }

                    if (uiState.showReportStockDialog) {
                        ReportStockDialog(
                            initialPharmacy = uiState.reportingPharmacy,
                            allPharmacies = viewModel.allPharmacies,
                            availableMedications = viewModel.allMedications,
                            onDismiss = { viewModel.closeReportStockDialog() },
                            onSubmit = { medName, pharmaId, pharmaName, status, notes, reporter, price ->
                                viewModel.submitStockReport(medName, pharmaId, pharmaName, status, notes, reporter, price)
                            }
                        )
                    }

                    if (uiState.showScanPrescriptionDialog) {
                        ScanPrescriptionDialog(
                            input = uiState.prescriptionScanInput,
                            onInputChange = { viewModel.setPrescriptionScanInput(it) },
                            onParseClick = { viewModel.parsePrescription() },
                            isParsing = uiState.isPrescriptionParsing,
                            parsedResult = uiState.parsedPrescriptionResult,
                            onDismiss = { viewModel.toggleScanPrescriptionDialog(false) }
                        )
                    }

                    if (uiState.showLocationDialog) {
                        RegionSelectionDialog(
                            currentRegion = uiState.selectedRegion,
                            isPanIndia = uiState.isPanIndiaSearch,
                            allRegions = viewModel.allRegions,
                            onSelectRegion = { viewModel.setRegion(it) },
                            onTogglePanIndia = { viewModel.togglePanIndiaSearch(it) },
                            onDismiss = { viewModel.showLocationDialog(false) }
                        )
                    }
                }
            }
        }
    }
}

data class NavigationItem(
    val tab: AppTab,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)
