package com.example.homework27.presentation.screen.studentregister

import com.example.homework27.domain.auth.AuthRepository
import com.example.homework27.extension.isEmailValid
import com.example.homework27.extension.isFieldEmpty
import com.example.homework27.presentation.common.BaseViewModel
import com.example.homework27.presentation.common.ValidationMessages
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class StudentRegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : BaseViewModel<Unit, StudentRegisterEvent, StudentRegisterSideEffect>(Unit) {

    override fun onEvent(event: StudentRegisterEvent) {
        when (event) {
            is StudentRegisterEvent.Register -> validateAndRegister(
                event.email,
                event.password
            )
        }
    }

    private fun validateAndRegister(email: String, password: String) {
        when {
            email.isFieldEmpty() || password.isFieldEmpty() -> {
                emitSideEffect(
                    StudentRegisterSideEffect.ShowSnackBar(ValidationMessages.EMPTY_FIELDS)
                )
            }

            !email.isEmailValid() -> {
                emitSideEffect(
                    StudentRegisterSideEffect.ShowSnackBar(ValidationMessages.INVALID_EMAIL)
                )
            }

            password.length < 6 -> {
                emitSideEffect(
                    StudentRegisterSideEffect.ShowSnackBar(ValidationMessages.SHORT_PASSWORD)
                )
            }

            else -> {
                authRepository.register(email, password)
                emitSideEffect(StudentRegisterSideEffect.NavigateToLogin)
            }
        }
    }
}
