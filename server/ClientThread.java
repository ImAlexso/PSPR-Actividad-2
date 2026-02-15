package actividadTPC.server;

import actividadTPC.util.Validator;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientThread extends Thread {

    private final Socket clientSocket;

    public ClientThread(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(clientSocket.getOutputStream());
            ObjectInputStream objectInputStream = new ObjectInputStream(clientSocket.getInputStream());

            String input = (String) objectInputStream.readObject();
            System.out.println("Mensaje Recibido: " + input);

            boolean resultado = false;

            if (input != null) {
                input = input.trim();

                if (input.length() == 9) {
                    resultado = Validator.validarDni(input);
                } else if (input.length() == 20) {
                    resultado = Validator.validarCCC(input);
                } else {
                    resultado = false;
                }
            }

            objectOutputStream.writeObject(resultado);
            objectOutputStream.flush();

            clientSocket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
