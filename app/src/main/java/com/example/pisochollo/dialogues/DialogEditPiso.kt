package com.example.pisochollo.dialogues

import android.app.Dialog
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import com.example.pisochollo.R
import com.example.pisochollo.databinding.DialogPisoBinding
import com.example.pisochollo.models.ArgumentsPiso
import com.example.pisochollo.models.Piso

class DialogEditPiso(
    private val pisoToUpdate: Piso,
    private val updatePisoDialog: (Piso) -> Unit
) : DialogFragment() {

    init {
        val args = Bundle().apply {
            putString(ArgumentsPiso.ARGUMENT_BARRIO_CIUDAD, pisoToUpdate.barrioCiudad)
            putString(ArgumentsPiso.ARGUMENT_PRECIO, pisoToUpdate.precio)
            putString(ArgumentsPiso.ARGUMENT_M2, pisoToUpdate.m2)
            putString(ArgumentsPiso.ARGUMENT_PLANTA, pisoToUpdate.planta)
            putString(ArgumentsPiso.ARGUMENT_IMAGEN, pisoToUpdate.imagen)
        }
        this.arguments = args
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireContext())
        val inflater = requireActivity().layoutInflater
        val viewDialogEditPiso = inflater.inflate(R.layout.dialog_piso, null)

        setValuesIntoDialog(viewDialogEditPiso, this.arguments)

        builder.setView(viewDialogEditPiso)
            .setPositiveButton("Aceptar") { dialog, _ ->
                val updatedPiso = recoverDataLayout(viewDialogEditPiso)
                if (updatedPiso.barrioCiudad.isEmpty() ||
                    updatedPiso.precio.isEmpty() ||
                    updatedPiso.m2.isEmpty() ||
                    updatedPiso.planta.isEmpty()
                ) {
                    Toast.makeText(requireContext(), "Algún campo obligatorio está vacío", Toast.LENGTH_LONG).show()
                    dialog?.cancel()
                } else {
                    updatePisoDialog(updatedPiso)
                }
            }
            .setNegativeButton("Cancelar") { dialog, _ ->
                dialog?.cancel()
            }

        return builder.create()
    }

    private fun setValuesIntoDialog(view: View, arguments: Bundle?) {
        val binding = DialogPisoBinding.bind(view)
        binding.tvTituloDialogo.text = "Editar piso"
        if (arguments != null) {
            binding.etBarrioCiudad.setText(arguments.getString(ArgumentsPiso.ARGUMENT_BARRIO_CIUDAD))
            binding.etPrecio.setText(arguments.getString(ArgumentsPiso.ARGUMENT_PRECIO))
            binding.etM2.setText(arguments.getString(ArgumentsPiso.ARGUMENT_M2))
            binding.etPlanta.setText(arguments.getString(ArgumentsPiso.ARGUMENT_PLANTA))
            binding.etUrlImagen.setText(arguments.getString(ArgumentsPiso.ARGUMENT_IMAGEN))
        }
    }

    private fun recoverDataLayout(view: View): Piso {
        val binding = DialogPisoBinding.bind(view)
        val urlIntroducida = binding.etUrlImagen.text.toString().trim()
        val urlFinal = urlIntroducida.ifEmpty { pisoToUpdate.imagen }

        return Piso(
            barrioCiudad = binding.etBarrioCiudad.text.toString().trim(),
            precio = binding.etPrecio.text.toString().trim(),
            m2 = binding.etM2.text.toString().trim(),
            planta = binding.etPlanta.text.toString().trim(),
            imagen = urlFinal
        )
    }
}
