import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// Aquí lo que hace es generar piezas: recibe la señal GENERAR y contesta con PIEZA <numero>
public class ProcesoProductor {

    // Atributos
    private static String fichero_log;
    private static int numero_pieza = 0;

    // Aquí lo que hace es crear una pieza nueva y contestar con su número
    public static void crear_pieza() {
        numero_pieza++;
        Registro.escribir(fichero_log, "Productor crea pieza #" + numero_pieza);
        System.out.println("PIEZA " + numero_pieza);
    }

    // luego lee lo que le manda el jefe por la entrada estándar hasta que llega FIN
    public static void esperar_senales() {
        try {
            BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
            String mensaje = entrada.readLine();
            while (mensaje != null && !mensaje.equals("FIN")) {
                if (mensaje.equals("GENERAR")) {
                    crear_pieza();
                }
                mensaje = entrada.readLine();
            }
        } catch (IOException e) {
            System.err.println("Error leyendo las señales del productor: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // args[0] = fichero de log (args[1] es la capacidad y este proceso no la usa)
        fichero_log = args[0];
        esperar_senales();
    }
}