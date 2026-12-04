package com.nrup.devtrack.di

import com.nrup.devtrack.data.repository.AuthRepositoryImpl
import com.nrup.devtrack.data.repository.ProjectRepositoryImpl
import com.nrup.devtrack.data.repository.TaskRepositoryImpl
import com.nrup.devtrack.domain.repository.AuthRepository
import com.nrup.devtrack.domain.repository.ProjectRepository
import com.nrup.devtrack.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module binding concrete repository implementations to domain repository interfaces.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(
        authRepositoryImpl: AuthRepositoryImpl
    ): AuthRepository

    @Binds
    @Singleton
    abstract fun bindProjectRepository(
        projectRepositoryImpl: ProjectRepositoryImpl
    ): ProjectRepository

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        taskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository
}
