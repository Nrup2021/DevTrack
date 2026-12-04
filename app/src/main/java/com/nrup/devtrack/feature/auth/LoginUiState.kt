package com.nrup.devtrack.feature.auth

/**
 * UI state representing authentication screen states.
 */
sealed interface LoginUiState {
    data object Idle : LoginUiState
    data object Loading : LoginUiState
    data object Success : LoginUiState
    data class Error(val message: String) : LoginUiState
}
