package com.example.androidplayground.todo

import androidx.room.Entity
import androidx.room.PrimaryKey

// Table: har Todo ek row
@Entity(tableName = "todos")
data class Todo(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val desc: String,
    val done: Boolean = false,
)
