import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

public class ComprobarRed {

    public static void main(String[] args) throws UnknownHostException, SocketException {
        try {
            String tu_companyero = "172.16.1.100";
            String web = "www.wikipedia.org";
            InetAddress yo = InetAddress.getLocalHost();

            System.out.println("Yo soy " + yo.getHostName());
            System.out.println("Mi direccion es " + yo.getHostAddress());

            InetAddress companyero = InetAddress.getByName(tu_companyero);
            InetAddress wikipedia = InetAddress.getByName(web);

            if (companyero.isReachable(3000)) {
                System.out.println("Llego sin problemas al compañero " + companyero);
            }

            if (wikipedia.isReachable(3000)) {
                System.out.println("Llego sin problemas a wikipedia " + wikipedia);
            }

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
    }
}
