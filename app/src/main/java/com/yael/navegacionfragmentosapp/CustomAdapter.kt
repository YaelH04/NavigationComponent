package com.yael.navegacionfragmentosapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CustomAdapter(private val items: List<ListaItem>) :
    RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    // Mantiene las referencias a las vistas (ImageView, TextView)
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val itemText: TextView = view.findViewById(R.id.item_text)
        val itemImage: ImageView = view.findViewById(R.id.item_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lista, parent, false)
        return ViewHolder(view)
    }

    // Conecta los datos (de la lista) con las vistas
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.itemText.text = item.texto
        holder.itemImage.setImageResource(item.imagenResId)
    }

    // 4. getItemCount: Devuelve el número total de elementos en la lista
    override fun getItemCount(): Int {
        return items.size
    }
}