package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.TaskStatus
import com.nrup.devtrack.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use Case updating a Task's status.
 */
class UpdateTaskStatusUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String, status: TaskStatus): Result<Unit> {
        if (taskId.isBlank()) {
            return Result.Error(IllegalArgumentException("Task ID cannot be blank"))
        }
        return taskRepository.updateTaskStatus(taskId, status)
    }
}
