package com.nrup.devtrack.data.remote

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.network.api.AuthApiService
import com.nrup.devtrack.core.network.dto.AuthResponseDto
import com.nrup.devtrack.core.network.dto.LoginRequestDto
import com.nrup.devtrack.core.network.util.safeApiCall
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Remote data source for Authentication API calls.
 */
@Singleton
class AuthRemoteDataSource @Inject constructor(
    private val authApiService: AuthApiService,
    private val dispatcherProvider: DispatcherProvider
) {
    suspend fun login(email: String, password: String): Result<AuthResponseDto> {
        return safeApiCall(dispatcherProvider.io) {
            authApiService.login(LoginRequestDto(email, password))
        }
    }
}
