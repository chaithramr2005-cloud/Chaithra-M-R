package com.example.data.local

import androidx.room.TypeConverter
import com.example.data.model.StockStatus

class Converters {
    @TypeConverter
    fun fromStockStatus(status: StockStatus?): String? {
        return status?.name
    }

    @TypeConverter
    fun toStockStatus(value: String?): StockStatus? {
        return value?.let { StockStatus.valueOf(it) }
    }
}
