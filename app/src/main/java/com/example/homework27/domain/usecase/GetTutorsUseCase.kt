package com.example.homework27.domain.usecase

import com.example.homework27.domain.model.Tutor
import com.example.homework27.domain.repository.TutorRepository
import javax.inject.Inject

class GetTutorsUseCase @Inject constructor(
    private val repository: TutorRepository
) {

    suspend operator fun invoke(): List<Tutor> {
        return repository.getTutors()
    }
}
