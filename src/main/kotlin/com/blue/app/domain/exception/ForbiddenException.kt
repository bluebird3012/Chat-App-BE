package com.blue.app.domain.exception

import java.lang.RuntimeException

class ForbiddenException : RuntimeException("You are not allowed to do that.") {
}