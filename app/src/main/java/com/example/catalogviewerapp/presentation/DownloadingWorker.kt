package com.example.catalogviewerapp.presentation

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.data.database.TodoItemDBDto
import com.example.catalogviewerapp.data.network.TodoListNetworkDto
import com.example.catalogviewerapp.domain.ItemModeltoDB
import com.example.catalogviewerapp.domain.ListNetworktoModel
import com.example.catalogviewerapp.domain.usecase.ToDoGetUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.runBlocking
import java.text.SimpleDateFormat
import java.util.Date

class DownloadingWorker(context: Context,params: WorkerParameters,var toDoGetUseCase: ToDoGetUseCase,var toDoDao: ToDoDao,var toDoViewModel: ToDoViewModel): Worker(context,params) {

    override fun doWork(): Result {
        //TODO("Not yet implemented")
        try{

            //for(i in 0..600){

            for(i in 1..10) {
                runBlocking {
                    val result = toDoGetUseCase.execute1(i)
                    val todolist: TodoListNetworkDto? = result?.body()
                    if (todolist != null) {
                        val list2 = ListNetworktoModel().mapFrom(todolist)
                        //var list4 = list2.list
                        var list3: MutableList<TodoItemDBDto> =
                            emptyList<TodoItemDBDto>().toMutableList()
                        for (i in list2.list) {
                            list3.add(ItemModeltoDB().mapFrom(i))
                        }
                        toDoDao.deleteToDos(i)
                        toDoDao.saveToDos(list3.toList())
                        val time= SimpleDateFormat("dd/M/yyyy hh:mm:ss")
                        val currentDate=time.format(Date())
                        toDoViewModel.settv2val("Last synced at: $currentDate")

                    }
                }
            }



            return Result.success()

        }catch(e: Exception){
            return Result.failure()
        }
    }
}