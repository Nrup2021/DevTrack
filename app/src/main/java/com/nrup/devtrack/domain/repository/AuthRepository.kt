package com.nrup.devtrack.domain.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.User
import kotlinx.coroutines.flow.Flow

/**
 * Domain Repository interface for Authentication and User Session management.
 *
 * Why Repository interfaces live in the Domain layer:
 * Dependency Inversion Principle (DIP): High-level business logic (Use Cases) depends on abstractions,
 * not on low-level data layer implementations (`AuthRepositoryImpl` with Room/Retrofit).
 */
interface AuthRepository {

    /**
     * Observes the active user session. Emits null if no user is authenticated.
     */
    fun getUserSession(): Flow<Result<User?>>

    /**
     * Authenticates a user with email and password.
     */
    suspend fun login(email: String, password: String): Result<User>

    /**
     * Clears user session and logs out.
     */
    suspend fun logout(): Result<Unit>
}
