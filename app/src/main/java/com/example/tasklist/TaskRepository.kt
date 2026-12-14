package com.example.tasklist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import kotlinx.coroutines.delay

data class TaskState(
    val tasks: List<String> = emptyList(),
    val isLoading: Boolean = true
)

class TaskRepository {

    private val _state = MutableLiveData(TaskState())

    val state: LiveData<TaskState> = _state

    suspend fun loadTasks() {
        delay(2000)

        val tasks = List(15) { index ->
            "Задача ${index + 1}"
        }

        _state.value = TaskState(
            tasks = tasks,
            isLoading = false
        )
    }

    fun addTask() {
        val current = _state.value ?: return

        if (current.isLoading) return

        val newTask = "Задача ${current.tasks.size + 1}"

        _state.value = current.copy(
            tasks = current.tasks + newTask
        )
    }
}