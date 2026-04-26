package com.blue.app.api.controllers

import com.blue.app.api.dto.DeviceTokenDto
import com.blue.app.api.dto.RegisterDeviceRequest
import com.blue.app.api.mappers.toDeviceTokenDto
import com.blue.app.api.mappers.toPlatform
import com.blue.app.api.util.requestUserId
import com.blue.app.domain.model.DeviceToken
import com.blue.app.service.notification.PushNotificationService
import jakarta.validation.Valid
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.concurrent.ConcurrentSkipListMap

@RestController
@RequestMapping("/api/notification")
class DeviceTokenController(
    private val pushNotificationService: PushNotificationService
) {

    @PostMapping("/register")
    fun registerDeviceToken(
        @Valid @RequestBody body: RegisterDeviceRequest
    ): DeviceTokenDto {
        return pushNotificationService.registerDevice(
            token = body.token,
            userId = requestUserId,
            platform = body.platformDto.toPlatform()
        ).toDeviceTokenDto()
    }

    @DeleteMapping("/{token}")
    fun unregisterDeviceToken(
        @PathVariable("token") token: String
    ) {
        pushNotificationService.unregisterDevice(token)
    }

}