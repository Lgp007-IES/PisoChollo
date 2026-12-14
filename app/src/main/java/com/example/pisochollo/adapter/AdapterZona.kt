package com.example.pisochollo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pisochollo.R
import com.example.pisochollo.models.ZonaDestacada

class AdapterZona(
    private val listZonas: List<ZonaDestacada>
) : RecyclerView.Adapter<ViewHZona>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHZona {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHZona(layoutInflater.inflate(R.layout.item_zona, parent, false))
    }

    override fun onBindViewHolder(holder: ViewHZona, position: Int) {
        holder.renderize(listZonas[position])
    }

    override fun getItemCount(): Int = listZonas.size
}
