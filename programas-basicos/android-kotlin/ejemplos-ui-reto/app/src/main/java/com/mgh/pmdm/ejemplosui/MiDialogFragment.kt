package com.mgh.pmdm.ejemplosui

import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment

// Diálogo con los botones OK y Cancelar
class MiDialogFragment(var title: String, var content: String) : DialogFragment() {

    // La actividad usa esta interfaz para saber qué botón se ha pulsado
    interface OnOKOrCancelListener {
        fun onPositiveClick()
        fun onCancelClick()
    }

    // Crea el diálogo
    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val builder = AlertDialog.Builder(requireActivity())
        builder.setTitle(title)
        builder.setMessage(content)

        // Botón OK
        builder.setPositiveButton(android.R.string.ok) { _, _ ->
            val listener = activity as OnOKOrCancelListener
            listener.onPositiveClick()
        }

        // Botón Cancelar
        builder.setNegativeButton(android.R.string.cancel) { _, _ ->
            val listener = activity as OnOKOrCancelListener
            listener.onCancelClick()
        }

        return builder.create()
    }
}
