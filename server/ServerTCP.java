package actividadTPC.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerTCP {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(8800)) {
            System.out.println("Servidor Iniciado");

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Cliente Conectado");

                new ClientThread(clientSocket).start(); // ✅ concurrencia
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
