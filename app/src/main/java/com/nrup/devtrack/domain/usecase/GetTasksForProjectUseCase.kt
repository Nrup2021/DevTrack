package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case observing tasks assigned to a specific project.
 */
class GetTasksForProjectUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(projectId: String): Flow<Result<List<Task>>> {
        if (projectId.isBlank()) {
            throw IllegalArgumentException("Project ID cannot be blank")
        }
        return taskRepository.getTasksForProject(projectId)
    }
}
