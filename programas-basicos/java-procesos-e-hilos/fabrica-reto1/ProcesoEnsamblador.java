import java.util.Scanner;

// Proceso que gasta una pieza y crea un producto terminado.
public class ProcesoEnsamblador {

    // Atributos
    private static String fichero_log;
    private static int piezas_disponibles = 0;    // piezas que tenemos y aún no hemos gastado
    private static int siguiente_pieza = 1;       // número de la pieza que toca gastar (llegan en orden)
    private static int huecos_en_almacen;         // huecos libres que le quedan al almacén
    private static int numero_producto = 0;       // número del último producto creado

    // Gasta una pieza y un hueco, y crea el producto
    public static void ensamblar_producto() {
        numero_producto++;
        Registro.escribir(fichero_log, "Ensamblador usa pieza #" + siguiente_pieza + " para crear producto #" + numero_producto);

        // Le decimos a Fabrica que el producto está listo para ir al almacén
        System.out.println("PRODUCTO " + numero_producto);

        // Al ensamblar gastamos una pieza y reservamos un hueco del almacén
        piezas_disponibles--;
        siguiente_pieza++;
        huecos_en_almacen--;
    }

    //solo ensamblamos si hay pieza Y hay hueco en el almacén.
    // Si falta algo, lo apuntamos en el log y contestamos NADA
    public static void intentar_ensamblar() {
        if (piezas_disponibles == 0) {
            Registro.escribir(fichero_log, "Ensamblador espera: no hay piezas");
            System.out.println("NADA");
        } else if (huecos_en_almacen == 0) {
            Registro.escribir(fichero_log, "Ensamblador espera: el almacén está lleno");
            System.out.println("NADA");
        } else {
            ensamblar_producto();
        }
    }

    public static void main(String[] args) {
        // Fabrica nos pasa el fichero de log y la capacidad del almacén.
        // Al principio el almacén está vacío, así que todos sus huecos están libres
        fichero_log = args[0];
        huecos_en_almacen = Integer.parseInt(args[1]);

        // Leemos lo que nos manda Fabrica hasta que llegue FIN
        Scanner entrada = new Scanner(System.in);
        String mensaje = entrada.nextLine();
        while (!mensaje.equals("FIN")) {
            if (mensaje.equals("ENSAMBLAR")) {
                intentar_ensamblar();
            } else if (mensaje.startsWith("PIEZA")) {
                // Ha llegado una pieza nueva, la guardamos para gastarla luego
                piezas_disponibles++;
            } else if (mensaje.equals("HUECO")) {
                // El almacén ha entregado un producto, así que vuelve a haber un hueco
                huecos_en_almacen++;
            }
            mensaje = entrada.nextLine();
        }
    }
}
