package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.repository.TaskRepository
import javax.inject.Inject

/**
 * Use Case validating and creating a new Task.
 */
class CreateTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(
        projectId: String,
        title: String,
        description: String,
        priority: TaskPriority = TaskPriority.MEDIUM,
        dueDate: Long? = null
    ): Result<Task> {
        if (projectId.isBlank()) {
            return Result.Error(IllegalArgumentException("Project ID is required"))
        }
        val trimmedTitle = title.trim()
        if (trimmedTitle.isEmpty()) {
            return Result.Error(IllegalArgumentException("Task title cannot be empty"))
        }
        return taskRepository.createTask(
            projectId = projectId,
            title = trimmedTitle,
            description = description.trim(),
            priority = priority,
            dueDate = dueDate
        )
    }
}
