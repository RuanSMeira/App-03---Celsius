package com.example.app03celsius

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val txtGraus = findViewById<EditText>(R.id.txtGraus)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val btnConverter = findViewById<Button>(R.id.btnConverter)

        btnConverter.setOnClickListener {
            if (txtGraus.text.isEmpty()){
                txtGraus.error = "Digite um valor válido"
            } else{
                val graus = txtGraus.text.toString().toDouble()
                val fahrenheit:Double
                fahrenheit = (9* graus + 160) /5
                val kelvin:Double = graus + 273.15
                txtResultado.text = "$graus Graus Celsius equivale a \n$fahrenheit Graus Fahrenheit e igual a \n$kelvin Graus Kelvin"
                txtGraus.text.clear()
            }
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}