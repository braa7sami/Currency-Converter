package com.swiftrates.currencyconverter.doamin.model

data class OwnRate(
    val id: Int,
    val base: String,
    val change: String,
    val rate: Double
)