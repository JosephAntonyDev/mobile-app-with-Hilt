package com.alilopez.kt_demohilt.features.todosuper.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.AddTaskUseCase
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.DeleteTaskUseCase
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.GetTaskUseCase
import com.alilopez.kt_demohilt.features.todosuper.domain.usecases.ToggleTaskStatusUseCase
import com.alilopez.kt_demohilt.features.todosuper.presentation.screens.TaskUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val getTaskUseCase: GetTaskUseCase,
    private val addTaskUseCase: AddTaskUseCase,
    private val toggleTaskStatusUseCase: ToggleTaskStatusUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase
) : ViewModel() {

    // Estado privado mutable
    private val _uiState = MutableStateFlow(TaskUiState())
    // Estado público inmutable
    val uiState = _uiState.asStateFlow()

    init {
        loadTasks()
    }

    // Función para cargar tareas
    fun loadTasks() {
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = getTaskUseCase()
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { list ->
                        currentState.copy(isLoading = false, tasks = list, isRefreshing = false)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message, isRefreshing = false)
                    }
                )
            }
        }
    }

    // --- ACCIONES DEL USUARIO ---

    fun addTask(title: String, description: String, priority: Int) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            val result = addTaskUseCase(title, description, priority)
            result.onSuccess {
                loadTasks() // Si se guardó bien, recargamos la lista
            }.onFailure { error ->
                _uiState.update { it.copy(isLoading = false, error = error.message) }
            }
        }
    }

    fun toggleTaskStatus(id: String, isCompleted: Boolean) {
        viewModelScope.launch {
            val result = toggleTaskStatusUseCase(id, isCompleted)
            if (result.isSuccess) {
                loadTasks()
            } else {
                _uiState.update { it.copy(error = result.exceptionOrNull()?.message) }
            }
        }
    }

    fun deleteTask(id: String) {
        viewModelScope.launch {
            val result = deleteTaskUseCase(id)
            if (result.isSuccess) {
                loadTasks()
            } else {
                _uiState.update { it.copy(error = result.exceptionOrNull()?.message) }
            }
        }
    }

    // Función auxiliar para limpiar mensajes de error después de mostrarlos (ej. en un SnackBar)
    fun clearError() {
        _uiState.update { it.copy(error = null) }
    }
}