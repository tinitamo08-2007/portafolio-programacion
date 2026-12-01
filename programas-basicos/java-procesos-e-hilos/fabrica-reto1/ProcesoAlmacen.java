import java.util.Scanner;

// Proceso que guarda los productos terminados. Tiene una capacidad limitada.
public class ProcesoAlmacen {

    // Atributos
    private static String fichero_log;
    private static int capacidad;       // máximo de productos que caben
    private static int[] productos;     // el inventario: guarda el número de cada producto
    private static int ocupados = 0;    // cuántos productos hay ahora mismo

    // Guarda el producto en el inventario, pero solo si queda sitio
    public static void guardar_producto(int numero_producto) {
        if (ocupados == capacidad) {
            // Esto no debería pasar porque el ensamblador respeta los huecos,
            // pero por si acaso el almacén comprueba por su cuenta que no se pasa
            Registro.escribir(fichero_log, "Almacén lleno: no puede guardar el producto #" + numero_producto);
            System.out.println("LLENO");
        } else {
            // Lo ponemos en la primera posición libre
            productos[ocupados] = numero_producto;
            ocupados++;
            Registro.escribir(fichero_log, "Almacén guarda producto #" + numero_producto + " (capacidad actual del almacén " + ocupados + "/" + capacidad + ")");
            System.out.println("GUARDADO");
        }
    }

    // Entrega el producto más antiguo (el primero que entró), si hay alguno
    public static void entregar_producto() {
        if (ocupados == 0) {
            // Tampoco debería pasar, porque el transporte solo pide si sabe que hay existencias
            Registro.escribir(fichero_log, "Almacén vacío: no hay nada que entregar");
            System.out.println("VACIO");
        } else {
            // Cogemos el primero y movemos todos los demás una posición hacia atrás
            // para que el hueco quede al final
            int numero_producto = productos[0];
            for (int i = 1; i < ocupados; i++) {
                productos[i - 1] = productos[i];
            }
            ocupados--;
            Registro.escribir(fichero_log, "Almacén entrega producto #" + numero_producto + " (capacidad actual del almacén " + ocupados + "/" + capacidad + ")");

            // Contestamos con el producto y cómo ha quedado el almacén (lo necesita el log del transporte)
            System.out.println("ENTREGA " + numero_producto + " " + ocupados + " " + capacidad);
        }
    }

    public static void main(String[] args) {
        // Fabrica nos pasa el fichero de log y la capacidad del almacén
        fichero_log = args[0];
        capacidad = Integer.parseInt(args[1]);
        productos = new int[capacidad];

        // Leemos lo que nos manda Fabrica hasta que llegue FIN
        Scanner entrada = new Scanner(System.in);
        String mensaje = entrada.nextLine();
        while (!mensaje.equals("FIN")) {
            if (mensaje.startsWith("PRODUCTO")) {
                // El mensaje es "PRODUCTO 7": lo partimos por el espacio y cogemos el número
                String[] partes = mensaje.split(" ");
                guardar_producto(Integer.parseInt(partes[1]));
            } else if (mensaje.equals("SACAR")) {
                entregar_producto();
            }
            mensaje = entrada.nextLine();
        }
    }
}
