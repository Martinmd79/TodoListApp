package com.example.todolist

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {
    // LiveData list of tasks
    val taskList = MutableLiveData<MutableList<TaskItem>>(mutableListOf())

    // Method to add a new task
    fun addTask(task: TaskItem) {
        val currentList = taskList.value ?: mutableListOf()
        currentList.add(task)
        taskList.value = currentList
    }

    // Method to update an existing task
    fun updateTask(position: Int, updatedTask: TaskItem) {
        val currentList = taskList.value ?: mutableListOf()
        if (position >= 0 && position < currentList.size) {
            currentList[position] = updatedTask
            taskList.value = currentList
        }
    }

    // Method to delete a task
    fun deleteTask(position: Int) {
        val currentList = taskList.value ?: mutableListOf()
        if (position >= 0 && position < currentList.size) {
            currentList.removeAt(position)
            taskList.value = currentList
        }
    }
}
