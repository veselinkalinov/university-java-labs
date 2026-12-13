package Study.Session_12.EquipmentStatusTCPServer;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        EquipmentManagement management = new EquipmentManagement();

        try {
            management.start();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
