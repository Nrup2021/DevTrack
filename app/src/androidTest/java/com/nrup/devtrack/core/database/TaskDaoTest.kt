package com.nrup.devtrack.core.database

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.core.database.dao.TaskDao
import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.database.entity.TaskEntity
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Android Instrumentation test verifying [TaskDao] and CASCADE relation on Android device/emulator.
 */
@RunWith(AndroidJUnit4::class)
class TaskDaoTest {

    private lateinit var database: DevTrackDatabase
    private lateinit var projectDao: ProjectDao
    private lateinit var taskDao: TaskDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            DevTrackDatabase::class.java
        ).allowMainThreadQueries().build()
        projectDao = database.projectDao()
        taskDao = database.taskDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertTaskAndGetByProject_returnsTasks() = runTest {
        val project = ProjectEntity(id = "prj_1", name = "DevTrack", description = "Test")
        val task = TaskEntity(
            id = "tsk_1",
            projectId = "prj_1",
            title = "Build Room DAOs",
            description = "Implement local storage",
            priority = TaskPriority.HIGH,
            status = TaskStatus.IN_PROGRESS
        )

        projectDao.insertProject(project)
        taskDao.insertTask(task)

        taskDao.getTasksForProject("prj_1").test {
            val tasks = awaitItem()
            assertEquals(1, tasks.size)
            assertEquals("tsk_1", tasks[0].id)
            assertEquals("Build Room DAOs", tasks[0].title)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun projectCascadeDelete_deletesChildTasks() = runTest {
        val project = ProjectEntity(id = "prj_1", name = "DevTrack", description = "Test")
        val task = TaskEntity(id = "tsk_1", projectId = "prj_1", title = "Task 1", description = "Desc")

        projectDao.insertProject(project)
        taskDao.insertTask(task)

        // Delete parent project
        projectDao.deleteProjectById("prj_1")

        // Verify CASCADE deleted child task
        taskDao.getAllTasks().test {
            val tasks = awaitItem()
            assertTrue(tasks.isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
