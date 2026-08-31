package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.data.model.CrowdStockReport
import com.example.data.model.PrescriptionEntity
import com.example.data.model.StockAlertEntity
import com.example.data.model.StockNotificationEntity

@Database(
    entities = [
        PrescriptionEntity::class,
        CrowdStockReport::class,
        StockAlertEntity::class,
        StockNotificationEntity::class
    ],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun prescriptionDao(): PrescriptionDao
    abstract fun crowdReportDao(): CrowdReportDao
    abstract fun stockAlertDao(): StockAlertDao
    abstract fun stockNotificationDao(): StockNotificationDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "rxstock_database"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
