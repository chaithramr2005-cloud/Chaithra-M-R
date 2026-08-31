package com.example.util

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.MainActivity
import com.example.data.model.StockNotificationEntity
import com.example.data.model.StockStatus

object NotificationHelper {
    const val CHANNEL_ID = "rxstock_restock_alerts"
    const val CHANNEL_NAME = "Medication Availability Alerts"
    const val CHANNEL_DESC = "Notifications when previously out-of-stock medications are restocked at nearby pharmacies"

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, CHANNEL_NAME, importance).apply {
                description = CHANNEL_DESC
                enableVibration(true)
                enableLights(true)
                setShowBadge(true)
            }
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun showRestockNotification(context: Context, notification: StockNotificationEntity) {
        createNotificationChannel(context)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            putExtra("notification_id", notification.id)
            putExtra("medication_id", notification.medicationId)
            putExtra("pharmacy_id", notification.pharmacyId)
        }

        val pendingIntent = PendingIntent.getActivity(
            context,
            notification.id.toInt(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or (if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) PendingIntent.FLAG_IMMUTABLE else 0)
        )

        val statusText = if (notification.stockStatus == StockStatus.IN_STOCK) "Now In Stock" else "Low Stock Alert"
        val title = "🟢 Restocked: ${notification.medicationName} is $statusText!"
        val contentText = "${notification.pharmacyName} (${notification.distanceKm} km away) has stock available for est. ₹${String.format("%.2f", notification.priceEstimate)}."
        val bigText = "Great news! ${notification.medicationName} was previously marked out of stock, but is now available at ${notification.pharmacyName} (${notification.pharmacyAddress}, ${notification.pharmacyCity}).\n\nDistance: ${notification.distanceKm} km\nEstimated Price: ₹${String.format("%.2f", notification.priceEstimate)}\nSource: ${notification.triggerSource}"

        val builder = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_notify_chat)
            .setContentTitle(title)
            .setContentText(contentText)
            .setStyle(NotificationCompat.BigTextStyle().bigText(bigText))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        try {
            val notificationManager = NotificationManagerCompat.from(context)
            if (notificationManager.areNotificationsEnabled()) {
                notificationManager.notify(notification.id.toInt().takeIf { it != 0 } ?: (System.currentTimeMillis() % 10000).toInt(), builder.build())
            }
        } catch (e: SecurityException) {
            // Permission not granted yet on Android 13+, in-app alerts handle it gracefully
        }
    }
}
