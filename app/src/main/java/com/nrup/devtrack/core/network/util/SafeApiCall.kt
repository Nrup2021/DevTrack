package com.nrup.devtrack.core.network.util

import com.nrup.devtrack.core.common.Result
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

/**
 * Executes a network API call safely within a coroutine context, catching exceptions
 * and wrapping outcomes in domain [Result].
 *
 * @param dispatcher Coroutine dispatcher to execute the network call on (typically [DispatcherProvider.io]).
 * @param apiCall Lambda executing the Retrofit suspend function.
 */
suspend fun <T> safeApiCall(
    dispatcher: CoroutineDispatcher,
    apiCall: suspend () -> T
): Result<T> {
    return withContext(dispatcher) {
        try {
            Result.Success(apiCall())
        } catch (e: HttpException) {
            val errorMessage = e.response()?.errorBody()?.string() ?: e.localizedMessage ?: "Unknown HTTP error"
            Result.Error(e, "Error ${e.code()}: $errorMessage")
        } catch (e: IOException) {
            Result.Error(e, "Network error: Please check your internet connection")
        } catch (e: Exception) {
            Result.Error(e, e.localizedMessage ?: "Unexpected error occurred")
        }
    }
}
