package com.swiftrates.currencyconverter.data.mapper

import com.swiftrates.currencyconverter.data.local.entities.AddYourOwnRateEntity
import com.swiftrates.currencyconverter.data.local.entities.CountriesEntity
import com.swiftrates.currencyconverter.data.local.entities.CurrenciesRatesEntity
import com.swiftrates.currencyconverter.data.remote.response.CountriesResponseDto
import com.swiftrates.currencyconverter.data.remote.response.CurrenciesResponseDto
import com.swiftrates.currencyconverter.doamin.model.Countries
import com.swiftrates.currencyconverter.doamin.model.CurrenciesRates
import com.swiftrates.currencyconverter.doamin.model.OwnRate


fun CurrenciesResponseDto.toDomain(): CurrenciesRates {
    return CurrenciesRates(
        baseCurrency = "usd",
        date = this.date,
        usdRates = this.usd
    )
}

fun CountriesResponseDto.toDomain(): Countries {
    return Countries(
        countries = this.countries
    )
}

fun CurrenciesRatesEntity.toDomain(): CurrenciesRates {
    return CurrenciesRates(
        baseCurrency = this.baseCurrency,
        usdRates = this.rates ?: emptyMap(),
        date = this.date
    )
}


fun CountriesEntity.toDomain(): Countries {
    return Countries(
        countries = this.countries ?: emptyMap()
    )
}

fun CurrenciesRates.toEntity(): CurrenciesRatesEntity {
    return CurrenciesRatesEntity(
        date = this.date,
        baseCurrency = this.baseCurrency,
        rates = this.usdRates
    )
}

fun Countries.toEntity(): CountriesEntity {
    return CountriesEntity(
        countries = this.countries,
    )
}

fun AddYourOwnRateEntity.toDomain(): OwnRate {
    return OwnRate(
        id = id,
        base = base,
        change = change,
        rate = rate
    )
}

fun OwnRate.toEntity(): AddYourOwnRateEntity {
    return AddYourOwnRateEntity(
        id = id,
        base = base,
        change = change,
        rate = rate
    )
}