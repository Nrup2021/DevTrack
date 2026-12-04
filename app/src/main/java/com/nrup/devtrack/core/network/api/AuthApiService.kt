package com.nrup.devtrack.core.network.api

import com.nrup.devtrack.core.network.dto.AuthResponseDto
import com.nrup.devtrack.core.network.dto.LoginRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * Retrofit API Service interface for Authentication endpoints.
 */
interface AuthApiService {

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequestDto
    ): AuthResponseDto

    @POST("auth/logout")
    suspend fun logout(): Response<Unit>
}
