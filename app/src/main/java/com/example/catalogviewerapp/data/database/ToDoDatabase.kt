package com.example.catalogviewerapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [TodoItemDBDto::class], version = 1, exportSchema = false)
abstract class ToDoDatabase: RoomDatabase() {
    abstract fun ToDoDao(): ToDoDao
    /*companion object{
        @Volatile
        private var INSTANCE : ToDoDatabase? = null
        fun getInstance(context: Context):ToDoDatabase{
            synchronized(this){
                var instance = INSTANCE
                if(instance==null){
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        ToDoDatabase::class.java,
                        "todo_data_database1"
                    ).build()
                    INSTANCE = instance
                }
                return instance
            }
        }
    }*/
}