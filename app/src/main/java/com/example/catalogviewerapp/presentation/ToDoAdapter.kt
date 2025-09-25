package com.example.catalogviewerapp.presentation

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.catalogviewerapp.R
import com.example.catalogviewerapp.databinding.TodoItemBinding
import com.example.catalogviewerapp.domain.entity.TodoItem

//class ToDoAdapter {
//}
class ToDoAdapter(private var todolist: List<TodoItem>) :
    ListAdapter<TodoItem, ToDoAdapter.ToDoViewHolder>(
        object : DiffUtil.ItemCallback<TodoItem>() {
            override fun areItemsTheSame(
                oldItem: TodoItem, newItem: TodoItem,
            ): Boolean =
                //TODO("Not yet implemented")
                oldItem == newItem

            override fun areContentsTheSame(
                oldItem: TodoItem, newItem: TodoItem,
            ): Boolean =
                //TODO("Not yet implemented")
                oldItem == newItem

        }) {




    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ToDoViewHolder {
        //TODO("Not yet implemented")
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding: TodoItemBinding = DataBindingUtil.inflate(layoutInflater, R.layout.todo_item, parent, false)
        return ToDoViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ToDoViewHolder,
        position: Int
    ) {
        holder.tv1h.text=getItem(position).title
        if(getItem(position).completed==true){
            holder.tv2h.text="YES"
        }
        else if(getItem(position).completed==false){
            holder.tv2h.text="NO"
        }
    }
    init {
        submitList(todolist)
    }
    fun setTaskList(todolist: List<TodoItem>) {
        submitList(todolist)

    }

    class ToDoViewHolder(binding: TodoItemBinding) : RecyclerView.ViewHolder(binding.root) {
        val tv1h=binding.tv1
        val tv2h=binding.tv2
    }


}