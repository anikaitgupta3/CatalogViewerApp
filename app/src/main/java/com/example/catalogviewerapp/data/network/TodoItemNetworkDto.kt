package com.example.catalogviewerapp.data.network


import com.google.gson.annotations.SerializedName

data class TodoItemNetworkDto(
    @SerializedName("completed")
    val completed: Boolean,
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("userId")
    val userId: Int
)