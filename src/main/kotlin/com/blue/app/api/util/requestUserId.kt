package com.blue.app.api.util

import com.blue.app.domain.exception.UnauthorizedException
import com.blue.app.domain.model.type.UserId
import org.springframework.security.core.context.SecurityContextHolder

val requestUserId: UserId
    get() = SecurityContextHolder.getContext().authentication?.principal as? UserId
        ?: throw UnauthorizedException()