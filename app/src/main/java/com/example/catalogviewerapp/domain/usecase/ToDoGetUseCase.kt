package com.example.catalogviewerapp.domain.usecase

import com.example.catalogviewerapp.data.database.TodoItemDBDto
import com.example.catalogviewerapp.data.network.TodoListNetworkDto
import com.example.catalogviewerapp.domain.entity.TodoItem
import com.example.catalogviewerapp.domain.repositoryinterface.ToDoRepository
import retrofit2.Response

class ToDoGetUseCase(private val toDoRepository: ToDoRepository){
    //suspend fun execute(userid:Int):List<TodoItem>?=toDoRepository.getTodo(userid)
    suspend fun execute1(userid:Int): Response<TodoListNetworkDto>?=toDoRepository.getTodofromNetwork(userid)
    suspend fun execute2(userid: Int): List<TodoItemDBDto>?=toDoRepository.getTodofromDB(userid)

}