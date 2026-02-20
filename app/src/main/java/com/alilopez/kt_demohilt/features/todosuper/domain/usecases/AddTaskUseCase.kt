package com.alilopez.kt_demohilt.features.todosuper.domain.usecases

import com.alilopez.kt_demohilt.features.todosuper.domain.entities.Task
import com.alilopez.kt_demohilt.features.todosuper.domain.repositories.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(title: String, description: String, priority: Int): Result<Task> {
        if (title.isBlank()) {
            return Result.failure(Exception("La tarea debe tener un título"))
        }
        return repository.addTask(title, description, priority)
    }
}