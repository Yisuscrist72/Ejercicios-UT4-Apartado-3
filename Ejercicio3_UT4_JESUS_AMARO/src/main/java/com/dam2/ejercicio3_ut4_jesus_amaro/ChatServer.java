package com.dam2.ejercicio3_ut4_jesus_amaro;

import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
  
    // Designamos el puerto por donde el servidor espera que se conecten los clientes.
    private static final int puerto = 5000;
    
    // Set<PrintWriter>: Colección que no permite duplicados para guardar los flujos de los clientes.
    // HashSet<>(): Implementación rápida para añadir/quitar elementos.
    // Collections.synchronizedSet: "Envuelve" la lista para que sea segura ante el uso de múltiples hilos
    private static Set<PrintWriter> clientWriters = Collections.synchronizedSet(new HashSet<>());

    private static int contadorClientes = 0;
    
    public static void main(String[] args) {
        System.out.println("Servidor de Chat iniciado en el puerto " + puerto);

        try (ServerSocket serverSocket = new ServerSocket(puerto)) {
          // Bucle infinito para que el servidor nunca deje de aceptar clientes  
          while (true) {
                // El programa se detiene en .accept() hasta que alguien intenta conectarse
                Socket socket = serverSocket.accept();
                contadorClientes++;
                System.out.println("Nueva conexión: " + socket.getInetAddress());

                // Se crea un nuevo hilo (ManejadorCliente) para este usuario específico.
                // Esto permite que el servidor vuelva inmediatamente a .accept() para esperar al siguiente cliente,
                // mientras el hilo recién creado se encarga de hablar con el cliente actual.
                new ManejadorCliente(socket, clientWriters,contadorClientes).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
