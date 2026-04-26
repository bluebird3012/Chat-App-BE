package com.blue.app.infra.database.mappers

import com.blue.app.domain.model.User
import com.blue.app.infra.database.entities.UserEntity

fun UserEntity.toUser(): User {
    return User(
        id = id!!,
        username = username,
        email = email,
        hasVerifiedEmail = hasVerifiedEmail
    )
}