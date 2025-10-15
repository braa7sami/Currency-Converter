package com.swiftrates.currencyconverter.data.worker

import android.content.Context
import android.util.Log
import androidx.room.Room.databaseBuilder
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.swiftrates.currencyconverter.data.local.CurrencyDataBase
import com.swiftrates.currencyconverter.data.remote.api.CurrencyApi
import com.swiftrates.currencyconverter.data.repository.CurrenciesRepositoryImpl
import com.swiftrates.currencyconverter.util.Constant.Companion.BASE_URL
import kotlinx.coroutines.runBlocking
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class SyncWorker(
    appContext: Context, workerParameters: WorkerParameters,
) : CoroutineWorker(appContext, workerParameters) {


    override suspend fun doWork(): Result {
        val database = databaseBuilder(
            applicationContext, CurrencyDataBase::class.java, "Database"

        ).build()
        Log.d("THIS", "START")
        val dao = database.getDao()

        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(CurrencyApi::class.java)
        val repository = CurrenciesRepositoryImpl(dao = dao, api = api)

        return try {
            runBlocking {
                repository.syncData()
                Log.d("THIS", "worker work so well here also")
            }
            Result.success()
        } catch (e: Exception) {
            Result.retry()
        }
    }
}