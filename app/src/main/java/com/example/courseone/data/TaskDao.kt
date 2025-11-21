package com.example.courseone.data
import androidx.lifecycle.LiveData
import androidx.room.*
class TaskDao {
    @Insert
    suspend fun insert(task: TaskEntity) {
    }

    @Update
    suspend fun update(task: TaskEntity) {
    }

    @Delete
    suspend fun delete(task: TaskEntity) {
    }

    @Query("SELECT * FROM tasks ORDER BY id DESC")
    fun getAllTasks(): LiveData<List<TaskEntity>> {
        return TODO("Provide the return value")
    }
}