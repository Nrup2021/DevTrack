package com.nrup.devtrack.data.repository

import app.cash.turbine.test
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.core.common.dispatcher.DispatcherProvider
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.core.database.dao.TaskDao
import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.network.dto.ProjectDto
import com.nrup.devtrack.data.remote.ProjectRemoteDataSource
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for [ProjectRepositoryImpl] offline-first repository.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class ProjectRepositoryImplTest {

    private val projectDao: ProjectDao = mockk(relaxed = true)
    private val taskDao: TaskDao = mockk(relaxed = true)
    private val projectRemoteDataSource: ProjectRemoteDataSource = mockk(relaxed = true)
    private val testDispatcher = UnconfinedTestDispatcher()
    private val dispatcherProvider: DispatcherProvider = mockk {
        every { io } returns testDispatcher
        every { main } returns testDispatcher
    }

    private lateinit var repository: ProjectRepositoryImpl

    @Before
    fun setup() {
        repository = ProjectRepositoryImpl(projectDao, taskDao, projectRemoteDataSource, dispatcherProvider)
    }

    @Test
    fun getProjects_emitsLocalDatabaseFlow() = runTest(testDispatcher) {
        val entities = listOf(
            ProjectEntity(id = "prj_1", name = "Test Project", description = "Desc")
        )
        every { projectDao.getProjects() } returns flowOf(entities)

        repository.getProjects().test {
            val result = awaitItem()
            assertTrue(result is Result.Success)
            assertEquals(1, (result as Result.Success).data.size)
            assertEquals("Test Project", result.data[0].name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun createProject_insertsLocallyAndCallsRemote() = runTest(testDispatcher) {
        val remoteDto = ProjectDto(
            id = "prj_1",
            name = "New Project",
            description = "Desc",
            status = "ACTIVE",
            progress = 0.0f,
            createdAt = 1000L,
            updatedAt = 1000L
        )
        coEvery { projectRemoteDataSource.createProject(any()) } returns Result.Success(remoteDto)

        val result = repository.createProject("New Project", "Desc")

        assertTrue(result is Result.Success)
        coVerify(atLeast = 1) { projectDao.insertProject(any()) }
        coVerify(exactly = 1) { projectRemoteDataSource.createProject(any()) }
    }
}
