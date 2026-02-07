package com.example.to_dolist.ToDo

data class ToDo (
    val id: Int,
    val task: String,
    var isDone: Boolean = false
)