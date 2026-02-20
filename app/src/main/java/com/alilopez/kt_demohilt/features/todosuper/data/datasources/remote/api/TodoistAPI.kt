package com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.api

import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.model.TaskDto
import com.alilopez.kt_demohilt.features.todosuper.data.datasources.remote.model.TodoistResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface TodoistAPI {

    @GET("tasks")
    suspend fun getTasks(): TodoistResponse<TaskDto>

    @POST("tasks")
    suspend fun createTask(@Body task: TaskDto): TaskDto

    @POST("tasks/{id}/close")
    suspend fun closeTask(@Path("id") id: String): Response<Unit>

    @POST("tasks/{id}/reopen")
    suspend fun reopenTask(@Path("id") id: String): Response<Unit>

    @DELETE("tasks/{id}")
    suspend fun deleteTask(@Path("id") id: String): Response<Unit>
}