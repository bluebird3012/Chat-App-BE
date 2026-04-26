package com.blue.app.infra.database.mappers

import com.blue.app.domain.model.EmailVerificationToken
import com.blue.app.infra.database.entities.EmailVerificationTokenEntity

fun EmailVerificationTokenEntity.toEmailVerificationToken(): EmailVerificationToken {
    return EmailVerificationToken(
        id = id,
        token = token,
        user = user.toUser()
    )
}