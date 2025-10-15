package com.swiftrates.currencyconverter.doamin.repository

import com.swiftrates.currencyconverter.data.local.entities.AddYourOwnRateEntity
import com.swiftrates.currencyconverter.data.local.entities.CountriesEntity
import com.swiftrates.currencyconverter.data.local.entities.CurrenciesRatesEntity
import com.swiftrates.currencyconverter.doamin.model.CurrenciesRates
import com.swiftrates.currencyconverter.util.Resource
import kotlinx.coroutines.flow.Flow

interface CurrencyRepository {

    // api functions
    suspend fun getCurrenciesRates(): Flow<Resource<CurrenciesRates>>


    // database functions
    fun getLocalCurrenciesRates(): Flow<CurrenciesRatesEntity>
    fun getLocalCountries(): Flow<CountriesEntity>
    fun getYourOwnRate(): Flow<List<AddYourOwnRateEntity>>

    suspend fun getRateFromUser(base: String, change: String, number: Double, id: Int = 0)

    suspend fun syncData()

    suspend fun deleteYourOwnRate(base: String, change: String, number: Double, id: Int = 0)

    suspend fun getCount(): Int
    suspend fun getCountFromCountry(): Int
    suspend fun upsertCurrenciesRates(rates: CurrenciesRatesEntity)
    suspend fun upsertCountries(countries: CountriesEntity)
    suspend fun upsertYourOwnRate(ownRate: AddYourOwnRateEntity)

}