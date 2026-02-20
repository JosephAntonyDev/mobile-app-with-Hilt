package com.alilopez.kt_demohilt.features.todosuper.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.AddTaskUseCase
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.DeleteTaskUseCase
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.GetTaskUseCase
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.ToggleTaskStatusUseCase

class TaskViewModelFactory(
    private val getTaskUseCase: GetTaskUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val toggleTaskStatusUseCase: ToggleTaskStatusUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(
                getTaskUseCase,
                addTaskUseCase,
                toggleTaskStatusUseCase,
                deleteTaskUseCase
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}