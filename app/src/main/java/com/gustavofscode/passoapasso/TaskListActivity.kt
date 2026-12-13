package com.gustavofscode.passoapasso

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.gustavofscode.passoapasso.data.local.Task
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.activity.viewModels
import com.gustavofscode.passoapasso.ui.tasks.TaskViewModel
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TaskListActivity : AppCompatActivity() {
    private val model by viewModels<TaskViewModel>()
    private lateinit var progressHeader: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_list)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.screen_root)) { view, insets ->
            val safeArea = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.updatePadding(left = safeArea.left, top = safeArea.top, right = safeArea.right, bottom = safeArea.bottom)
            insets
        }

        findViewById<Button>(R.id.new_task).setOnClickListener {
            startActivity(Intent(this, NewTaskActivity::class.java))
        }
        val taskAdapter = StudyTaskAdapter(model::setCompleted, model::delete) { task ->
            startActivity(FocusSession.pomodoroIntent(this, task.id, task.title))
        }
        findViewById<RecyclerView>(R.id.task_recycler).apply {
            layoutManager = LinearLayoutManager(this@TaskListActivity)
            progressHeader = layoutInflater.inflate(R.layout.item_task_progress, this, false)
            val progressAdapter = object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                override fun getItemCount() = 1

                override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
                    object : RecyclerView.ViewHolder(progressHeader) {}

                override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) = Unit
            }
            adapter = ConcatAdapter(progressAdapter, taskAdapter)
        }
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                model.tasks.collect { tasks ->
                    taskAdapter.submitList(tasks)
                    updateProgress(tasks)
                }
            }
        }
    }

    private fun updateProgress(tasks: List<Task>) {
        val completed = tasks.count { it.isCompleted }
        progressHeader.findViewById<TextView>(R.id.task_progress_label).text =
            resources.getQuantityString(R.plurals.task_progress, tasks.size, completed, tasks.size)
        progressHeader.findViewById<ProgressBar>(R.id.task_progress).apply {
            max = tasks.size
            progress = completed
        }
    }
}
