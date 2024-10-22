package com.example.todolist

import java.io.Serializable
import java.util.UUID

class TaskItem(
    val id: String = UUID.randomUUID().toString(), // Automatically generate a random unique ID
    var name: String,
    var description: String,
    var isCompleted: Boolean = false
) : Serializable

