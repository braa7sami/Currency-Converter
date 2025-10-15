package com.swiftrates.currencyconverter.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "own_rate")
data class AddYourOwnRateEntity(
    @PrimaryKey(autoGenerate = true)
    val id :Int = 0,
    val base :String,
    val change:String,
    val rate:Double
)
