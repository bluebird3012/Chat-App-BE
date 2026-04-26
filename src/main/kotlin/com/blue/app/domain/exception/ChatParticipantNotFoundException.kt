package com.blue.app.domain.exception

import com.blue.app.domain.model.type.UserId
import java.lang.RuntimeException

class ChatParticipantNotFoundException(
    private val id: UserId
) : RuntimeException(
    "The chat participant with the ID $id was not found."
) {
}