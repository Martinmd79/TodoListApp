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

        // Initialize the adapter with an empty list (LiveData will update it)
        adapter = TaskAdapter(mutableListOf())
        recyclerView.adapter = adapter

        // Observe taskList LiveData and update the RecyclerView when data changes
        taskViewModel.taskList.observe(this) { tasks ->
            adapter.updateTaskList(tasks)
        }

        // Handle the "New Task" button click to add a new task
        val newTaskBtn = findViewById<ExtendedFloatingActionButton>(R.id.newTaskBtn)
        newTaskBtn.setOnClickListener {
            TaskDetails().show(supportFragmentManager, "newTaskTag")
        }
    }
}
