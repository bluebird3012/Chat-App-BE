package com.blue.app.api.dto

import com.blue.app.domain.model.type.UserId

data class UserDto(
    val id: UserId,
    val email: String,
    val username: String,
    val hasVerifiedEmail: Boolean
)
