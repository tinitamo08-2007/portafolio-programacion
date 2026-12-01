import java.io.IOException;

// Programa principal. Crea las colas y los hilos y lanza el proceso de estadisticas
// con ProcessBuilder. La simulacion termina cuando se han enviado todos los paquetes.
public class Simulador {

    // Arranca todos los hilos
    public static void arrancar_hilos(Cola cola_entrada, Cola cola_clasificados, Cola cola_salida,
            int total_paquetes, int num_clasificadores, int num_procesadores, int intervalo) {

        // Un productor
        Thread hilo_productor = new Thread(new Productor(cola_entrada, total_paquetes, intervalo));
        hilo_productor.start();

        // Varios clasificadores: se reparten los paquetes a partes iguales
        for (int i = 1; i <= num_clasificadores; i++) {
            Thread hilo_clasificador = new Thread(new Clasificador("Clasificador-" + i, cola_entrada,cola_clasificados, total_paquetes / num_clasificadores));
            hilo_clasificador.start();
        }

        // Varios procesadores: tambien se reparten los paquetes a partes iguales
        for (int i = 1; i <= num_procesadores; i++) {
            Thread hilo_procesador = new Thread(new Procesador("Procesador-" + i, cola_clasificados,
                    cola_salida, total_paquetes / num_procesadores));
            hilo_procesador.start();
        }

        // Un hilo de salida
        Thread hilo_salida = new Thread(new Salida(cola_salida, total_paquetes));
        hilo_salida.start();
    }

    public static void main(String[] args) {
        // Configuracion de la simulacion 
        // El total de paquetes tiene que dividirse bien entre clasificadores y procesadores
        int total_paquetes = 100;
        int intervalo = 300;            // milisegundos entre paquete y paquete
        int num_clasificadores = 2;
        int num_procesadores = 2;
        int tamano_cola_entrada = 10;
        int tamano_cola_clasificados = 8;
        int tamano_cola_salida = 5;

        // Abrimos el log antes de lanzar las estadisticas, para que el fichero ya exista
        Log.abrir();

        Cola cola_entrada = new Cola(tamano_cola_entrada);
        Cola cola_clasificados = new Cola(tamano_cola_clasificados);
        Cola cola_salida = new Cola(tamano_cola_salida);

        // Lanzamos el otro proceso (el de las estadisticas)
        Process proceso_estadisticas = null;
        try {
            // Le pasamos el mismo classpath que usa este programa, asi tambien funciona desde VS Code
            String classpath = System.getProperty("java.class.path");
            ProcessBuilder constructor = new ProcessBuilder("java", "-cp", classpath, "Estadisticas");
            // Asi lo que escriba el proceso sale en nuestra consola
            constructor.inheritIO();
            proceso_estadisticas = constructor.start();
        } catch (IOException e) {
            System.out.println("No se pudo lanzar las estadisticas: " + e.getMessage());
        }

        System.out.println("Simulacion arrancada con " + total_paquetes + " paquetes");
        arrancar_hilos(cola_entrada, cola_clasificados, cola_salida,
                total_paquetes, num_clasificadores, num_procesadores, intervalo);

        // Esperamos a que las estadisticas terminen (lo hacen al leer FIN_SIMULACION en el log)
        try {
            if (proceso_estadisticas != null) {
                proceso_estadisticas.waitFor();
            }
        } catch (InterruptedException e) {
            System.out.println("Error esperando a las estadisticas: " + e.getMessage());
        }

        System.out.println("Simulacion terminada");
    }
}
