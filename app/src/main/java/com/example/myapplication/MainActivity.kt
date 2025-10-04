package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var edtSerie: EditText
    private lateinit var btnConsultar: Button
    private lateinit var rvEquipos: RecyclerView

    // Datos simulados (hardcodeados)
    private val equipos = listOf(
        Equipo("18032MD-003", "DIEGO BLANCO - BOND ENERGY", "ENVIADO", "14/03/2024"),
        Equipo("18020060", "CARBONES ANDINOS", "EN_REVISION", ""),
        Equipo("23040022", "CARBONES COLOMBIANOS DEL CERREJON", "FABRICA", "")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtSerie = findViewById(R.id.edtSerie)
        btnConsultar = findViewById(R.id.btnConsultar)
        rvEquipos = findViewById(R.id.rvEquipos)

        rvEquipos.layoutManager = LinearLayoutManager(this)

        btnConsultar.setOnClickListener {
            val serieIngresada = edtSerie.text.toString().trim()

            if (serieIngresada.isEmpty()) {
                Toast.makeText(this, "Por favor ingrese un número de serie", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val filtrados = equipos.filter { it.numero_de_serie.equals(serieIngresada, ignoreCase = true) }

            if (filtrados.isEmpty()) {
                Toast.makeText(this, "Serie incorrecta o equipo no ha ingresado al laboratorio", Toast.LENGTH_LONG).show()
            }

            rvEquipos.adapter = EquipoAdapter(filtrados)
        }
    }
}
