package Study.Session_13.SimpleCommandTCPServer;

import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class CommandServer {
    public void start() throws IOException {
        try (ServerSocket server = new ServerSocket(5000, 50, InetAddress.getByName("127.0.0.1"))) {
            System.out.println("Server is running...");
            while (true) {
                Socket client = server.accept();
                handleClient(client);
            }
        }
    }

    private void handleClient(Socket client) {
        try (Socket connection = client;
                Scanner input = new Scanner(connection.getInputStream());
                PrintStream output = new PrintStream(connection.getOutputStream(), true)) {
            while (input.hasNextLine()) {
                String request = input.nextLine();
                String response = processRequest(request);
                output.println(response);

                if (request.equals("EXIT")) {
                    break;
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private String processRequest(String request) {
        if (request.equals("HELLO")) {
            return "WELCOME";
        }

        if (request.equals("INFO")) {
            return "JAVA_SERVER";
        }

        if (request.equals("EXIT")) {
            return "BYE";
        }

        return "INVALID_COMMAND";

    }
}
