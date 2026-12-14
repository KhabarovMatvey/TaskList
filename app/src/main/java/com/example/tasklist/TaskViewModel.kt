package com.example.tasklist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository()

    val state = repository.state

    init {
        viewModelScope.launch {
            repository.loadTasks()
        }
    }

    fun addTask() {
        repository.addTask()
    }
}