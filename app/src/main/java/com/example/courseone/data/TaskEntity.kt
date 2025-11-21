package com.example.courseone.data
import androidx.room.Entity
import androidx.room.PrimaryKey

class TaskEntity {

    @Entity(tableName = "tasks")
    data class TaskEntity(
        @PrimaryKey(autoGenerate = true) val id: Int = 0,
        val title: String,
        val description: String,
        val isDone: Boolean = false
    )

}