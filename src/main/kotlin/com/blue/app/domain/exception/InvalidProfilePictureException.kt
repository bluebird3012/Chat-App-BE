package com.blue.app.domain.exception

import java.lang.RuntimeException

class InvalidProfilePictureException(
    override val message: String?
) : RuntimeException(
    message ?: "Invalid profile picture data."
) {
}