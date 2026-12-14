package com.example.pisochollo.dialogues

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.pisochollo.R
import com.example.pisochollo.databinding.DialogPisoBinding
import com.example.pisochollo.models.Piso

class DialogNewPiso(
    private val onNewPisoDialog: (Piso) -> Unit
) : DialogFragment() {

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val viewDialogNewPiso = inflater.inflate(R.layout.dialog_piso, null)

        val binding = DialogPisoBinding.bind(viewDialogNewPiso)
        binding.tvTituloDialogo.text = "Nuevo piso en venta"

        builder.setView(viewDialogNewPiso)
            .setPositiveButton("Añadir") { dialog, _ ->
                val newPiso = recoverDataLayout(viewDialogNewPiso)
                if (newPiso.barrioCiudad.isEmpty() ||
                    newPiso.precio.isEmpty() ||
                    newPiso.m2.isEmpty() ||
                    newPiso.planta.isEmpty()
                ) {
                    Toast.makeText(requireContext(), "Algún campo obligatorio está vacío", Toast.LENGTH_LONG).show()
                    dialog?.cancel()
                } else {
                    onNewPisoDialog(newPiso)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog?.cancel()
            }

        return builder.create()
    }

    private fun recoverDataLayout(view: View): Piso {
        val binding = DialogPisoBinding.bind(view)
        val urlIntroducida = binding.etUrlImagen.text.toString().trim()
        // se asigna una foto por defecto
        val urlFinal = urlIntroducida.ifEmpty {
            "https://images.unsplash.com/photo-1522708323590-d24dbb6b0267?w=500"
        }

        return Piso(
            barrioCiudad = binding.etBarrioCiudad.text.toString().trim(),
            precio = binding.etPrecio.text.toString().trim(),
            m2 = binding.etM2.text.toString().trim(),
            planta = binding.etPlanta.text.toString().trim(),
            imagen = urlFinal
        )
    }
}
