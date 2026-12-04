package com.nrup.devtrack.data.remote

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.network.api.TaskApiService
import com.nrup.devtrack.core.network.dto.TaskDto
import com.nrup.devtrack.core.network.util.safeApiCall
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Remote data source for Task API calls.
 */
@Singleton
class TaskRemoteDataSource @Inject constructor(
    private val taskApiService: TaskApiService,
    private val dispatcherProvider: DispatcherProvider
) {
    suspend fun getTasksForProject(projectId: String): Result<List<TaskDto>> {
        return safeApiCall(dispatcherProvider.io) {
            taskApiService.getTasksForProject(projectId)
        }
    }

    suspend fun createTask(task: TaskDto): Result<TaskDto> {
        return safeApiCall(dispatcherProvider.io) {
            taskApiService.createTask(task)
        }
    }

    suspend fun deleteTask(id: String): Result<Unit> {
        return safeApiCall(dispatcherProvider.io) {
            taskApiService.deleteTask(id)
            Unit
        }
    }
}
