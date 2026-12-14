
package com.example.todolist.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.todolist.data.entity.Task
import kotlinx.coroutines.flow.Flow

/**
 * DAO для выполнения операций с задачами в базе данных.
 */
@Dao
interface TaskDao {

    /**
     * Добавить новую задачу.
     *
     * @param task задача для добавления.
     * @return идентификатор добавленной задачи.
     */
    @Insert
    suspend fun insert(task: Task): Long

    /**
     * Обновить существующую задачу.
     *
     * @param task задача с обновлёнными данными.
     */
    @Update
    suspend fun update(task: Task)

    /**
     * Удалить задачу.
     *
     * @param task задача для удаления.
     */
    @Delete
    suspend fun delete(task: Task)

    /**
     * Получить все задачи, отсортированные по дате создания.
     *
     * @return поток списка задач.
     */
    @Query("SELECT * FROM tasks ORDER BY createdAt DESC")
    fun getAllTasks(): Flow<List<Task>>

    /**
     * Получить задачи по статусу выполнения.
     *
     * @param isCompleted статус выполнения.
     * @return поток задач с указанным статусом.
     */
    @Query("SELECT * FROM tasks WHERE isCompleted = :isCompleted")
    fun getTasksByStatus(isCompleted: Boolean): Flow<List<Task>>
}
