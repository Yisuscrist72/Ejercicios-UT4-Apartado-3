package com.dam2.ejercicio3_ut4_jesus_amaro;

import java.io.*;
import java.net.*;
import java.util.Set;

public class ManejadorCliente extends Thread {

  private Socket socket; // El túnel de comunicación con este cliente específico.
  private Set<PrintWriter> clientWriters; // Referencia a la lista global de todos los clientes.
  private PrintWriter out; // El flujo de salida para enviarle mensajes a ESTE cliente.
  private int idCliente; // Guardamos el id del cliente

  public ManejadorCliente(Socket socket, Set<PrintWriter> clientWriters, int idCliente) {
    this.socket = socket;
    this.clientWriters = clientWriters;
    this.idCliente = idCliente;
  }

  @Override
  public void run() {
    try (BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
      out = new PrintWriter(socket.getOutputStream(), true);
      clientWriters.add(out);

      // Avisar a todos que un nuevo cliente entró
      broadcast("SISTEMA: El Cliente " + idCliente + " ha entrado al chat.");

      String mensaje;
      while ((mensaje = in.readLine()) != null) {
        if (mensaje.equalsIgnoreCase("exit")) {
          break;
        }

        // Formateamos el mensaje para que incluya el ID
        broadcast("Cliente " + idCliente + ": " + mensaje);
      }
    } catch (IOException e) {
      System.out.println("Error con Cliente " + idCliente);
    } finally {
      if (out != null) {
        clientWriters.remove(out);
      }
      broadcast("SISTEMA: El Cliente " + idCliente + " ha salido.");
      try {
        socket.close();
      } catch (IOException e) {
      }
    }
  }

  private void broadcast(String mensaje) {
    synchronized (clientWriters) {
      for (PrintWriter writer : clientWriters) {
        writer.println(mensaje);
      }
    }
  }
}
