package com.example.catalogviewerapp

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import com.example.catalogviewerapp.data.Resource
import com.example.catalogviewerapp.data.database.ToDoDatabase
import com.example.catalogviewerapp.data.network.RetrofitInstance
import com.example.catalogviewerapp.data.network.ToDoService
import com.example.catalogviewerapp.data.repository.ToDoRepositoryImpl
import com.example.catalogviewerapp.databinding.ActivityMainBinding
import com.example.catalogviewerapp.domain.entity.TodoItem
import com.example.catalogviewerapp.domain.usecase.ToDoGetUseCase
import com.example.catalogviewerapp.presentation.DownloadingWorker
import com.example.catalogviewerapp.presentation.ToDoAdapter
import com.example.catalogviewerapp.presentation.ToDoViewModel
import com.example.catalogviewerapp.presentation.ToDoViewModelFactory
//import com.example.catalogviewerapp.presentation.di.ApplicationModule
//import com.example.catalogviewerapp.presentation.di.DaggerToDoComponent
import dagger.hilt.android.AndroidEntryPoint
import java.util.concurrent.TimeUnit
import javax.inject.Inject
@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    @Inject
    lateinit var factory: ToDoViewModelFactory
    private lateinit var viewModel: ToDoViewModel
    private lateinit var adapter: ToDoAdapter
    private lateinit var retService: ToDoService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        //setContentView(R.layout.activity_main)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)
        /*val dao = ToDoDatabase.getInstance(applicationContext).ToDoDao()
        retService= RetrofitInstance
            .getRetrofitInstance()
            .create(ToDoService::class.java)
        val toDoRepository= ToDoRepositoryImpl(dao,retService,applicationContext)
        val useCase= ToDoGetUseCase(toDoRepository)
        //viewModel=
        val factory= ToDoViewModelFactory(useCase)*/
        //DaggerToDoComponent.builder().applicationModule(ApplicationModule(this)).build().inject(this)
        viewModel=ViewModelProvider(this,factory).get(ToDoViewModel::class.java)
        //adapter= ToDoAdapter(viewModel.getValue(binding.value.text.toString().toInt()))
        binding.rview.layoutManager= LinearLayoutManager(this)
        //binding.rview.adapter= ToDoAdapter()
        val list1=listOf<TodoItem>(TodoItem(true,"Title1",1))
        adapter= ToDoAdapter(list1)
         viewModel.tv2value.observe(this,{value ->
             binding.tv2.text=value
         })
        setPeriodicWorkRequest()
        binding.button.setOnClickListener {
            if(binding.value.text.toString().toInt() >= 1 && binding.value.text.toString().toInt() <= 10){
                /*viewModel.getValue(binding.value.text.toString().toInt()).observe(
                    this, Observer {
                        if(it!=null) {
                            //binding.rview.adapter = ToDoAdapter(it)
                            binding.rview.adapter=adapter
                            adapter.setTaskList(it)
                        }
                        else{
                            Toast.makeText(this,"No value", Toast.LENGTH_LONG).show()
                        }

                    }
                )*/
                viewModel.getdata(binding.value.text.toString().toInt())
                viewModel.todoresult.observe(
                    this, {response ->
                        when(response){
                            is Resource.Success->{
                                binding.rview.adapter = ToDoAdapter(response.data!!.list)
                                binding.rview.adapter=adapter
                                adapter.setTaskList(response.data.list)
                                binding.pbar.visibility= View.INVISIBLE
                            }
                            is Resource.Error->{
                                Toast.makeText(this,response.message, Toast.LENGTH_LONG).show()
                                binding.pbar.visibility= View.INVISIBLE

                            }
                            is Resource.Loading->{
                                binding.pbar.visibility= View.VISIBLE


                            }
                        }


                    }
                )
            }
            else{
                Toast.makeText(this,"Invalid value", Toast.LENGTH_LONG).show()
            }
        }
        /*ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }*/

    }
    fun setPeriodicWorkRequest(){
        val constraints= Constraints.Builder()
            //.setRequiresDeviceIdle(true)
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()
        val periodicWorkRequest= PeriodicWorkRequest.Builder(
            DownloadingWorker::class.java,6,
            TimeUnit.HOURS)
            .setConstraints(constraints)
            .build()
        WorkManager.getInstance(applicationContext).enqueue(periodicWorkRequest)


    }
}