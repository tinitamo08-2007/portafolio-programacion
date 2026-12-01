// Hilo que hace la tarea de cada paquete (cada tarea tarda un tiempo distinto)
// y despues lo pasa a la cola de salida
public class Procesador implements Runnable {

    // Atributos
    private String nombre;
    private Cola cola_clasificados;
    private Cola cola_salida;
    private int cantidad;               // cuantos paquetes tiene que procesar este hilo

    // Constructor
    public Procesador(String nombre, Cola cola_clasificados, Cola cola_salida, int cantidad) {
        this.nombre = nombre;
        this.cola_clasificados = cola_clasificados;
        this.cola_salida = cola_salida;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        // recogemos cuantos paquetes tiene que procesar este hilo y los vamos sacando de la cola de clasificados
        for (int i = 0; i < cantidad; i++) {
            Paquete paquete = cola_clasificados.sacar();

            Log.escribir(nombre, "INICIO_PROCESO", paquete.get_id(), paquete.get_tipo(), paquete.get_tarea());

            // Simulamos la tarea con un sleep del tiempo que tiene el paquete
            try {
                Thread.sleep(paquete.get_tiempo_procesamiento());
            } catch (InterruptedException e) {
                System.out.println("Error en el sleep del procesador: " + e.getMessage());
            }

            Log.escribir(nombre, "FIN_PROCESO", paquete.get_id(), paquete.get_tipo(), paquete.get_tarea());

            // Si la cola de salida esta llena, nos esperamos aqui con el paquete
            cola_salida.meter(paquete);
        }
    }
}
