package com.blue.app.api.mappers

import com.blue.app.api.dto.AuthenticatedUserDto
import com.blue.app.api.dto.UserDto
import com.blue.app.domain.model.AuthenticatedUser
import com.blue.app.domain.model.User

fun AuthenticatedUser.toAuthenticatedUserDto(): AuthenticatedUserDto {
    return AuthenticatedUserDto(
        user = user.toUserDto(),
        accessToken = accessToken,
        refreshToken = refreshToken
    )
}

fun User.toUserDto(): UserDto {
    return UserDto(
        id = id,
        email = email,
        username = username,
        hasVerifiedEmail = hasVerifiedEmail
    )
}