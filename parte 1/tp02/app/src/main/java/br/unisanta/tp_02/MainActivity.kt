package br.unisanta.tp_02

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.tp_02.Model.Livro
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtNomeLivro = findViewById<EditText>(R.id.nome_livro)
        val edtAutorLivro = findViewById<EditText>(R.id.autor_livro)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val fabMostra = findViewById<FloatingActionButton>(R.id.btn_mostra)
        var livro = Livro("","")

        btnCadastrar.setOnClickListener {
            val nome = edtNomeLivro.text.toString()
            val autor = edtAutorLivro.text.toString()
            livro = Livro(nome, autor)

            val builder = AlertDialog.Builder(this)
            builder.setTitle("Sucesso ao cadastrar livro")
            builder.setMessage("Cadastro finalizado")
            val dialog = builder.create()
            dialog.show()
            edtNomeLivro.text.clear()
            edtAutorLivro.text.clear()
        }
            fabMostra.setOnClickListener {
                val intent =   Intent(this, LivroActivity::class.java)
                intent.putExtra("livro", livro.toString())
                startActivity(intent)
            }
    }
}