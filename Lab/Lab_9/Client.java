package Lab.Lab_9;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Client {
    public static void main(String args[]) {
        int port = 1234;
        String host = "localhost";

        System.out.println("Ochakvam svarzvane sas sarvara...");

        try (Socket connection = new Socket(host, port);
                Scanner keyboardIn = new Scanner(System.in, StandardCharsets.UTF_8);
                BufferedReader socketIn = new BufferedReader(
                        new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8));
                PrintWriter socketOut = new PrintWriter(
                        new OutputStreamWriter(connection.getOutputStream(), StandardCharsets.UTF_8), true)) {

            System.out.println("Svarzvaneto sas sarvara beshe uspeshno!");

            String welcome = socketIn.readLine();
            if (welcome == null) {
                System.out.println("Sarvarat zatvori vrazkata bez privetstveno saobshtenie.");
                return;
            }
            System.out.println("Saobshtenieto e: " + welcome);

            while (true) {
                System.out.print("Vavedete komanda: ");
                if (!keyboardIn.hasNextLine()) {
                    break;
                }
                String command = keyboardIn.nextLine();
                String normalized = command.trim().toLowerCase(Locale.ROOT);

                socketOut.println(command);

                System.out.println("Izchakvane na otgovor ot sarvara...");
                String answer = socketIn.readLine();
                if (answer == null) {
                    System.out.println("Sarvarat zatvori vrazkata.");
                    break;
                }
                System.out.println("Sarvarat otgovori: " + answer);

                if ("exit".equals(normalized) || "изход".equals(normalized)) {
                    break;
                }
            }

            System.out.println("Zatvaryane na vrazkata...");
        } catch (ConnectException e) {
            System.err.println("Ne moga da osashtestvya vrazka sas sarvara");
        } catch (IOException e) {
            System.err.println("Greshka v klienta: " + e.getMessage());
        }
    }
}
