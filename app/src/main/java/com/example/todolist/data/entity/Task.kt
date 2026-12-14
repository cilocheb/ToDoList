package com.example.todolist.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Сущность задачи для хранения в локальной базе данных Room.
 *
 * @property id уникальный идентификатор задачи.
 * @property title название задачи.
 * @property isCompleted состояние выполнения задачи.
 * @property createdAt время создания задачи в миллисекундах.
 */
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val title: String,

    val isCompleted: Boolean = false,

    val createdAt: Long = System.currentTimeMillis()
)
