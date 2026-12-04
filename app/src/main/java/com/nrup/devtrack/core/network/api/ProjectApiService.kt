package com.nrup.devtrack.core.network.api

import com.nrup.devtrack.core.network.dto.ProjectDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Retrofit API Service interface for Project endpoints.
 */
interface ProjectApiService {

    @GET("projects")
    suspend fun getProjects(): List<ProjectDto>

    @GET("projects/{id}")
    suspend fun getProjectById(
        @Path("id") id: String
    ): ProjectDto

    @POST("projects")
    suspend fun createProject(
        @Body project: ProjectDto
    ): ProjectDto

    @PUT("projects/{id}")
    suspend fun updateProject(
        @Path("id") id: String,
        @Body project: ProjectDto
    ): ProjectDto

    @DELETE("projects/{id}")
    suspend fun deleteProject(
        @Path("id") id: String
    ): Response<Unit>
}
