package com.nrup.devtrack.core.database

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.domain.model.ProjectStatus
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Android Instrumentation test verifying [ProjectDao] Room CRUD operations on Android device/emulator.
 */
@RunWith(AndroidJUnit4::class)
class ProjectDaoTest {

    private lateinit var database: DevTrackDatabase
    private lateinit var projectDao: ProjectDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            DevTrackDatabase::class.java
        ).allowMainThreadQueries().build()
        projectDao = database.projectDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertAndGetProjects_returnsProjectList() = runTest {
        val project = ProjectEntity(
            id = "prj_1",
            name = "DevTrack Mobile",
            description = "Android app build",
            status = ProjectStatus.ACTIVE
        )
        projectDao.insertProject(project)

        projectDao.getProjects().test {
            val list = awaitItem()
            assertEquals(1, list.size)
            assertEquals("prj_1", list[0].id)
            assertEquals("DevTrack Mobile", list[0].name)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun deleteProject_removesFromDatabase() = runTest {
        val project = ProjectEntity(id = "prj_1", name = "DevTrack Mobile", description = "Test")
        projectDao.insertProject(project)
        projectDao.deleteProjectById("prj_1")

        projectDao.getProjects().test {
            val list = awaitItem()
            assertTrue(list.isEmpty())
            cancelAndIgnoreRemainingEvents()
        }
    }
}
