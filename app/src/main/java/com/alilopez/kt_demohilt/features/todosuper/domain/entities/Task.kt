package com.alilopez.kt_demohilt.features.todosuper.domain.entities

data class Task(
    val id: String,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val priority: Int
)