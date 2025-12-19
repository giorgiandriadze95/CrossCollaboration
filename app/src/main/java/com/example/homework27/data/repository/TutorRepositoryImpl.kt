package com.example.homework27.data.repository

import com.example.homework27.data.remote.source.TutorRemoteDataSource
import com.example.homework27.data.remote.mapper.toDomain
import com.example.homework27.domain.model.Tutor
import com.example.homework27.domain.repository.TutorRepository
import javax.inject.Inject

class TutorRepositoryImpl @Inject constructor(
    private val remoteDataSource: TutorRemoteDataSource
) : TutorRepository {

    override suspend fun getTutors(): List<Tutor> {
        return remoteDataSource
            .getTutors()
            .map { it.toDomain() }
    }
}