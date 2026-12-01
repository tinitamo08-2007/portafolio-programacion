import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.ArrayList;

// Un proceso lanzado desde Fabrica, con sus dos pipes
public class ProcesoHijo {

    // Atributos
    private Process proceso;
    private PrintWriter hacia_el_hijo;     // pipe para mandarle mensajes
    private BufferedReader desde_el_hijo;  // pipe para leer lo que nos escribe

    // Constructor: lanza "java -cp <classpath> <clase> <argumentos>"
    public ProcesoHijo(String nombre_clase, String[] argumentos) throws IOException {
        ArrayList<String> comando = new ArrayList<String>();
        comando.add(System.getProperty("java.home") + File.separator + "bin" + File.separator + "java");
        comando.add("-cp");
        comando.add(System.getProperty("java.class.path"));
        comando.add(nombre_clase);
        for (String argumento : argumentos) {
            comando.add(argumento);
        }

        ProcessBuilder constructor = new ProcessBuilder(comando);
        constructor.redirectError(ProcessBuilder.Redirect.INHERIT);
        proceso = constructor.start();

        hacia_el_hijo = new PrintWriter(proceso.getOutputStream(), true);
        desde_el_hijo = new BufferedReader(new InputStreamReader(proceso.getInputStream()));
    }

    // Manda una línea al hijo
    public void enviar(String mensaje) {
        hacia_el_hijo.println(mensaje);
    }

    // Devuelve una línea del hijo si ya la ha escrito, o null si todavía no hay nada
    public String leer_mensaje_si_hay() throws IOException {
        if (desde_el_hijo.ready()) {
            return desde_el_hijo.readLine();
        }
        return null;
    }

    // Espera a que el proceso termine
    public void esperar_fin() throws InterruptedException {
        proceso.waitFor();
    }
}
