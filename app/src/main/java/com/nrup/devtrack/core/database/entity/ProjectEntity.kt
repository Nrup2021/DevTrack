package com.nrup.devtrack.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.nrup.devtrack.domain.model.ProjectStatus

/**
 * Room entity representing a Project in SQLite database.
 *
 * Design Rationale:
 * Includes [isSynced] boolean flag to track whether local user modifications have been synced
 * to the remote REST API by WorkManager background worker.
 *
 * @property id Unique project ID string.
 * @property name Title of the project.
 * @property description Overview and details of project.
 * @property status Current status of the project ([ProjectStatus]).
 * @property progress Calculated completion percentage (0.0f to 1.0f).
 * @property createdAt Creation timestamp (epoch millis).
 * @property updatedAt Last modification timestamp (epoch millis).
 * @property isSynced True if synced with backend API; false if pending local sync.
 */
@Entity(tableName = "projects")
data class ProjectEntity(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val status: ProjectStatus = ProjectStatus.ACTIVE,
    val progress: Float = 0.0f,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = true
)
