package com.example.todolist

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class TaskDetails : BottomSheetDialogFragment() {

    private lateinit var taskViewModel: TaskViewModel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val view = inflater.inflate(R.layout.fragment_task_details, container, false)
        Log.d("TaskDetails", "Fragment onCreateView called")

        // Initialize ViewModel
        taskViewModel = ViewModelProvider(requireActivity()).get(TaskViewModel::class.java)

        // Find views by ID
        val taskNameEditText = view.findViewById<EditText>(R.id.name)
        val taskDescEditText = view.findViewById<EditText>(R.id.desc)
        val saveButton = view.findViewById<Button>(R.id.saveBtn)

        // Set save button listener
        saveButton.setOnClickListener {
            taskViewModel.name.value = taskNameEditText.text.toString()
            taskViewModel.dscr.value = taskDescEditText.text.toString()

            // Clear input fields after saving
            taskNameEditText.setText("")
            taskDescEditText.setText("")

            // Dismiss the dialog
            dismiss()
        }

        return view
    }
}
