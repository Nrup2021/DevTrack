package com.nrup.devtrack.feature.auth

import app.cash.turbine.test
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.User
import com.nrup.devtrack.domain.usecase.AuthenticateUserUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for [LoginViewModel] state emissions.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val authenticateUserUseCase: AuthenticateUserUseCase = mockk()
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel(authenticateUserUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun login_success_emitsLoadingAndSuccess() = runTest(testDispatcher) {
        val user = User(id = "usr_1", email = "dev@example.com", name = "Developer")
        coEvery { authenticateUserUseCase("dev@example.com", "password123") } returns Result.Success(user)

        viewModel.uiState.test {
            assertEquals(LoginUiState.Idle, awaitItem())

            viewModel.login("dev@example.com", "password123")
            assertEquals(LoginUiState.Loading, awaitItem())
            assertEquals(LoginUiState.Success, awaitItem())

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun login_error_emitsLoadingAndError() = runTest(testDispatcher) {
        coEvery { authenticateUserUseCase("dev@example.com", "wrong") } returns Result.Error(Exception("Invalid credentials"))

        viewModel.uiState.test {
            assertEquals(LoginUiState.Idle, awaitItem())

            viewModel.login("dev@example.com", "wrong")
            assertEquals(LoginUiState.Loading, awaitItem())
            val errorState = awaitItem() as LoginUiState.Error
            assertEquals("Invalid credentials", errorState.message)

            cancelAndIgnoreRemainingEvents()
        }
    }
}
