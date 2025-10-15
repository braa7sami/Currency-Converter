package com.swiftrates.currencyconverter.di

import android.content.Context
import androidx.hilt.work.HiltWorkerFactory
import androidx.room.Room
import androidx.work.WorkerFactory
import com.swiftrates.currencyconverter.data.local.CurrencyDataBase
import com.swiftrates.currencyconverter.data.local.Dao.CurrencyDao
import com.swiftrates.currencyconverter.data.remote.api.CurrencyApi
import com.swiftrates.currencyconverter.data.repository.CurrenciesRepositoryImpl
import com.swiftrates.currencyconverter.doamin.repository.CurrencyRepository
import com.swiftrates.currencyconverter.doamin.useCase.GetCurrenciesRatesFromRemoteUesCase
import com.swiftrates.currencyconverter.util.Constant.Companion.BASE_URL
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideApi(): CurrencyApi {
        return Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(CurrencyApi::class.java)

    }

    @Provides
    @Singleton
    fun provideCurrencyDataBase(@ApplicationContext context: Context): CurrencyDataBase {
        return Room.databaseBuilder(
            context = context,
            klass = CurrencyDataBase::class.java,
            name = "DataBase"
        ).build()
    }

    @Provides
    fun provideDao(db: CurrencyDataBase): CurrencyDao {
        return db.getDao()
    }

    @Provides
    fun provideRepository(api: CurrencyApi, dao: CurrencyDao): CurrencyRepository {
        return CurrenciesRepositoryImpl(api, dao)
    }

    @Provides
    fun providesGetCurrenciesRatesFromRemoteUesCase(repository: CurrencyRepository): GetCurrenciesRatesFromRemoteUesCase {
        return GetCurrenciesRatesFromRemoteUesCase(repository)
    }

}