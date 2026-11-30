package ax.ha.pp1.smarthome.home;

import ax.ha.pp1.smarthome.capability.BatteryPowered;
import ax.ha.pp1.smarthome.device.Device;

import java.util.*;

public class SmartHome {
    private final Map<String, Device> devices = new LinkedHashMap<>();

    public void addDevice(Device device) {
        if (device==null) {
            throw new IllegalArgumentException("device cannot be null");
        }
        if (devices.containsKey(device.getId())){
            throw new IllegalArgumentException("device already exists");
        }
        devices.put(device.getId(), device);
    }

    public Optional<Device> getDevice(String id) {
        return Optional.ofNullable(devices.get(id));
    }

    public List<Device> getAllDevices() {
        return new ArrayList<>(devices.values());
    }

    public List<Device> getDevicesInRoom(String room) {
        if (room==null) {
            return List.of();
        }
        List<Device> result = new ArrayList<>();
        for (Device device : devices.values()) {
            if (device.getRoom().equalsIgnoreCase(room)) {
                result.add(device);
            }
        }
        return result;
    }
    public List<Device> getLowBatteryDevices(int threshold) {
        List<Device> result = new ArrayList<>();
        for (Device device : devices.values()) {
            if (device instanceof BatteryPowered bp && bp.getBatteryLevel() < threshold) {
                result.add(device);
            }
        }
        return result;
    }
}