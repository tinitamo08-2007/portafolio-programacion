package com.mgh.pmdm.ejemplosui

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.mgh.pmdm.ejemplosui.databinding.ActivityEditParkBinding

// Pantalla para añadir un parque, con el menú Inicio y Añadir parque
class EditParkActivity : AppCompatActivity(), MiDialogFragment.OnOKOrCancelListener {

    // Para acceder a los elementos del layout
    private lateinit var binding: ActivityEditParkBinding

    // Se ejecuta al abrir la pantalla
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityEditParkBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Cuando se pulsa el botón Guardar
        binding.btSave.setOnClickListener {

            // Creamos el mensaje con los datos del formulario
            var message = "Nombre: " + binding.Name.text +
                    "\nDescripción: " + binding.Description.text +
                    "\ntelefono: " + binding.Phone.text +
                    "\nWeb: " + binding.webSite.text +
                    "\nHora de apertura: " + binding.SpinnerOpeningTime.selectedItem +
                    "\nHora de cierre: " + binding.SpinnerClosingTime.selectedItem

            // Añadimos solo los checkbox que están marcados
            if (binding.cbSport.isChecked) message += "\n - Con instalaciones Deportivas"
            if (binding.cbChildren.isChecked) message += "\n - Con instalaciones para niños"
            if (binding.cbBar.isChecked) message += "\n - Con zona de restauración"
            if (binding.cbMascotas.isChecked) message += " \n - Con zona para mascotas"

            message += "\n\n¿Está seguro que desea guardar los datos?"

            // Mostramos el diálogo
            val miDialogo = MiDialogFragment("Guardar datos", message)
            miDialogo.show(supportFragmentManager, "miDialogo")
        }
    }

    // Carga el menú que hemos hecho en menu_principal.xml
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    // Se ejecuta cuando pulsamos una opción del menú
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.main) {
            Toast.makeText(this, "Has seleccionado Inicio", Toast.LENGTH_LONG).show()
            return true
        }
        if (item.itemId == R.id.add_park) {
            Toast.makeText(this, "Has seleccionado Añadir parque", Toast.LENGTH_LONG).show()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    // Se pulsa OK en el diálogo
    override fun onPositiveClick() {
        Snackbar.make(binding.root, "Se han guardado los datos", Snackbar.LENGTH_LONG).show()
    }

    // Se pulsa Cancelar en el diálogo
    override fun onCancelClick() {
        Toast.makeText(this, "Se ha cancelado la acción", Toast.LENGTH_SHORT).show()
    }
}
