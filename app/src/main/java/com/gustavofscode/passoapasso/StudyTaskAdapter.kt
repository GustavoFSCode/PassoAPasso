package com.gustavofscode.passoapasso

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView

import com.gustavofscode.passoapasso.data.local.Task
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter

class StudyTaskAdapter(
    private val onCompletionChanged: (Long, Boolean) -> Unit,
    private val onDelete: (Long) -> Unit,
    private val onStartFocus: (Task) -> Unit,
) : ListAdapter<Task, StudyTaskAdapter.TaskViewHolder>(object : DiffUtil.ItemCallback<Task>() {
    override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id
    override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
}) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder =
        TaskViewHolder(LayoutInflater.from(parent.context).inflate(R.layout.item_study_task, parent, false))

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = getItem(position)
        holder.bind(task)
        holder.checkbox.setOnCheckedChangeListener { _, checked ->
            holder.showCompletion(checked)
            onCompletionChanged(task.id, checked)
        }
        holder.delete.setOnClickListener { onDelete(task.id) }
        holder.focus.setOnClickListener { onStartFocus(task) }
    }

    class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val card: View = view.findViewById(R.id.task_card)
        val checkbox: CheckBox = view.findViewById(R.id.task_checkbox)
        val delete: View = view.findViewById(R.id.delete_task)
        val focus: View = view.findViewById(R.id.start_focus)
        private val title: TextView = view.findViewById(R.id.task_title)
        private val badge: View = view.findViewById(R.id.completed_badge)

        fun bind(task: Task) {
            checkbox.setOnCheckedChangeListener(null)
            checkbox.isChecked = task.isCompleted
            checkbox.contentDescription = task.title
            delete.contentDescription = itemView.context.getString(R.string.delete_task, task.title)
            title.text = task.title
            showCompletion(task.isCompleted)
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
