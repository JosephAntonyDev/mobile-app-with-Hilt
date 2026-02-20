package com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class TaskDto(
    @SerializedName("id") val id: String,
    @SerializedName("content") val content: String,
    @SerializedName("description") val description: String?,
    @SerializedName("checked") val isCompleted: Boolean,
    @SerializedName("priority") val priority: Int,
    @SerializedName("due") val due: DueDto? = null
)

data class DueDto(
    @SerializedName("date") val date: String,
    @SerializedName("string") val string: String,
    @SerializedName("lang") val lang: String,
    @SerializedName("is_recurring") val isRecurring: Boolean
)