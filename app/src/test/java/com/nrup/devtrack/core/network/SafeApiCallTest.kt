package com.nrup.devtrack.core.network

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.network.util.safeApiCall
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.HttpException
import retrofit2.Response
import java.io.IOException

/**
 * Unit tests for [safeApiCall] network error handling wrapper.
 */
class SafeApiCallTest {

    @OptIn(ExperimentalCoroutinesApi::class)
    private val testDispatcher = UnconfinedTestDispatcher()

    @Test
    fun successfulApiCall_returnsSuccessResult() = runTest(testDispatcher) {
        val result = safeApiCall(testDispatcher) {
            "Success Data"
        }

        assertTrue(result is Result.Success)
        assertEquals("Success Data", (result as Result.Success).data)
    }

    @Test
    fun httpException_returnsErrorResult() = runTest(testDispatcher) {
        val response = Response.error<String>(401, "Unauthorized".toResponseBody(null))
        val exception = HttpException(response)

        val result = safeApiCall(testDispatcher) {
            throw exception
        }

        assertTrue(result is Result.Error)
        assertTrue((result as Result.Error).message!!.contains("401"))
    }

    @Test
    fun ioException_returnsNetworkErrorResult() = runTest(testDispatcher) {
        val exception = IOException("No connection")

        val result = safeApiCall(testDispatcher) {
            throw exception
        }

        assertTrue(result is Result.Error)
        assertEquals("Network error: Please check your internet connection", (result as Result.Error).message)
    }
}
