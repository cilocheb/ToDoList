package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolist.data.TaskRepository
import com.example.todolist.data.entity.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel для экрана списка задач.
 *
 * Обеспечивает взаимодействие интерфейса
 * с репозиторием и локальной базой данных.
 *
 * @param repository Репозиторий для доступа к данным.
 */
class TaskViewModel(
    private val repository: TaskRepository
) : ViewModel() {

    // Внутреннее изменяемое состояние списка задач.
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())

    /**
     * Список задач, доступный для наблюдения из интерфейса.
     */
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    init {
        loadTasks()
    }

    /**
     * Загружает задачи и подписывается на изменения базы данных.
     */
    fun loadTasks() {
        viewModelScope.launch {
            repository.getAllTasks().collect { tasks ->
                _tasks.value = tasks
            }
        }
    }

    /**
     * Добавляет новую задачу.
     *
     * @param title Название новой задачи.
     */
    fun addTask(title: String) {
        if (title.isBlank()) return

        viewModelScope.launch {
            val task = Task(title = title.trim())
            repository.insertTask(task)
        }
    }

    /**
     * Удаляет задачу из базы данных.
     *
     * @param task Задача для удаления.
     */
    fun deleteTask(task: Task) {
        viewModelScope.launch {
            repository.deleteTask(task)
        }
    }

    /**
     * Переключает статус выполнения задачи.
     *
     * @param task Задача для изменения.
     */
    fun toggleTaskCompletion(task: Task) {
        viewModelScope.launch {
            repository.toggleTaskCompletion(task)
        }
    }
}
