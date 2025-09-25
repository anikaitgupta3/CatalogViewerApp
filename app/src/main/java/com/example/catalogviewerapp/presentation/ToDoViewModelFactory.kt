package com.example.catalogviewerapp.presentation

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.domain.usecase.ToDoGetUseCase


class ToDoViewModelFactory(
    private val getUseCase: ToDoGetUseCase,private val app: Application,private val toDoDao: ToDoDao
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return ToDoViewModel(getUseCase,app, toDoDao) as T
    }
}