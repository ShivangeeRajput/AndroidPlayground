package com.example.androidplayground.di

import androidx.room.Room
import com.example.androidplayground.todo.TodoDatabase
import com.example.androidplayground.todo.TodoViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single { Room.databaseBuilder(androidContext(), TodoDatabase::class.java, "todo.db").build() }
    single { get<TodoDatabase>().todoDao() }
    viewModelOf(::TodoViewModel)
}
