// Hilo de salida: coge los paquetes ya procesados y los envia.
// "Enviar" aqui es apuntarlo en el log y olvidarse del paquete.
public class Salida implements Runnable {

    // Atributos
    private Cola cola_salida;
    private int total_paquetes;

    // Constructor
    public Salida(Cola cola_salida, int total_paquetes) {
        this.cola_salida = cola_salida;
        this.total_paquetes = total_paquetes;
    }

    @Override
    public void run() {
        // recogemos cuantos paquetes tiene que enviar este hilo y los vamos sacando de la cola de salida
        for (int i = 0; i < total_paquetes; i++) {
            Paquete paquete = cola_salida.sacar();

            // Enviar tarda un poco
            try {
                Thread.sleep(150);
            } catch (InterruptedException e) {
                System.out.println("Error en el sleep de salida: " + e.getMessage());
            }

            // Apuntamos cuanto tiempo ha estado el paquete en el centro (en milisegundos)
            long tiempo_en_centro = System.currentTimeMillis() - paquete.get_hora_llegada();
            Log.escribir("Salida", "ENVIADO", paquete.get_id(), paquete.get_tipo(), "" + tiempo_en_centro);
        }

        // Ya se han enviado todos los paquetes, asi que la simulacion ha terminado
        Log.escribir("Salida", "FIN_SIMULACION", 0, "-", "fin");
    }
}
