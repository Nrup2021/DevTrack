package com.nrup.devtrack.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.nrup.devtrack.core.database.entity.UserEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for User session persistence.
 */
@Dao
interface UserDao {

    /**
     * Observes the currently logged-in user session.
     */
    @Query("SELECT * FROM users LIMIT 1")
    fun getUser(): Flow<UserEntity?>

    /**
     * Inserts or updates the active user session.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    /**
     * Clears user session on logout.
     */
    @Query("DELETE FROM users")
    suspend fun clearUser()
}
