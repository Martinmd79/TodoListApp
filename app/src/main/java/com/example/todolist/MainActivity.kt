package com.example.todolist

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton

class MainActivity : AppCompatActivity() {
    private lateinit var taskViewModel: TaskViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize ViewModel
        taskViewModel = ViewModelProvider(this).get(TaskViewModel::class.java)

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerViewTasks)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Example data for tasks
        val taskList = listOf(
            TaskItem(name = "Task 1", description = "Description 1")
        )

        // Initialize the adapter with the task list and set it on the RecyclerView
        adapter = TaskAdapter(taskList)
        recyclerView.adapter = adapter

        // Handle the "New Task" button click
        val newTaskBtn = findViewById<ExtendedFloatingActionButton>(R.id.newTaskBtn)
        newTaskBtn.setOnClickListener {
            TaskDetails().show(supportFragmentManager, "newTaskTag")
        }
    }
}
