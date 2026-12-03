package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.User
import com.nrup.devtrack.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Use Case handling User Authentication and input validation.
 *
 * Why Use Cases exist:
 * Single Responsibility Principle (SRP): Contains specific business rules and input validation logic
 * before interacting with repositories, keeping ViewModels slim and reusable.
 */
class AuthenticateUserUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(email: String, password: String): Result<User> {
        val trimmedEmail = email.trim()
        if (trimmedEmail.isEmpty() || !trimmedEmail.contains("@")) {
            return Result.Error(IllegalArgumentException("Please enter a valid email address"))
        }
        if (password.length < 6) {
            return Result.Error(IllegalArgumentException("Password must be at least 6 characters"))
        }
        return authRepository.login(trimmedEmail, password)
    }
}
