package com.blue.app.api.dto

import com.blue.app.domain.model.type.UserId
import java.time.Instant

data class DeviceTokenDto(
    val userId: UserId,
    val token: String,
    val createdAt: Instant
)
