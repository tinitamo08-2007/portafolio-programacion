// Hilo que crea paquetes (simula que llegan al centro) y los mete en la cola de entrada
public class Productor implements Runnable {

    // Atributos
    private Cola cola_entrada;
    private int total_paquetes;
    private int intervalo;

    // Constructor
    public Productor(Cola cola_entrada, int total_paquetes, int intervalo) {
        this.cola_entrada = cola_entrada;
        this.total_paquetes = total_paquetes;
        this.intervalo = intervalo;
    }

    @Override
    public void run() {
        String[] tipos = {"PEQUENO", "MEDIANO", "GRANDE", "FRAGIL", "URGENTE"};

        // Generamos los paquetes y los metemos en la cola de entrada
        for (int id = 1; id <= total_paquetes; id++) {
            // Elegimos un tipo al azar y creamos el paquete
            String tipo = tipos[(int) (Math.random() * tipos.length)];
            Paquete paquete = new Paquete(id, tipo, System.currentTimeMillis(), "", 0);

            // Si la cola esta llena, meter se queda esperando
            cola_entrada.meter(paquete);
            Log.escribir("Productor", "GENERADO", id, tipo, "paquete en la cola de entrada");

            // Esperamos un poco antes de que llegue el siguiente
            try {
                Thread.sleep(intervalo);
            } catch (InterruptedException e) {
                System.out.println("Error en el sleep del productor: " + e.getMessage());
            }
        }
    }
}
