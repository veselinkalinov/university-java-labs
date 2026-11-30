package Lab.Lab_9;

import java.io.IOException;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class ServerDemo {

    public static void main(String[] args) throws IOException {

        int number;
        ServerSocket server = new ServerSocket(1211);
        System.out.println("Server started...");
        Socket socket = server.accept();
        System.out.println("New client connection...");
        Scanner scan = new Scanner(socket.getInputStream());
        number = scan.nextInt();
        PrintStream printout = new PrintStream(socket.getOutputStream());
        if ((number % 2) == 0) {
            printout.println("your number is even");
        } else {
            printout.println("your number is odd");
        }

        server.close();
        System.out.println("Server stopped");
        scan.close();

        // int port = 1211;
        // System.out.println("Сървърът слуша на порт " + port + "...");
        //
        // try (ServerSocket server = new ServerSocket(port);
        // Socket socket = server.accept();
        // BufferedReader in = new BufferedReader(
        // new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
        // PrintWriter out = new PrintWriter(
        // new OutputStreamWriter(socket.getOutputStream(), StandardCharsets.UTF_8),
        // true)) {
        //
        // System.out.println("Клиентът се свърза.");
        //
        // String line;
        // while ((line = in.readLine()) != null) {
        // String trimmed = line.trim();
        //
        // if ("EXIT".equalsIgnoreCase(trimmed) || "ИЗХОД".equalsIgnoreCase(trimmed)) {
        // out.println("Довиждане! Връзката приключи.");
        // System.out.println("Клиентът приключи сесията.");
        // break;
        // }
        //
        // try {
        // int number = Integer.parseInt(trimmed);
        // if (number % 2 == 0) {
        // out.println("Числото ви е четно.");
        // } else {
        // out.println("Числото ви е нечетно.");
        // }
        // } catch (NumberFormatException e) {
        // out.println("Невалиден вход: '" + trimmed + "' не е цяло число. Въведете
        // число или EXIT.");
        // }
        // }
        //
        // } catch (IOException e) {
        // System.err.println("Грешка в сървъра: " + e.getMessage());
        // }

    }

}
