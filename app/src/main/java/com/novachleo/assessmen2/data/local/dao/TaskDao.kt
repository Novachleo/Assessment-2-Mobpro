package com.novachleo.assessmen2.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.novachleo.assessmen2.data.local.entity.DeletedTask
import com.novachleo.assessmen2.data.local.entity.Task

@Dao
interface TaskDao {
    @Insert
    suspend fun insertTask(task: Task)
    @Update
    suspend fun updateTask(task: Task)
    @Delete
    suspend fun deleteTask(task: Task)
    @Query("SELECT * FROM task_table ORDER BY id DESC")
    fun getAllTasks(): LiveData<List<Task>>
    @Insert
    suspend fun insertDeletedTask(task: DeletedTask)
    @Query("SELECT * FROM deleted_task_table ORDER BY id DESC")
    fun getDeletedTasks(): LiveData<List<DeletedTask>>
    @Delete
    suspend fun deleteDeletedTask(task: DeletedTask)
    @Query("SELECT * FROM task_table WHERE id = :id")
    suspend fun getTaskById(id: Long): Task
}