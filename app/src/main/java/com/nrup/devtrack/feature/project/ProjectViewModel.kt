package com.nrup.devtrack.feature.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.usecase.CreateProjectUseCase
import com.nrup.devtrack.domain.usecase.GetProjectsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel managing project list observation and project creation actions.
 */
@HiltViewModel
class ProjectViewModel @Inject constructor(
    private val getProjectsUseCase: GetProjectsUseCase,
    private val createProjectUseCase: CreateProjectUseCase
) : ViewModel() {

    /**
     * Reactive UI state observing Room database stream via GetProjectsUseCase.
     *
     * StateIn configuration:
     * `SharingStarted.WhileSubscribed(5000)` keeps the upstream flow active for 5 seconds after composition disappears,
     * preventing unnecessary database re-queries on configuration changes or temporary view recompositions.
     */
    val uiState: StateFlow<ProjectListUiState> = getProjectsUseCase()
        .map { result ->
            when (result) {
                is Result.Success -> ProjectListUiState.Success(result.data)
                is Result.Error -> ProjectListUiState.Error(result.message ?: "Failed to load projects")
                is Result.Loading -> ProjectListUiState.Loading
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ProjectListUiState.Loading
        )

    fun createProject(
        name: String,
        description: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            when (val result = createProjectUseCase(name, description)) {
                is Result.Success -> onSuccess()
                is Result.Error -> onError(result.message ?: "Failed to create project")
                is Result.Loading -> {}
            }
        }
    }
}
