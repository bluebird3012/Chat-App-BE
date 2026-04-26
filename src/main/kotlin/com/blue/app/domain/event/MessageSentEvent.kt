package com.blue.app.domain.event

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.UserId

data class MessageSentEvent(
    val senderId: UserId,
    val senderUsername: String,
    val recipientIds: Set<UserId>,
    val chatId: ChatId,
    val message: String
)