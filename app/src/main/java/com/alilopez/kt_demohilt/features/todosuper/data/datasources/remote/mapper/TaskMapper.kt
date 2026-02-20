package com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.mapper

import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.model.TaskDto
import com.alilopez.kt_demohilt.features.todosuper.domain.entities.Task

fun TaskDto.toDomain(): Task {
    return Task(
        id = id,
        title = content,
        description = description ?: "",
        isCompleted = isCompleted,
        priority = priority
    )
}