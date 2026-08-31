package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.Medication
import com.example.ui.components.MedicationCard
import com.example.ui.components.ShortageLevelBadge
import com.example.ui.theme.PrimaryTeal
import com.example.ui.theme.StockInStockGreen
import com.example.ui.theme.StockOutRed
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.RxStockViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    viewModel: RxStockViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val allMeds = viewModel.allMedications

    val categories = listOf(
        "All",
        "Shortages",
        "Penicillin Antibiotic",
        "ACE Inhibitor (Antihypertensive)",
        "GLP-1 Receptor Agonist",
        "CNS Stimulant",
        "HMG-CoA Reductase Inhibitor (Statin)",
        "NSAID (Nonsteroidal Anti-inflammatory)",
        "OTC",
        "Rx Only"
    )

    val filteredMeds = remember(uiState.searchQuery, uiState.selectedCategory, allMeds) {
        allMeds.filter { med ->
            val query = uiState.searchQuery.trim().lowercase()
            val matchesQuery = query.isEmpty() ||
                    med.genericName.lowercase().contains(query) ||
                    med.brandNames.any { it.lowercase().contains(query) } ||
                    med.therapeuticClass.lowercase().contains(query) ||
                    med.commonIndications.any { it.lowercase().contains(query) }

            val matchesCategory = when (uiState.selectedCategory) {
                "All" -> true
                "Shortages" -> med.shortageLevel != com.example.data.model.ShortageLevel.NORMAL
                "OTC" -> !med.isPrescriptionRequired
                "Rx Only" -> med.isPrescriptionRequired
                else -> med.therapeuticClass.equals(uiState.selectedCategory, ignoreCase = true)
            }

            matchesQuery && matchesCategory
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Search Text Field
        OutlinedTextField(
            value = uiState.searchQuery,
            onValueChange = { viewModel.updateSearchQuery(it) },
            placeholder = { Text("Search generic, brand, or disease (e.g. Amoxicillin, Ozempic)", fontSize = 13.sp) },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Filled.Search,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
            },
            trailingIcon = {
                if (uiState.searchQuery.isNotEmpty()) {
                    IconButton(onClick = { viewModel.updateSearchQuery("") }) {
                        Icon(Icons.Filled.Clear, contentDescription = "Clear")
                    }
                }
            },
            shape = RoundedCornerShape(24.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = Color(0xFFE2E8F0)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("medication_search_bar")
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Category Filter Chips
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(categories) { category ->
                val isSelected = uiState.selectedCategory == category
                FilterChip(
                    selected = isSelected,
                    onClick = { viewModel.selectCategory(category) },
                    label = { Text(category, fontSize = 12.sp, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium) },
                    leadingIcon = if (isSelected) {
                        { Icon(Icons.Filled.Check, contentDescription = null, modifier = Modifier.size(14.dp)) }
                    } else null,
                    shape = RoundedCornerShape(20.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = com.example.ui.theme.ProfessionalPrimaryContainer,
                        selectedLabelColor = com.example.ui.theme.ProfessionalOnPrimaryContainer,
                        selectedLeadingIconColor = com.example.ui.theme.ProfessionalPrimary
                    )
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "${filteredMeds.size} Medications Found",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = "Tap for dosage & live stock radar",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Results List
        LazyColumn(
            contentPadding = PaddingValues(bottom = 90.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredMeds) { med ->
                val isSelectedForInteraction = uiState.selectedInteractingMeds.contains(med.genericName)
                MedicationCard(
                    medication = med,
                    onCardClick = { viewModel.openMedicationDetail(med) },
                    onCheckStockClick = {
                        viewModel.setRadarMedication(med.id)
                        viewModel.selectTab(AppTab.RADAR)
                    },
                    isInteractingSelected = isSelectedForInteraction,
                    onToggleInteraction = {
                        viewModel.toggleMedicationForInteraction(med.genericName)
                    }
                )
            }
        }
    }

    // Medication Detail BottomSheet Dialog
    if (uiState.isMedicationDetailOpen && uiState.selectedMedication != null) {
        val med = uiState.selectedMedication!!
        ModalBottomSheet(
            onDismissRequest = { viewModel.closeMedicationDetail() },
            containerColor = MaterialTheme.colorScheme.surface,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .padding(bottom = 32.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = med.genericName,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        if (med.brandNames.isNotEmpty()) {
                            Text(
                                text = "Brand Names: ${med.brandNames.joinToString(", ")}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    ShortageLevelBadge(level = med.shortageLevel)
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Dosage and Strength
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Standard Strength & Forms",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = med.dosageForms.joinToString(" • "),
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Storage: ${med.storageInstructions}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Food & Alcohol Warnings
                Text(
                    text = "Dietary & Alcohol Precautions:",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Surface(
                    color = Color(0xFFFEF3C7),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Restaurant,
                            contentDescription = null,
                            tint = Color(0xFFB45309),
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = med.foodAlcoholNotes,
                            fontSize = 12.sp,
                            color = Color(0xFF78350F)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Substitutes
                if (med.substitutes.isNotEmpty()) {
                    Text(
                        text = "Verified Bioequivalent / Therapeutic Substitutes:",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = med.substitutes.joinToString(", "),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(18.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Button(
                        onClick = {
                            viewModel.setRadarMedication(med.id)
                            viewModel.closeMedicationDetail()
                            viewModel.selectTab(AppTab.RADAR)
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1.2f)
                    ) {
                        Icon(Icons.Filled.Radar, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Radar", fontSize = 12.sp)
                    }

                    FilledTonalButton(
                        onClick = {
                            viewModel.closeMedicationDetail()
                            viewModel.openCreateAlertDialog(med.genericName)
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1.3f)
                    ) {
                        Icon(Icons.Filled.NotificationsActive, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Set Alert", fontSize = 12.sp)
                    }

                    FilledTonalButton(
                        onClick = {
                            viewModel.findAlternativesForMed(med)
                            viewModel.closeMedicationDetail()
                            viewModel.selectTab(AppTab.SHORTAGES)
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.weight(1.1f)
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, modifier = Modifier.size(15.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Alts", fontSize = 12.sp)
                    }
                }
            }
        }
    }
}
