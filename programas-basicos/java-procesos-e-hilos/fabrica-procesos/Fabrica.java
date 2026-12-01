import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

// esta parte es la que actua como un jefe ya que lanza los cuatro procesos y los pone a trabajar por rondas,
// mandando una señal a cada uno, leyendo su respuesta y pasándosela al siguiente.
public class Fabrica {

    // Configuración (se puede cambiar para probar otros ritmos)
    private static final String FICHERO_LOG = "fabrica.log";
    private static final int CAPACIDAD_ALMACEN = 5;
    private static final int RONDAS_ENTRE_TRANSPORTES = 2;    // el transporte actúa cada 2 rondas
    private static final int MILISEGUNDOS_POR_RONDA = 1000;

    // Atributos
    private static int numero_de_rondas = 40;

    // Cada proceso tiene dos pipes: uno para escribirle (su entrada) y otro para leerle (su salida)
    private static Process productor;
    private static PrintWriter entrada_productor;
    private static BufferedReader salida_productor;

    private static Process ensamblador;
    private static PrintWriter entrada_ensamblador;
    private static BufferedReader salida_ensamblador;

    private static Process almacen;
    private static PrintWriter entrada_almacen;
    private static BufferedReader salida_almacen;

    private static Process transporte;
    private static PrintWriter entrada_transporte;
    private static BufferedReader salida_transporte;

    // Aquí lo que hace es lanzar un programa Java como proceso nuevo, igual que si
    // escribieras "java NombreClase fabrica.log 5" en otra terminal
    public static Process lanzar_proceso(String nombre_clase) {
        try {
            ProcessBuilder constructor = new ProcessBuilder("java", "-cp", System.getProperty("java.class.path"), nombre_clase, FICHERO_LOG, "" + CAPACIDAD_ALMACEN);
            // Los errores del proceso salen por nuestra consola
            constructor.redirectError(ProcessBuilder.Redirect.INHERIT);
            return constructor.start();
        } catch (IOException e) {
            System.out.println("Error lanzando " + nombre_clase + ": " + e.getMessage());
            System.exit(1);
        }
        return null;
    }

    // Aquí lo que hace es lanzar los cuatro procesos y abrir las pipes de cada uno
    public static void lanzar_procesos() {
        productor = lanzar_proceso("ProcesoProductor");
        entrada_productor = new PrintWriter(productor.getOutputStream(), true);
        salida_productor = new BufferedReader(new InputStreamReader(productor.getInputStream()));

        ensamblador = lanzar_proceso("ProcesoEnsamblador");
        entrada_ensamblador = new PrintWriter(ensamblador.getOutputStream(), true);
        salida_ensamblador = new BufferedReader(new InputStreamReader(ensamblador.getInputStream()));

        almacen = lanzar_proceso("ProcesoAlmacen");
        entrada_almacen = new PrintWriter(almacen.getOutputStream(), true);
        salida_almacen = new BufferedReader(new InputStreamReader(almacen.getInputStream()));

        transporte = lanzar_proceso("ProcesoTransporte");
        entrada_transporte = new PrintWriter(transporte.getOutputStream(), true);
        salida_transporte = new BufferedReader(new InputStreamReader(transporte.getInputStream()));
    }

    // Aquí lo que hace es leer una línea de la respuesta de un proceso
    public static String leer_respuesta(BufferedReader salida) {
        String respuesta = null;
        try {
            respuesta = salida.readLine();
        } catch (IOException e) {
            System.out.println("Error leyendo la respuesta de un proceso: " + e.getMessage());
        }

        // Si el proceso ha terminado sin contestar, lo tratamos como "no ha hecho nada"
        if (respuesta == null) {
            respuesta = "NADA";
        }
        return respuesta;
    }

    // Aquí lo que hace es esperar un rato entre una ronda y la siguiente
    public static void esperar(int milisegundos) {
        try {
            Thread.sleep(milisegundos);
        } catch (InterruptedException e) {
            System.out.println("Espera interrumpida: " + e.getMessage());
        }
    }

    // Aquí lo que hace es esperar a que un proceso termine
    public static void esperar_fin(Process proceso) {
        try {
            proceso.waitFor();
        } catch (InterruptedException e) {
            System.out.println("Espera interrumpida: " + e.getMessage());
        }
    }

    // Aquí lo que hace es preguntarle al transporte si quiere producto y, si dice que sí,
    // pedírselo al almacén y pasárselo
    public static void turno_transporte() {
        entrada_transporte.println("TRANSPORTAR");
        String respuesta = leer_respuesta(salida_transporte);

        if (respuesta.equals("SACAR")) {
            entrada_almacen.println("SACAR");
            String entrega = leer_respuesta(salida_almacen);

            if (entrega.startsWith("ENTREGA")) {
                // El transporte reparte el producto y el ensamblador se entera de que hay un hueco libre
                entrada_transporte.println(entrega);
                entrada_ensamblador.println("HUECO");
            }
        }
    }

    // Aquí lo que hace es pedirle una pieza al productor y reenviársela al ensamblador
    public static void turno_productor() {
        entrada_productor.println("GENERAR");
        String pieza = leer_respuesta(salida_productor);
        entrada_ensamblador.println(pieza);
    }

    // Aquí lo que hace es pedirle al ensamblador que monte un producto y, si lo consigue,
    // llevárselo al almacén
    public static void turno_ensamblador() {
        entrada_ensamblador.println("ENSAMBLAR");
        String respuesta = leer_respuesta(salida_ensamblador);

        if (respuesta.startsWith("PRODUCTO")) {
            entrada_almacen.println(respuesta);
            String resultado = leer_respuesta(salida_almacen);

            if (resultado.equals("GUARDADO")) {
                // El transporte se entera de que hay un producto más en el almacén
                entrada_transporte.println("DISPONIBLE");
            }
        }
    }

    // Aquí lo que hace es una ronda completa: transporte (solo si toca), productor y ensamblador
    public static void jugar_ronda(int ronda) {
        System.out.println("Ronda " + ronda);

        if (ronda % RONDAS_ENTRE_TRANSPORTES == 0) {
            turno_transporte();
        }
        turno_productor();
        turno_ensamblador();
    }

    // Aquí lo que hace es repetir las rondas, esperando un poco entre una y otra
    public static void simular() {
        for (int ronda = 0; ronda < numero_de_rondas; ronda++) {
            jugar_ronda(ronda);
            esperar(MILISEGUNDOS_POR_RONDA);
        }
    }

    // Aquí lo que hace es mandar FIN a los cuatro procesos y esperar a que acaben
    public static void cerrar_procesos() {
        entrada_productor.println("FIN");
        entrada_ensamblador.println("FIN");
        entrada_almacen.println("FIN");
        entrada_transporte.println("FIN");

        esperar_fin(productor);
        esperar_fin(ensamblador);
        esperar_fin(almacen);
        esperar_fin(transporte);
    }

    public static void main(String[] args) {
        // Opcional: número de rondas (1 ronda = 1 segundo), por ejemplo "java Fabrica 20"
        if (args.length > 0) {
            numero_de_rondas = Integer.parseInt(args[0]);
        }

        Registro.vaciar_fichero(FICHERO_LOG);
        lanzar_procesos();
        System.out.println("Simulación en marcha: " + numero_de_rondas + " rondas. Mira el fichero " + FICHERO_LOG);
        simular();
        cerrar_procesos();
        System.out.println("Simulación terminada.");
    }
}