package com.blue.app.api.dto

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.ChatMessageId
import com.blue.app.domain.model.type.UserId
import java.time.Instant

data class ChatMessageDto(
    val id: ChatMessageId,
    val chatId: ChatId,
    val content: String,
    val createdAt: Instant,
    val senderId: UserId
)