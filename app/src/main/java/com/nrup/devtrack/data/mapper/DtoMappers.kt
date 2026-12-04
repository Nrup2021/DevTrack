package com.nrup.devtrack.data.mapper

import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.database.entity.TaskEntity
import com.nrup.devtrack.core.database.entity.UserEntity
import com.nrup.devtrack.core.network.dto.ProjectDto
import com.nrup.devtrack.core.network.dto.TaskDto
import com.nrup.devtrack.core.network.dto.UserDto
import com.nrup.devtrack.domain.model.ProjectStatus
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus
import com.nrup.devtrack.domain.model.User

/**
 * Extension mapper functions converting Network DTOs to Room Entities and Domain Models.
 */

fun UserDto.toDomain(): User = User(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl
)

fun UserDto.toEntity(): UserEntity = UserEntity(
    id = id,
    email = email,
    name = name,
    avatarUrl = avatarUrl
)

fun ProjectDto.toEntity(isSynced: Boolean = true): ProjectEntity = ProjectEntity(
    id = id,
    name = name,
    description = description,
    status = try { enumValueOf<ProjectStatus>(status) } catch (e: Exception) { ProjectStatus.ACTIVE },
    progress = progress,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced
)

fun ProjectEntity.toDto(): ProjectDto = ProjectDto(
    id = id,
    name = name,
    description = description,
    status = status.name,
    progress = progress,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun TaskDto.toEntity(isSynced: Boolean = true): TaskEntity = TaskEntity(
    id = id,
    projectId = projectId,
    title = title,
    description = description,
    priority = try { enumValueOf<TaskPriority>(priority) } catch (e: Exception) { TaskPriority.MEDIUM },
    status = try { enumValueOf<TaskStatus>(status) } catch (e: Exception) { TaskStatus.TODO },
    dueDate = dueDate,
    createdAt = createdAt,
    updatedAt = updatedAt,
    isSynced = isSynced
)

fun TaskEntity.toDto(): TaskDto = TaskDto(
    id = id,
    projectId = projectId,
    title = title,
    description = description,
    priority = priority.name,
    status = status.name,
    dueDate = dueDate,
    createdAt = createdAt,
    updatedAt = updatedAt
)
