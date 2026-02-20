package com.alilopez.kt_demohilt.features.todosuper.presentation.screens

import com.alilopez.kt_demohilt.features.todosuper.domain.entities.Task

data class TaskUiState(
    val isLoading: Boolean = false,
    val tasks: List<Task> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)