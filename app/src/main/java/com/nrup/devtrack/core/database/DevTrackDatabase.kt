package com.nrup.devtrack.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.nrup.devtrack.core.database.converter.Converters
import com.nrup.devtrack.core.database.dao.ProjectDao
import com.nrup.devtrack.core.database.dao.TaskDao
import com.nrup.devtrack.core.database.dao.UserDao
import com.nrup.devtrack.core.database.entity.ProjectEntity
import com.nrup.devtrack.core.database.entity.TaskEntity
import com.nrup.devtrack.core.database.entity.UserEntity

/**
 * Main Room SQLite database for DevTrack.
 *
 * Versioning & Migration Strategy:
 * Starts at schema [DATABASE_VERSION] = 1.
 * As new fields or tables are added in future milestones, migration objects (`MIGRATION_1_2`)
 * will be provided to preserve user offline data without database resets.
 */
@Database(
    entities = [
        UserEntity::class,
        ProjectEntity::class,
        TaskEntity::class
    ],
    version = DevTrackDatabase.DATABASE_VERSION,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class DevTrackDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun projectDao(): ProjectDao
    abstract fun taskDao(): TaskDao

    companion object {
        const val DATABASE_NAME = "devtrack.db"
        const val DATABASE_VERSION = 1
    }
}
