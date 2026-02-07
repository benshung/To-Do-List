package com.example.to_dolist.ToDo

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp


@Composable
fun ToDoList(viewModel: ToDoViewModel) {
    val toDoList = viewModel.toDoList
    Column {
        AddToDoInput(viewModel)
        LazyColumn {
            items(toDoList) { toDo ->
                ToDoItem(toDo = toDo, onCheckChanged = { viewModel.toggleToDoCompletion(toDo) }, onDelete = { viewModel.removeToDo(toDo) })
            }
        }
    }
}

@Composable
fun ToDoItem(toDo: ToDo, onCheckChanged: (ToDo) -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onCheckChanged(toDo) },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = toDo.isDone,
            onCheckedChange = { onCheckChanged(toDo) }
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = toDo.task,
            style = MaterialTheme.typography.bodyMedium,
            color = if (toDo.isDone) Color.Gray else Color.Black
        )
        IconButton(onClick = { onDelete() }) {
            Icon(Icons.Filled.Delete, contentDescription = "Delete Task")
        }
    }
}

@Composable
fun AddToDoInput(viewModel: ToDoViewModel) {
    var task by remember { mutableStateOf("") }

    Row(
        modifier = Modifier.padding(20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = task,
            onValueChange = { task = it },
            label = { "Add a task" },
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = {
            if (task.isNotEmpty()) {
                viewModel.addToDo(task)
                task = "" // Reset input field
            }
        }) {
            Icon(Icons.Filled.Add, contentDescription = "Add Task")
        }
    }
}