package com.dam2.ejercicio3_ut4_jesus_amaro;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) {

        // Se crea la conexión del cliente hacia el servidor.
        // Si el servidor no esta iniciado salta directamente al catch indicando el error.
        try (Socket socket = new Socket("localhost", 5000)) {

            // Iniciar hilo externo para recibir mensajes en tiempo real
            new Thread(new ReceptorMensajes(socket)).start();

            // Lógica de escritura en el hilo principal
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner scanner = new Scanner(System.in);

            while (true) {
                String input = scanner.nextLine(); // Espera a que puses el ENTER para enviar el mensaje
                out.println(input); // Envia el texto al pulsar el ENTER
                if (input.equalsIgnoreCase("exit")) break; // Rompe el bucle si escribes 'exit'.
            }

        } catch (IOException e) {
            System.err.println("Error al conectar: " + e.getMessage()); // Mensaje de error.
        }
    }
}