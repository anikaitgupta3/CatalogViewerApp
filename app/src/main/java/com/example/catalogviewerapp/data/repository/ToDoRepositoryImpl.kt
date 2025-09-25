package com.example.catalogviewerapp.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.os.Build
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.data.database.TodoItemDBDto
import com.example.catalogviewerapp.data.network.ToDoService
import com.example.catalogviewerapp.data.network.TodoListNetworkDto
import com.example.catalogviewerapp.domain.ItemDBtoModel
import com.example.catalogviewerapp.domain.ItemModeltoDB
import com.example.catalogviewerapp.domain.ListNetworktoModel
import com.example.catalogviewerapp.domain.entity.TodoItem
import com.example.catalogviewerapp.domain.repositoryinterface.ToDoRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Response

class ToDoRepositoryImpl(private val toDoDao: ToDoDao,private val toDoService: ToDoService,private val context: Context): ToDoRepository {
    /* override suspend fun getTodo(userid: Int): List<TodoItem>? {
        //TODO("Not yet implemented")
         var list1: List<TodoItem> = emptyList()
        if(checkForInternet(context)){
           val response=toDoService.getToDos(userid)
            val todolist: TodoListNetworkDto?=response.body()
            if(todolist!=null){
                val list2=ListNetworktoModel().mapFrom(todolist)
               list1=list2.list
                var list3:MutableList<TodoItemDBDto> = emptyList<TodoItemDBDto>().toMutableList()
                for(i in list1){
                     list3.add(ItemModeltoDB().mapFrom(i))
                }
                CoroutineScope(Dispatchers.IO).launch {
                    toDoDao.saveToDos(list3.toList())
                }
                //return list1

            }


        }
        else{
            val response=toDoDao.getToDos(userid)
             var list2:MutableList<TodoItem> = emptyList<TodoItem>().toMutableList()
            for(i in response){
                var help= ItemDBtoModel().mapFrom(i)
                list2.add(help)
            }
            list1=list2.toList()
        }
        return list1
    }

    /*override suspend fun updateTodo(userid: Int): List<TodoItem> {
        //TODO("Not yet implemented")
    }*/
    private fun checkForInternet(context: Context): Boolean {

        // register activity with the connectivity manager service
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        // if the android version is equal to M
        // or greater we need to use the
        // NetworkCapabilities to check what type of
        // network has the internet connection

        // Returns a Network object corresponding to
        // the currently active default data network.
        val network = connectivityManager.activeNetwork ?: return false

        // Representation of the capabilities of an active network.
        val activeNetwork = connectivityManager.getNetworkCapabilities(network) ?: return false

        return when {
            // Indicates this network uses a Wi-Fi transport,
            // or WiFi has network connectivity
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> true

            // Indicates this network uses a Cellular transport. or
            // Cellular has network connectivity
            activeNetwork.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> true

            // else return false
            else -> false
        }
    }*/
    override suspend fun getTodofromNetwork(userid: Int): Response<TodoListNetworkDto>? {
        //TODO("Not yet implemented")
        return toDoService.getToDos(userid)
    }

    override suspend fun getTodofromDB(userid: Int): List<TodoItemDBDto>? {
        //TODO("Not yet implemented")
        return toDoDao.getToDos(userid)
    }
}