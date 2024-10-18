package com.example.todolist

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import android.widget.TextView
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton

class MainActivity : AppCompatActivity() {
    private lateinit var taskViewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find views by ID
        val taskNameTextView = findViewById<TextView>(R.id.tskName)
        val taskDescTextView = findViewById<TextView>(R.id.tskDescr)
        val newTaskBtn = findViewById<ExtendedFloatingActionButton>(R.id.newTaskBtn)

        // Initialize ViewModel
        taskViewModel = ViewModelProvider(this).get(TaskViewModel::class.java)

        // Observe LiveData from ViewModel
        taskViewModel.name.observe(this) {
            taskNameTextView.text = "Task Name: $it"
        }
        taskViewModel.dscr.observe(this) {
            taskDescTextView.text = "Task Description: $it"
        }
        // Set onClickListener for new task button
        newTaskBtn.setOnClickListener {
            TaskDetails().show(supportFragmentManager, "newTag")
        }


    }
}
