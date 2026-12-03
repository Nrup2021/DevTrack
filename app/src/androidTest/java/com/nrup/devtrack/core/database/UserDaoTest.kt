package com.nrup.devtrack.core.database

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import app.cash.turbine.test
import com.nrup.devtrack.core.database.dao.UserDao
import com.nrup.devtrack.core.database.entity.UserEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Android Instrumentation test verifying [UserDao] Room operations on Android device/emulator.
 */
@RunWith(AndroidJUnit4::class)
class UserDaoTest {

    private lateinit var database: DevTrackDatabase
    private lateinit var userDao: UserDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            DevTrackDatabase::class.java
        ).allowMainThreadQueries().build()
        userDao = database.userDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertAndGetUser_returnsInsertedUser() = runTest {
        val user = UserEntity(id = "usr_1", email = "dev@example.com", name = "Developer")
        userDao.insertUser(user)

        userDao.getUser().test {
            val result = awaitItem()
            assertEquals("usr_1", result?.id)
            assertEquals("dev@example.com", result?.email)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun clearUser_removesSession() = runTest {
        val user = UserEntity(id = "usr_1", email = "dev@example.com", name = "Developer")
        userDao.insertUser(user)
        userDao.clearUser()

        userDao.getUser().test {
            val result = awaitItem()
            assertNull(result)
            cancelAndIgnoreRemainingEvents()
        }
    }
}
