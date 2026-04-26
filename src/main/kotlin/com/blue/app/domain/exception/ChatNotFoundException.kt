package com.blue.app.domain.exception

import java.lang.RuntimeException

class ChatNotFoundException : RuntimeException("Chat not found,") {
}