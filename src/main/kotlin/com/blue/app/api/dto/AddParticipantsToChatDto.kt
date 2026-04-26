package com.blue.app.api.dto

import com.blue.app.domain.model.type.UserId
import jakarta.validation.constraints.Size

class AddParticipantsToChatDto(
    @field:Size(min = 1)
    val userIds: List<UserId>
)