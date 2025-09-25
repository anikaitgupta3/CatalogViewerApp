package com.example.catalogviewerapp.domain.usecase

import com.example.catalogviewerapp.domain.entity.TodoItem
import com.example.catalogviewerapp.domain.repositoryinterface.ToDoRepository

class ToDoUpdateUseCase(private val toDoRepository: ToDoRepository) {
    //suspend fun execute(userid:Int):List<TodoItem>?=toDoRepository.updateTodo(userid)
}