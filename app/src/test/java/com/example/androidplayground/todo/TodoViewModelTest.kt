package com.example.androidplayground.todo

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

// Nakli database: sirf memory mein list
private class FakeDao : TodoDao {
    private val rows = MutableStateFlow<List<Todo>>(emptyList())
    private var nextId = 1L

    override fun getAll() = rows
    override suspend fun insert(todo: Todo) {
        rows.value += todo.copy(id = nextId++)
    }
    override suspend fun update(todo: Todo) {
        rows.value = rows.value.map { if (it.id == todo.id) todo else it }
    }
    override suspend fun delete(todo: Todo) {
        rows.value = rows.value.filter { it.id != todo.id }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class TodoViewModelTest {

    @Before
    fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())

    @After
    fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `add, edit, toggle and delete`() {
        val viewModel = TodoViewModel(FakeDao())

        viewModel.add("  ", "ignored") // blank title
        viewModel.add("milk", "2 litre")
        viewModel.add("eggs", "")
        viewModel.edit(viewModel.todos[0], "curd", "1 kg")
        viewModel.toggle(viewModel.todos[0])
        viewModel.delete(viewModel.todos[1])

        assertEquals(listOf(Todo(1, "curd", "1 kg", done = true)), viewModel.todos)
    }
}
