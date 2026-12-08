package Study.Session_11.EquipmentManagementSystem;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        EquipmentManagement management = new EquipmentManagement();
        Equipment first = new Equipment("EQ001", "Oscilloscope", true);
        Equipment second = new Equipment("EQ002", "Multimeter", false);
        Equipment third = new Equipment("EQ003", "Signal Generator", true);

        check("Add EQ001", true, management.addEquipment(first));
        check("Add EQ002", true, management.addEquipment(second));
        check("Add EQ003", true, management.addEquipment(third));

        check("Duplicate ID", false,
                management.addEquipment(new Equipment("EQ001", "Other", true)));

        check("Null equipment", false, management.addEquipment(null));

        check("Empty ID", false,
                management.addEquipment(new Equipment("", "Other", true)));

        check("Empty name", false,
                management.addEquipment(new Equipment("EQ004", "", true)));

        try {
            management.save();

            EquipmentManagement restored = new EquipmentManagement();

            check("Initially empty", true, restored.size() == 0);

            restored.load();

            check("Restored count", true, restored.size() == 3);

            check("Restored EQ001", true,
                    sameState(first, restored.findEquipment("EQ001")));

            check("Restored EQ002", true,
                    sameState(second, restored.findEquipment("EQ002")));

            check("Restored EQ003", true,
                    sameState(third, restored.findEquipment("EQ003")));

            check("Unknown ID returns null", true,
                    restored.findEquipment("EQ999") == null);

            check("Same object reference", false,
                    first == restored.findEquipment("EQ001"));

            File file = new File("equipment.bin");

            if (!file.delete()) {
                throw new IOException("Cannot delete test file");
            }

            try {
                restored.load();
                check("Missing file exception", true, false);
            } catch (FileNotFoundException e) {
                check("Missing file exception", true, true);
            }

            check("State after missing file", true,
                    restored.size() == 3
                            && sameState(first, restored.findEquipment("EQ001"))
                            && sameState(second, restored.findEquipment("EQ002"))
                            && sameState(third, restored.findEquipment("EQ003")));

            try (FileOutputStream output = new FileOutputStream("equipment.bin")) {
                output.write(new byte[] { 1, 2, 3, 4 });
            }

            try {
                restored.load();
                check("Corrupted file exception", true, false);
            } catch (IOException e) {
                check("Corrupted file exception", true, true);
            }

            check("State after corrupted file", true,
                    restored.size() == 3
                            && sameState(first, restored.findEquipment("EQ001"))
                            && sameState(second, restored.findEquipment("EQ002"))
                            && sameState(third, restored.findEquipment("EQ003")));

            management.save();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }

    private static boolean sameState(Equipment expected, Equipment actual) {
        return actual != null
                && expected.getId().equals(actual.getId())
                && expected.getName().equals(actual.getName())
                && expected.getAvailable() == actual.getAvailable();
    }

    private static void check(String test, boolean expected, boolean actual) {
        System.out.println(test + ": expected=" + expected + ", actual=" + actual
                + " -> " + (expected == actual ? "PASS" : "FAIL"));
    }
}
