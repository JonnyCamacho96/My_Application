package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EquipoAdapter(private val lista: List<Equipo>) :
    RecyclerView.Adapter<EquipoAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvCliente: TextView = itemView.findViewById(R.id.tvCliente)
        val tvSerie: TextView = itemView.findViewById(R.id.tvSerie)
        val tvEstado: TextView = itemView.findViewById(R.id.tvEstado)
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_equipo, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val equipo = lista[position]

        holder.tvCliente.text = equipo.cliente ?: "Sin cliente"
        holder.tvSerie.text = equipo.numero_de_serie ?: "Sin serie"
        holder.tvEstado.text = equipo.estado ?: "Sin estado"
        holder.tvFecha.text = equipo.fecha_envio ?: "Sin fecha"
    }
}
