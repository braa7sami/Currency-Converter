package com.swiftrates.currencyconverter.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "countries")
data class CountriesEntity(
    @PrimaryKey
    val country: String = "usd",
    val countries: Map<String, String>?
)
