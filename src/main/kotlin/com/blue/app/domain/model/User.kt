package com.blue.app.domain.model

import com.blue.app.domain.model.type.UserId

data class User(
    val id: UserId,
    val username: String,
    val email: String,
    val hasVerifiedEmail: Boolean,
)

