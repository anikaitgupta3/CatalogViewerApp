package com.example.catalogviewerapp.presentation.di

import android.app.Application
import android.content.Context
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.data.network.ToDoService
import com.example.catalogviewerapp.data.repository.ToDoRepositoryImpl
import com.example.catalogviewerapp.domain.repositoryinterface.ToDoRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RepositoryModule{
    @Singleton
    @Provides
     fun providerepository(toDoDao: ToDoDao,toDoService: ToDoService,app: Application): ToDoRepository{
         return ToDoRepositoryImpl(toDoDao,toDoService,app)

     }
}