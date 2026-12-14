package com.example.pisochollo.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.pisochollo.databinding.ItemPisoBinding
import com.example.pisochollo.models.Piso

class ViewHPiso(
    view: View,
    private val deleteOnClick: (Int) -> Unit,
    private val updateOnClick: (Int) -> Unit
) : RecyclerView.ViewHolder(view) {

    private val binding = ItemPisoBinding.bind(view)

    fun renderize(piso: Piso) {
        binding.tvBarrioCiudad.text = piso.barrioCiudad
        binding.tvPrecio.text = piso.precio
        binding.tvM2.text = piso.m2
        binding.tvPlanta.text = piso.planta

        Glide
            .with(itemView.context)
            .load(piso.imagen)
            .centerCrop()
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(binding.ivPiso)

        setOnClickListener()
    }

    private fun setOnClickListener() {
        binding.btnEdit.setOnClickListener {
            val pos = bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                updateOnClick(pos)
            }
        }
        binding.btnDelete.setOnClickListener {
            val pos = bindingAdapterPosition
            if (pos != RecyclerView.NO_POSITION) {
                deleteOnClick(pos)
            }
        }
    }
}
