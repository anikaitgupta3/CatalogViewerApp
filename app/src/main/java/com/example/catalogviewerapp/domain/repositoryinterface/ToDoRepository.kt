package com.example.catalogviewerapp.domain.repositoryinterface

import com.example.catalogviewerapp.data.database.TodoItemDBDto
import com.example.catalogviewerapp.data.network.TodoListNetworkDto
import com.example.catalogviewerapp.domain.entity.TodoItem
import retrofit2.Response

interface ToDoRepository {
    //suspend fun getTodo(userid:Int):List<TodoItem>?
    //suspend fun updateTodo(userid:Int):List<TodoItem>
    suspend fun getTodofromNetwork(userid:Int): Response<TodoListNetworkDto>?
    suspend fun getTodofromDB(userid:Int):List<TodoItemDBDto>?
}