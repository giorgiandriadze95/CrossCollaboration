package com.example.homework27.presentation.screen.studentregister

data class StudentRegisterState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false
)
