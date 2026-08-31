package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.ui.theme.*

@Composable
fun StockStatusBadge(status: StockStatus, modifier: Modifier = Modifier) {
    val (bgColor, textColor, icon) = when (status) {
        StockStatus.IN_STOCK -> Triple(StockInStockBg, StockInStockText, Icons.Filled.CheckCircle)
        StockStatus.LOW_STOCK -> Triple(StockLowBg, StockLowText, Icons.Filled.Warning)
        StockStatus.OUT_OF_STOCK -> Triple(Color(0xFFE2E8F0), Color(0xFF475569), Icons.Filled.Cancel)
        StockStatus.RESERVED_EMERGENCY -> Triple(StockReservedBg, StockReservedText, Icons.Filled.MedicalServices)
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = status.label,
                tint = textColor,
                modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = status.label.uppercase(),
                color = textColor,
                fontSize = 10.sp,
                fontWeight = FontWeight.ExtraBold,
                letterSpacing = 0.5.sp
            )
        }
    }
}

@Composable
fun InteractionSeverityBadge(severity: InteractionSeverity, modifier: Modifier = Modifier) {
    val (bgColor, textColor, icon) = when (severity) {
        InteractionSeverity.MAJOR -> Triple(StockOutBg, StockOutText, Icons.Filled.Dangerous)
        InteractionSeverity.MODERATE -> Triple(StockLowBg, StockLowText, Icons.Filled.WarningAmber)
        InteractionSeverity.MINOR -> Triple(StockReservedBg, StockReservedText, Icons.Filled.Info)
        InteractionSeverity.SAFE -> Triple(StockInStockBg, StockInStockText, Icons.Filled.CheckCircle)
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = severity.label,
                tint = textColor,
                modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = severity.label,
                color = textColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ShortageLevelBadge(level: ShortageLevel, modifier: Modifier = Modifier) {
    val (bgColor, textColor) = when (level) {
        ShortageLevel.NORMAL -> Pair(StockInStockBg, StockInStockText)
        ShortageLevel.MONITOR -> Pair(StockReservedBg, StockReservedText)
        ShortageLevel.MODERATE_SHORTAGE -> Pair(StockLowBg, StockLowText)
        ShortageLevel.CRITICAL_STOCKOUT -> Pair(StockOutBg, StockOutText)
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(20.dp),
        modifier = modifier
    ) {
        Text(
            text = level.label,
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.3.sp,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun PharmacyCard(
    pharmacy: Pharmacy,
    stock: PharmacyItemStock?,
    onCardClick: () -> Unit,
    onReportStockClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val isAvailable = stock?.status == StockStatus.IN_STOCK
    val isLow = stock?.status == StockStatus.LOW_STOCK
    val isOutOfStock = stock?.status == StockStatus.OUT_OF_STOCK

    val avatarBg = when {
        isAvailable -> Color(0xFFECFDF5)
        isLow -> Color(0xFFFFFBEB)
        else -> Color(0xFFF1F5F9)
    }
    val avatarTint = when {
        isAvailable -> Color(0xFF059669)
        isLow -> Color(0xFFD97706)
        else -> Color(0xFF64748B)
    }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(24.dp))
            .clickable { onCardClick() }
            .testTag("pharmacy_card_${pharmacy.id}")
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Pill Avatar Icon
                Surface(
                    color = avatarBg,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (pharmacy.chainType == "Hospital Pharmacy") Icons.Filled.LocalHospital else Icons.Filled.Medication,
                            contentDescription = null,
                            tint = avatarTint,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = pharmacy.name,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )

                        if (stock != null) {
                            Spacer(modifier = Modifier.width(6.dp))
                            StockStatusBadge(status = stock.status)
                        }
                    }

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "${pharmacy.distanceKm} km • ${pharmacy.address}, ${pharmacy.city}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Verification note
                    if (pharmacy.pharmacistBadge) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Check,
                                contentDescription = null,
                                tint = Color(0xFF059669),
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Verified by Pharmacist • ${pharmacy.confidenceScore}% Trust",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF059669)
                            )
                        }
                    } else if (stock != null) {
                        Text(
                            text = if (isAvailable) "✓ Verified by community today" else if (isLow) "⚠ Last seen ${stock.lastUpdatedMinutesAgo}m ago" else "Reported out of stock",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium,
                            color = if (isAvailable) Color(0xFF059669) else if (isLow) Color(0xFFD97706) else Color(0xFF64748B)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Details & Pricing Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF8FAFC), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Outlined.Schedule,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = pharmacy.hours,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (pharmacy.is24Hours) ProfessionalPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (pharmacy.is24Hours) FontWeight.Bold else FontWeight.Normal
                    )
                }

                if (stock != null && stock.priceEstimate > 0) {
                    Text(
                        text = "Est. ₹${String.format("%.2f", stock.priceEstimate)}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL).apply {
                            data = Uri.parse("tel:${pharmacy.phone.replace(" ", "")}")
                        }
                        context.startActivity(intent)
                    },
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Phone,
                        contentDescription = "Call",
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Call", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }

                FilledTonalButton(
                    onClick = onReportStockClick,
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.AddLocationAlt,
                        contentDescription = "Report Stock",
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Update Stock", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun MedicationCard(
    medication: Medication,
    onCardClick: () -> Unit,
    onCheckStockClick: () -> Unit,
    isInteractingSelected: Boolean = false,
    onToggleInteraction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(24.dp))
            .clickable { onCardClick() }
            .testTag("medication_card_${medication.id}")
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.Top,
                modifier = Modifier.fillMaxWidth()
            ) {
                // Pill Icon
                Surface(
                    color = Color(0xFFE6F4F4),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Filled.Medication,
                            contentDescription = null,
                            tint = ProfessionalPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = medication.genericName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        ShortageLevelBadge(level = medication.shortageLevel)
                    }

                    if (medication.brandNames.isNotEmpty()) {
                        Text(
                            text = "Brand: ${medication.brandNames.joinToString(", ")}",
                            style = MaterialTheme.typography.bodySmall,
                            color = ProfessionalPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                    Text(
                        text = "${medication.therapeuticClass} • ${medication.strength}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Indications chips
            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                medication.commonIndications.take(2).forEach { ind ->
                    Surface(
                        color = Color(0xFFF1F5F9),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = ind,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                if (medication.isPrescriptionRequired) {
                    Surface(
                        color = ProfessionalPrimaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "Rx Required",
                            style = MaterialTheme.typography.labelSmall,
                            color = ProfessionalPrimary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = onCheckStockClick,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ProfessionalPrimary),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Radar,
                        contentDescription = "Radar",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Check Stock Radar", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                IconButton(
                    onClick = onToggleInteraction,
                    modifier = Modifier
                        .background(
                            if (isInteractingSelected) ProfessionalPrimaryContainer else Color(0xFFF1F5F9),
                            RoundedCornerShape(14.dp)
                        )
                        .size(42.dp)
                ) {
                    Icon(
                        imageVector = if (isInteractingSelected) Icons.Filled.Check else Icons.Filled.AddAlert,
                        contentDescription = "Add to interaction check",
                        tint = if (isInteractingSelected) ProfessionalPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CrowdReportItemCard(
    report: CrowdStockReport,
    onUpvote: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(20.dp))
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = report.medicationName,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    StockStatusBadge(status = report.status)
                }

                Text(
                    text = "@ ${report.pharmacyName}",
                    style = MaterialTheme.typography.bodySmall,
                    color = ProfessionalPrimary,
                    fontWeight = FontWeight.SemiBold
                )

                if (report.notes.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "\"${report.notes}\"",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = if (report.reporterType.contains("Pharmacist")) Icons.Filled.Verified else Icons.Filled.Person,
                        contentDescription = null,
                        tint = if (report.reporterType.contains("Pharmacist")) ProfessionalPrimary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${report.reporterType} • Verified report",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                IconButton(
                    onClick = onUpvote,
                    modifier = Modifier
                        .size(38.dp)
                        .background(ProfessionalPrimaryContainer.copy(alpha = 0.6f), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ThumbUp,
                        contentDescription = "Upvote verification",
                        tint = ProfessionalPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Text(
                    text = "${report.upvotes}",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = ProfessionalPrimary
                )
            }
        }
    }
}

