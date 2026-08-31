package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Medication
import com.example.data.model.Pharmacy
import com.example.data.model.PharmacyItemStock
import com.example.data.model.StockStatus
import com.example.ui.components.PharmacyCard
import com.example.ui.components.StockStatusBadge
import com.example.ui.theme.*
import com.example.ui.viewmodel.RxStockViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RadarScreen(
    viewModel: RxStockViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val allMeds = viewModel.allMedications
    val selectedMed = allMeds.find { it.id == uiState.radarSelectedMedicationId } ?: allMeds.first()
    val allPharmacies = viewModel.allPharmacies
    val pharmacyResults = viewModel.getRadarPharmacyResults()

    var searchQuery by remember { mutableStateOf("") }
    var isSearchExpanded by remember { mutableStateOf(false) }

    val filteredMeds = remember(searchQuery, allMeds) {
        if (searchQuery.isBlank()) allMeds else {
            allMeds.filter {
                it.genericName.contains(searchQuery, ignoreCase = true) ||
                        it.brandNames.any { b -> b.contains(searchQuery, ignoreCase = true) } ||
                        it.therapeuticClass.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    // Availability Metrics across the network for selected medication
    val totalPharmaciesChecked = allPharmacies.size
    val inStockCount = remember(selectedMed, allPharmacies) {
        allPharmacies.count { it.inventory[selectedMed.id]?.status == StockStatus.IN_STOCK }
    }
    val lowStockCount = remember(selectedMed, allPharmacies) {
        allPharmacies.count { it.inventory[selectedMed.id]?.status == StockStatus.LOW_STOCK }
    }
    val outOfStockCount = remember(selectedMed, allPharmacies) {
        allPharmacies.count { it.inventory[selectedMed.id]?.status == StockStatus.OUT_OF_STOCK }
    }

    val closestInStockPharmacy = remember(selectedMed, allPharmacies) {
        allPharmacies
            .filter { it.inventory[selectedMed.id]?.status == StockStatus.IN_STOCK }
            .minByOrNull { it.distanceKm }
    }

    val chains = listOf("All", "Apollo Pharmacy", "MedPlus", "Jan Aushadhi", "Netmeds Store", "Hospital Pharmacy", "Independent")

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ProfessionalBackground)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        // Region & Location Switcher Strip
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 1.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
                .clickable { viewModel.showLocationDialog(true) }
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (uiState.isPanIndiaSearch || uiState.selectedRegion.id == "region_all_india") "🇮🇳" else "📍",
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = if (uiState.isPanIndiaSearch || uiState.selectedRegion.id == "region_all_india") 
                                    "Pan-India (All India Coverage)" 
                                else "${uiState.selectedRegion.name} (${uiState.selectedRegion.state})",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = if (uiState.isPanIndiaSearch || uiState.selectedRegion.id == "region_all_india") 
                                "Searching nationwide Apollo, MedPlus, Jan Aushadhi network" 
                            else "Pincode prefix: ${uiState.selectedRegion.pincodePrefix}xxx • Local network radius active",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 11.sp
                        )
                    }
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = "CHANGE",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 1. Search Bar for Live Medication Stock Check
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 2.dp,
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(24.dp))
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = "Search",
                    tint = ProfessionalPrimary,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                TextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        isSearchExpanded = it.isNotBlank()
                    },
                    placeholder = {
                        Text(
                            "Search medication stock (e.g. Dolo 650, Augmentin, Pan-D)",
                            fontSize = 13.sp,
                            color = Color(0xFF94A3B8)
                        )
                    },
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("medication_availability_search_input")
                )
                if (searchQuery.isNotEmpty()) {
                    IconButton(
                        onClick = {
                            searchQuery = ""
                            isSearchExpanded = false
                        },
                        modifier = Modifier.size(28.dp)
                    ) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear", tint = Color(0xFF94A3B8), modifier = Modifier.size(16.dp))
                    }
                }
            }
        }

        // Live Dropdown Search Results if searching
        if (isSearchExpanded && filteredMeds.isNotEmpty()) {
            Spacer(modifier = Modifier.height(6.dp))
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 200.dp)
                    .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(16.dp))
            ) {
                LazyColumn(modifier = Modifier.fillMaxWidth()) {
                    items(filteredMeds) { med ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.setRadarMedication(med.id)
                                    searchQuery = ""
                                    isSearchExpanded = false
                                }
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = med.genericName,
                                    fontWeight = FontWeight.Bold,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = "Brands: ${med.brandNames.joinToString(", ")} • ${med.strength}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Icon(Icons.Filled.ArrowForwardIos, contentDescription = null, modifier = Modifier.size(14.dp), tint = ProfessionalPrimary)
                        }
                        HorizontalDivider(color = Color(0xFFF1F5F9))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 2. Real-Time Medication Stock Overview Card
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(20.dp))
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .background(
                                        if (inStockCount > 0) StockInStockGreen else StockOutRed,
                                        CircleShape
                                    )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "REAL-TIME STOCK RADAR",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.ExtraBold,
                                color = ProfessionalPrimary,
                                letterSpacing = 0.5.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${selectedMed.genericName} (${selectedMed.strength})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Brands: ${selectedMed.brandNames.joinToString(", ")}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Button(
                        onClick = { viewModel.openReportStockDialog() },
                        colors = ButtonDefaults.buttonColors(containerColor = ProfessionalPrimary),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.testTag("report_stock_button")
                    ) {
                        Icon(Icons.Filled.AddLocationAlt, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Report Stock", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Network Stock Summary Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF8FAFC), RoundedCornerShape(14.dp))
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // In Stock Metric
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(StockInStockGreen, CircleShape))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("In Stock", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(
                            text = "$inStockCount",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = StockInStockGreen
                        )
                    }

                    VerticalDivider(modifier = Modifier.height(28.dp), color = Color(0xFFE2E8F0))

                    // Low Stock Metric
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(StockLowOrange, CircleShape))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Low Stock", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(
                            text = "$lowStockCount",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = StockLowOrange
                        )
                    }

                    VerticalDivider(modifier = Modifier.height(28.dp), color = Color(0xFFE2E8F0))

                    // Out of Stock Metric
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(8.dp).background(StockOutRed, CircleShape))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Stockout", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        Text(
                            text = "$outOfStockCount",
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = StockOutRed
                        )
                    }

                    VerticalDivider(modifier = Modifier.height(28.dp), color = Color(0xFFE2E8F0))

                    // Closest Available
                    Column(horizontalAlignment = Alignment.End) {
                        Text("Closest In-Stock", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            text = if (closestInStockPharmacy != null) "${closestInStockPharmacy.distanceKm} km" else "None nearby",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = if (closestInStockPharmacy != null) ProfessionalPrimary else StockOutRed
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Quick Medication Switcher Pills
                Text("Quick Select Formulary:", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(4.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(allMeds) { med ->
                        val isSelected = med.id == selectedMed.id
                        FilterChip(
                            selected = isSelected,
                            onClick = { viewModel.setRadarMedication(med.id) },
                            label = { Text(med.genericName, fontSize = 11.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                            shape = RoundedCornerShape(16.dp),
                            leadingIcon = if (isSelected) {
                                { Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(12.dp)) }
                            } else null,
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = ProfessionalPrimaryContainer,
                                selectedLabelColor = ProfessionalOnPrimaryContainer,
                                selectedLeadingIconColor = ProfessionalPrimary
                            )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 3. Stock Level Filter Segment & Map Controls
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Filter Stock Status:",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                FilterChip(
                    selected = uiState.radarStockFilter == null,
                    onClick = { viewModel.setRadarStockFilter(null) },
                    label = { Text("All (${allPharmacies.size})", fontSize = 11.sp) },
                    shape = RoundedCornerShape(16.dp)
                )

                FilterChip(
                    selected = uiState.radarStockFilter == StockStatus.IN_STOCK,
                    onClick = {
                        viewModel.setRadarStockFilter(if (uiState.radarStockFilter == StockStatus.IN_STOCK) null else StockStatus.IN_STOCK)
                    },
                    label = { Text("In Stock ($inStockCount)", fontSize = 11.sp, fontWeight = FontWeight.SemiBold) },
                    shape = RoundedCornerShape(16.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StockInStockBg,
                        selectedLabelColor = StockInStockText
                    )
                )

                FilterChip(
                    selected = uiState.radarStockFilter == StockStatus.LOW_STOCK,
                    onClick = {
                        viewModel.setRadarStockFilter(if (uiState.radarStockFilter == StockStatus.LOW_STOCK) null else StockStatus.LOW_STOCK)
                    },
                    label = { Text("Low ($lowStockCount)", fontSize = 11.sp) },
                    shape = RoundedCornerShape(16.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StockLowBg,
                        selectedLabelColor = StockLowText
                    )
                )

                FilterChip(
                    selected = uiState.radarStockFilter == StockStatus.OUT_OF_STOCK,
                    onClick = {
                        viewModel.setRadarStockFilter(if (uiState.radarStockFilter == StockStatus.OUT_OF_STOCK) null else StockStatus.OUT_OF_STOCK)
                    },
                    label = { Text("Out ($outOfStockCount)", fontSize = 11.sp) },
                    shape = RoundedCornerShape(16.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = StockOutBg,
                        selectedLabelColor = StockOutText
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        // Secondary Filters: 24/7 & Chain Filter
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            item {
                FilterChip(
                    selected = uiState.radarOnly24Hours,
                    onClick = { viewModel.setRadarOnly24Hours(!uiState.radarOnly24Hours) },
                    label = { Text("Open 24/7", fontSize = 11.sp) },
                    leadingIcon = if (uiState.radarOnly24Hours) {
                        { Icon(Icons.Filled.Schedule, contentDescription = null, modifier = Modifier.size(12.dp)) }
                    } else null,
                    shape = RoundedCornerShape(16.dp)
                )
            }
            items(chains) { chain ->
                val isSelected = (uiState.radarChainFilter == null && chain == "All") || uiState.radarChainFilter == chain
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.setRadarChainFilter(if (chain == "All") "All" else chain) },
                    label = { Text(chain, fontSize = 11.sp) },
                    shape = RoundedCornerShape(16.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // 4. Pharmacy Results List
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "${pharmacyResults.size} Pharmacies Reporting",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Live Verification Active",
                style = MaterialTheme.typography.labelSmall,
                color = StockInStockGreen,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        if (pharmacyResults.isEmpty()) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Filled.Storefront, contentDescription = null, tint = Color(0xFF94A3B8), modifier = Modifier.size(40.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "No pharmacies match current stock filter",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Try clearing the status filter or expanding your distance radius.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            viewModel.setRadarStockFilter(null)
                            viewModel.setRadarChainFilter("All")
                            viewModel.setRadarOnly24Hours(false)
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Reset Filters")
                    }
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 90.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(pharmacyResults) { (pharmacy, stock) ->
                    PharmacyCard(
                        pharmacy = pharmacy,
                        stock = stock,
                        onCardClick = { /* Detail action */ },
                        onReportStockClick = { viewModel.openReportStockDialog(pharmacy) }
                    )
                }
            }
        }
    }
}
