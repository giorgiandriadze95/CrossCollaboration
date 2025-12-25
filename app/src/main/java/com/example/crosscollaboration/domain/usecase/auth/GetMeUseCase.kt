package com.example.crosscollaboration.domain.usecase.auth

import com.example.crosscollaboration.data.model.auth.UserResponse
import com.example.crosscollaboration.domain.repository.AuthRepository
import javax.inject.Inject

class GetMeUseCase @Inject constructor(
    private val repository: AuthRepository
) {

    suspend operator fun invoke(
        token: String
    ): Result<UserResponse> {
        return repository.getMe(token)
    }
}
