package com.nrup.devtrack.data.remote

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.network.api.ProjectApiService
import com.nrup.devtrack.core.network.dto.ProjectDto
import com.nrup.devtrack.core.network.util.safeApiCall
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Remote data source for Project API calls.
 */
@Singleton
class ProjectRemoteDataSource @Inject constructor(
    private val projectApiService: ProjectApiService,
    private val dispatcherProvider: DispatcherProvider
) {
    suspend fun getProjects(): Result<List<ProjectDto>> {
        return safeApiCall(dispatcherProvider.io) {
            projectApiService.getProjects()
        }
    }

    suspend fun createProject(project: ProjectDto): Result<ProjectDto> {
        return safeApiCall(dispatcherProvider.io) {
            projectApiService.createProject(project)
        }
    }

    suspend fun deleteProject(id: String): Result<Unit> {
        return safeApiCall(dispatcherProvider.io) {
            projectApiService.deleteProject(id)
            Unit
        }
    }
}
