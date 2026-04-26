package com.blue.app.domain.event

import com.blue.app.domain.model.type.UserId

data class ProfilePictureUpdatedEvent(
    val userId: UserId,
    val newUrl: String?
)
