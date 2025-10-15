package com.swiftrates.currencyconverter.util

import android.app.Application
import android.util.Log
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.swiftrates.currencyconverter.data.local.dataStore.DataStoreManager
import com.swiftrates.currencyconverter.data.worker.SyncWorker
import com.swiftrates.currencyconverter.util.Constant.Companion.WORKER_NAME
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

@HiltAndroidApp
class CurrencyApp : Application() {

    override fun onCreate() {
        super.onCreate()
        val workManager = WorkManager.getInstance(this)

        val workRequest = PeriodicWorkRequestBuilder<SyncWorker>(7, TimeUnit.DAYS)
            .setConstraints(
                Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED)
                    .setRequiresBatteryNotLow(true).build()
            ).build()
        workManager.enqueueUniquePeriodicWork(
            WORKER_NAME,
            ExistingPeriodicWorkPolicy.KEEP, workRequest
        )



    }
}