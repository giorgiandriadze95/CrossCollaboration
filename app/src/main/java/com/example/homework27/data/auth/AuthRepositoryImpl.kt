package com.example.homework27.data.auth

import com.example.homework27.domain.auth.AuthRepository
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val dataSource: FirebaseAuthDataSource
) : AuthRepository {

    override fun register(email: String, password: String) {
        dataSource.register(email, password)
    }

    override fun login(email: String, password: String) {
        dataSource.login(email, password)
    }
}