package com.example.catalogviewerapp.data.network

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ToDoService {
    @GET("/todos")
    suspend fun getToDos(@Query("userId") userId:Int): Response<TodoListNetworkDto>
}