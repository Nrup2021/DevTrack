package com.nrup.devtrack.data.repository

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.database.dao.TaskDao
import com.nrup.devtrack.data.mapper.toDomain
import com.nrup.devtrack.data.mapper.toDto
import com.nrup.devtrack.data.mapper.toEntity
import com.nrup.devtrack.data.remote.TaskRemoteDataSource
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus
import com.nrup.devtrack.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Concrete implementation of [TaskRepository] implementing the **Offline-First** architecture pattern.
 */
@Singleton
class TaskRepositoryImpl @Inject constructor(
    private val taskDao: TaskDao,
    private val taskRemoteDataSource: TaskRemoteDataSource,
    private val dispatcherProvider: DispatcherProvider
) : TaskRepository {

    override fun getTasksForProject(projectId: String): Flow<Result<List<Task>>> {
        return taskDao.getTasksForProject(projectId)
            .map { entities -> Result.Success(entities.map { it.toDomain() }) as Result<List<Task>> }
            .flowOn(dispatcherProvider.io)
    }

    override fun getAllTasks(): Flow<Result<List<Task>>> {
        return taskDao.getAllTasks()
            .map { entities -> Result.Success(entities.map { it.toDomain() }) as Result<List<Task>> }
            .flowOn(dispatcherProvider.io)
    }

    override fun getTaskById(id: String): Flow<Result<Task?>> {
        return taskDao.getTaskById(id)
            .map { entity -> Result.Success(entity?.toDomain()) as Result<Task?> }
            .flowOn(dispatcherProvider.io)
    }

    override suspend fun createTask(
        projectId: String,
        title: String,
        description: String,
        priority: TaskPriority,
        dueDate: Long?
    ): Result<Task> {
        return withContext(dispatcherProvider.io) {
            val newId = UUID.randomUUID().toString()
            val currentTime = System.currentTimeMillis()
            val task = Task(
                id = newId,
                projectId = projectId,
                title = title,
                description = description,
                priority = priority,
                status = TaskStatus.TODO,
                dueDate = dueDate,
                createdAt = currentTime,
                updatedAt = currentTime
            )

            // Save locally with isSynced = true
            taskDao.insertTask(task.toEntity(isSynced = true))

            // Attempt remote sync
            when (val remoteResult = taskRemoteDataSource.createTask(task.toEntity(isSynced = true).toDto())) {
                is Result.Success -> {
                    taskDao.insertTask(remoteResult.data.toEntity(isSynced = true))
                    Result.Success(remoteResult.data.toEntity(isSynced = true).toDomain())
                }
                is Result.Error -> {
                    Result.Success(task)
                }
                is Result.Loading -> Result.Loading
            }
        }
    }

    override suspend fun updateTaskStatus(taskId: String, status: TaskStatus): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            val taskEntity = taskDao.getTaskEntityById(taskId)
            if (taskEntity != null) {
                val updated = taskEntity.copy(status = status, updatedAt = System.currentTimeMillis(), isSynced = true)
                taskDao.insertTask(updated)
            }
            Result.Success(Unit)
        }
    }

    override suspend fun deleteTask(id: String): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            taskDao.deleteTaskById(id)
            taskRemoteDataSource.deleteTask(id)
            Result.Success(Unit)
        }
    }

    override suspend fun syncTasks(): Result<Unit> {
        return withContext(dispatcherProvider.io) {
            val unsynced = taskDao.getUnsyncedTasks()
            for (task in unsynced) {
                val result = taskRemoteDataSource.createTask(task.toDto())
                if (result is Result.Success) {
                    taskDao.insertTask(result.data.toEntity(isSynced = true))
                }
            }
            Result.Success(Unit)
        }
    }
}
