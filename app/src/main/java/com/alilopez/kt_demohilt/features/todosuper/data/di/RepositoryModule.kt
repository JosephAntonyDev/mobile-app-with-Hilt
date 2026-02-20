package com.alilopez.kt_demohilt.features.todosuper.data.di

import com.alilopez.kt_demohilt.features.todosuper.data.repositories.TaskRepositoryImpl
import com.alilopez.kt_demohilt.features.todosuper.domain.repositories.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindPostsRepository(
        TaskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository
}