package com.nrup.devtrack.feature.project

import com.nrup.devtrack.domain.model.Project

/**
 * UI State representing Project listing and creation flows.
 */
sealed interface ProjectListUiState {
    data object Loading : ProjectListUiState
    data class Success(val projects: List<Project>) : ProjectListUiState
    data class Error(val message: String) : ProjectListUiState
}
