package com.swiftrates.currencyconverter.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.swiftrates.currencyconverter.converter.CountriesConverter
import com.swiftrates.currencyconverter.converter.CurrenciesRatesConverter
import com.swiftrates.currencyconverter.data.local.Dao.CurrencyDao
import com.swiftrates.currencyconverter.data.local.entities.AddYourOwnRateEntity
import com.swiftrates.currencyconverter.data.local.entities.CountriesEntity
import com.swiftrates.currencyconverter.data.local.entities.CurrenciesRatesEntity


@Database(
    entities = [
        CurrenciesRatesEntity::class,
        CountriesEntity::class,
        AddYourOwnRateEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(CurrenciesRatesConverter::class, CountriesConverter::class)
abstract class CurrencyDataBase() : RoomDatabase() {
    abstract fun getDao(): CurrencyDao
}