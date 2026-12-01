import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

// Clase que usan todos los procesos para escribir en el mismo fichero de log
public class Registro {

    // Borra el contenido del log para empezar de cero
    public static void vaciar_fichero(String ruta_fichero) {
        try {
            FileWriter escritor = new FileWriter(ruta_fichero, false);
            escritor.close();
        } catch (IOException e) {
            System.err.println("Error vaciando el log: " + e.getMessage());
        }
    }

    // Añade una línea al final del log con la fecha y la hora delante
    public static void escribir(String ruta_fichero, String texto) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        String fecha = formato.format(new Date());

        try {
            // El true significa "añadir al final" sin borrar lo anterior
            FileWriter escritor = new FileWriter(ruta_fichero, true);
            escritor.write("[" + fecha + "] " + texto + System.lineSeparator());
            escritor.close();
        } catch (IOException e) {
            System.err.println("Error escribiendo en el log: " + e.getMessage());
        }
    }
}