package com.example.crosscollaboration.data.remote.auth

import com.example.crosscollaboration.data.model.auth.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Header

interface AuthApi {

    @POST("/api/Auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): AuthResponse

    @POST("/api/Auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): AuthResponse

    @GET("/api/Auth/me")
    suspend fun getMe(
        @Header("Authorization") authorization: String
    ): UserResponse
}
