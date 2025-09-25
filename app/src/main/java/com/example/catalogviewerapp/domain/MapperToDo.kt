package com.example.catalogviewerapp.domain

import com.example.catalogviewerapp.Mapper
import com.example.catalogviewerapp.data.database.TodoItemDBDto
import com.example.catalogviewerapp.data.database.TodoListDBDto
import com.example.catalogviewerapp.data.network.TodoItemNetworkDto
import com.example.catalogviewerapp.data.network.TodoListNetworkDto
import com.example.catalogviewerapp.domain.entity.TodoItem
import com.example.catalogviewerapp.domain.entity.TodoList

class ItemDBtoModel: Mapper<TodoItemDBDto, TodoItem>{
    override fun mapFrom(from: TodoItemDBDto): TodoItem {
        //TODO("Not yet implemented")
        return TodoItem(from.completed,from.title,from.userId)
    }

}
class ItemNetworktoModel: Mapper<TodoItemNetworkDto, TodoItem>{
    override fun mapFrom(from: TodoItemNetworkDto): TodoItem {
        return TodoItem(from.completed,from.title,from.userId)
    }
}
/*class ListDBtoModel:Mapper<TodoListDBDto, TodoList>{
    override fun mapFrom(from: TodoListDBDto): TodoList {
        //TODO("Not yet implemented")
        return TodoList()
    }
}*/
class ItemModeltoDB: Mapper<TodoItem,TodoItemDBDto>{
    override fun mapFrom(from: TodoItem): TodoItemDBDto {
        //TODO("Not yet implemented")
        return TodoItemDBDto(completed = from.completed,title=from.title, userId = from.userId)
    }

}
class ListNetworktoModel: Mapper<TodoListNetworkDto, TodoList>{
    override fun mapFrom(from: TodoListNetworkDto): TodoList {
        //TODO("Not yet implemented")
         var todolist1:MutableList<TodoItem> = emptyList<TodoItem>().toMutableList()
        for(i in from){
            todolist1.add(TodoItem(i.completed,i.title,i.userId))
        }
        return TodoList(todolist1.toList())
        //return TodoList(from.toList())
    }

}