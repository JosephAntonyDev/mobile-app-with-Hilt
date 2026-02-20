package com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

data class TodoistResponse<T>(
    @SerializedName("results") val results: List<T>,
    @SerializedName("next_cursor") val nextCursor: String? = null
)