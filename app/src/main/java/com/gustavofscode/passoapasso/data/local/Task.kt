package com.gustavofscode.passoapasso.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    val title: String,
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val isCompleted: Boolean = false,
)
