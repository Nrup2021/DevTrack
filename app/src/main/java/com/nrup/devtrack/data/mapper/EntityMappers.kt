package com.nrup.devtrack.data.mapper

import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.database.entity.TaskEntity
import com.nrup.devtrack.core.database.entity.UserEntity
import com.nrup.devtrack.core.database.model.ProjectWithTasks
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.model.User

/**
 * Extension mapper functions converting Room database entities to pure Domain models.
 */

fun UserEntity.toDomain(): User = User(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl
)

fun User.toEntity(): UserEntity = UserEntity(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl
)

fun ProjectEntity.toDomain(tasks: List<Task> = emptyList()): Project = Project(
    id = id,
    name = name,
    description = description,
    status = status,
    progress = progress,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced,
    tasks = tasks
)

fun Project.toEntity(isSynced: Boolean = true): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    status = status,
    progress = progress,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced
)

fun ProjectWithTasks.toDomain(): Project = project.toDomain(
    tasks = tasks.map { it.toDomain() }
)

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    projectId = projectId,
    title = title,
    description = description,
    priority = priority,
    status = status,
    dueDate = dueDate,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced
)

fun Task.toEntity(isSynced: Boolean = true): TaskEntity = TaskEntity(
    id = id,
    projectId = projectId,
    title = title,
    description = description,
    priority = priority,
    status = status,
    dueDate = dueDate,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced
)
