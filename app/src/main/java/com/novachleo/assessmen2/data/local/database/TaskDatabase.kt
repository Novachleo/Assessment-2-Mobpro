package com.novachleo.assessmen2.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.novachleo.assessmen2.data.local.dao.TaskDao
import com.novachleo.assessmen2.data.local.entity.DeletedTask
import com.novachleo.assessmen2.data.local.entity.Task

@Database(
    entities = [Task::class, DeletedTask::class],
    version = 1,
    exportSchema = false
)
abstract class TaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao

    companion object {

        @Volatile
        private var INSTANCE: TaskDatabase? = null

        fun getDatabase(context: Context): TaskDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TaskDatabase::class.java,
                    "task_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}