package com.yael.navegacionfragmentosapp

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListaFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: CustomAdapter
    private var dataList = mutableListOf<ListaItem>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_lista, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Cargar los datos
        cargarDatosDeEjemplo()

        // Encontrar el RecyclerView
        recyclerView = view.findViewById(R.id.recycler_view_lista)

        // Crear y asignar el adaptador
        adapter = CustomAdapter(dataList)
        recyclerView.adapter = adapter

        // Asignar el LayoutManager
        recyclerView.layoutManager = LinearLayoutManager(context)
    }

    private fun cargarDatosDeEjemplo() {
        dataList.add(ListaItem("Inicio", R.drawable.home))
        dataList.add(ListaItem("Galeria", R.drawable.galery))
        dataList.add(ListaItem("Lista", R.drawable.list))
        dataList.add(ListaItem("Cuenta", R.drawable.usuario))
        dataList.add(ListaItem("Ajustes", R.drawable.ajustes))
        dataList.add(ListaItem("Acerca de", R.drawable.acerca))
    }
}