package com.gustavofscode.passoapasso

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

class SessionSummaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_session_summary)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.screen_root)) { view, insets ->
            val safeArea = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.updatePadding(left = safeArea.left, top = safeArea.top, right = safeArea.right, bottom = safeArea.bottom)
            insets
        }

        val taskId = intent.getIntExtra(FocusSession.TASK_ID, -1)
        val title = intent.getStringExtra(FocusSession.TASK_TITLE) ?: getString(R.string.example_calculus)
        val minutes = intent.getIntExtra(FocusSession.FOCUS_MINUTES, FocusSession.DEFAULT_FOCUS_MINUTES)
        findViewById<TextView>(R.id.summary_task_title).text = title
        findViewById<TextView>(R.id.focus_duration).text = getString(R.string.focus_duration, minutes)
        setResult(RESULT_OK, Intent().putExtra(FocusSession.TASK_ID, taskId))

        findViewById<Button>(R.id.new_session).setOnClickListener {
            startActivity(FocusSession.pomodoroIntent(this, taskId, title))
            finish()
        }
        findViewById<Button>(R.id.back_button).setOnClickListener { finish() }
    }
}
