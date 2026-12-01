// Hilo que coge paquetes de la cola de entrada, los clasifica segun su tipo
// (le pone la tarea que le toca) y los pasa a la cola de clasificados
public class Clasificador implements Runnable {

    // Atributos
    private String nombre;
    private Cola cola_entrada;
    private Cola cola_clasificados;
    private int cantidad;               // cuantos paquetes tiene que clasificar este hilo

    // Constructor
    public Clasificador(String nombre, Cola cola_entrada, Cola cola_clasificados, int cantidad) {
        this.nombre = nombre;
        this.cola_entrada = cola_entrada;
        this.cola_clasificados = cola_clasificados;
        this.cantidad = cantidad;
    }

    @Override
    public void run() {
        // recogemos cuantos paquetes tiene que clasificar este hilo y los vamos sacando de la cola de entrada
        for (int i = 0; i < cantidad; i++) {
            // Si no hay paquetes, sacar se queda esperando
            Paquete paquete = cola_entrada.sacar();

            // Clasificar tarda un poco
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                System.out.println("Error en el sleep del clasificador: " + e.getMessage());
            }

            asignar_tarea(paquete);
            Log.escribir(nombre, "CLASIFICADO", paquete.get_id(), paquete.get_tipo(), paquete.get_tarea());
            cola_clasificados.meter(paquete);
        }
    }

    // Cada tipo de paquete tiene una tarea y un tiempo distinto
    private void asignar_tarea(Paquete paquete) {
        String tipo = paquete.get_tipo();

        // Asignamos la tarea y el tiempo de procesamiento segun el tipo
        if (tipo.equals("PEQUENO")) {
            paquete.set_tarea("validacion");
            paquete.set_tiempo_procesamiento(400);
        } else if (tipo.equals("MEDIANO")) {
            paquete.set_tarea("comprobar_etiqueta");
            paquete.set_tiempo_procesamiento(700);
        } else if (tipo.equals("GRANDE")) {
            paquete.set_tarea("compresion");
            paquete.set_tiempo_procesamiento(1300);
        } else if (tipo.equals("FRAGIL")) {
            paquete.set_tarea("embalaje");
            paquete.set_tiempo_procesamiento(1000);
        } else {
            // tipo URGENTE
            paquete.set_tarea("ruta_urgente");
            paquete.set_tiempo_procesamiento(250);
        }
    }
}
