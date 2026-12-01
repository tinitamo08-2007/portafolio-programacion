/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;

/**
 * 
 * @author Enrique Quintana
 * @version 1.0
 *
 */
public class EmisorUDPSimple {

    public static void main(String args[]) {
        // Comprueba los argumentos
        if (args.length != 2) {
            System.err.println("Uso: java EmisorUDP maquina mensaje");
        } else try {
            // Crea el socket 
            DatagramSocket sSocket = new DatagramSocket();
            
            // Construye la dirección del socket del receptor 
            InetAddress maquina = InetAddress.getByName(args[0]);
            int puerto = 1500;
            
            // Crea el mensaje            
            byte[] cadena = args[1].getBytes();
            DatagramPacket mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
            
            // Envía el mensaje 
            sSocket.send(mensaje);                
            
            // Cierra el socket 
            sSocket.close();
            
        } catch (UnknownHostException e) {
            System.err.println("Desconocido: " + e.getMessage());
        } catch (SocketException e) {
            System.err.println("Socket: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("E/S: " + e.getMessage());
        }
    }

    /**
     * @param DatagramSocket sSocket el socket que tiene que enviar la informacion
     * @param InetAddress maquina la direccion IP de la maquina a la que le queremos enviar la informacion
     * @param int puerto el numero del puerto al que nos queremos conectar
     * @throws UnknownHostException 
     * @throws SocketException
     * @throws IOException
     */
    public static void enviarFotopolla(DatagramSocket sSocket, InetAddress maquina, int puerto) throws UnknownHostException, SocketException, IOException {
        byte[] cadena = "           ____        ".getBytes();
        DatagramPacket mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          /    \\        ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "         /      \\       ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "        /_      _\\      ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
        cadena = "          |    |         ".getBytes();
        mensaje = new DatagramPacket(cadena, cadena.length, maquina, puerto);
        sSocket.send(mensaje);
    }
}
