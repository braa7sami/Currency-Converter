package com.swiftrates.currencyconverter.util

import kotlinx.coroutines.flow.Flow
import retrofit2.Response


suspend fun <T> safeApiCall(
    apiCall: suspend () -> Response<T>
): Resource<T> {
    return try {

            val response = apiCall()
            if (response.isSuccessful && response.body() != null) {
                Resource.Success(response.body()!!)

            } else {
                Resource.Error(response.message())
            }
        } catch (e: Exception) {
            Resource.Error(e.message!!)
        }
}

inline fun <T, R> Resource<T>.mapToSuccess(
    transformation: (T) -> R
): Resource<R> {
    return when (this) {
        is Resource.Success -> {
            Resource.Success(transformation(data))
        }
        is Resource.Error -> {
            Resource.Error(message)
        }

        is Resource.Loading -> {
            Resource.Loading()
        }
    }


}