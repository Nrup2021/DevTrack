package com.nrup.devtrack.core.common.network

/**
 * Sealed interface representing network request responses.
 *
 * Design Rationale:
 * Encapsulates standard HTTP response outcomes (2xx Success, 4xx/5xx API Errors, and IOException/Network Exception).
 */
sealed interface NetworkResult<out T> {
    data class Success<T>(val data: T) : NetworkResult<T>
    data class Error(val code: Int, val message: String?) : NetworkResult<Nothing>
    data class Exception(val throwable: Throwable) : NetworkResult<Nothing>
}
