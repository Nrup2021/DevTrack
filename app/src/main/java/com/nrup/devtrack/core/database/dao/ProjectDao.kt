package com.nrup.devtrack.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.database.model.ProjectWithTasks
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object (DAO) for Project database operations.
 */
@Dao
interface ProjectDao {

    /**
     * Observes all projects ordered by latest update time.
     */
    @Query("SELECT * FROM projects ORDER BY updatedAt DESC")
    fun getProjects(): Flow<List<ProjectEntity>>

    /**
     * Observes a single project by ID.
     */
    @Query("SELECT * FROM projects WHERE id = :id")
    fun getProjectById(id: String): Flow<ProjectEntity?>

    /**
     * Retrieves a single project entity by ID synchronously.
     */
    @Query("SELECT * FROM projects WHERE id = :id")
    suspend fun getProjectEntitySync(id: String): ProjectEntity?

    /**
     * Observes a project with its complete list of assigned tasks.
     *
     * Note: `@Transaction` annotation is required because Room performs multiple underlying queries
     * (one for parent Project, one for child Tasks) and guarantees atomic reading.
     */
    @Transaction
    @Query("SELECT * FROM projects WHERE id = :id")
    fun getProjectWithTasks(id: String): Flow<ProjectWithTasks?>

    /**
     * Retrieves all pending unsynced projects for WorkManager sync worker.
     */
    @Query("SELECT * FROM projects WHERE isSynced = 0")
    suspend fun getUnsyncedProjects(): List<ProjectEntity>

    /**
     * Inserts or replaces a project.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProject(project: ProjectEntity)

    /**
     * Bulk inserts projects from remote REST API sync.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProjects(projects: List<ProjectEntity>)

    /**
     * Updates an existing project.
     */
    @Update
    suspend fun updateProject(project: ProjectEntity)

    /**
     * Deletes a project by ID. CASCADE automatically removes its child tasks.
     */
    @Query("DELETE FROM projects WHERE id = :id")
    suspend fun deleteProjectById(id: String)

    /**
     * Clears all projects.
     */
    @Query("DELETE FROM projects")
    suspend fun deleteAllProjects()
}
