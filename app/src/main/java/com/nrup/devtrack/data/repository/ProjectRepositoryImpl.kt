package com.nrup.devtrack.data.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.core.database.dao.TaskDao
import com.nrup.devtrack.data.mapper.toDomain
import com.nrup.devtrack.data.mapper.toDto
import com.nrup.devtrack.data.mapper.toEntity
import com.nrup.devtrack.data.remote.ProjectRemoteDataSource
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.model.ProjectStatus
import com.nrup.devtrack.domain.model.TaskStatus
import com.nrup.devtrack.domain.repository.ProjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Concrete implementation of [ProjectRepository] implementing the **Offline-First** architecture pattern with cascading completion.
 */
@Singleton
class ProjectRepositoryImpl @Inject constructor(
    private val projectDao: ProjectDao,
    private val taskDao: TaskDao,
    private val projectRemoteDataSource: ProjectRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
) : ProjectRepository {

    override fun getProjects(): Flow<Result<List<Project>>> {
        return projectDao.getProjects()
            .map { entities -> Result.Success(entities.map { it.toDomain() }) as Result<List<Project>> }
            .flowOn(dispatcherProvider.io)
    }

    override fun getProjectById(id: String): Flow<Result<Project?>> {
        return projectDao.getProjectById(id)
            .map { entity -> Result.Success(entity?.toDomain()) as Result<Project?> }
            .flowOn(dispatcherProvider.io)
    }

    override suspend fun createProject(name: String, description: String): Result<Project> {
        return withContext(dispatcherProvider.io) {
            val newId = UUID.randomUUID().toString()
            val currentTime = System.currentTimeMillis()
            val project = Project(
                id = newId,
                name = name,
                description = description,
                createdAt = currentTime,
                updatedAt = currentTime,
                isSynced = false // Start as Pending Sync
            )

            // Save locally with isSynced = false
            projectDao.insertProject(project.toEntity(isSynced = false))

            // Attempt remote sync
            when (val remoteResult = projectRemoteDataSource.createProject(project.toEntity(isSynced = true).toDto())) {
                is Result.Success -> {
                    projectDao.insertProject(remoteResult.data.toEntity(isSynced = true))
                    Result.Success(remoteResult.data.toEntity(isSynced = true).toDomain())
                }
                is Result.Error -> {
                    Result.Success(project) // Offline success (Pending Sync)
                }
                is Result.Loading -> Result.Loading
            }
        }
    }

    override suspend fun updateProject(project: Project): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            // If project is completed, cascade completion to all its tasks
            if (project.status == ProjectStatus.COMPLETED) {
                val tasks = taskDao.getTaskEntitiesForProjectSync(project.id)
                for (task in tasks) {
                    taskDao.insertTask(task.copy(status = TaskStatus.COMPLETED, updatedAt = System.currentTimeMillis(), isSynced = false))
                }
            }

            projectDao.updateProject(project.toEntity(isSynced = false))
            when (val remoteResult = projectRemoteDataSource.createProject(project.toEntity(isSynced = true).toDto())) {
                is Result.Success -> {
                    projectDao.insertProject(remoteResult.data.toEntity(isSynced = true))
                    Result.Success(Unit)
                }
                is Result.Error -> Result.Success(Unit)
                is Result.Loading -> Result.Loading
            }
        }
    }

    override suspend fun deleteProject(id: String): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            projectDao.deleteProjectById(id)
            projectRemoteDataSource.deleteProject(id)
            Result.Success(Unit)
        }
    }

    override suspend fun syncProjects(): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            val unsynced = projectDao.getUnsyncedProjects()
            for (project in unsynced) {
                val result = projectRemoteDataSource.createProject(project.toDto())
                if (result is Result.Success) {
                    projectDao.insertProject(result.data.toEntity(isSynced = true))
                }
            }
            when (val remoteFetch = projectRemoteDataSource.getProjects()) {
                is Result.Success -> {
                    projectDao.insertProjects(remoteFetch.data.map { it.toEntity(isSynced = true) })
                    Result.Success(Unit)
                }
                is Result.Error -> Result.Success(Unit)
                is Result.Loading -> Result.Loading
            }
        }
    }
}
