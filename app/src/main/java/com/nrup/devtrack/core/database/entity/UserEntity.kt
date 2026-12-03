package com.nrup.devtrack.core.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity representing an authenticated User stored in SQLite local database.
 *
 * @property id Unique user ID (UUID string matching backend user ID).
 * @property email User's login email address.
 * @property name Display name of the user.
 * @property avatarUrl Optional profile image URL.
 * @property createdAt Account creation epoch timestamp in milliseconds.
 */
@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id: String,
    val email: String,
    val name: String,
    val avatarUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
