import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Proceso que consume una pieza y crea un producto terminado.
// Recibe: PIEZA <numero>, HUECO y la señal ENSAMBLAR.
// Contesta a ENSAMBLAR con PRODUCTO <numero> o con NADA
public class ProcesoEnsamblador {

    // Atributos
    private static String fichero_log;
    private static int piezas_disponibles = 0;
    private static int siguiente_pieza = 1;     // las piezas llegan en orden, así que se gastan en orden
    private static int huecos_en_almacen;       // huecos libres que quedan en el almacén
    private static int numero_producto = 0;

    // Gasta una pieza, ocupa un hueco del almacén y contesta con el producto
    public static void ensamblar_producto() {
        numero_producto++;
        Registro.escribir(fichero_log, "Ensamblador usa pieza #" + siguiente_pieza + " para crear producto #" + numero_producto);
        System.out.println("PRODUCTO " + numero_producto);

        piezas_disponibles--;
        siguiente_pieza++;
        huecos_en_almacen--;
    }

    // Señal ENSAMBLAR: solo trabaja si hay una pieza y hay hueco en el almacén
    public static void intentar_ensamblar() {
        if (piezas_disponibles == 0) {
            Registro.escribir(fichero_log, "Ensamblador espera: no hay piezas");
            System.out.println("NADA");
        } else if (huecos_en_almacen == 0) {
            Registro.escribir(fichero_log, "Ensamblador espera: el almacén está lleno");
            System.out.println("NADA");
        } else {
            ensamblar_producto();
        }
    }

    // Decide qué hacer según el mensaje recibido
    public static void procesar_mensaje(String mensaje) {
        if (mensaje.equals("ENSAMBLAR")) {
            intentar_ensamblar();
        } else if (mensaje.startsWith("PIEZA")) {
            piezas_disponibles++;
        } else if (mensaje.equals("HUECO")) {
            // El almacén avisa de que ha quedado un hueco libre
            huecos_en_almacen++;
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
            System.err.println("Error leyendo los mensajes del ensamblador: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // args[0] = fichero de log, args[1] = capacidad del almacén
        fichero_log = args[0];
        huecos_en_almacen = Integer.parseInt(args[1]);
        esperar_mensajes();
    }
}