package com.nrup.devtrack.core.database.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus

/**
 * Room entity representing a Task assigned to a Project.
 *
 * Foreign Key Constraint:
 * References [ProjectEntity] on `projectId`. When a Project is deleted,
 * `onDelete = ForeignKey.CASCADE` automatically removes all associated Tasks from SQLite.
 *
 * Indexing:
 * `projectId` is indexed (`Index("projectId")`) to optimize join queries and filter speed.
 *
 * @property id Unique task ID string.
 * @property projectId Foreign key referencing parent Project ID.
 * @property title Name of the task.
 * @property description Detailed task instructions.
 * @property priority Task priority ([TaskPriority]).
 * @property status Execution status ([TaskStatus]).
 * @property dueDate Optional due date timestamp in epoch milliseconds.
 * @property createdAt Creation timestamp.
 * @property updatedAt Modification timestamp.
 * @property isSynced Sync status flag.
 */
@Entity(
    tableName = "tasks",
    foreignKeys = [
        ForeignKey(
            entity = ProjectEntity::class,
            parentColumns = ["id"],
            childColumns = ["projectId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("projectId")]
)
data class TaskEntity(
    @PrimaryKey
    val id: String,
    val projectId: String,
    val title: String,
    val description: String,
    val priority: TaskPriority = TaskPriority.MEDIUM,
    val status: TaskStatus = TaskStatus.TODO,
    val dueDate: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = true
)
