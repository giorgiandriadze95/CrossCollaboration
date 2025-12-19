package com.example.homework27.presentation.screen.studentregister

sealed class StudentRegisterSideEffect {
    data class ShowSnackBar(val message: String) : StudentRegisterSideEffect()
    object NavigateToLogin : StudentRegisterSideEffect()
}

