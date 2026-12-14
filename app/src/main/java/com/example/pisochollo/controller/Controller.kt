package com.example.pisochollo.controller

import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.pisochollo.adapter.AdapterPiso
import com.example.pisochollo.dao.DaoPisos
import com.example.pisochollo.dialogues.DialogDeletePiso
import com.example.pisochollo.dialogues.DialogEditPiso
import com.example.pisochollo.dialogues.DialogNewPiso
import com.example.pisochollo.fragment.PisosFragment
import com.example.pisochollo.models.Piso

class Controller(private val fragment: PisosFragment) {

    lateinit var listPisos: MutableList<Piso>
    lateinit var adapterPiso: AdapterPiso
    private lateinit var layoutManager: LinearLayoutManager

    init {
        initData()
    }

    fun initData() {
        listPisos = DaoPisos.myDao.getDataPisos().toMutableList()
    }

    fun setAdapter() {
        layoutManager = fragment.binding.rvPisos.layoutManager as LinearLayoutManager
        adapterPiso = AdapterPiso(
            listPisos = listPisos,
            deleteOnClick = { pos -> delPiso(pos) },
            updateOnClick = { pos -> updatePiso(pos) }
        )
        fragment.binding.rvPisos.adapter = adapterPiso
    }

    fun initOnClickListener() {
        fragment.binding.btnAdd.setOnClickListener {
            addPiso()
        }
    }

    fun addPiso() {
        val dialog = DialogNewPiso { piso ->
            okOnNewPiso(piso)
        }
        dialog.show(fragment.parentFragmentManager, "DialogNewPiso")
    }

    private fun okOnNewPiso(piso: Piso) {
        listPisos.add(listPisos.size, piso)
        adapterPiso.notifyItemInserted(listPisos.lastIndex)
        layoutManager.scrollToPositionWithOffset(listPisos.lastIndex, 20)
        Toast.makeText(fragment.requireContext(), "Piso añadido en ${piso.barrioCiudad}", Toast.LENGTH_SHORT).show()
    }

    fun delPiso(pos: Int) {
        val pisoSeleccionado = listPisos[pos]
        val dialog = DialogDeletePiso(pos, pisoSeleccionado.barrioCiudad) { position ->
            okOnDeletePiso(position)
        }
        dialog.show(fragment.parentFragmentManager, "DialogDeletePiso")
    }

    private fun okOnDeletePiso(pos: Int) {
        val nombreBorrado = listPisos[pos].barrioCiudad
        listPisos.removeAt(pos)
        adapterPiso.notifyItemRemoved(pos)
        Toast.makeText(fragment.requireContext(), "Eliminado: $nombreBorrado", Toast.LENGTH_SHORT).show()
    }

    fun updatePiso(pos: Int) {
        val editDialog = DialogEditPiso(listPisos[pos]) { editPiso ->
            okOnEditPiso(editPiso, pos)
        }
        editDialog.show(fragment.parentFragmentManager, "DialogEditPiso")
    }

    private fun okOnEditPiso(editPiso: Piso, pos: Int) {
        listPisos.removeAt(pos)
        adapterPiso.notifyItemRemoved(pos)
        listPisos.add(pos, editPiso)
        adapterPiso.notifyItemInserted(pos)
        layoutManager.scrollToPositionWithOffset(pos, 20)
        Toast.makeText(fragment.requireContext(), "Actualizado: ${editPiso.barrioCiudad}", Toast.LENGTH_SHORT).show()
    }
}
