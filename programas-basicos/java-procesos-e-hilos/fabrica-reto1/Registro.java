import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

// Clase para escribir en el log. La usan los 4 procesos, así todos
// escriben en el mismo fichero y con el mismo formato de fecha
public class Registro {

    // Deja el fichero vacío para empezar de cero.
    // Si no lo hiciéramos, cada ejecución se iría sumando a la anterior
    public static void vaciar_fichero(String ruta_fichero) {
        try {
            // El false significa "sobrescribir", así que el fichero queda vacío
            FileWriter escritor = new FileWriter(ruta_fichero, false);
            escritor.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Añade una línea al final del log con la fecha y la hora delante
    public static void escribir(String ruta_fichero, String texto) {
        // Sacamos la fecha y la hora de ahora mismo con el formato del enunciado
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String fecha = formato.format(new Date());

        try {
            // El true significa "añadir al final" sin borrar lo que ya había.
            // Abrimos y cerramos el fichero en cada línea para que nunca se pierda nada
            // aunque otro proceso también esté escribiendo
            FileWriter escritor = new FileWriter(ruta_fichero, true);
            escritor.write("[" + fecha + "] " + texto + "\n");
            escritor.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
