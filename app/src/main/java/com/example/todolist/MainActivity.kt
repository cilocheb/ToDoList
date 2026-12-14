package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.todolist.ui.TaskListScreen
import com.example.todolist.ui.theme.ToDoListTheme

/**
 * Главная Activity приложения.
 *
 * Запускает интерфейс списка задач.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ToDoListTheme {
                TaskListScreen()
            }
        }
    }
}
