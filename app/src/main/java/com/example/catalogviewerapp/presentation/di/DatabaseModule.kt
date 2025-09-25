package com.example.catalogviewerapp.presentation.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.data.database.ToDoDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {
    @Singleton
    @Provides
    fun providedatabase(app: Application): ToDoDatabase{
        return Room.databaseBuilder(
            app,
            ToDoDatabase::class.java,
            "todo_data_database1"
        ).build()
    }
    @Singleton
    @Provides
    fun providedao(toDoDatabase: ToDoDatabase): ToDoDao{
        return toDoDatabase.ToDoDao()
    }
}