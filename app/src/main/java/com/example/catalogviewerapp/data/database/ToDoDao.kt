package com.example.catalogviewerapp.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ToDoDao {
    @Query("select * from todo_item where userId like :userid")
    suspend fun getToDos(userid:Int): List<TodoItemDBDto>


    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun saveToDos(todoListDBDto: List<TodoItemDBDto>)

    @Query("delete from todo_item where userId like :userid")
    suspend fun deleteToDos(userid: Int)


}