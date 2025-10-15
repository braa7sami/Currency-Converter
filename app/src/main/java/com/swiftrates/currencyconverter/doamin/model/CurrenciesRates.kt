package com.swiftrates.currencyconverter.doamin.model

data class CurrenciesRates(
    val baseCurrency: String,
    val date: String,
    val usdRates: Map<String, Double>
)