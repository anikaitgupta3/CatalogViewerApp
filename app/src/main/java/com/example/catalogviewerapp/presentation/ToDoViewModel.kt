package com.example.catalogviewerapp.presentation

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.liveData
import androidx.lifecycle.viewModelScope
import com.example.catalogviewerapp.data.Resource
import com.example.catalogviewerapp.data.database.ToDoDao
import com.example.catalogviewerapp.data.database.TodoItemDBDto
import com.example.catalogviewerapp.data.network.TodoListNetworkDto
import com.example.catalogviewerapp.domain.ItemDBtoModel
import com.example.catalogviewerapp.domain.ItemModeltoDB
import com.example.catalogviewerapp.domain.ListNetworktoModel
import com.example.catalogviewerapp.domain.entity.TodoItem
import com.example.catalogviewerapp.domain.entity.TodoList
import com.example.catalogviewerapp.domain.usecase.ToDoGetUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlin.collections.toList

class ToDoViewModel(private val toDoGetUseCase: ToDoGetUseCase,private val app: Application,private val toDoDao: ToDoDao) : ViewModel(){
    /*fun getValue(userid:Int)= liveData {
        val todolist=toDoGetUseCase.execute(userid)
        emit(todolist)
    }*/
    var todoresult: MutableLiveData<Resource<TodoList>> = MutableLiveData()

    private var tv2val = MutableLiveData<String>()
    val tv2value: LiveData<String>
        get()=tv2val
    init {
        tv2val.value="Last synced at:"
    }


    fun settv2val(tv2val1:String){
        tv2val.value=tv2val1

    }
    var list1: List<TodoItem> = emptyList()
    fun getdata(userid:Int) = viewModelScope.launch(Dispatchers.IO) {
        todoresult.postValue(Resource.Loading())
        try{
            if(checkForInternet(app)){
                val result = toDoGetUseCase.execute1(userid)
                val todolist: TodoListNetworkDto?=result?.body()
                if(todolist!=null) {
                    val list2 = ListNetworktoModel().mapFrom(todolist)
                    //var list4 = list2.list
                    var list3: MutableList<TodoItemDBDto> =
                        emptyList<TodoItemDBDto>().toMutableList()
                    for (i in list2.list) {
                        list3.add(ItemModeltoDB().mapFrom(i))
                    }
                    toDoDao.deleteToDos(userid)
                    toDoDao.saveToDos(list3.toList())
                    val result=toDoGetUseCase.execute2(userid)
                    var list4:MutableList<TodoItem> = emptyList<TodoItem>().toMutableList()
                    if(result!=null) {
                        for (i in result) {
                            var help = ItemDBtoModel().mapFrom(i)
                            list4.add(help)
                        }
                        list1 = list4.toList()
                        todoresult.postValue(Resource.Success(TodoList(list1)))
                    }
                    else{
                        todoresult.postValue(Resource.Error("Data not there"))
                    }
                    //todoresult.postValue(Resource.Success(TodoList(list1)))
                }
                else{
                    todoresult.postValue(Resource.Error(result?.message()))

                }


            }
            else{
                val result=toDoGetUseCase.execute2(userid)
                var list2:MutableList<TodoItem> = emptyList<TodoItem>().toMutableList()
                if(result!=null) {
                    for (i in result) {
                        var help = ItemDBtoModel().mapFrom(i)
                        list2.add(help)
                    }
                    list1 = list2.toList()
                    todoresult.postValue(Resource.Success(TodoList(list1)))
                }
                else{
                    todoresult.postValue(Resource.Error("Data not there"))
                }

            }

        }catch(e: Exception){
            todoresult.postValue(Resource.Error(e.message.toString()))

        }

    }
     fun checkForInternet(context: Context): Boolean {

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
    }



}