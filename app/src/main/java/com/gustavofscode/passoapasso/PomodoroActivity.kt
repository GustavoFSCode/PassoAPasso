package com.gustavofscode.passoapasso

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding

class PomodoroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pomodoro)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.screen_root)) { view, insets ->
            val safeArea = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            view.updatePadding(left = safeArea.left, top = safeArea.top, right = safeArea.right, bottom = safeArea.bottom)
            insets
        }

        findViewById<Button>(R.id.preview_summary).setOnClickListener {
            // The preview uses the same extras and result as the future timer.
            startActivity(
                Intent(this, SessionSummaryActivity::class.java)
                    .putExtras(intent)
                    .addFlags(Intent.FLAG_ACTIVITY_FORWARD_RESULT)
            )
            finish()
        }
        findViewById<Button>(R.id.back_button).setOnClickListener { finish() }
    }
}
