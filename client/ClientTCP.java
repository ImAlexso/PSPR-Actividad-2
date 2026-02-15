package actividadTPC.client;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class ClientTCP {
    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);
            boolean continuar = true;

            while (continuar) {

                System.out.println("1) Validar DNI");
                System.out.println("2) Validar CCC");
                System.out.println("0) Salir");

                char opcion = sc.next().charAt(0);
                sc.nextLine();

                while (opcion != '1' && opcion != '2' && opcion != '0') {
                    System.out.println("Marca una opción válida.");
                    opcion = sc.next().charAt(0);
                    sc.nextLine();
                }

                switch (opcion) {

                    case '0':
                        continuar = false;
                        break;

                    case '1': {

                        String dniTrimed = "";
                        boolean validoFormato = false;

                        while (!validoFormato) {
                            System.out.println("Introduce el DNI:");
                            String dni = sc.nextLine();
                            dniTrimed = dni.trim();

                            if (dniTrimed.length() != 9) {
                                System.out.println("Debe tener 9 caracteres.");
                                continue;
                            }

                            if (!validarDni(dniTrimed)) {
                                System.out.println("Formato inválido.");
                                continue;
                            }

                            validoFormato = true;
                        }

                        // NUEVA CONEXIÓN
                        Socket socket = new Socket("localhost", 8800);
                        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                        out.writeObject(dniTrimed);
                        out.flush();

                        boolean ok = (boolean) in.readObject();
                        System.out.println(ok ? "DNI válido" : "DNI no válido");

                        in.close();
                        out.close();
                        socket.close();

                        break;
                    }

                    case '2': {

                        String cccTrimed = "";
                        boolean validoFormato = false;

                        while (!validoFormato) {
                            System.out.println("Introduce el CCC:");
                            String ccc = sc.nextLine();
                            cccTrimed = ccc.trim();

                            if (cccTrimed.length() != 20) {
                                System.out.println("Debe tener 20 caracteres.");
                                continue; // 🔥 faltaba esto
                            }

                            if (!validarCCC(cccTrimed)) {
                                System.out.println("Formato inválido.");
                                continue;
                            }

                            validoFormato = true;
                        }

                        //  NUEVA CONEXIÓN
                        Socket socket = new Socket("localhost", 8800);
                        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

                        out.writeObject(cccTrimed);
                        out.flush();

                        boolean ok = (boolean) in.readObject();
                        System.out.println(ok ? "CCC válido" : "CCC no válido");

                        in.close();
                        out.close();
                        socket.close();

                        break;
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean validarDni(String dni) {
        for (int i = 0; i < dni.length() - 1; i++) {
            if (!Character.isDigit(dni.charAt(i))) {
                return false;
            }
        }
        if (!Character.isLetter(dni.charAt(dni.length() - 1))) {
            return false;
        }
        return true;
    }

    public static boolean validarCCC(String ccc) {
        for (int i = 0; i < ccc.length(); i++) {
            if (!Character.isDigit(ccc.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
