package com.nrup.devtrack.feature.task

import app.cash.turbine.test
import com.nrup.devtrack.core.common.Result
import com.nrup.devtrack.domain.model.Task
import com.nrup.devtrack.domain.repository.TaskRepository
import com.nrup.devtrack.domain.usecase.CreateTaskUseCase
import com.nrup.devtrack.domain.usecase.GetTasksUseCase
import com.nrup.devtrack.domain.usecase.UpdateTaskStatusUseCase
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
 * Unit tests for [TaskViewModel].
 */
@OptIn(ExperimentalCoroutinesApi::class)
class TaskViewModelTest {

    private val getTasksUseCase: GetTasksUseCase = mockk()
    private val createTaskUseCase: CreateTaskUseCase = mockk()
    private val updateTaskStatusUseCase: UpdateTaskStatusUseCase = mockk()
    private val taskRepository: TaskRepository = mockk(relaxed = true)
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: TaskViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        every { getTasksUseCase() } returns flowOf(Result.Success(emptyList()))
        viewModel = TaskViewModel(getTasksUseCase, createTaskUseCase, updateTaskStatusUseCase, taskRepository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun uiState_emitsSuccessWithTasks() = runTest(testDispatcher) {
        val tasks = listOf(
            Task(id = "tsk_1", projectId = "prj_1", title = "Test Task", description = "Testing")
        )
        every { getTasksUseCase() } returns flowOf(Result.Success(tasks))

        viewModel = TaskViewModel(getTasksUseCase, createTaskUseCase, updateTaskStatusUseCase, taskRepository)

        viewModel.uiState.test {
            assertEquals(TaskListUiState.Loading, awaitItem())
            val state = awaitItem()
            assertTrue(state is TaskListUiState.Success)
            assertEquals(1, (state as TaskListUiState.Success).tasks.size)
            assertEquals("Test Task", state.tasks[0].title)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
