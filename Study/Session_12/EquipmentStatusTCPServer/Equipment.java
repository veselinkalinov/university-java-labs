package Study.Session_12.EquipmentStatusTCPServer;

public class Equipment {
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
