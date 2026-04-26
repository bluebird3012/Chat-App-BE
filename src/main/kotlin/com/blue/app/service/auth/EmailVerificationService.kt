package com.blue.app.service.auth

import com.blue.app.domain.exception.InvalidTokenException
import com.blue.app.domain.exception.UserNotFoundException
import com.blue.app.domain.model.ChatParticipant
import com.blue.app.domain.model.EmailVerificationToken
import com.blue.app.infra.database.entities.EmailVerificationTokenEntity
import com.blue.app.infra.database.mappers.toEmailVerificationToken
import com.blue.app.infra.database.repositories.EmailVerificationTokenRepository
import com.blue.app.infra.database.repositories.UserRepository
import com.blue.app.service.chat.ChatParticipantService
import com.blue.app.service.notification.EmailService
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.Instant
import java.time.temporal.ChronoUnit

@Service
class EmailVerificationService(
    private val emailVerificationTokenRepository: EmailVerificationTokenRepository,
    private val userRepository: UserRepository,
    private val emailService: EmailService,
    @param:Value($$"${app.email.verification.expiry-hours}") private val expiryHours: Long,
    private val chatParticipantService: ChatParticipantService
) {
    private val logger = LoggerFactory.getLogger(EmailVerificationService::class.java)
    @Transactional
    fun createVerificationToken(email: String): EmailVerificationToken {
        val userEntity = userRepository.findByEmail(email)
            ?: throw UserNotFoundException()

        emailVerificationTokenRepository.invalidateActiveTokensForUser(userEntity)

        val token = EmailVerificationTokenEntity(
            expiresAt = Instant.now().plus(expiryHours, ChronoUnit.HOURS),
            user = userEntity
        )

        return emailVerificationTokenRepository.saveAndFlush(token).toEmailVerificationToken()
    }

    @Transactional
    fun verifyEmail(token: String) {
        val verificationToken = emailVerificationTokenRepository.findByToken(token)
            ?: throw InvalidTokenException("Email verification token is invalid.")

        if(verificationToken.isUsed) {
            throw InvalidTokenException("Email verification token is already used.")
        }

        if(verificationToken.isExpired) {
            throw InvalidTokenException("Email verification token has already expired.")
        }

        emailVerificationTokenRepository.save(
            verificationToken.apply {
                this.usedAt = Instant.now()
            }
        )
        userRepository.save(
            verificationToken.user.apply {
                this.hasVerifiedEmail = true
            }
        )
        // Todo: use spring applicationevent để publish thay vì send ngay

        val user = verificationToken.user
        chatParticipantService.createChatParticipant(
            ChatParticipant(
                userId = user.id!!,
                username = user.username,
                email = user.email,
                profilePictureUrl = null
            )
        )
    }

    @Transactional
    fun resendVerificationEmail(email: String) {
        val token = createVerificationToken(email)

        if (token.user.hasVerifiedEmail) {
            return
        }
        // Todo: use spring applicationevent để publish thay vì send ngay
        emailService.sendVerificationEmail(
            email = email,
            username = token.user.username,
            userId = token.user.id,
            token = token.token
        )
    }

    @Scheduled(cron = "0 0 3 * * *")
    fun cleanupExpiredTokens() {
        emailVerificationTokenRepository.deleteByExpiresAtLessThan(
            date = Instant.now()
        )
    }
}