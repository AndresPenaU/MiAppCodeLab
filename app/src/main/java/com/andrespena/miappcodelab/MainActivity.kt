package com.andrespena.miappcodelab

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.andrespena.miappcodelab.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding: ActivityMainBinding = ActivityMainBinding.inflate(layoutInflater);
        setContentView(binding.root)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.tvHola.text = "Hola"
        binding.btnEnviar.setOnClickListener {
            val nombre = binding.etNombre.text.toString()
            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("NOMBRE", nombre)
                putExtra("EDAD", 25)
            }
            startActivity(intent)
        }
        binding.etNombre.hint = "Tu nombre"

    }

}