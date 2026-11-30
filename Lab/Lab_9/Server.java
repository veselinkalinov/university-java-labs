package Lab.Lab_9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class Server {
    public static void main(String args[]) {
        int port = 1234;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Sarvarat slusha na port " + port + "...");

            while (true) {
                System.out.println("Sarvarat ochakva svarzvane...");
                try (Socket connection = serverSocket.accept();
                        BufferedReader socketIn = new BufferedReader(
                                new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                        PrintWriter socketOut = new PrintWriter(
                                new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8), true)) {

                    String clientHost = connection.getInetAddress().getHostName();
                    System.out.println("Svarza se klient: " + clientHost);

                    socketOut.println("Vazmozhni komandi: ADD a b, SUB a b, PARITY a, EXIT, ИЗХОД");

                    String command;
                    while ((command = socketIn.readLine()) != null) {
                        String normalized = command.trim().toLowerCase(Locale.ROOT);
                        String[] parts = normalized.split("\\s+");

                        try {
                            switch (parts[0]) {
                                case "add":
                                case "sub":
                                    if (parts.length != 3) {
                                        socketOut.println("Greshka: Neobhodimi sa dva argumenta.");
                                        break;
                                    }
                                    int a = Integer.parseInt(parts[1]);
                                    int b = Integer.parseInt(parts[2]);

                                    if (parts[0].equals("add")) {
                                        socketOut.println((long) a + b);
                                    } else {
                                        socketOut.println((long) a - b);
                                    }
                                    break;
                                case "parity":
                                    if (parts.length != 2) {
                                        socketOut.println("Greshka: Neobhodim e edin argument.");
                                        break;
                                    }
                                    int number = Integer.parseInt(parts[1]);

                                    if (number % 2 == 0) {
                                        socketOut.println("CHETNO");
                                    } else {
                                        socketOut.println("NECHETNO");
                                    }
                                    break;
                                case "exit":
                                case "изход":
                                    if (parts.length != 1) {
                                        socketOut.println("Greshka: Komandata ne priema argumenti.");
                                        break;
                                    }
                                    System.out.println("Klientat priklyuchi sesiyata.");
                                    socketOut.println("Dovizhdane!");
                                    break;
                                case "":
                                    socketOut.println("Greshka: Prazna komanda.");
                                    break;
                                default:
                                    System.out.println("Poluchih nepoznata komanda: " + command);
                                    socketOut.println("Greshka: Nepoznata komanda.");
                                    break;
                            }
                        } catch (NumberFormatException e) {
                            socketOut.println("Greshka: Nevalidno tsyalo chislo.");
                        }

                        if ("exit".equals(normalized) || "izход".equals(normalized)) {
                            break;
                        }
                    }

                    System.out.println("Zatvaryam vrazkata s " + clientHost);
                } catch (IOException e) {
                    System.err.println("Greshka pri obsluzhvane na klient: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.err.println("Greshka pri startirane na sarvara: " + e.getMessage());
        }
    }
}
