package com.example.catalogoanimales

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Pantalla principal del catálogo digital de especies animales
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Se carga el diseño creado en activity_main.xml
        setContentView(R.layout.activity_main)
    }
}