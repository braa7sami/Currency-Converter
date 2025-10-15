package com.swiftrates.currencyconverter.data.repository

import android.util.Log
import com.swiftrates.currencyconverter.data.local.Dao.CurrencyDao
import com.swiftrates.currencyconverter.data.local.entities.AddYourOwnRateEntity
import com.swiftrates.currencyconverter.data.local.entities.CountriesEntity
import com.swiftrates.currencyconverter.data.local.entities.CurrenciesRatesEntity
import com.swiftrates.currencyconverter.data.mapper.toDomain
import com.swiftrates.currencyconverter.data.mapper.toEntity
import com.swiftrates.currencyconverter.data.remote.api.CurrencyApi
import com.swiftrates.currencyconverter.doamin.model.Countries
import com.swiftrates.currencyconverter.doamin.model.CurrenciesRates
import com.swiftrates.currencyconverter.doamin.repository.CurrencyRepository
import com.swiftrates.currencyconverter.util.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CurrenciesRepositoryImpl @Inject constructor(
    private val api: CurrencyApi, private val dao: CurrencyDao
) : CurrencyRepository {
    override suspend fun getCurrenciesRates(): Flow<Resource<CurrenciesRates>> {

        return flow {
            emit(Resource.Loading())
            try {
                if (dao.getCount() == 0 && dao.getCountFromCountry() == 0) {
                    val countriesResponse = api.getCountries()
                    val response = api.getCurrenciesRates()

                    dao.upsertCurrenciesRates(response.body()!!.toDomain().toEntity())
                    dao.upsertCountries(Countries(countriesResponse.body()!!).toEntity())
                    dao.getLocalCurrenciesRates().collect {
                        emit(Resource.Success(it.toDomain()))
                    }
                } else {
                    dao.getLocalCurrenciesRates().collect {
                        emit(Resource.Success(it.toDomain()))
                    }
                }
            } catch (e: Exception) {
                emit(Resource.Error(e.localizedMessage))
            }
        }
    }


    override fun getLocalCurrenciesRates(): Flow<CurrenciesRatesEntity> =
        dao.getLocalCurrenciesRates()

    override fun getLocalCountries(): Flow<CountriesEntity> = dao.getLocalCountries()
    override fun getYourOwnRate(): Flow<List<AddYourOwnRateEntity>> = dao.getYourOwnRate()
    override suspend fun getRateFromUser(base: String, change: String, number: Double, id: Int) {
        val entity = AddYourOwnRateEntity(base = base, change = change, rate = number, id = id)
        dao.upsertYourOwnRate(entity)
    }

    override suspend fun syncData() {
        try {
            val response = api.getCurrenciesRates()
            if (response.isSuccessful && response.body() != null) {
                Log.d("THIS", "worker work so well here ${response.body()}")
                dao.upsertCurrenciesRates(response.body()?.toDomain()!!.toEntity())
            }
        } catch (_: Exception) {
        }

    }


    override suspend fun deleteYourOwnRate(base: String, change: String, number: Double, id: Int) {
        val entity = AddYourOwnRateEntity(base = base, change = change, rate = number, id = id)
        dao.deleteYourOwnRate(entity)
    }

    override suspend fun upsertCurrenciesRates(rates: CurrenciesRatesEntity) =
        dao.upsertCurrenciesRates(rates)

    override suspend fun upsertCountries(countries: CountriesEntity) =
        dao.upsertCountries(countries)

    override suspend fun upsertYourOwnRate(ownRate: AddYourOwnRateEntity) =
        dao.upsertYourOwnRate(ownRate)


    override suspend fun getCount(): Int = dao.getCount()
    override suspend fun getCountFromCountry(): Int = dao.getCountFromCountry()
}

