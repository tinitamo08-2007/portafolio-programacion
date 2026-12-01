import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

// Lee el log que va escribiendo el simulador y cada 5 segundos saca unas estadisticas por pantalla y en estadisticas.txt
// Otro proceso: va leyendo log.txt mientras el simulador lo escribe y cada 5 segundos
// saca unas estadisticas por pantalla y en estadisticas.txt
public class Estadisticas {

    // Contadores
    private static int generados = 0;  // cuantos paquetes se han generado
    private static int clasificados = 0;  // cuantos paquetes se han clasificado
    private static int procesados = 0;  // cuantos paquetes se han procesado
    private static int enviados = 0;  // cuantos paquetes se han enviado
    private static long suma_tiempos = 0;  // suma de los tiempos que han estado los paquetes en el centro (para calcular la media)
    private static boolean terminado = false;  // si ya se ha terminado la simulacion (cuando se envia el ultimo paquete)

    // Mira una linea del log y actualiza los contadores
    public static void leer_linea(String linea) {
        String[] campos = linea.split(";");
        // Si la linea no esta completa, la dejamos pasar
        if (campos.length != 6) {
            return;
        }
        String evento = campos[2];

        if (evento.equals("GENERADO")) {
            generados++;
        } else if (evento.equals("CLASIFICADO")) {
            clasificados++;
        } else if (evento.equals("FIN_PROCESO")) {
            procesados++;
        } else if (evento.equals("ENVIADO")) {
            enviados++;
            // En ENVIADO el ultimo campo es el tiempo que estuvo en el centro
            try {
                suma_tiempos = suma_tiempos + Long.parseLong(campos[5]);
            } catch (NumberFormatException e) {
                System.out.println("Tiempo no valido en el log: " + e.getMessage());
            }
        } else if (evento.equals("FIN_SIMULACION")) {
            terminado = true;
        }
    }

    // Saca las estadisticas por pantalla y las guarda en el fichero
    public static void mostrar(int segundo, BufferedWriter escritor) {
        long tiempo_medio = 0;
        // Calculamos el tiempo medio que han estado los paquetes en el centro
        if (enviados > 0) {
            // Dividimos la suma de tiempos entre el número de paquetes enviados
            tiempo_medio = suma_tiempos / enviados;
        }

        String texto = "--- Estadisticas (segundo " + segundo + ") ---\n";
        texto = texto + "Generados: " + generados + "\n";
        texto = texto + "Clasificados: " + clasificados + "\n";
        texto = texto + "Procesados: " + procesados + "\n";
        texto = texto + "Enviados: " + enviados + "\n";
        texto = texto + "Esperando para clasificar: " + (generados - clasificados) + "\n";
        texto = texto + "Esperando para procesar: " + (clasificados - procesados) + "\n";
        texto = texto + "Dentro del centro: " + (generados - enviados) + "\n";
        texto = texto + "Tiempo medio en el centro: " + tiempo_medio + " ms\n";

        System.out.println(texto);
        try {
            escritor.write(texto);
            escritor.newLine();
            // flush para que se escriba ya en el fichero y no se quede en el buffer
            escritor.flush();
        } catch (IOException e) {
            System.out.println("Error escribiendo las estadisticas: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Este programa lo lanza Simulador, que es el que crea el log
        try {
            BufferedReader lector = new BufferedReader(new FileReader("log.txt"));
            BufferedWriter escritor = new BufferedWriter(new FileWriter("estadisticas.txt"));
            System.out.println("Estadisticas arrancadas");

            int vueltas = 0;
            // Mientras no se haya terminado la simulacion, vamos leyendo el log y sacando estadisticas cada 5 segundos
            while (!terminado) {
                // Leemos todas las lineas nuevas que haya
                String linea = lector.readLine();
                while (linea != null) {
                    leer_linea(linea);
                    linea = lector.readLine();
                }

                // Cada vuelta dura medio segundo, 10 vueltas son 5 segundos
                vueltas++;
                // Cada 5 segundos sacamos las estadisticas por pantalla y en el fichero
                if (vueltas % 10 == 0 && !terminado) {
                    mostrar(vueltas / 2, escritor);
                }
                Thread.sleep(500);
            }

            // Al terminar sacamos las ultimas estadisticas
            System.out.println("Fin de la simulacion, estadisticas finales:");
            mostrar(vueltas / 2, escritor);
            lector.close();
            escritor.close();
        } catch (IOException e) {
            // Si sale este error es que no existe log.txt: hay que ejecutar Simulador, no Estadisticas
            System.out.println("Error con los ficheros: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Error en el sleep de las estadisticas: " + e.getMessage());
        }
    }
}
