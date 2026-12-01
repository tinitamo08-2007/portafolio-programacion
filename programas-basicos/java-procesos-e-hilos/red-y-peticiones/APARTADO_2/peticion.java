import java.net.MalformedURLException;
import java.net.URL;

class peticion {
    public static void main(String[] args) {
        mostrarDatos("https://es.wikipedia.org/wiki/Alan_Turing");
        mostrarDatos("http://www.upv.es");
        mostrarDatos("ftp://ftp.acc.umu.se");
    }

    public static void mostrarDatos(String ruta) {
        URL url = null;
        try {
            url = new URL(ruta);
        } catch (MalformedURLException ex) {
            System.out.println("Ruta no accesible");
        }
        System.out.println(url.toString());
        System.out.println("Protocolo: " + url.getProtocol());
        System.out.println("Nombre del equipo: " + url.getHost());
        System.out.println("Puerto: " + url.getDefaultPort() + " Defecto: " + url.getPort());
        System.out.println("Archivo solicitado: " + url.getFile());
    }
}