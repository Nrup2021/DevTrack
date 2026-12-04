package com.nrup.devtrack.core.network.api

import com.nrup.devtrack.core.network.dto.TaskDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Retrofit API Service interface for Task endpoints.
 */
interface TaskApiService {

    @GET("tasks")
    suspend fun getTasksForProject(
        @Query("project_id") projectId: String
    ): List<TaskDto>

    @GET("tasks/{id}")
    suspend fun getTaskById(
        @Path("id") id: String
    ): TaskDto

    @POST("tasks")
    suspend fun createTask(
        @Body task: TaskDto
    ): TaskDto

    @PUT("tasks/{id}")
    suspend fun updateTask(
        @Path("id") id: String,
        @Body task: TaskDto
    ): TaskDto

    @DELETE("tasks/{id}")
    suspend fun deleteTask(
        @Path("id") id: String
    ): Response<Unit>
}
