
package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// 1. Data class
data class Todo(
    val id: Int,
    val text: String,
    val done: Boolean
)

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val input: String = ""
)

// 2. ViewModel
class TodoViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())

    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    fun onInputChange(text: String) {
        _uiState.update { state ->
            state.copy(input = text)
        }
    }

    fun addTodo() {
        _uiState.update { state ->
            if (state.input.isBlank()) {
                state
            } else {
                state.copy(
                    todos = state.todos + Todo(
                        id = state.todos.size,
                        text = state.input.trim(),
                        done = false
                    ),
                    input = ""
                )
            }
        }
    }

    fun toggleTodo(id: Int) {
        _uiState.update { state ->
            state.copy(
                todos = state.todos.map { todo ->
                    if (todo.id == id) {
                        todo.copy(done = !todo.done)
                    } else {
                        todo
                    }
                }
            )
        }
    }
}

// 3. Compose UI
@Composable
fun Handson3Screen(
    viewModel: TodoViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Latihan 3: Todo App dengan ViewModel")

        OutlinedTextField(
            value = uiState.input,
            onValueChange = { text ->
                viewModel.onInputChange(text)
            },
            label = { Text("Todo baru") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = { viewModel.addTodo() }
        ) {
            Text("Tambah")
        }

        Text("Jumlah tugas: ${uiState.todos.size}")

//        Column {
//            uiState.todos.forEach { todo ->
//                Text(text = todo.text)
//            }
//        }
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            items(
                items = uiState.todos,
                key = { todo -> todo.id }
            ) { todo ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = todo.done,
                        onCheckedChange = {
                            viewModel.toggleTodo(todo.id)
                        }
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = todo.text,
                        textDecoration = if (todo.done) {
                            TextDecoration.LineThrough
                        } else {
                            null
                        }
                    )
                }
            }
        }
    }
}
