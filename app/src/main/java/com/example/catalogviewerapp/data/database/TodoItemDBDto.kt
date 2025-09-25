package com.example.catalogviewerapp.data.database


import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
@Entity(tableName = "todo_item")
data class TodoItemDBDto(
    //@SerializedName("completed")
    val completed: Boolean?,
    @PrimaryKey(autoGenerate = true)
    @SerializedName("id")
    val id: Int=0,
    //@SerializedName("title")

    val title: String?,
    //@PrimaryKey
    //@SerializedName("userId")
    val userId: Int
)