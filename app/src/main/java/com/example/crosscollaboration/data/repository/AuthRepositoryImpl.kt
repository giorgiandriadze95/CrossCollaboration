package com.example.crosscollaboration.data.repository

import com.example.crosscollaboration.data.model.auth.*
import com.example.crosscollaboration.data.remote.auth.AuthApi
import com.example.crosscollaboration.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val api: AuthApi
) : AuthRepository {

    override suspend fun login(
        email: String,
        password: String
    ): Result<String> =
        runCatching {
            api.login(LoginRequest(email, password)).token
        }

    override suspend fun register(
        email: String,
        password: String
    ): Result<String> =
        runCatching {
            api.register(RegisterRequest(email, password)).token
        }

    override suspend fun getMe(
        token: String
    ): Result<UserResponse> =
        runCatching {
            api.getMe("Bearer $token")
        }
}