package com.nrup.devtrack.domain.model

/**
 * Pure Domain model representing a Task in DevTrack.
 *
 * @property id Unique task ID string.
 * @property projectId Foreign key referencing parent Project ID.
 * @property title Name of the task.
 * @property description Detailed task instructions.
 * @property priority Importance level ([TaskPriority]).
 * @property status Current execution status ([TaskStatus]).
 * @property dueDate Optional due date epoch timestamp in milliseconds.
 * @property createdAt Creation timestamp.
 * @property updatedAt Last modification timestamp.
 * @property isSynced Sync status with remote REST API.
 */
data class Task(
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
) {
    /**
     * Checks whether the task is completed.
     */
    val isCompleted: Boolean
        get() = status == TaskStatus.COMPLETED

    /**
     * Checks whether the task is overdue based on current time.
     */
    fun isOverdue(currentTimeMillis: Long = System.currentTimeMillis()): Boolean {
        return dueDate != null && dueDate < currentTimeMillis && !isCompleted
    }
}
