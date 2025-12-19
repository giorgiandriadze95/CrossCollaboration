package com.example.homework27.presentation.screen.authorization

import com.example.homework27.domain.auth.AuthRepository
import com.example.homework27.extension.isEmailValid
import com.example.homework27.extension.isFieldEmpty
import com.example.homework27.presentation.common.BaseViewModel
import com.example.homework27.presentation.common.ValidationMessages
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class AuthorizationViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : BaseViewModel<Unit, AuthorizationEvent, AuthorizationSideEffect>(Unit) {

    override fun onEvent(event: AuthorizationEvent) {
        when (event) {
            is AuthorizationEvent.Login -> validateAndLogin(
                event.email,
                event.password
            )
        }
    }

    private fun validateAndLogin(email: String, password: String) {
        when {
            email.isFieldEmpty() || password.isFieldEmpty() ->
                emitSideEffect(
                    AuthorizationSideEffect.ShowSnackBar(ValidationMessages.EMPTY_FIELDS)
                )

            !email.isEmailValid() ->
                emitSideEffect(
                    AuthorizationSideEffect.ShowSnackBar(ValidationMessages.INVALID_EMAIL)
                )

            password.length < 6 ->
                emitSideEffect(
                    AuthorizationSideEffect.ShowSnackBar(ValidationMessages.SHORT_PASSWORD)
                )

            else -> {
                authRepository.login(email, password)
                emitSideEffect(AuthorizationSideEffect.NavigateToTutorList)
            }
        }
    }
}
