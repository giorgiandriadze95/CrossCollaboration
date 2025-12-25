package com.example.crosscollaboration.presentation.screen.signin

data class SignInState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface SignInEvent {
    data class EmailChanged(val value: String) : SignInEvent
    data class PasswordChanged(val value: String) : SignInEvent
    data object LoginClicked : SignInEvent
}

sealed interface SignInSideEffect {
    data object NavigateToMain : SignInSideEffect
}
