package com.blue.app.domain.exception

class UnauthorizedException: RuntimeException("Missing auth details.") {
}