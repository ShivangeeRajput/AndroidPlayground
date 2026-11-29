package com.example.androidplayground.todo

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class TodoViewModel(private val dao: TodoDao) : ViewModel() {

    var todos by mutableStateOf<List<Todo>>(emptyList())
        private set

    var isError by mutableStateOf(false)
        private set

    init {
        // Database ko suno: add/edit/delete ke baad list khud aa jayegi
        safeLaunch { dao.getAll().collect { todos = it } }
    }

    fun add(title: String, desc: String) {
        if (title.isBlank()) return
        safeLaunch { dao.insert(Todo(title = title.trim(), desc = desc.trim())) }
    }

    fun edit(todo: Todo, title: String, desc: String) {
        if (title.isBlank()) return
        safeLaunch { dao.update(todo.copy(title = title.trim(), desc = desc.trim())) }
    }

    fun toggle(todo: Todo) {
        safeLaunch { dao.update(todo.copy(done = !todo.done)) }
    }

    fun delete(todo: Todo) {
        safeLaunch { dao.delete(todo) }
    }

    // try/catch ek hi jagah
    private fun safeLaunch(block: suspend () -> Unit) {
        viewModelScope.launch {
            try {
                isError = false
                block()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("Todo", "database error", e)
                isError = true
            }
        }
    }
}
