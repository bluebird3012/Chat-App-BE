package com.blue.app.api.dto.ws

import com.blue.app.domain.model.type.UserId

data class ProfilePictureUpdatedDto(
    val userId: UserId,
    val newUrl: String?
)