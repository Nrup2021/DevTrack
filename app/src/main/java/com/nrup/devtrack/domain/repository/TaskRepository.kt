package com.nrup.devtrack.domain.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus
import kotlinx.coroutines.flow.Flow

/**
 * Domain Repository interface for Task management.
 */
interface TaskRepository {

    /**
     * Observes tasks belonging to a specific project.
     */
    fun getTasksForProject(projectId: String): Flow<Result<List<Task>>>

    /**
     * Observes all tasks across all projects.
     */
    fun getAllTasks(): Flow<Result<List<Task>>>

    /**
     * Observes a single task by ID.
     */
    fun getTaskById(id: String): Flow<Result<Task?>>

    /**
     * Creates a new task assigned to a project.
     */
    suspend fun createTask(
        projectId: String,
        title: String,
        description: String,
        priority: TaskPriority = TaskPriority.MEDIUM,
        dueDate: Long? = null
    ): Result<Task>

    /**
     * Updates execution status of a task.
     */
    suspend fun updateTaskStatus(taskId: String, status: TaskStatus): Result<Unit>

    /**
     * Deletes a task by ID.
     */
    suspend fun deleteTask(id: String): Result<Unit>

    /**
     * Triggers remote background sync for tasks.
     */
    suspend fun syncTasks(): Result<Unit>
}
