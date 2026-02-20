package com.alilopez.kt_demohilt.features.todosuper.domain.repositories

import com.alilopez.kt_demohilt.features.todosuper.domain.entities.Task

interface TaskRepository {
    suspend fun getTasks(): Result<List<Task>>
    suspend fun addTask(title: String, description: String, priority: Int): Result<Task>
    suspend fun toggleTaskStatus(id: String, isCompleted: Boolean): Result<Unit>
    suspend fun deleteTask(id: String): Result<Unit>
}