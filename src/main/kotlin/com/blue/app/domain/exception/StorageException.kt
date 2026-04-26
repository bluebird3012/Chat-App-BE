package com.blue.app.domain.exception

class StorageException
    (override val message: String?
) : RuntimeException(message ?: "Unable to store file.") {
}