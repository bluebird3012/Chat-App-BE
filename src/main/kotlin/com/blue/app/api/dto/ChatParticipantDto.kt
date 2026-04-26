package com.blue.app.api.dto

import com.blue.app.domain.model.type.UserId

data class ChatParticipantDto(
    val userId: UserId,
    val username: String,
    val email: String,
    val profilePictureUrl: String?
)