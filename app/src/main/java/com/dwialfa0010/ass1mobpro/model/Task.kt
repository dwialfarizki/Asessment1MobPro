package com.dwialfa0010.ass1mobpro.model

import android.net.Uri
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity (tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val imageUri: String?,
    val timestamp: Long,
    val isImportant: Boolean = false
)