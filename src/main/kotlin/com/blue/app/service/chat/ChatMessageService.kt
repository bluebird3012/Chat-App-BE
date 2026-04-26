package com.blue.app.service.chat

import com.blue.app.domain.event.MessageDeletedEvent
import com.blue.app.domain.event.MessageSentEvent
import com.blue.app.domain.exception.ChatNotFoundException
import com.blue.app.domain.exception.ChatParticipantNotFoundException
import com.blue.app.domain.exception.ForbiddenException
import com.blue.app.domain.exception.MessageNotFoundException
import com.blue.app.domain.model.ChatMessage
import com.blue.app.domain.model.type.ChatId
import com.blue.app.domain.model.type.ChatMessageId
import com.blue.app.domain.model.type.UserId
import com.blue.app.infra.database.entities.ChatMessageEntity
import com.blue.app.infra.database.mappers.toChatMessage
import com.blue.app.infra.database.repositories.ChatMessageRepository
import com.blue.app.infra.database.repositories.ChatParticipantRepository
import com.blue.app.infra.database.repositories.ChatRepository
import com.blue.app.service.notification.PushNotificationService
import org.springframework.cache.annotation.CacheEvict
import org.springframework.context.ApplicationEventPublisher
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class ChatMessageService(
    private val chatRepository: ChatRepository,
    private val chatMessageRepository: ChatMessageRepository,
    private val chatParticipantRepository: ChatParticipantRepository,
    private val applicationEventPublisher: ApplicationEventPublisher,
    private val pushNotificationService: PushNotificationService
) {

    @Transactional
    @CacheEvict(
        value = ["messages"],
        key = "#chatId"
    )
    fun sendMessage(
        chatId: ChatId,
        senderId: UserId,
        content: String,
        messageId: ChatMessageId? = null
    ): ChatMessage {
        val chat = chatRepository.findChatById(chatId, senderId)
            ?: throw ChatNotFoundException()
        val sender = chatParticipantRepository.findByIdOrNull(senderId)
            ?: throw ChatParticipantNotFoundException(senderId)

        val savedMessage = chatMessageRepository.saveAndFlush(
            ChatMessageEntity(
                id = messageId,
                content = content.trim(),
                chatId = chatId,
                chat = chat,
                sender = sender
            )
        )

        val recipients = chat.participants.map { it.userId }
        applicationEventPublisher.publishEvent(
            MessageSentEvent(
                senderId = senderId,
                senderUsername = sender.username,
                recipientIds = recipients.toSet(),
                chatId = chatId,
                message = savedMessage.content
            )
        )


        //Todo: use event publisher
//        pushNotificationService.sendNewMessageNotifications(
//            recipientUserIds = recipients,
//            senderUserId = senderId,
//            senderUsername = sender.username,
//            message = savedMessage.content,
//            chatId = chatId
//        )
        return savedMessage.toChatMessage()
    }

    @Transactional
//    @CacheEvict(
//        value = ["messages"],
//        key = "#result.chatId"
//    )
    fun deleteMessage(
        messageId: ChatMessageId,
        requestUserId: UserId
    ) {
        val message = chatMessageRepository.findByIdOrNull(messageId)
            ?: throw MessageNotFoundException(messageId)

        if (message.sender.userId != requestUserId) {
            throw ForbiddenException()
        }

        chatMessageRepository.delete(message)

        applicationEventPublisher.publishEvent(
            MessageDeletedEvent(
                chatId = message.chatId,
                messageId = messageId
            )
        )

        evictMessagesCache(message.chatId)
    }

    @CacheEvict(
        value = ["messages"],
        key = "#chatId"
    )
    fun evictMessagesCache(chatId: ChatId) {}
}