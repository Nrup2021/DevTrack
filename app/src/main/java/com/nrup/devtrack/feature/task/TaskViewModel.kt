package com.nrup.devtrack.feature.task

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus
import com.nrup.devtrack.domain.repository.TaskRepository
import com.nrup.devtrack.domain.usecase.CreateTaskUseCase
import com.nrup.devtrack.domain.usecase.GetTasksUseCase
import com.nrup.devtrack.domain.usecase.UpdateTaskStatusUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel managing task observation, status updates, deletion, and task creation actions.
 */
@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTasksUseCase: GetTasksUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskStatusUseCase: UpdateTaskStatusUseCase,
    private val taskRepository: TaskRepository
) : ViewModel() {

    val uiState: StateFlow<TaskListUiState> = getTasksUseCase()
        .map { result ->
            when (result) {
                is Result.Success -> TaskListUiState.Success(result.data)
                is Result.Error -> TaskListUiState.Error(result.message ?: "Failed to load tasks")
                is Result.Loading -> TaskListUiState.Loading
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = TaskListUiState.Loading
        )

    fun createTask(
        projectId: String,
        title: String,
        description: String,
        priority: TaskPriority,
        dueDate: Long?,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            when (val result = createTaskUseCase(projectId, title, description, priority, dueDate)) {
                is Result.Success -> onSuccess()
                is Result.Error -> onError(result.message ?: "Failed to create task")
                is Result.Loading -> {}
            }
        }
    }

    fun updateTaskStatus(taskId: String, status: TaskStatus) {
        viewModelScope.launch {
            updateTaskStatusUseCase(taskId, status)
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            taskRepository.deleteTask(taskId)
        }
    }
}
