package com.blue.app.api.dto

import com.blue.app.domain.model.ChatParticipant
import com.blue.app.domain.model.type.ChatId
import java.time.Instant

data class ChatDto(
    val id: ChatId,
    val participants: List<ChatParticipantDto>,
    val lastActivityAt: Instant,
    val lastMessage: ChatMessageDto?,
    val creator: ChatParticipantDto
)
