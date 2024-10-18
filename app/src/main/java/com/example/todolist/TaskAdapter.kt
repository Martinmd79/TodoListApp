package com.example.todolist

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class TaskAdapter(private var taskList: MutableList<TaskItem>) :
    RecyclerView.Adapter<TaskViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cell, parent, false)
        return TaskViewHolder(view)
    }

    // Bind the task data to the views in the layout
    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]

        holder.taskName.text = task.name
        holder.taskDescription.text = task.description

        if (task.isCompleted) {
            holder.completeButton.setImageResource(R.drawable.check_image)
            holder.taskName.paintFlags = holder.taskName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG // Cross off task name
        } else {
            holder.completeButton.setImageResource(R.drawable.uncheck_image)
            holder.taskName.paintFlags = holder.taskName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }

        holder.completeButton.setOnClickListener {
            task.isCompleted = !task.isCompleted


            if (task.isCompleted) {
                holder.completeButton.setImageResource(R.drawable.check_image)
                holder.taskName.paintFlags = holder.taskName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            } else {
                holder.completeButton.setImageResource(R.drawable.uncheck_image)
                holder.taskName.paintFlags = holder.taskName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            }

            taskList.removeAt(position)
            taskList.add(task)
            notifyDataSetChanged()
        }
    }

    // Return the total number of tasks
    override fun getItemCount(): Int = taskList.size

    // Update the task list and refresh the RecyclerView
    fun updateTaskList(newTaskList: List<TaskItem>) {
        taskList.clear()
        taskList.addAll(newTaskList)
        notifyDataSetChanged()
    }
}
