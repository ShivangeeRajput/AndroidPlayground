package com.example.androidplayground.todo

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel

@Composable
fun TodoScreen(viewModel: TodoViewModel = koinViewModel()) {
    var title by rememberSaveable { mutableStateOf("") }
    var desc by rememberSaveable { mutableStateOf("") }
    // null = naya add ho raha hai, warna is id wala edit ho raha hai
    var editingId by rememberSaveable { mutableStateOf<Long?>(null) }

    fun clearForm() {
        title = ""
        desc = ""
        editingId = null
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Title") },
            modifier = Modifier.fillMaxWidth(),
        )
        OutlinedTextField(
            value = desc,
            onValueChange = { desc = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
        )

        Row {
            Button(
                enabled = title.isNotBlank(),
                onClick = {
                    val editing = viewModel.todos.find { it.id == editingId }
                    if (editing == null) viewModel.add(title, desc)
                    else viewModel.edit(editing, title, desc)
                    clearForm()
                },
            ) {
                Text(if (editingId == null) "Add" else "Update")
            }
            if (editingId != null) {
                TextButton(onClick = { clearForm() }) { Text("Cancel") }
            }
        }

        if (viewModel.isError) Text("Something went wrong", color = MaterialTheme.colorScheme.error)
        if (viewModel.todos.isEmpty()) Text("No todos yet")

        LazyColumn {
            items(viewModel.todos, key = { it.id }) { todo ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = todo.done, onCheckedChange = { viewModel.toggle(todo) })
                    Column(Modifier.weight(1f)) {
                        Text(
                            todo.title,
                            style = MaterialTheme.typography.titleMedium,
                            textDecoration = if (todo.done) TextDecoration.LineThrough else null,
                        )
                        Text(todo.desc)
                    }
                    TextButton(onClick = {
                        editingId = todo.id
                        title = todo.title
                        desc = todo.desc
                    }) { Text("Edit") }
                    TextButton(onClick = {
                        if (editingId == todo.id) clearForm()
                        viewModel.delete(todo)
                    }) { Text("Delete") }
                }
            }
        }
    }
}
