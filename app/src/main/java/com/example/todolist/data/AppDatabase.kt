
package com.example.todolist.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.todolist.data.entity.Task

/**
 * Класс локальной базы данных приложения.
 *
 * Связывает сущность Task с DAO и предоставляет
 * единую точку доступа к базе данных Room.
 */
@Database(
    entities = [Task::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    /**
     * Предоставляет DAO для выполнения операций с задачами.
     */
    abstract fun taskDao(): TaskDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Получить единственный экземпляр базы данных.
         *
         * @param context Контекст приложения.
         * @return Экземпляр AppDatabase.
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "task_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}
