package com.nrup.devtrack.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Network Data Transfer Object (DTO) for Task payload.
 */
@Serializable
data class TaskDto(
    @SerialName("id")
    val id: String,
    @SerialName("project_id")
    val projectId: String,
    @SerialName("title")
    val title: String,
    @SerialName("description")
    val description: String,
    @SerialName("priority")
    val priority: String,
    @SerialName("status")
    val status: String,
    @SerialName("due_date")
    val dueDate: Long? = null,
    @SerialName("created_at")
    val createdAt: Long,
    @SerialName("updated_at")
    val updatedAt: Long
)
