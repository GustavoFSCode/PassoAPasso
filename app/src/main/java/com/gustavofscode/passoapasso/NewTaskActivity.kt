package com.gustavofscode.passoapasso

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

import androidx.lifecycle.lifecycleScope
import com.gustavofscode.passoapasso.data.local.AppDatabase
import kotlinx.coroutines.launch
import com.gustavofscode.passoapasso.data.local.Task

class NewTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_task)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.screen_root)) { view, insets ->
            val safeArea = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.updatePadding(left = safeArea.left, top = safeArea.top, right = safeArea.right, bottom = safeArea.bottom)
            insets
        }

        findViewById<Toolbar>(R.id.toolbar).setNavigationOnClickListener { finish() }
        val input = findViewById<EditText>(R.id.task_input)
        findViewById<Button>(R.id.save_task).setOnClickListener {
            val title = input.text.toString().trim()
            if (title.isEmpty()) {
                input.error = getString(R.string.missing_title)
                input.requestFocus()
                return@setOnClickListener
            }
            it.isEnabled = false
            lifecycleScope.launch {
                AppDatabase.getInstance(applicationContext).taskDao().insert(Task(title))
                Toast.makeText(applicationContext, R.string.task_saved, Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}
