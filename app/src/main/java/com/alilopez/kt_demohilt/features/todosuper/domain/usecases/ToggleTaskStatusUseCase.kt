package com.alilopez.kt_demohilt.features.todosuper.domain.usecases

import com.alilopez.kt_demohilt.features.todosuper.domain.repositories.TaskRepository
import javax.inject.Inject

class ToggleTaskStatusUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: String, isCompleted: Boolean): Result<Unit> {
        return repository.toggleTaskStatus(id, isCompleted)
    }
}