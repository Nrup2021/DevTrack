package com.nrup.devtrack.domain.model

/**
 * Pure Domain model representing a User in DevTrack.
 *
 * Why Domain models exist:
 * Clean Architecture mandates that UI and business logic must not depend directly on database
 * Room `@Entity` objects or network Retrofit DTO objects.
 * If the database schema or REST API payload changes in the future, the Domain layer and UI
 * remain completely unaffected.
 *
 * @property id Unique user ID string.
 * @property email User login email address.
 * @property name Full display name.
 * @property avatarUrl Optional avatar image URL.
 */
data class User(
    val id: String,
    val email: String,
    val name: String,
    val avatarUrl: String? = null
)
