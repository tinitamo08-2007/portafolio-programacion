import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

// Escribe el fichero de log. Es static y synchronized para que todos los hilos
// puedan escribir sin que se mezclen las lineas.
public class Log {

    // Atributos
    private static BufferedWriter escritor;

    // Abre el fichero (si ya existia lo borra y empieza de nuevo)
    public static void abrir() {
        try {
            escritor = new BufferedWriter(new FileWriter("log.txt"));
        } catch (IOException e) {
            System.out.println("Error creando el log: " + e.getMessage());
        }
    }

    // Escribe una linea: fecha y hora;hilo;evento;id del paquete;tipo;detalle
    public static synchronized void escribir(String hilo, String evento, int id_paquete, String tipo, String detalle) {
        String linea = new Date() + ";" + hilo + ";" + evento + ";" + id_paquete + ";" + tipo + ";" + detalle;
        try {
            escritor.write(linea);
            escritor.newLine();
            // flush para que las estadisticas puedan leer la linea ya
            escritor.flush();
        } catch (IOException e) {
            System.out.println("Error escribiendo en el log: " + e.getMessage());
        }
    }
}
