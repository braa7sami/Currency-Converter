package com.swiftrates.currencyconverter.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "currencies_rates")
data class CurrenciesRatesEntity(
    @PrimaryKey
    val baseCurrency: String,
    val date: String,
    val rates: Map<String, Double>?
)
