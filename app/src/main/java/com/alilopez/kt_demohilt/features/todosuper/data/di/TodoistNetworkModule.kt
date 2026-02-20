package com.alilopez.kt_demohilt.features.todosuper.data.di

import com.alilopez.kt_demohilt.core.di.TodoistRetrofit
import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.api.TodoistAPI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TodoistNetworkModule {
    @Provides
    @Singleton
    fun provideTodoistApi(@TodoistRetrofit retrofit: Retrofit): TodoistAPI {
        return retrofit.create(TodoistAPI::class.java)
    }
}