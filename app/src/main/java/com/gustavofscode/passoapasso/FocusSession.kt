package com.gustavofscode.passoapasso

import android.content.Context
import android.content.Intent

object FocusSession {
    const val TASK_ID = "task_id"
    const val TASK_TITLE = "task_title"
    const val FOCUS_MINUTES = "focus_minutes"
    const val DEFAULT_FOCUS_MINUTES = 25

    fun pomodoroIntent(context: Context, taskId: Long, taskTitle: String): Intent =
        Intent(context, PomodoroActivity::class.java)
            .putExtra(TASK_ID, taskId)
            .putExtra(TASK_TITLE, taskTitle)
}
