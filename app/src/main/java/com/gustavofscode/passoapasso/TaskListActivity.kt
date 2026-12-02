package com.gustavofscode.passoapasso

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

class TaskListActivity : AppCompatActivity() {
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
        findViewById<Button>(R.id.start_focus).setOnClickListener {
            startActivity(Intent(this, PomodoroActivity::class.java))
        }
    }
}
