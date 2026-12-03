package com.nrup.devtrack.domain.usecase

import app.cash.turbine.test
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.repository.ProjectRepository
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for [GetProjectsUseCase].
 */
class GetProjectsUseCaseTest {

    private val projectRepository: ProjectRepository = mockk()
    private lateinit var useCase: GetProjectsUseCase

    @Before
    fun setup() {
        useCase = GetProjectsUseCase(projectRepository)
    }

    @Test
    fun invoke_emitsProjectsFromRepository() = runTest {
        val projects = listOf(
            Project(id = "prj_1", name = "DevTrack Mobile", description = "Android App")
        )
        every { projectRepository.getProjects() } returns flowOf(Result.Success(projects))

        useCase().test {
            val item = awaitItem()
            assertTrue(item is Result.Success)
            assertEquals(1, (item as Result.Success).data.size)
            assertEquals("prj_1", item.data[0].id)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
