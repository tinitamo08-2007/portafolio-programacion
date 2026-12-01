import java.util.ArrayList;

// Cola compartida entre hilos, con un tamaño maximo.
// Si esta llena, el que mete se espera. Si esta vacia, el que saca se espera.
public class Cola {

    // Atributos
    private ArrayList<Paquete> paquetes;
    private int tamano_maximo;

    // Constructor
    public Cola(int tamano_maximo) {
        this.paquetes = new ArrayList<Paquete>();
        this.tamano_maximo = tamano_maximo;
    }

    // Mete un paquete en la cola .si esta llena, el hilo se queda esperando hasta que haya hueco
    public synchronized void meter(Paquete paquete) {
        // Mientras este llena nos esperamos hasta que haya hueco
        while (paquetes.size() >= tamano_maximo) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Error esperando para meter: " + e.getMessage());
            }
        }
        paquetes.add(paquete);
        // Avisamos a los que estaban esperando
        notifyAll();
    }

    // Saca el primer paquete de la cola
    public synchronized Paquete sacar() {
        // Mientras este vacia nos esperamos
        while (paquetes.size() == 0) {
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Error esperando para sacar: " + e.getMessage());
            }
        }
        Paquete paquete = paquetes.remove(0);
        // Avisamos a los que estaban esperando
        notifyAll();
        return paquete;
    }
}
