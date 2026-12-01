import java.util.Scanner;

// Proceso que saca productos del almacén y los reparte (ya no forman parte de la fábrica).
public class ProcesoTransporte {

    // Atributos
    private static String fichero_log;
    private static int productos_disponibles = 0;    // productos que sabemos que hay en el almacén

    // Aquí está la regla clave: solo pedimos un producto si sabemos que hay existencias.
    // Así nunca intentamos sacar nada de un almacén vacío
    public static void intentar_transportar() {
        if (productos_disponibles == 0) {
            Registro.escribir(fichero_log, "Transporte espera: el almacén está vacío");
            System.out.println("NADA");
        } else {
            // Contamos ya el producto como sacado y le pedimos a Fabrica que lo traiga del almacén
            productos_disponibles--;
            System.out.println("SACAR");
        }
    }

    // El almacén nos ha dado el producto: lo repartimos y desaparece de la fábrica
    public static void repartir_producto(String mensaje) {
        // El mensaje es "ENTREGA 7 3 5": producto 7, 3 ocupados de 5
        String[] partes = mensaje.split(" ");
        Registro.escribir(fichero_log, "Transporte reparte producto #" + partes[1] + " (capacidad actual del almacén " + partes[2] + "/" + partes[3] + ")");
    }

    public static void main(String[] args) {
        // Fabrica nos pasa el nombre del fichero de log
        fichero_log = args[0];

        // Leemos lo que nos manda Fabrica hasta que llegue FIN
        Scanner entrada = new Scanner(System.in);
        String mensaje = entrada.nextLine();
        while (!mensaje.equals("FIN")) {
            if (mensaje.equals("TRANSPORTAR")) {
                intentar_transportar();
            } else if (mensaje.equals("DISPONIBLE")) {
                // El almacén ha guardado un producto, así que hay uno más para repartir
                productos_disponibles++;
            } else if (mensaje.startsWith("ENTREGA")) {
                repartir_producto(mensaje);
            }
            mensaje = entrada.nextLine();
        }
    }
}
