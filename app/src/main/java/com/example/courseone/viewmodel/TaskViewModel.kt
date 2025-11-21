package com.example.courseone.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.courseone.data.TaskDatabaseHelper
import com.example.courseone.models.Task

class TaskViewModel(application: Application) : AndroidViewModel(application) {

    private val dbHelper = TaskDatabaseHelper(application)

    fun getAllTasks(): MutableList<Task> {
        return dbHelper.getAllTasks()
    }

    fun insertTask(task: Task) {
        dbHelper.insertTask(task)
    }

    fun updateTask(task: Task) {
        dbHelper.updateTask(task)
    }

    fun deleteTask(taskId: String) {
        dbHelper.deleteTask(taskId)
    }
}
