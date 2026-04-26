package com.blue.app.domain.exception

import java.lang.RuntimeException

class InvalidCredentialsException : RuntimeException(
    "The entered credentials aren't valid."
)