package com.nrup.devtrack.feature.project

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.model.ProjectStatus
import com.nrup.devtrack.domain.model.TaskStatus
import com.nrup.devtrack.domain.repository.ProjectRepository
import com.nrup.devtrack.domain.usecase.CreateProjectUseCase
import com.nrup.devtrack.domain.usecase.GetProjectsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel managing project list observation, search filtering, CRUD mutations, validation, and synchronization.
 */
@HiltViewModel
class ProjectViewModel @Inject constructor(
    private val getProjectsUseCase: GetProjectsUseCase,
    private val createProjectUseCase: CreateProjectUseCase,
    private val projectRepository: ProjectRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    val uiState: StateFlow<ProjectListUiState> = combine(
        getProjectsUseCase(),
        _searchQuery
    ) { result, query ->
        when (result) {
            is Result.Success -> {
                val filtered = if (query.isBlank()) {
                    result.data
                } else {
                    result.data.filter {
                        it.name.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true)
                    }
                }
                ProjectListUiState.Success(filtered)
            }
            is Result.Error -> ProjectListUiState.Error(result.message ?: "Failed to load projects")
            is Result.Loading -> ProjectListUiState.Loading
        }
    }.stateIn(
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

    fun updateProject(project: Project, onSuccess: () -> Unit) {
        viewModelScope.launch {
            projectRepository.updateProject(project)
            onSuccess()
        }
    }

    fun updateProjectStatus(
        project: Project,
        targetStatus: ProjectStatus,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            if (targetStatus == ProjectStatus.COMPLETED) {
                val pendingTasks = project.tasks.filter { it.status != TaskStatus.COMPLETED }
                if (pendingTasks.isNotEmpty()) {
                    val taskNames = pendingTasks.joinToString(", ") { it.title }
                    onError("Cannot complete project: The following tasks are still pending or in progress: $taskNames")
                    return@launch
                }
            }
            val updated = project.copy(
                status = targetStatus,
                progress = if (targetStatus == ProjectStatus.COMPLETED) 1.0f else project.progress
            )
            projectRepository.updateProject(updated)
            onSuccess()
        }
    }

    fun deleteProject(projectId: String) {
        viewModelScope.launch {
            projectRepository.deleteProject(projectId)
        }
    }

    fun syncProjects(onSuccess: (String) -> Unit) {
        viewModelScope.launch {
            projectRepository.syncProjects()
            onSuccess("All changes synced successfully.")
        }
    }
}
