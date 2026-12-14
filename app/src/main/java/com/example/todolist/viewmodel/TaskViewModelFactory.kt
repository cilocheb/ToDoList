package com.example.todolist.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.todolist.data.TaskRepository

/**
 * Фабрика для создания TaskViewModel с передачей репозитория.
 *
 * @param repository Репозиторий задач.
 */
class TaskViewModelFactory(
    private val repository: TaskRepository
) : ViewModelProvider.Factory {

    /**
     * Создаёт экземпляр ViewModel.
     *
     * @param modelClass Класс создаваемой ViewModel.
     * @return Созданная ViewModel.
     */
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {
        if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TaskViewModel(repository) as T
        }

        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
