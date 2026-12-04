package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * Use Case observing all Tasks across all projects.
 */
class GetTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(): Flow<Result<List<Task>>> {
        return taskRepository.getAllTasks()
    }
}
