public class Carrera_ambos_coches {
    public static void main(String[] args) {

       
        Pista pista = new Pista();
    
        try {
            
            Coches coche1 = new Coches("Coche 1", pista);
            Coches coche2 = new Coches("Coche 2", pista);

            
            Thread hilos_quehay[] = new Thread[2];

            hilos_quehay[0] = new Thread(coche1);
            hilos_quehay[0].setName("Hilo 0");
            hilos_quehay[1] = new Thread(coche2);
            hilos_quehay[1].setName("Hilo 1");

           
            for (int i = 0; i < hilos_quehay.length; i++)
                hilos_quehay[i].start();

            
            for (int i = 0; i < hilos_quehay.length; i++)
                hilos_quehay[i].join();

            System.out.println("Carrera finalizada");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}