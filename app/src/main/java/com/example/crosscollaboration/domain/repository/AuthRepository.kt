package com.example.crosscollaboration.domain.repository

import com.example.crosscollaboration.data.model.auth.UserResponse

interface AuthRepository {

    suspend fun login(
        email: String,
        password: String
    ): Result<String>

    suspend fun register(
        email: String,
        password: String
    ): Result<String>

    suspend fun getMe(
        token: String
    ): Result<UserResponse>
}
