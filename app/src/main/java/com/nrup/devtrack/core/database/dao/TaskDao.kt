package com.nrup.devtrack.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.nrup.devtrack.core.database.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for Task database operations.
 */
@Dao
interface TaskDao {

    /**
     * Observes all tasks belonging to a specific project.
     */
    @Query("SELECT * FROM tasks WHERE projectId = :projectId ORDER BY dueDate ASC")
    fun getTasksForProject(projectId: String): Flow<List<TaskEntity>>

    /**
     * Retrieves all task entities for a specific project synchronously.
     */
    @Query("SELECT * FROM tasks WHERE projectId = :projectId")
    suspend fun getTaskEntitiesForProjectSync(projectId: String): List<TaskEntity>

    /**
     * Observes all tasks across all projects.
     */
    @Query("SELECT * FROM tasks ORDER BY dueDate ASC")
    fun getAllTasks(): Flow<List<TaskEntity>>

    /**
     * Observes a single task by ID.
     */
    @Query("SELECT * FROM tasks WHERE id = :id")
    fun getTaskById(id: String): Flow<TaskEntity?>

    /**
     * Retrieves a single task entity by ID synchronously.
     */
    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskEntityById(id: String): TaskEntity?

    /**
     * Retrieves all unsynced tasks for background synchronization.
     */
    @Query("SELECT * FROM tasks WHERE isSynced = 0")
    suspend fun getUnsyncedTasks(): List<TaskEntity>

    /**
     * Inserts or replaces a task.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)

    /**
     * Bulk inserts tasks from remote API sync.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<TaskEntity>)

    /**
     * Updates an existing task.
     */
    @Update
    suspend fun updateTask(task: TaskEntity)

    /**
     * Deletes a task by ID.
     */
    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: String)

    /**
     * Clears all tasks.
     */
    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()
}
