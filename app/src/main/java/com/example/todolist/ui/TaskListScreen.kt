
package com.example.todolist.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.data.AppDatabase
import com.example.todolist.data.TaskRepository
import com.example.todolist.ui.components.TaskItem
import com.example.todolist.viewmodel.TaskViewModel
import com.example.todolist.viewmodel.TaskViewModelFactory

/**
 * Экран со списком задач.
 *
 * Отображает задачи из базы данных Room и позволяет:
 * добавлять новые задачи, изменять их статус
 * и удалять существующие задачи.
 *
 * @param modifier Модификатор внешнего вида экрана.
 */
@Composable
fun TaskListScreen(modifier: Modifier = Modifier) {

    // Получаем контекст приложения.
    val context = LocalContext.current

    // Создаём или получаем единственный экземпляр базы данных.
    val database = remember(context) {
        AppDatabase.getInstance(context)
    }

    // Создаём репозиторий для работы с задачами.
    val repository = remember(database) {
        TaskRepository(database.taskDao())
    }

    // Создаём фабрику ViewModel.
    val factory = remember(repository) {
        TaskViewModelFactory(repository)
    }

    // Получаем ViewModel.
    val taskViewModel: TaskViewModel = viewModel(
        factory = factory
    )

    // Подписываемся на изменения списка задач.
    val tasks by taskViewModel.tasks.collectAsState()

    // Состояние диалогового окна.
    var showDialog by remember {
        mutableStateOf(false)
    }

    // Название новой задачи.
    var newTaskTitle by remember {
        mutableStateOf("")
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showDialog = true
                }
            ) {
                Text("+")
            }
        }
    ) { paddingValues ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Список задач",
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (tasks.isEmpty()) {

                Text(
                    text = "Список задач пуст",
                    modifier = Modifier.padding(top = 24.dp)
                )

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(
                        items = tasks,
                        key = { task -> task.id }
                    ) { task ->

                        TaskItem(
                            task = task,

                            // Изменение статуса выполнения.
                            onToggle = {
                                taskViewModel.toggleTaskCompletion(task)
                            },

                            // Удаление задачи.
                            onDelete = {
                                taskViewModel.deleteTask(task)
                            }
                        )
                    }
                }
            }
        }
    }

    // Диалог добавления новой задачи.
    if (showDialog) {

        AlertDialog(
            onDismissRequest = {
                showDialog = false
            },

            title = {
                Text("Новая задача")
            },

            text = {
                OutlinedTextField(
                    value = newTaskTitle,
                    onValueChange = {
                        newTaskTitle = it
                    },
                    label = {
                        Text("Название задачи")
                    },
                    singleLine = true
                )
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        if (newTaskTitle.isNotBlank()) {
                            taskViewModel.addTask(newTaskTitle)
                            newTaskTitle = ""
                            showDialog = false
                        }
                    }
                ) {
                    Text("Добавить")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        showDialog = false
                    }
                ) {
                    Text("Отмена")
                }
            }
        )
    }
}
