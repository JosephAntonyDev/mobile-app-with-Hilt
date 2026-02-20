package com.alilopez.kt_demohilt.features.todosuper.domain.usecases

import com.alilopez.kt_demohilt.features.todosuper.domain.repositories.TaskRepository
import javax.inject.Inject

class DeleteTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: String): Result<Unit> {
        return repository.deleteTask(id)
    }
}