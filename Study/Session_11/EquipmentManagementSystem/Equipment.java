package Study.Session_11.EquipmentManagementSystem;

import java.io.Serializable;

public class Equipment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String name;
    private boolean available;

    public Equipment(String id, String name, boolean available) {
        this.id = id;
        this.name = name;
        this.available = available;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean getAvailable() {
        return available;
    }
}
