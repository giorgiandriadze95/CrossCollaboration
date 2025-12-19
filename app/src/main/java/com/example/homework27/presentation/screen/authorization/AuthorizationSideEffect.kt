package com.example.homework27.presentation.screen.authorization

sealed class AuthorizationSideEffect {
    data class ShowSnackBar(val message: String) : AuthorizationSideEffect()
    object NavigateToTutorList : AuthorizationSideEffect()
}