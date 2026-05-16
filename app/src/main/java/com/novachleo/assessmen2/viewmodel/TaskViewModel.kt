package com.novachleo.assessmen2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.novachleo.assessmen2.data.local.database.TaskDatabase
import com.novachleo.assessmen2.data.local.entity.DeletedTask
import com.novachleo.assessmen2.data.local.entity.Task
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao =
        TaskDatabase.getDatabase(application).taskDao()
    val allTasks: LiveData<List<Task>> =
        dao.getAllTasks()
    val deletedTasks: LiveData<List<DeletedTask>> =
        dao.getDeletedTasks()

    suspend fun getTaskById(id: Long): Task {
        return dao.getTaskById(id)
    }
    fun insertTask(task: Task) {

        viewModelScope.launch {
            dao.insertTask(task)
        }
    }

    fun updateTask(task: Task) {

        viewModelScope.launch {
            dao.updateTask(task)
        }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch {
            dao.deleteTask(task)
            dao.insertDeletedTask(
                DeletedTask(
                    title = task.title,
                    description = task.description,
                    priority = task.priority
                )
            )
        }
    }

    fun restoreTask(task: DeletedTask) {

        viewModelScope.launch {

            dao.insertTask(
                Task(
                    title = task.title,
                    description = task.description,
                    priority = task.priority
                )
            )

            dao.deleteDeletedTask(task)
        }
    }
    fun toggleDone(task: Task) {

        viewModelScope.launch {

            dao.updateTask(
                task.copy(
                    isDone = !task.isDone
                )
            )
        }
    }
}