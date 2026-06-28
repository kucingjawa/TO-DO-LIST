package com.example.myapplication

import kotlinx.serialization.Serializable

@Serializable
data class TodoItem(
    val id: Int,
    val title: String,
    val description: String,
    val isDone: Boolean = false
)
