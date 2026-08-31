package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.model.CrowdStockReport
import com.example.data.model.PrescriptionEntity
import com.example.data.model.StockAlertEntity
import com.example.data.model.StockNotificationEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PrescriptionDao {
    @Query("SELECT * FROM user_prescriptions ORDER BY dateAdded DESC")
    fun getAllPrescriptions(): Flow<List<PrescriptionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPrescription(prescription: PrescriptionEntity): Long

    @Update
    suspend fun updatePrescription(prescription: PrescriptionEntity)

    @Delete
    suspend fun deletePrescription(prescription: PrescriptionEntity)

    @Query("DELETE FROM user_prescriptions WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface CrowdReportDao {
    @Query("SELECT * FROM crowd_stock_reports ORDER BY timestamp DESC")
    fun getAllReports(): Flow<List<CrowdStockReport>>

    @Query("SELECT * FROM crowd_stock_reports WHERE medicationName LIKE '%' || :medication || '%' ORDER BY timestamp DESC")
    fun getReportsForMedication(medication: String): Flow<List<CrowdStockReport>>

    @Query("SELECT * FROM crowd_stock_reports WHERE pharmacyId = :pharmacyId ORDER BY timestamp DESC")
    fun getReportsForPharmacy(pharmacyId: String): Flow<List<CrowdStockReport>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: CrowdStockReport): Long

    @Query("UPDATE crowd_stock_reports SET upvotes = upvotes + 1 WHERE id = :id")
    suspend fun upvoteReport(id: Long)

    @Query("UPDATE crowd_stock_reports SET downvotes = downvotes + 1 WHERE id = :id")
    suspend fun downvoteReport(id: Long)
}

@Dao
interface StockAlertDao {
    @Query("SELECT * FROM stock_alerts ORDER BY dateCreated DESC")
    fun getAllAlerts(): Flow<List<StockAlertEntity>>

    @Query("SELECT * FROM stock_alerts WHERE isActive = 1")
    suspend fun getActiveAlertsSync(): List<StockAlertEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: StockAlertEntity): Long

    @Delete
    suspend fun deleteAlert(alert: StockAlertEntity)

    @Query("DELETE FROM stock_alerts WHERE id = :id")
    suspend fun deleteAlertById(id: Long)

    @Query("UPDATE stock_alerts SET isActive = :isActive WHERE id = :id")
    suspend fun toggleAlertActive(id: Long, isActive: Boolean)
}

@Dao
interface StockNotificationDao {
    @Query("SELECT * FROM stock_notifications ORDER BY timestamp DESC")
    fun getAllNotifications(): Flow<List<StockNotificationEntity>>

    @Query("SELECT COUNT(*) FROM stock_notifications WHERE isRead = 0")
    fun getUnreadCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNotification(notification: StockNotificationEntity): Long

    @Query("UPDATE stock_notifications SET isRead = 1 WHERE id = :id")
    suspend fun markAsRead(id: Long)

    @Query("UPDATE stock_notifications SET isRead = 1")
    suspend fun markAllAsRead()

    @Query("DELETE FROM stock_notifications WHERE id = :id")
    suspend fun deleteNotification(id: Long)

    @Query("DELETE FROM stock_notifications")
    suspend fun clearAllNotifications()
}
