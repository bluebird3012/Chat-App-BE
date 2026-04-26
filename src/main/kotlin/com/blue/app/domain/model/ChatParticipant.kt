package com.blue.app.domain.model

import com.blue.app.domain.model.type.UserId

data class ChatParticipant(
    val userId: UserId,
    val username: String,
    val email: String,
    val profilePictureUrl: String?
)