package com.alilopez.kt_demohilt.features.todosuper.data.repositories

import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.api.TodoistAPI
import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.mapper.toDomain
import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.model.TaskDto
import com.alilopez.kt_demohilt.features.todosuper.domain.entities.Task
import com.alilopez.kt_demohilt.features.todosuper.domain.repositories.TaskRepository
import javax.inject.Inject


class TaskRepositoryImpl @Inject constructor(
    private val api: TodoistAPI
) : TaskRepository {

    override suspend fun getTasks(): Result<List<Task>> {
        return try {
            val response = api.getTasks()
            Result.success(response.results.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun addTask(title: String, description: String, priority: Int): Result<Task> {
        return try {
            val taskDto = TaskDto(
                id = "",
                content = title,
                description = description,
                isCompleted = false,
                priority = priority
            )
            val response = api.createTask(taskDto)
            Result.success(response.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun toggleTaskStatus(id: String, isCompleted: Boolean): Result<Unit> {
        return try {
            if (isCompleted) {
                api.closeTask(id)
            } else {
                api.reopenTask(id)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun deleteTask(id: String): Result<Unit> {
        return try {
            api.deleteTask(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}