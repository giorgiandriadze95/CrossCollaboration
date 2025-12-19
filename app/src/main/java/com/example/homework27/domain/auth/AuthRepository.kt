package com.example.homework27.domain.auth

interface AuthRepository {
    fun register(email: String, password: String)
    fun login(email: String, password: String)
}