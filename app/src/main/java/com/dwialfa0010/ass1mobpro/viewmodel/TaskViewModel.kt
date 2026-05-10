package com.dwialfa0010.ass1mobpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.dwialfa0010.ass1mobpro.data.TaskDao
import com.dwialfa0010.ass1mobpro.model.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TaskViewModel(
    private val dao: TaskDao
) : ViewModel() {

    val allTasks: Flow<List<Task>> = dao.getAllTasks()

    fun insertTask(task: Task) {
        viewModelScope.launch {
            dao.insertTask(task)
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch {
            dao.updateTask(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            dao.deleteTask(task)
        }
    }
    suspend fun getTaskById(id: Int): Task {
        return dao.getTaskById(id)
    }
}

class TaskViewModelFactory(
    private val dao: TaskDao
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        return TaskViewModel(dao) as T
    }
}