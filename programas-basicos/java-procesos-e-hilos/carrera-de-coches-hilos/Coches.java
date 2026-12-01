import java.time.LocalDateTime;

class Coches implements Runnable {

    String nombre;
    Pista pista;
    
    Coches() {
        this.nombre = "";
    }

    Coches(String nombre, Pista pista) {
        this.nombre = nombre;
        this.pista = pista;
    }

    @Override
    public void run() {
        try {
            Thread hiloActual = Thread.currentThread();
            System.out.println("Iniciando el hilo " + hiloActual.getName() + ": " + this.nombre );

            
            synchronized (pista) {
                System.out.println( " - " + this.nombre + " ENTRO en la pista a la hora " + LocalDateTime.now());
                Thread.sleep(5000);

                System.out.println(" - " + this.nombre + " SALIO de la pista a la hora " + LocalDateTime.now());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}