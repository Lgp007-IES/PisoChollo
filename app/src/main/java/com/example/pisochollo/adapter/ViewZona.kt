package com.example.pisochollo.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.pisochollo.databinding.ItemZonaBinding
import com.example.pisochollo.models.ZonaDestacada

class ViewHZona(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemZonaBinding.bind(view)

    fun renderize(zona: ZonaDestacada) {
        binding.tvTituloZona.text = zona.titulo
        binding.tvPrecioZona.text = zona.precioMedio
        binding.ivIconoZona.setImageResource(zona.iconoResId)
    }
}
