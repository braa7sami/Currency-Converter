package com.swiftrates.currencyconverter.converter

import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@TypeConverters
class CountriesConverter {
    @TypeConverter
    fun toString(map: Map<String, String>?): String {
        return Gson().toJson(map ?: emptyMap<String, String>())

    }

    @TypeConverter
    fun fromString(value: String?): Map<String, String> {
        return value.let {
            Gson().fromJson(it, object : TypeToken<Map<String, String>>() {}.type) ?: emptyMap()
        }

    }

}
