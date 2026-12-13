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
            saveTask(title)
            input.text.clear()
        }
    }

    private fun saveTask(titulo: String) {
        // Acessa o armazenamento local
        val preferencias = getSharedPreferences(
            "PassoAPasso",
            MODE_PRIVATE
        )

        // Recupera as tarefas já cadastradas
        val tarefasSalvas = preferencias.getString(
            "tarefas_pendentes",
            ""
        ) ?: ""

        // Adiciona a nova tarefa
        val novasTarefas = if (tarefasSalvas.isEmpty()) {
            titulo
        } else {
            "$tarefasSalvas\n$titulo"
        }

        // Salva as tarefas
        preferencias.edit()
            .putString("tarefas_pendentes", novasTarefas)
            .apply()

        // Informa que deu certo
        Toast.makeText(
            this,
            R.string.task_saved,
            Toast.LENGTH_SHORT
        ).show()
    }
}
