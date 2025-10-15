package com.swiftrates.currencyconverter.converter

import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@TypeConverters
class CurrenciesRatesConverter {

    @TypeConverter()
    fun toString(map: Map<String, Double>?): String {
        return Gson().toJson(map ?: emptyMap<String, Double>())

    }

    @TypeConverter
    fun fromString(value: String?): Map<String, Double> {
        return value?.let {
            Gson().fromJson(it, object : TypeToken<Map<String, Double>>() {}.type)
        } ?: emptyMap()

    }

}
