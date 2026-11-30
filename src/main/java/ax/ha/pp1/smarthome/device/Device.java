package ax.ha.pp1.smarthome.device;

public abstract class Device {
    private final String id;
    private final String name;
    private final String room;

    protected Device(String id, String name, String room) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("id must not be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name must not be null or blank");
        }
        if (room == null || room.isBlank()) {
            throw new IllegalArgumentException("room must not be null or blank");
        }
        this.id = id;
        this.name = name;
        this.room = room;
    }
    public String getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getRoom() {
        return room;
    }
    public abstract String getStatus();

    @Override
    public String toString() {
        return getStatus();
    }
}

