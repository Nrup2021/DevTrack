package com.nrup.devtrack.feature.task

import com.nrup.devtrack.domain.model.Task

/**
 * UI State representing Task list and creation flows.
 */
sealed interface TaskListUiState {
    data object Loading : TaskListUiState
    data class Success(val tasks: List<Task>) : TaskListUiState
    data class Error(val message: String) : TaskListUiState
}
