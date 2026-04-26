package com.blue.app.api.exception_handling

import com.blue.app.domain.exception.ChatNotFoundException
import com.blue.app.domain.exception.ChatParticipantNotFoundException
import com.blue.app.domain.exception.InvalidChatSizeException
import com.blue.app.domain.exception.InvalidProfilePictureException
import com.blue.app.domain.exception.MessageNotFoundException
import com.blue.app.domain.exception.StorageException
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ChatExceptionHandler {
    @ExceptionHandler(InvalidChatSizeException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun onInvalidChatSize(
        e: InvalidChatSizeException
    ) = mapOf(
        "code" to "INVALID_CHAT_SIZE",
        "message" to e.message
    )

    @ExceptionHandler(ChatParticipantNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun onChatParticipantNotFound(
        e: ChatParticipantNotFoundException
    ) = mapOf(
        "code" to "CHAT_PARTICIPANT_NOT_FOUND",
        "message" to e.message
    )

    @ExceptionHandler(ChatNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun onChatNotFound(
        e: ChatNotFoundException
    ) = mapOf(
        "code" to "CHAT_NOT_FOUND",
        "message" to e.message
    )

    @ExceptionHandler(MessageNotFoundException::class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    fun onMessageNotFound(
        e: MessageNotFoundException
    ) = mapOf(
        "code" to "MESSAGE_NOT_FOUND",
        "message" to e.message
    )

    @ExceptionHandler(InvalidProfilePictureException::class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    fun onInvalidProfilePicture(
        e: InvalidProfilePictureException
    ) = mapOf(
        "code" to "INVALID_PROFILE_PICTURE",
        "message" to e.message
    )

    @ExceptionHandler(StorageException::class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    fun onStorageError(
        e: StorageException
    ) = mapOf(
        "code" to "STORAGE_ERROR",
        "message" to e.message
    )
}