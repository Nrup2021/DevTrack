package com.nrup.devtrack.domain.model

/**
 * Pure Domain model representing a Project in DevTrack.
 *
 * @property id Unique project ID string.
 * @property name Title of the project.
 * @property description Detailed project overview.
 * @property status Current lifecycle status of the project ([ProjectStatus]).
 * @property progress Calculated completion progress (0.0f to 1.0f).
 * @property createdAt Epoch creation timestamp in milliseconds.
 * @property updatedAt Epoch modification timestamp in milliseconds.
 * @property isSynced Sync status with remote REST API.
 * @property tasks Optional list of tasks assigned to this project.
 */
data class Project(
    val id: String,
    val name: String,
    val description: String,
    val status: ProjectStatus = ProjectStatus.ACTIVE,
    val progress: Float = 0.0f,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = true,
    val tasks: List<Task> = emptyList()
) {
    /**
     * Progress percentage rounded to integer (0% to 100%).
     */
    val progressPercentage: Int
        get() = (progress * 100).toInt().coerceIn(0, 100)
}
