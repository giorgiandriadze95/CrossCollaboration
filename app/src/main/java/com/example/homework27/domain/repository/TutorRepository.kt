package com.example.homework27.domain.repository

import com.example.homework27.domain.model.Tutor

interface TutorRepository {
    suspend fun getTutors(): List<Tutor>
}
