import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

// Programa principal. Lanza los 4 procesos 
// y los hace trabajar por rondas: manda una señal a un proceso, lee su respuesta
// y se la pasa al siguiente. Fabrica hace de "cartero" entre todos ellos.
public class Fabrica {

    // se puede cambiar para probar otros valores
    private static final String FICHERO_LOG = "fabrica.log";
    private static final int CAPACIDAD_ALMACEN = 5;
    private static final int RONDAS = 40;                    // 1 ronda = 1 segundo
    private static final int RONDAS_ENTRE_TRANSPORTES = 2;   // el transporte actúa cada 2 rondas

    // Los procesos, y por cada uno dos pipes:
    // entrada = lo que le escribimos nosotros, salida = lo que nos contesta él
    private static Process productor;
    private static PrintWriter entrada_productor;
    private static Scanner salida_productor;

    private static Process ensamblador;
    private static PrintWriter entrada_ensamblador;
    private static Scanner salida_ensamblador;

    private static Process almacen;
    private static PrintWriter entrada_almacen;
    private static Scanner salida_almacen;

    private static Process transporte;
    private static PrintWriter entrada_transporte;
    private static Scanner salida_transporte;

    // Turno del productor le pedimos una pieza y se la pasamos al ensamblador
    public static void turno_productor() {
        entrada_productor.println("GENERAR");
        String pieza = salida_productor.nextLine();    // contesta "PIEZA 3"

        // El ensamblador solo necesita saber que ha llegado una pieza, no contesta nada
        entrada_ensamblador.println(pieza);
    }

    // Turno del ensamblador le pedimos que ensamble y, si lo consigue, el producto va al almacén
    public static void turno_ensamblador() {
        entrada_ensamblador.println("ENSAMBLAR");
        String respuesta = salida_ensamblador.nextLine();

        // Si contesta NADA es que no había piezas o no había hueco, y no hacemos nada más
        if (respuesta.startsWith("PRODUCTO")) {
            entrada_almacen.println(respuesta);
            String resultado = salida_almacen.nextLine();

            if (resultado.equals("GUARDADO")) {
                // El transporte se entera de que hay un producto más en el almacén
                entrada_transporte.println("DISPONIBLE");
            }
        }
    }

    // Turno del transporte: si hay existencias, saca un producto del almacén y lo reparte
    public static void turno_transporte() {
        entrada_transporte.println("TRANSPORTAR");
        String respuesta = salida_transporte.nextLine();

        // Si contesta NADA es que el almacén estaba vacío, y no hacemos nada más
        if (respuesta.equals("SACAR")) {
            entrada_almacen.println("SACAR");
            String entrega = salida_almacen.nextLine();

            if (entrega.startsWith("ENTREGA")) {
                // El transporte reparte el producto y el ensamblador se entera de que hay un hueco libre
                entrada_transporte.println(entrega);
                entrada_ensamblador.println("HUECO");
            }
        }
    }

    // Una ronda completa. El transporte va más lento, así se ve cómo se llena el almacén
    public static void jugar_ronda(int ronda) {
        System.out.println("Ronda " + ronda);

        if (ronda % RONDAS_ENTRE_TRANSPORTES == 0) {
            turno_transporte();
        }
        turno_productor();
        turno_ensamblador();
    }

    public static void main(String[] args) {
        try {
            Registro.vaciar_fichero(FICHERO_LOG);

            // Lanzamos los 4 procesos igual que en Lanzador: cada uno es un "java ProcesoX"
            // con sus argumentos. El -cp . le dice que busque las clases en esta carpeta.
            // Los errores de cada proceso salen por nuestra consola para verlos si algo falla
            ProcessBuilder pb = new ProcessBuilder("java", "-cp", ".", "ProcesoProductor", FICHERO_LOG);
            pb.redirectError(ProcessBuilder.Redirect.INHERIT);
            productor = pb.start();

            pb = new ProcessBuilder("java", "-cp", ".", "ProcesoEnsamblador", FICHERO_LOG, "" + CAPACIDAD_ALMACEN);
            pb.redirectError(ProcessBuilder.Redirect.INHERIT);
            ensamblador = pb.start();

            pb = new ProcessBuilder("java", "-cp", ".", "ProcesoAlmacen", FICHERO_LOG, "" + CAPACIDAD_ALMACEN);
            pb.redirectError(ProcessBuilder.Redirect.INHERIT);
            almacen = pb.start();

            pb = new ProcessBuilder("java", "-cp", ".", "ProcesoTransporte", FICHERO_LOG);
            pb.redirectError(ProcessBuilder.Redirect.INHERIT);
            transporte = pb.start();

            // Abrimos los pipes de cada proceso. Lo que escribimos en getOutputStream
            // es la entrada del proceso, y lo que leemos de getInputStream es su salida
            entrada_productor = new PrintWriter(productor.getOutputStream(), true);
            salida_productor = new Scanner(productor.getInputStream());
            entrada_ensamblador = new PrintWriter(ensamblador.getOutputStream(), true);
            salida_ensamblador = new Scanner(ensamblador.getInputStream());
            entrada_almacen = new PrintWriter(almacen.getOutputStream(), true);
            salida_almacen = new Scanner(almacen.getInputStream());
            entrada_transporte = new PrintWriter(transporte.getOutputStream(), true);
            salida_transporte = new Scanner(transporte.getInputStream());

            // Mostramos el PID de cada proceso para ver que son procesos distintos
            System.out.println("PID del productor: " + productor.pid());
            System.out.println("PID del ensamblador: " + ensamblador.pid());
            System.out.println("PID del almacén: " + almacen.pid());
            System.out.println("PID del transporte: " + transporte.pid());

            // Repetimos las rondas, esperando 1 segundo entre una y otra
            for (int ronda = 0; ronda < RONDAS; ronda++) {
                jugar_ronda(ronda);
                Thread.sleep(1000);
            }

            // Se acabó: mandamos FIN a todos para que terminen y esperamos a que lo hagan
            entrada_productor.println("FIN");
            entrada_ensamblador.println("FIN");
            entrada_almacen.println("FIN");
            entrada_transporte.println("FIN");

            productor.waitFor();
            ensamblador.waitFor();
            almacen.waitFor();
            transporte.waitFor();

            System.out.println("Simulación terminada. Mira el fichero " + FICHERO_LOG);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
