package com.blue.app.domain.exception

import java.lang.RuntimeException

class InvalidDeviceTokenException : RuntimeException("Invalid device token.") {
}