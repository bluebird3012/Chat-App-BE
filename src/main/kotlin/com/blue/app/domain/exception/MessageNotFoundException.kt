package com.blue.app.domain.exception

import com.blue.app.domain.model.type.ChatMessageId
import java.lang.RuntimeException

class MessageNotFoundException(messageId: ChatMessageId) : RuntimeException("Message with ID $messageId not found,") {
}