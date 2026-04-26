package com.blue.app.domain.event

import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.UserId

data class ChatParticipantsJoinedEvent(
    val chatId: ChatId,
    val userIds: Set<UserId>
)