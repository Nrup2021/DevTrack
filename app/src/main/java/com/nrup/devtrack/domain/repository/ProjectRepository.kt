package com.nrup.devtrack.domain.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Project
import kotlinx.coroutines.flow.Flow

/**
 * Domain Repository interface for Project management.
 */
interface ProjectRepository {

    /**
     * Observes all user projects.
     */
    fun getProjects(): Flow<Result<List<Project>>>

    /**
     * Observes a single project by ID.
     */
    fun getProjectById(id: String): Flow<Result<Project?>>

    /**
     * Creates a new project locally and schedules background sync.
     */
    suspend fun createProject(name: String, description: String): Result<Project>

    /**
     * Updates an existing project.
     */
    suspend fun updateProject(project: Project): Result<Unit>

    /**
     * Deletes a project by ID.
     */
    suspend fun deleteProject(id: String): Result<Unit>

    /**
     * Triggers remote background sync for projects.
     */
    suspend fun syncProjects(): Result<Unit>
}
