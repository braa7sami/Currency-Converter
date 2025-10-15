package com.swiftrates.currencyconverter.data.remote.response

data class CurrenciesResponseDto(
    val date: String,
    val usd: Map<String, Double>
)


