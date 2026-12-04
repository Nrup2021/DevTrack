package com.nrup.devtrack.core.network.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Network DTO for Login Request body.
 */
@Serializable
data class LoginRequestDto(
    @SerialName("email")
    val email: String,
    @SerialName("password")
    val password: String
)

/**
 * Network DTO for Authentication Response containing user and bearer token.
 */
@Serializable
data class AuthResponseDto(
    @SerialName("user")
    val user: UserDto,
    @SerialName("token")
    val token: String
)
