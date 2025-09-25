package com.example.catalogviewerapp.presentation.di

import com.example.catalogviewerapp.domain.repositoryinterface.ToDoRepository
import com.example.catalogviewerapp.domain.usecase.ToDoGetUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class UseCaseModule {
    @Singleton
    @Provides
    fun provideusecase(toDoRepository: ToDoRepository): ToDoGetUseCase{
        return ToDoGetUseCase(toDoRepository)

    }
}