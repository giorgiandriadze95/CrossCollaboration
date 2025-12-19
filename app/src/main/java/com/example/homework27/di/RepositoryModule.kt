package com.example.homework27.di

import com.example.homework27.data.auth.AuthRepositoryImpl
import com.example.homework27.data.repository.SubjectRepositoryImpl
import com.example.homework27.data.repository.TutorRepositoryImpl
import com.example.homework27.domain.auth.AuthRepository
import com.example.homework27.domain.repository.SubjectRepository
import com.example.homework27.domain.repository.TutorRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSubjectRepository(
        subjectRepositoryImpl: SubjectRepositoryImpl
    ): SubjectRepository

    @Binds
    @Singleton
    abstract fun bindTutorRepository(
        tutorRepositoryImpl: TutorRepositoryImpl
    ): TutorRepository

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        impl: AuthRepositoryImpl
    ): AuthRepository
}