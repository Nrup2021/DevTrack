package com.nrup.devtrack.core.database.converter

import androidx.room.TypeConverter
import com.nrup.devtrack.domain.model.ProjectStatus
import com.nrup.devtrack.domain.model.TaskPriority
import com.nrup.devtrack.domain.model.TaskStatus

/**
 * Room Type Converters mapping custom Kotlin domain enums to primitive types for SQLite storage.
 *
 * Why Type Converters are required:
 * SQLite only natively supports basic primitives (NULL, INTEGER, REAL, TEXT, BLOB).
 * TypeConverters instruct Room how to serialize complex objects/enums to String or Long before database write operations,
 * and how to deserialize them back to typed Kotlin objects during database reads.
 */
class Converters {

    @TypeConverter
    fun fromTaskPriority(priority: TaskPriority): String = priority.name

    @TypeConverter
    fun toTaskPriority(value: String): TaskPriority = try {
        enumValueOf<TaskPriority>(value)
    } catch (e: Exception) {
        TaskPriority.MEDIUM
    }

    @TypeConverter
    fun fromTaskStatus(status: TaskStatus): String = status.name

    @TypeConverter
    fun toTaskStatus(value: String): TaskStatus = try {
        enumValueOf<TaskStatus>(value)
    } catch (e: Exception) {
        TaskStatus.TODO
    }

    @TypeConverter
    fun fromProjectStatus(status: ProjectStatus): String = status.name

    @TypeConverter
    fun toProjectStatus(value: String): ProjectStatus = try {
        enumValueOf<ProjectStatus>(value)
    } catch (e: Exception) {
        ProjectStatus.ACTIVE
    }
}
