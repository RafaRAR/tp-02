package br.unisanta.appduastelas

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle

import android.widget.*
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.util.Random

class SegundaActivity : AppCompatActivity() {

    private lateinit var textViewNomeAluno: TextView
    private lateinit var textViewMatricula: TextView
    private lateinit var buttonGerarMatricula: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_aluno)

        textViewNomeAluno = findViewById(R.id.textViewNomeAluno)
        textViewMatricula = findViewById(R.id.textViewMatricula)
        buttonGerarMatricula = findViewById(R.id.buttonGerarMatricula)

        val fabVolta = findViewById<FloatingActionButton>(R.id.fab_volta)
        val nomeAluno = intent.getStringExtra("NOME_ALUNO")
        textViewNomeAluno.text = nomeAluno ?: "Nome não informado"


        buttonGerarMatricula.setOnClickListener {
            val numeroMatricula = gerarNumeroMatriculaAleatorio()
            textViewMatricula.text = "Matrícula: $numeroMatricula"
        }

        fabVolta.setOnClickListener {
            finish()
        }


        }
    private fun gerarNumeroMatriculaAleatorio(): String {

        val random = Random()
        val numero = random.nextInt(900000) + 100000
        return numero.toString()
    }


}