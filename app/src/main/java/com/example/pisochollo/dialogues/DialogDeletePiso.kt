package com.example.pisochollo.dialogues

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

class DialogDeletePiso(
    private val pos: Int,
    private val barrioCiudad: String,
    private val onDeletePisoDialog: (Int) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Eliminar anuncio")
            .setMessage("¿Deseas borrar el piso en $barrioCiudad?")
            .setPositiveButton("Sí") { _, _ ->
                onDeletePisoDialog(pos)
            }
            .setNegativeButton("No") { dialog, _ ->
                dialog.dismiss()
            }

        return builder.create()
    }
}
