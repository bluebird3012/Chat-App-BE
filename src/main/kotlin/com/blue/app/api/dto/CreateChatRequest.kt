package com.blue.app.api.dto

import com.blue.app.domain.model.type.UserId
import jakarta.validation.constraints.Size

data class CreateChatRequest(
    @field:Size(min = 1, message = "Chats must have at lease 2 unique participants")
    val otherUserIds: List<UserId>
)