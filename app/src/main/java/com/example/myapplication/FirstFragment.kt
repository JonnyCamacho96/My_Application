package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.fragment.app.Fragment

class FirstFragment : Fragment(R.layout.fragment_first) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Referencias a los elementos del XML
        val editText = view.findViewById<EditText>(R.id.editTextNombre)
        val button = view.findViewById<Button>(R.id.botonEnviar)
        val textView = view.findViewById<TextView>(R.id.textViewResultado)

        // Acción al hacer clic en el botón
        button.setOnClickListener {
            val nombre = editText.text.toString()
            textView.text = "¡Hola, $nombre!"
        }
    }
}
