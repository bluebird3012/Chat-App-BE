package com.blue.app.api.dto.ws

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.ChatMessageId

data class SendMessageDto(
    val messageId: ChatMessageId? = null,
    val chatId: ChatId,
    val content: String,
)
