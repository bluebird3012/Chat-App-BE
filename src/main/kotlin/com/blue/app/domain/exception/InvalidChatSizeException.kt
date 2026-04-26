package com.blue.app.domain.exception

import java.lang.RuntimeException

class InvalidChatSizeException: RuntimeException(
    "There must be at lease 2 unique participants to create a chat."
) {
}