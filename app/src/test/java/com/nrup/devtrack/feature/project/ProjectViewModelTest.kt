package com.nrup.devtrack.feature.project

import app.cash.turbine.test
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Project
import com.nrup.devtrack.domain.repository.ProjectRepository
import com.nrup.devtrack.domain.usecase.CreateProjectUseCase
import com.nrup.devtrack.domain.usecase.GetProjectsUseCase
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for [ProjectViewModel].
 */
@OptIn(ExperimentalCoroutinesApi::class)
class ProjectViewModelTest {

    private val getProjectsUseCase: GetProjectsUseCase = mockk()
    private val createProjectUseCase: CreateProjectUseCase = mockk()
    private val projectRepository: ProjectRepository = mockk(relaxed = true)
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: ProjectViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        every { getProjectsUseCase() } returns flowOf(Result.Success(emptyList()))
        viewModel = ProjectViewModel(getProjectsUseCase, createProjectUseCase, projectRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_emitsSuccessWithProjects() = runTest(testDispatcher) {
        val projects = listOf(
            Project(id = "prj_1", name = "Test Project", description = "Testing")
        )
        every { getProjectsUseCase() } returns flowOf(Result.Success(projects))

        viewModel = ProjectViewModel(getProjectsUseCase, createProjectUseCase, projectRepository)

        viewModel.uiState.test {
            assertEquals(ProjectListUiState.Loading, awaitItem())
            val state = awaitItem()
            assertTrue(state is ProjectListUiState.Success)
            assertEquals(1, (state as ProjectListUiState.Success).projects.size)
            assertEquals("Test Project", state.projects[0].name)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
