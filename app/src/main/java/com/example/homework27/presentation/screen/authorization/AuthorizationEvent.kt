package com.example.homework27.presentation.screen.authorization

sealed class AuthorizationEvent {
    data class Login(
        val email: String,
        val password: String
    ) : AuthorizationEvent()
}