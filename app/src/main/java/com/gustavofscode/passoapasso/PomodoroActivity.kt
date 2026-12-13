package com.gustavofscode.passoapasso

import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.widget.Button
import android.widget.TextView
import android.widget.ProgressBar
import androidx.appcompat.widget.Toolbar
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.lifecycle.lifecycleScope
import com.gustavofscode.passoapasso.data.local.AppDatabase
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

class PomodoroActivity : AppCompatActivity() {
    private var accumulated = 0L
    private var startedAt = -1L
    private val running get() = startedAt >= 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pomodoro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.screen_root)) { view, insets ->
            val safeArea = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.updatePadding(left = safeArea.left, top = safeArea.top, right = safeArea.right, bottom = safeArea.bottom)
            insets
        }

        accumulated = savedInstanceState?.getLong("elapsed") ?: 0L
        startedAt = savedInstanceState?.getLong("started") ?: -1L
        findViewById<Toolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        findViewById<TextView>(R.id.topic).text = intent.getStringExtra(FocusSession.TASK_TITLE)
        findViewById<Button>(R.id.start_timer).setOnClickListener { start() }
        findViewById<Button>(R.id.resume_timer).setOnClickListener { start() }
        findViewById<Button>(R.id.pause_timer).setOnClickListener {
            accumulated = elapsed()
            startedAt = -1L
            render()
        }
        findViewById<Button>(R.id.finish_session).setOnClickListener {
            it.isEnabled = false
            val time = elapsed()
            lifecycleScope.launch {
                val id = intent.getLongExtra(FocusSession.TASK_ID, -1L)
                AppDatabase.getInstance(applicationContext).taskDao().setCompleted(id, true)
                complete(time)
            }
        }
        render()
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                while (true) {
                    if (running) render()
                    delay(1000 - elapsed() % 1000)
                }
            }
        }
    }

    private fun start() {
        if (!running) startedAt = SystemClock.elapsedRealtime()
        render()
    }

    private fun elapsed() = accumulated + if (running) SystemClock.elapsedRealtime() - startedAt else 0L

    private fun render() {
        val time = elapsed()
        val timer = PomodoroTime(time)
        val focus = timer.inFocus
        val seconds = timer.secondsLeft
        findViewById<TextView>(R.id.time_left).text =
            String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60)
        findViewById<ProgressBar>(R.id.ring).progress = timer.progress
        findViewById<TextView>(R.id.phase).setText(if (focus) R.string.focus_mode else R.string.break_mode)
        highlight(R.id.focus_label, focus)
        highlight(R.id.break_label, !focus)
        findViewById<Button>(R.id.start_timer).isEnabled = !running && time == 0L
        findViewById<Button>(R.id.pause_timer).isEnabled = running
        findViewById<Button>(R.id.resume_timer).isEnabled = !running && time > 0
    }

    private fun highlight(id: Int, active: Boolean) {
        findViewById<TextView>(id).apply {
            setBackgroundResource(if (active) R.drawable.study_blue_pill else 0)
            setTextColor(ContextCompat.getColor(context, if (active) R.color.study_white else R.color.study_secondary))
        }
    }

    private fun complete(time: Long) {
        startActivity(
            Intent(this, SessionSummaryActivity::class.java)
                .putExtras(intent)
                .putExtra(FocusSession.FOCUS_MINUTES, PomodoroTime(time).focusMinutes)
        )
        finish()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putLong("elapsed", accumulated)
        outState.putLong("started", startedAt)
    }
}
