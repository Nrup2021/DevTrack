package com.nrup.devtrack.domain.usecase

import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.repository.TaskRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

/**
 * Unit tests for [CreateTaskUseCase].
 */
class CreateTaskUseCaseTest {

    private val taskRepository: TaskRepository = mockk()
    private lateinit var useCase: CreateTaskUseCase

    @Before
    fun setup() {
        useCase = CreateTaskUseCase(taskRepository)
    }

    @Test
    fun blankProjectId_returnsError() = runTest {
        val result = useCase(projectId = "", title = "Build Feature", description = "Desc")

        assertTrue(result is Result.Error)
        assertEquals("Project ID is required", (result as Result.Error).message)
        coVerify(exactly = 0) { taskRepository.createTask(any(), any(), any(), any(), any()) }
    }

    @Test
    fun blankTitle_returnsError() = runTest {
        val result = useCase(projectId = "prj_1", title = "   ", description = "Desc")

        assertTrue(result is Result.Error)
        assertEquals("Task title cannot be empty", (result as Result.Error).message)
        coVerify(exactly = 0) { taskRepository.createTask(any(), any(), any(), any(), any()) }
    }

    @Test
    fun validTask_delegatesToRepository() = runTest {
        val expectedTask = Task(id = "tsk_1", projectId = "prj_1", title = "Build Feature", description = "Desc")
        coEvery {
            taskRepository.createTask("prj_1", "Build Feature", "Desc", TaskPriority.HIGH, null)
        } returns Result.Success(expectedTask)

        val result = useCase(
            projectId = "prj_1",
            title = "Build Feature",
            description = "Desc",
            priority = TaskPriority.HIGH
        )

        assertTrue(result is Result.Success)
        assertEquals(expectedTask, (result as Result.Success).data)
    }
}
