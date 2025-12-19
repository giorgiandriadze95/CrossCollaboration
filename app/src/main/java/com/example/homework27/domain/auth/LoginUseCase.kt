package com.example.homework27.domain.auth

import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val repository: AuthRepository
) {
    operator fun invoke(email: String, password: String) {
        repository.login(email, password)
    }
}
