package com.blue.app.infra.database.mappers

import com.blue.app.domain.model.PasswordResetToken
import com.blue.app.infra.database.entities.PasswordResetTokenEntity

fun PasswordResetTokenEntity.toPasswordResetToken(): PasswordResetToken {
    return PasswordResetToken(
        id = id,
        token = token,
        user = user.toUser()
    )
}