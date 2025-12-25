package com.example.crosscollaboration.presentation.screen.signin

import com.example.crosscollaboration.domain.usecase.auth.LoginUseCase
import com.example.crosscollaboration.presentation.common.BaseViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : BaseViewModel<SignInState, SignInEvent, SignInSideEffect>(
    initialState = SignInState()
) {

    override fun onEvent(event: SignInEvent) {
        when (event) {
            is SignInEvent.EmailChanged -> {
                updateState { it.copy(email = event.value) }
            }

            is SignInEvent.PasswordChanged -> {
                updateState { it.copy(password = event.value) }
            }

            SignInEvent.LoginClicked -> {
                login()
            }
        }
    }

    private fun login() {
        val currentState = state.value

        if (currentState.email.isBlank() || currentState.password.isBlank()) {
            updateState {
                it.copy(errorMessage = "შეავსე ყველა ველი")
            }
            return
        }

        viewModelScope.launch {
            updateState {
                it.copy(isLoading = true, errorMessage = null)
            }

            loginUseCase(
                email = currentState.email,
                password = currentState.password
            ).onSuccess {
                updateState {
                    it.copy(isLoading = false)
                }
                emitSideEffect(SignInSideEffect.NavigateToMain)
            }.onFailure { throwable ->
                updateState {
                    it.copy(
                        isLoading = false,
                        errorMessage = throwable.message ?: "ავტორიზაცია ვერ მოხერხდა"
                    )
                }
            }
        }
    }
}