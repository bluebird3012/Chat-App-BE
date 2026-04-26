package com.blue.app.domain.model

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.ChatMessageId
import java.time.Instant

data class ChatMessage(
    val id: ChatMessageId,
    val chatId: ChatId,
    val sender: ChatParticipant,
    val content: String,
    val createdAt: Instant
)