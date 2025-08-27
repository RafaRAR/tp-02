package br.unisanta.appduastelas

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var editTextNomeAluno: EditText
    private lateinit var buttonProximo: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        editTextNomeAluno = findViewById<EditText>(R.id.editTextNomeAluno)
        buttonProximo = findViewById<Button>(R.id.buttonProximo)


        buttonProximo.setOnClickListener {
            val nomeAluno = editTextNomeAluno.text.toString().trim()

            if (nomeAluno.isNotEmpty()) {
                editTextNomeAluno.text.clear()
                abrirSegundaTela(nomeAluno)
            } else {

                Toast.makeText(this, "Por favor, digite o nome do aluno.", Toast.LENGTH_SHORT).show()

            }

        }
    }

    private fun abrirSegundaTela(nomeAluno: String) {

        val intent = Intent(this, SegundaActivity::class.java)


        intent.putExtra("NOME_ALUNO", nomeAluno)


        startActivity(intent)
    }
}