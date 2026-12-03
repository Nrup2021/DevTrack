package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.repository.ProjectRepository
import javax.inject.Inject

/**
 * Use Case validating and creating a new Project.
 */
class CreateProjectUseCase @Inject constructor(
    private val projectRepository: ProjectRepository
) {
    suspend operator fun invoke(name: String, description: String): Result<Project> {
        val trimmedName = name.trim()
        if (trimmedName.isEmpty()) {
            return Result.Error(IllegalArgumentException("Project name cannot be empty"))
        }
        if (trimmedName.length < 3) {
            return Result.Error(IllegalArgumentException("Project name must be at least 3 characters"))
        }
        return projectRepository.createProject(trimmedName, description.trim())
    }
}
