package com.gustavofscode.passoapasso

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TaskListActivity : AppCompatActivity() {
    private val tasks = mutableListOf<StudyTask>()
    private lateinit var taskAdapter: StudyTaskAdapter
    private lateinit var progressHeader: View

    private val focusSession = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val taskId = result.data?.getIntExtra(FocusSession.TASK_ID, -1)
            val position = tasks.indexOfFirst { it.id == taskId }
            if (position >= 0) {
                tasks[position].completed = true
                taskAdapter.notifyItemChanged(position)
                updateProgress()
            }
        }
    }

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
        val completedIds = savedInstanceState?.getIntArray(COMPLETED_TASK_IDS) ?: intArrayOf(1)
        tasks.addAll(
            listOf(
                StudyTask(1, getString(R.string.example_history), 1 in completedIds),
                StudyTask(2, getString(R.string.example_calculus), 2 in completedIds),
                StudyTask(3, getString(R.string.example_biology), 3 in completedIds),
            )
        )
        taskAdapter = StudyTaskAdapter(tasks, ::updateProgress) { task ->
            focusSession.launch(FocusSession.pomodoroIntent(this, task.id, task.title))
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
        updateProgress()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putIntArray(COMPLETED_TASK_IDS, tasks.filter { it.completed }.map { it.id }.toIntArray())
    }

    private fun updateProgress() {
        val completed = tasks.count { it.completed }
        progressHeader.findViewById<TextView>(R.id.task_progress_label).text =
            resources.getQuantityString(R.plurals.task_progress, tasks.size, completed, tasks.size)
        progressHeader.findViewById<ProgressBar>(R.id.task_progress).apply {
            max = tasks.size
            progress = completed
        }
    }

    private companion object {
        const val COMPLETED_TASK_IDS = "completed_task_ids"
    }
}
