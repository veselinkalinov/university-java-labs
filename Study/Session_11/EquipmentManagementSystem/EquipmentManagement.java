package Study.Session_11.EquipmentManagementSystem;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

public class EquipmentManagement {
    private Map<String, Equipment> equipments = new HashMap<>();

    public boolean addEquipment(Equipment equipment) {
        if (equipment == null || equipment.getId() == null || equipment.getName() == null
                || equipment.getId().isEmpty() || equipment.getName().isEmpty()) {
            return false;
        }

        if (equipments.containsKey(equipment.getId())) {
            return false;
        }

        equipments.put(equipment.getId(), equipment);
        return true;
    }

    public Equipment findEquipment(String id) {
        return equipments.get(id);
    }

    public void save() throws IOException {
        try (FileOutputStream file = new FileOutputStream("equipment.bin");
                ObjectOutputStream output = new ObjectOutputStream(file)) {
            output.writeObject(equipments);
        }
    }

    @SuppressWarnings("unchecked")
    public void load() throws IOException, ClassNotFoundException {
        Map<String, Equipment> restoredEquipment;

        try (FileInputStream file = new FileInputStream("equipment.bin");
                ObjectInputStream input = new ObjectInputStream(file)) {
            Object restoredObject = input.readObject();

            if (!(restoredObject instanceof Map<?, ?>)) {
                throw new IOException("Invalid equipment file");
            }

            restoredEquipment = (Map<String, Equipment>) restoredObject;
        }

        this.equipments = restoredEquipment;
    }

    public int size() {
        return equipments.size();
    }
}
