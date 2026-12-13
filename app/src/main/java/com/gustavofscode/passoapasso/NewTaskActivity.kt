package com.gustavofscode.passoapasso

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NewTaskActivity : AppCompatActivity() {

    private lateinit var edtTituloTarefa: EditText
    private lateinit var btnSalvar: Button
    private lateinit var btnVoltar: TextView
    private lateinit var txtMensagem: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_new_task)

        // Localizando os elementos da tela
        edtTituloTarefa = findViewById(R.id.edtTituloTarefa)
        btnSalvar = findViewById(R.id.btnSalvar)
        btnVoltar = findViewById(R.id.btnVoltar)
        txtMensagem = findViewById(R.id.txtMensagem)

        // Ação do botão voltar
        btnVoltar.setOnClickListener {
            finish()
        }

        // Ação do botão salvar
        btnSalvar.setOnClickListener {
            salvarTarefa()
        }
    }

    private fun salvarTarefa() {

        // Captura o texto digitado
        val titulo = edtTituloTarefa.text.toString().trim()

        // Verifica se o campo está vazio
        if (titulo.isEmpty()) {

            edtTituloTarefa.error =
                "Digite um título para a tarefa."

            edtTituloTarefa.requestFocus()

            return
        }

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
            "Tarefa salva com sucesso!",
            Toast.LENGTH_SHORT
        ).show()

        // Limpa o campo após salvar
        edtTituloTarefa.text.clear()
    }
}
