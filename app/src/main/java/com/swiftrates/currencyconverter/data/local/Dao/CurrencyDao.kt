package com.swiftrates.currencyconverter.data.local.Dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.swiftrates.currencyconverter.data.local.entities.AddYourOwnRateEntity
import com.swiftrates.currencyconverter.data.local.entities.CountriesEntity
import com.swiftrates.currencyconverter.data.local.entities.CurrenciesRatesEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CurrencyDao {
    @Query("SELECT * FROM currencies_rates")
    fun getLocalCurrenciesRates(): Flow<CurrenciesRatesEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCurrenciesRates(rates: CurrenciesRatesEntity)

    @Query("SELECT * FROM countries")
    fun getLocalCountries(): Flow<CountriesEntity>

    @Query("SELECT COUNT(*) FROM currencies_rates")
    suspend fun getCount(): Int

    @Query("SELECT COUNT(*) FROM countries")
    suspend fun getCountFromCountry(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCountries(countries: CountriesEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertYourOwnRate(ownRate: AddYourOwnRateEntity)

    @Query("SELECT * FROM own_rate")
    fun getYourOwnRate(): Flow<List<AddYourOwnRateEntity>>

    @Delete
    suspend fun deleteYourOwnRate(ownRate: AddYourOwnRateEntity)

}