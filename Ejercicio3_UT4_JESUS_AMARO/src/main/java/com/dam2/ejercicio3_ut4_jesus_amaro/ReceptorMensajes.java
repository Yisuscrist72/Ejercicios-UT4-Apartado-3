package com.dam2.ejercicio3_ut4_jesus_amaro;

import java.io.*;
import java.net.Socket;

/**
 * Esta clase se encarga de escuchar los mensajes que llegan del servidor.
 * Implementa Runnable para poder ejecutarse en un hilo separado del principal.
 */
public class ReceptorMensajes implements Runnable {
    private Socket socket;

    // Constructor que recibe el socket ya conectado del cliente
    public ReceptorMensajes(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
      // Recurso try para asegurar que el BufferedReader se cierre automáticamente
        try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            String serverMsg;
            
            // Este bucle 'while' mantiene el hilo "escuchando" constantemente.
            // in.readLine() se bloquea hasta que recibe una línea de texto del servidor.
            while ((serverMsg = in.readLine()) != null) {
                System.out.println(serverMsg);
            }
        } catch (IOException e) {
            System.out.println("Se ha perdido la conexión con el servidor."); // Este bloque se ejecuta si el servidor se apaga o se pierde la conexión
        }
    }
}
