package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.User
import com.nrup.devtrack.domain.repository.AuthRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for [AuthenticateUserUseCase].
 */
class AuthenticateUserUseCaseTest {

    private val authRepository: AuthRepository = mockk()
    private lateinit var useCase: AuthenticateUserUseCase

    @Before
    fun setup() {
        useCase = AuthenticateUserUseCase(authRepository)
    }

    @Test
    fun invalidEmail_returnsErrorWithoutCallingRepository() = runTest {
        val result = useCase(email = "invalidemail", password = "password123")

        assertTrue(result is Result.Error)
        assertEquals("Please enter a valid email address", (result as Result.Error).message)
        coVerify(exactly = 0) { authRepository.login(any(), any()) }
    }

    @Test
    fun shortPassword_returnsErrorWithoutCallingRepository() = runTest {
        val result = useCase(email = "dev@example.com", password = "123")

        assertTrue(result is Result.Error)
        assertEquals("Password must be at least 6 characters", (result as Result.Error).message)
        coVerify(exactly = 0) { authRepository.login(any(), any()) }
    }

    @Test
    fun validCredentials_callsRepositoryAndReturnsSuccess() = runTest {
        val expectedUser = User(id = "usr_1", email = "dev@example.com", name = "Developer")
        coEvery { authRepository.login("dev@example.com", "password123") } returns Result.Success(expectedUser)

        val result = useCase(email = "dev@example.com", password = "password123")

        assertTrue(result is Result.Success)
        assertEquals(expectedUser, (result as Result.Success).data)
        coVerify(exactly = 1) { authRepository.login("dev@example.com", "password123") }
    }
}
