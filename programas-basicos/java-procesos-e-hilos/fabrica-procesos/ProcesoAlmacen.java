import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Proceso que guarda los productos en un inventario de tamaño limitado.
// Recibe PRODUCTO <numero> y contesta GUARDADO o LLENO.
// Recibe SACAR y contesta ENTREGA <numero> <ocupados> <capacidad> o VACIO.
public class ProcesoAlmacen {

    // Atributos
    private static String fichero_log;
    private static int capacidad;
    private static int[] productos;     // inventario: el primero que entra es el primero que sale
    private static int ocupados = 0;

    // Mensaje PRODUCTO: lo guarda si queda sitio
    public static void guardar_producto(int numero_producto) {
        if (ocupados == capacidad) {
            Registro.escribir(fichero_log, "Almacén lleno: no puede guardar el producto #" + numero_producto);
            System.out.println("LLENO");
            return;
        }

        productos[ocupados] = numero_producto;
        ocupados++;
        Registro.escribir(fichero_log, "Almacén guarda producto #" + numero_producto + " (capacidad actual del almacén " + ocupados + "/" + capacidad + ")");
        System.out.println("GUARDADO");
    }

    // Mensaje SACAR: entrega el producto más antiguo si hay alguno
    public static void entregar_producto() {
        if (ocupados == 0) {
            Registro.escribir(fichero_log, "Almacén vacío: no hay nada que entregar");
            System.out.println("VACIO");
            return;
        }

        // Cogemos el primero y movemos los demás una posición hacia delante
        int numero_producto = productos[0];
        for (int i = 1; i < ocupados; i++) {
            productos[i - 1] = productos[i];
        }
        ocupados--;
        Registro.escribir(fichero_log, "Almacén entrega producto #" + numero_producto + " (capacidad actual del almacén " + ocupados + "/" + capacidad + ")");
        System.out.println("ENTREGA " + numero_producto + " " + ocupados + " " + capacidad);
    }

    // Decide qué hacer según el mensaje recibido
    public static void procesar_mensaje(String mensaje) {
        if (mensaje.startsWith("PRODUCTO")) {
            String[] partes = mensaje.split(" ");
            guardar_producto(Integer.parseInt(partes[1]));
        } else if (mensaje.equals("SACAR")) {
            entregar_producto();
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
            System.err.println("Error leyendo los mensajes del almacén: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // args[0] = fichero de log, args[1] = capacidad del almacén
        fichero_log = args[0];
        capacidad = Integer.parseInt(args[1]);
        productos = new int[capacidad];
        esperar_mensajes();
    }
}