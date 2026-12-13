package com.gustavofscode.passoapasso.ui.tasks

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.gustavofscode.passoapasso.data.local.AppDatabase
import kotlinx.coroutines.launch

class TaskViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).taskDao()
    val tasks = dao.observeAll()

    fun setCompleted(id: Long, completed: Boolean) {
        viewModelScope.launch { dao.setCompleted(id, completed) }
    }

    fun delete(id: Long) {
        viewModelScope.launch { dao.delete(id) }
    }
}
