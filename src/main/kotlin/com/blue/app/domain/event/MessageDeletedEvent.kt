package com.blue.app.domain.event

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.ChatMessageId

data class MessageDeletedEvent(
    val chatId: ChatId,
    val messageId: ChatMessageId
)
