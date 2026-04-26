package com.blue.app.domain.exception

import java.lang.RuntimeException

class UserNotFoundException : RuntimeException("User not found.") {
}