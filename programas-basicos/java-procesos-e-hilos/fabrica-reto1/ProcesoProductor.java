import java.util.Scanner;

// Proceso que genera piezas.
// Es un programa independiente: Fabrica lo lanza y se comunica con él por pipes.
public class ProcesoProductor {

    // Atributos
    private static String fichero_log;
    private static int numero_pieza = 0;    // número de la última pieza creada

    // Crea una pieza nueva: la apunta en el log y avisa a Fabrica de su número
    public static void crear_pieza() {
        numero_pieza++;
        Registro.escribir(fichero_log, "Productor crea pieza #" + numero_pieza);

        // Todo lo que imprimimos con println le llega a Fabrica por el pipe
        System.out.println("PIEZA " + numero_pieza);
    }

    public static void main(String[] args) {
        // Fabrica nos pasa el nombre del fichero de log como argumento
        fichero_log = args[0];

        // Leemos lo que nos manda Fabrica (nuestra entrada estándar es el pipe).
        // nextLine espera hasta que llegue una línea, así que el proceso no hace nada
        // mientras no reciba una señal
        Scanner entrada = new Scanner(System.in);
        String mensaje = entrada.nextLine();

        // Seguimos hasta que llegue FIN, que es la orden de terminar
        while (!mensaje.equals("FIN")) {
            if (mensaje.equals("GENERAR")) {
                crear_pieza();
            }
            mensaje = entrada.nextLine();
        }
    }
}
