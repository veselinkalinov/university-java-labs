package Study.Session_12.EquipmentStatusTCPServer;

import java.io.IOException;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EquipmentManagement {

    private Map<String, Equipment> equipments = new HashMap<>();

    public EquipmentManagement() {
        equipments.put("EQ001", new Equipment("EQ001", "Oscilloscope", true));
        equipments.put("EQ002", new Equipment("EQ002", "Multimeter", false));
        equipments.put("EQ003", new Equipment("EQ003", "Signal Generator", true));
    }

    public Equipment findEquipment(String id) {
        return equipments.get(id);
    }

    public int size() {
        return equipments.size();
    }

    public String processRequest(String request) {

        if (request.equals("PING")) {
            return "PONG";
        }

        if (request.equals("COUNT")) {
            return String.valueOf(size());
        }

        if (request.matches("STATUS \\S+")) {

            String id = request.substring(7);

            Equipment equipment = findEquipment(id);

            if (equipment == null) {
                return "NOT_FOUND";
            }

            if (equipment.getAvailable() == true) {
                return "AVAILABLE";
            } else {
                return "UNAVAILABLE";
            }

        }

        if (request.equals("EXIT")) {
            return "BYE";
        }

        return "INVALID_COMMAND";
    }

    public void start() throws IOException {

        try (ServerSocket server = new ServerSocket(
                5000, 50, InetAddress.getByName("127.0.0.1"))) {

            System.out.println("Server is running...");

            while (true) {
                Socket client = server.accept();
                handleClient(client);
            }
        }
    }

    public void handleClient(Socket client) {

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
}
