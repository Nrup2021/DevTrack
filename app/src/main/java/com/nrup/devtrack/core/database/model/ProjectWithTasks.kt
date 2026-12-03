package com.nrup.devtrack.core.database.model

import androidx.room.Embedded
import androidx.room.Relation
import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.database.entity.TaskEntity

/**
 * Room relation data model representing a 1-to-Many relationship between a [ProjectEntity]
 * and its assigned list of [TaskEntity] items.
 *
 * Room uses [@Embedded] and [@Relation] annotations to automatically perform join operations
 * without manual SQL `JOIN` statements.
 */
data class ProjectWithTasks(
    @Embedded
    val project: ProjectEntity,

    @Relation(
        parentColumn = "id",
        entityColumn = "projectId"
    )
    val tasks: List<TaskEntity>
)
