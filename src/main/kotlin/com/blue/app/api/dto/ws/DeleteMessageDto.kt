package com.blue.app.api.dto.ws

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.ChatMessageId

data class DeleteMessageDto(
    val chatId: ChatId,
    val messageId: ChatMessageId
)
