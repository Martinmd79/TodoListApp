package com.example.todolist

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton
import java.util.*

class MainActivity : AppCompatActivity(), SortDialogFragment.SortOptionListener {

    private lateinit var taskViewModel: TaskViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TaskAdapter
    private lateinit var searchEditText: TextInputEditText
    private lateinit var sortButton: Button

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

        // Initialize the search box
        searchEditText = findViewById(R.id.searchEditText)

        // Initialize the sort button
        sortButton = findViewById(R.id.sortButton)
        sortButton.setOnClickListener {
            // Show the SortDialogFragment when the sort button is clicked
            val sortDialog = SortDialogFragment()
            sortDialog.show(supportFragmentManager, "SortDialogFragment")
        }

        // Observe the task list and initially populate the RecyclerView
        taskViewModel.taskList.observe(this) { tasks ->
            adapter.updateTaskList(tasks)
        }

        // Handle the "New Task" button click to add a new task
        val newTaskBtn = findViewById<ExtendedFloatingActionButton>(R.id.newTaskBtn)
        newTaskBtn.setOnClickListener {
            TaskDetails().show(supportFragmentManager, "newTaskTag")
        }
    }

    // Implement the SortOptionListener interface from SortDialogFragment
    override fun onSortOptionSelected(option: SortDialogFragment.SortOption) {
        val currentTasks = taskViewModel.taskList.value ?: mutableListOf()

        when (option) {
            SortDialogFragment.SortOption.ALPHABETICALLY -> {
                // Sort tasks by name alphabetically
                currentTasks.sortBy { it.name.toLowerCase(Locale.ROOT) }
            }
            SortDialogFragment.SortOption.CREATION_DATE -> {
                // Sort tasks by creation date (assuming the ID correlates with creation order)
                currentTasks.sortBy { it.id }
            }
        }

        // Update the adapter with the sorted list
        adapter.updateTaskList(currentTasks)
    }
}
