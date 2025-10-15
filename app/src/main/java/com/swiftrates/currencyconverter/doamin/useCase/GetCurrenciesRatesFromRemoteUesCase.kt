package com.swiftrates.currencyconverter.doamin.useCase

import com.swiftrates.currencyconverter.doamin.model.CurrenciesRates
import com.swiftrates.currencyconverter.doamin.repository.CurrencyRepository
import com.swiftrates.currencyconverter.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCurrenciesRatesFromRemoteUesCase @Inject constructor(
    private val repository: CurrencyRepository
) {
    suspend operator fun invoke(): Flow<Resource<CurrenciesRates>> = repository.getCurrenciesRates()
}