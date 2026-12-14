
package com.example.todolist.data

import com.example.todolist.data.entity.Task
import kotlinx.coroutines.flow.Flow

/**
 * Репозиторий для работы с задачами.
 * Инкапсулирует доступ к локальной базе данных.
 *
 * @param taskDao DAO для выполнения операций с задачами.
 */
class TaskRepository(
    private val taskDao: TaskDao
) {

    /**
     * Получить все задачи из базы данных в виде потока.
     *
     * @return Поток со списком задач.
     */
    fun getAllTasks(): Flow<List<Task>> {
        return taskDao.getAllTasks()
    }

    /**
     * Добавить новую задачу.
     *
     * @param task Задача для добавления.
     */
    suspend fun insertTask(task: Task) {
        taskDao.insert(task)
    }

    /**
     * Обновить существующую задачу.
     *
     * @param task Задача с обновлёнными данными.
     */
    suspend fun updateTask(task: Task) {
        taskDao.update(task)
    }

    /**
     * Удалить задачу.
     *
     * @param task Задача для удаления.
     */
    suspend fun deleteTask(task: Task) {
        taskDao.delete(task)
    }

    /**
     * Переключить статус выполнения задачи.
     *
     * @param task Задача, статус которой необходимо изменить.
     */
    suspend fun toggleTaskCompletion(task: Task) {
        val updatedTask = task.copy(
            isCompleted = !task.isCompleted
        )
        updateTask(updatedTask)
    }
}
