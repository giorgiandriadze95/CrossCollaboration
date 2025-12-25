package com.example.crosscollaboration.domain.usecase.auth

import com.example.crosscollaboration.domain.repository.AuthRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        email: String,
        password: String
    ): Result<String> {
        return repository.register(email, password)
    }
}