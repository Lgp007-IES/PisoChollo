package com.example.pisochollo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.pisochollo.R
import com.example.pisochollo.models.Piso

class AdapterPiso(
    var listPisos: MutableList<Piso>,
    private val deleteOnClick: (Int) -> Unit,
    private val updateOnClick: (Int) -> Unit
) : RecyclerView.Adapter<ViewHPiso>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHPiso {
        val layoutInflater = LayoutInflater.from(parent.context)
        return ViewHPiso(
            layoutInflater.inflate(R.layout.item_piso, parent, false),
            deleteOnClick,
            updateOnClick
        )
    }

    override fun onBindViewHolder(holder: ViewHPiso, position: Int) {
        holder.renderize(listPisos[position])
    }

    override fun getItemCount(): Int = listPisos.size
}
