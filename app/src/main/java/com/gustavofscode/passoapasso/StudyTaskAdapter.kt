package com.gustavofscode.passoapasso

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView

class StudyTaskAdapter(
    private val tasks: List<StudyTask>,
    private val onCompletionChanged: () -> Unit,
    private val onStartFocus: (StudyTask) -> Unit,
) : RecyclerView.Adapter<StudyTaskAdapter.TaskViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder =
        TaskViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_study_task, parent, false))

    override fun getItemCount(): Int = tasks.size

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]
        holder.bind(task)
        holder.checkbox.setOnCheckedChangeListener { _, checked ->
            task.completed = checked
            holder.showCompletion(checked)
            onCompletionChanged()
        }
        holder.focus.setOnClickListener { onStartFocus(task) }
    }

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val card: View = view.findViewById(R.id.task_card)
        val checkbox: CheckBox = view.findViewById(R.id.task_checkbox)
        val focus: View = view.findViewById(R.id.start_focus)
        private val title: TextView = view.findViewById(R.id.task_title)
        private val badge: View = view.findViewById(R.id.completed_badge)

        fun bind(task: StudyTask) {
            checkbox.setOnCheckedChangeListener(null)
            checkbox.isChecked = task.completed
            checkbox.contentDescription = task.title
            title.text = task.title
            showCompletion(task.completed)
        }

        fun showCompletion(completed: Boolean) {
            title.paint.isStrikeThruText = completed
            title.invalidate()
            card.setBackgroundResource(if (completed) R.drawable.study_tinted_card else R.drawable.study_card)
            focus.isVisible = !completed
            badge.isVisible = completed
        }
    }
}
