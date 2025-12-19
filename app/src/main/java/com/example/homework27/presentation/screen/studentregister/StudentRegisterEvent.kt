package com.example.homework27.presentation.screen.studentregister

sealed class StudentRegisterEvent {
    data class Register(
        val email: String,
        val password: String
    ) : StudentRegisterEvent()
}

