package com.swiftrates.currencyconverter.data.remote.api

import com.swiftrates.currencyconverter.data.remote.response.CurrenciesResponseDto
import retrofit2.Response
import retrofit2.http.GET

interface CurrencyApi {

    @GET("currencies/usd.json")
    suspend fun getCurrenciesRates(): Response<CurrenciesResponseDto>

    @GET("currencies.json")
    suspend fun getCountries(): Response<Map<String, String>>
}