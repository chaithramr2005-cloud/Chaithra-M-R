package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.PrimaryTeal
import com.example.ui.theme.StockInStockGreen

@Composable
fun StrategyGtmScreen(
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(bottom = 90.dp, top = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Insights,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Lean MVP & GTM Strategy Blueprint",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Why Medication Availability + Interaction Checker wins the health-tech category",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                    )
                }
            }
        }

        // Section 1: The Core Value Proposition & Defensibility
        item {
            StrategySectionCard(
                title = "1. Why RxStock Wins (The Core Moat)",
                icon = Icons.Filled.Star,
                points = listOf(
                    "Universal & High-Urgency Pain Point: Drug stockouts affect parents seeking pediatric antibiotics, chronic disease patients needing insulin/GLP-1s, and psychiatric patients needing ADHD stimulants.",
                    "Sticky Habitual Retention: Patients don't churn like they do with generic price checkers; once an app successfully routes them to an in-stock pharmacy, it becomes their permanent prescription companion.",
                    "Low Network Density Requirement: Unlike rideshare or mutual aid, fixed pharmacy locations provide baseline utility even with initial low user counts."
                )
            )
        }

        // Section 2: Data Accuracy & 3-Tier Verification Engine
        item {
            StrategySectionCard(
                title = "2. Solving Data Accuracy & The Cold Start",
                icon = Icons.Filled.FactCheck,
                points = listOf(
                    "Tier 1 - Pharmacist Verified Portal: Independent and chain pharmacists gain a free web/mobile toggle to broadcast verified stock, driving foot traffic to their counters.",
                    "Tier 2 - Crowdsourced Proof of Purchase: Shoppers earn trust badges and community reputation points by confirming availability immediately after dispensing.",
                    "Tier 3 - Automated PMS/POS API Connectors: Direct read-only inventory hooks into pharmacy management software (e.g. PioneerRx, Liberty, McKesson, Apollo)."
                )
            )
        }

        // Section 3: Revenue & Monetization Engine
        item {
            StrategySectionCard(
                title = "3. Multi-Sided Monetization Model",
                icon = Icons.Filled.MonetizationOn,
                points = listOf(
                    "B2B Pharmacy Promoted Listings: Verified In-Stock priority badges and sponsored delivery/drive-thru booking links for pharmacies.",
                    "PBM & Health Insurer Sponsorship: Insurance providers sponsor real-time stock routing to prevent costly hospital emergency room visits caused by medication non-adherence.",
                    "Macro Shortage Intelligence Licensing: Selling aggregate, de-identified supply chain disruption alerts to health ministries (FDA/CDSCO), distributors, and pharmaceutical manufacturers."
                )
            )
        }

        // Section 4: Phase-by-Phase Regional Rollout
        item {
            StrategySectionCard(
                title = "4. Phased Go-To-Market Roadmap",
                icon = Icons.Filled.AltRoute,
                points = listOf(
                    "Phase 1 (Micro-Density Launch): Launch in 1 high-density metro cluster (e.g., Bangalore or Greater Boston) focusing on pediatric suspension & chronic diabetes meds.",
                    "Phase 2 (Physician & Clinic Detailing): Provide prescription pad QR codes to pediatricians and endocrinologists so patients instantly find stock upon leaving the clinic.",
                    "Phase 3 (National Scaling & AI Alternatives): Roll out automated Gemini AI bioequivalent substitution guides and national shortage predictive radars."
                )
            )
        }

        // Section 5: Regulatory & Privacy Architecture
        item {
            StrategySectionCard(
                title = "5. Regulatory & Zero-PHI Privacy Compliance",
                icon = Icons.Filled.Gavel,
                points = listOf(
                    "Zero-PHI Cloud Architecture: User medication cabinets and search histories are stored 100% locally on-device using Room Database.",
                    "Anonymous Inventory Indexing: Pharmacy stock queries never link personal identities to specific medical conditions.",
                    "Clinical Disclaimers: Dual clinical matrix backed by published pharmacopeia standards with clear prompts for physician/pharmacist consultation."
                )
            )
        }
    }
}

@Composable
fun StrategySectionCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    points: List<String>,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            points.forEach { point ->
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        text = "•",
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(end = 8.dp)
                    )
                    Text(
                        text = point,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
