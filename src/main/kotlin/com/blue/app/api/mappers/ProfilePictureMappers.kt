package com.blue.app.api.mappers

import com.blue.app.api.dto.PictureUploadResponse
import com.blue.app.domain.model.ProfilePictureUploadCredentials
import kotlin.math.exp

fun ProfilePictureUploadCredentials.toResponse(): PictureUploadResponse {
    return PictureUploadResponse(
        uploadUrl = uploadUrl,
        publicUrl = publicUrl,
        headers = headers,
        expiresAt = expiresAt
    )
}