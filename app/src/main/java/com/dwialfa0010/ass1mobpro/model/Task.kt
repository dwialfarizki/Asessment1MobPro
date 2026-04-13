package com.dwialfa0010.ass1mobpro.model

import android.net.Uri

data class Task(
    val title: String,
    val description: String,
    val imageUri: Uri?,
    val timestamp: Long,
    val isImportant: Boolean = false
)