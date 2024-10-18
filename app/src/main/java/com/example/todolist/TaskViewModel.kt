package com.example.todolist

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskViewModel : ViewModel() {
    var name = MutableLiveData<String>()
    var dscr = MutableLiveData<String>()
}