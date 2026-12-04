package com.nrup.devtrack.data.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.data.mapper.toDomain
import com.nrup.devtrack.data.mapper.toDto
import com.nrup.devtrack.data.mapper.toEntity
import com.nrup.devtrack.data.remote.ProjectRemoteDataSource
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.repository.ProjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Concrete implementation of [ProjectRepository] implementing the **Offline-First** architecture pattern.
 *
 * Offline-First Strategy:
 * 1. UI observes data exclusively from the local Room database via reactive `Flow`, ensuring instant UI updates and offline availability.
 * 2. Repositories coordinate background/on-demand fetches from [ProjectRemoteDataSource] and persist fresh data into Room.
 * 3. Mutations (create, update, delete) are written immediately to Room with an `isSynced = false` flag, then synced with the REST API.
 */
@Singleton
class ProjectRepositoryImpl @Inject constructor(
    private val projectDao: ProjectDao,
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
                updatedAt = currentTime
            )

            // 1. Save locally with isSynced = false
            projectDao.insertProject(project.toEntity(isSynced = false))

            // 2. Attempt remote sync
            when (val remoteResult = projectRemoteDataSource.createProject(project.toEntity(isSynced = true).toDto())) {
                is Result.Success -> {
                    // Mark synced locally
                    projectDao.insertProject(remoteResult.data.toEntity(isSynced = true))
                    Result.Success(remoteResult.data.toEntity(isSynced = true).toDomain())
                }
                is Result.Error -> {
                    // Offline fallback: returns local un-synced project successfully
                    Result.Success(project)
                }
                is Result.Loading -> Result.Loading
            }
        }
    }

    override suspend fun updateProject(project: Project): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            projectDao.updateProject(project.toEntity(isSynced = false))
            when (val remoteResult = projectRemoteDataSource.createProject(project.toEntity(isSynced = true).toDto())) {
                is Result.Success -> {
                    projectDao.insertProject(remoteResult.data.toEntity(isSynced = true))
                    Result.Success(Unit)
                }
                is Result.Error -> Result.Success(Unit) // Offline update saved locally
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
            // Fetch latest from remote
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
