import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Proceso que saca productos del almacén y los reparte (ya no son de la fábrica).
// Recibe: DISPONIBLE, ENTREGA <numero> <ocupados> <capacidad> y la señal TRANSPORTAR.
// Contesta a TRANSPORTAR con SACAR o con NADA
public class ProcesoTransporte {

    // Atributos
    private static String fichero_log;
    private static int productos_disponibles = 0;   // productos que hay en el almacén

    // Señal TRANSPORTAR: solo pide un producto si hay existencias
    public static void intentar_transportar() {
        if (productos_disponibles == 0) {
            Registro.escribir(fichero_log, "Transporte espera: el almacén está vacío");
            System.out.println("NADA");
        } else {
            productos_disponibles--;
            System.out.println("SACAR");
        }
    }

    // Mensaje ENTREGA: el almacén nos da el producto y lo repartimos
    public static void repartir_producto(String mensaje) {
        String[] partes = mensaje.split(" ");
        Registro.escribir(fichero_log, "Transporte reparte producto #" + partes[1] + " (capacidad actual del almacén " + partes[2] + "/" + partes[3] + ")");
    }

    // Decide qué hacer según el mensaje recibido
    public static void procesar_mensaje(String mensaje) {
        if (mensaje.equals("TRANSPORTAR")) {
            intentar_transportar();
        } else if (mensaje.equals("DISPONIBLE")) {
            productos_disponibles++;
        } else if (mensaje.startsWith("ENTREGA")) {
            repartir_producto(mensaje);
        }
    }

    // Lee lo que llega por la entrada estándar hasta que llega FIN
    public static void esperar_mensajes() {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
            String mensaje = entrada.readLine();
            while (mensaje != null && !mensaje.equals("FIN")) {
                procesar_mensaje(mensaje);
                mensaje = entrada.readLine();
            }
        } catch (IOException e) {
            System.err.println("Error leyendo los mensajes del transporte: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // args[0] = fichero de log (args[1] es la capacidad y este proceso no la usa)
        fichero_log = args[0];
        esperar_mensajes();
    }
}