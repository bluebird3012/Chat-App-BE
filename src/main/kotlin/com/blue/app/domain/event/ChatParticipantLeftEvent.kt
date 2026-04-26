package com.blue.app.domain.event

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.UserId

data class ChatParticipantLeftEvent(
    val chatId: ChatId,
    val userId: UserId
)
