package com.alilopez.kt_demohilt.features.todosuper.domain.usecases

import com.alilopez.kt_demohilt.features.todosuper.domain.entities.Task
import com.alilopez.kt_demohilt.features.todosuper.domain.repositories.TaskRepository
import javax.inject.Inject

class GetTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(): Result<List<Task>> {
        val result = repository.getTasks()
        return result.map { tasks ->
            tasks.sortedByDescending { it.priority }
        }
    }
}