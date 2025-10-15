package com.swiftrates.currencyconverter.data.local.dataStore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "app_setting")

class DataStoreManager(private val context: Context) {
    private val APP_LAUNCH_COUNT_KEY = intPreferencesKey("app_launch_count")
    suspend fun incrementLaunchCount() {
        context.dataStore.edit { preference ->
            val current = preference[APP_LAUNCH_COUNT_KEY] ?: 0
            preference[APP_LAUNCH_COUNT_KEY] = current + 1
        }
    }

    suspend fun getLaunchCount(): Int {
        return context.dataStore.data.map { preference ->
            preference[APP_LAUNCH_COUNT_KEY] ?: 0
        }.first()
    }
}