package com.blue.app.api.dto.ws

import com.blue.app.domain.model.type.ChatId

data class ChatParticipantsChangedDto(
    val chatId: ChatId
)