package com.example.catalogviewerapp.presentation.di

import android.app.Application
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.domain.usecase.ToDoGetUseCase
import com.example.catalogviewerapp.presentation.ToDoViewModelFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class VMModule {
    @Singleton
    @Provides
    fun provideVMFactory(toDoGetUseCase: ToDoGetUseCase,app: Application,toDoDao: ToDoDao): ToDoViewModelFactory{
        return ToDoViewModelFactory(toDoGetUseCase,app,toDoDao)
    }
}