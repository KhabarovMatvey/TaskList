package com.example.tasklist

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter :
    RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    private var tasks = emptyList<String>()

    class TaskViewHolder(val textView: TextView) :
        RecyclerView.ViewHolder(textView)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                android.R.layout.simple_list_item_1,
                parent,
                false
            ) as TextView

        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        holder.textView.text = tasks[position]
    }

    override fun getItemCount(): Int {
        return tasks.size
    }

    fun setTasks(newTasks: List<String>) {
        tasks = newTasks
        notifyDataSetChanged()
    }
}