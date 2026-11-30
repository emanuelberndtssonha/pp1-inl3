package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.BatteryPowered;
import ax.ha.pp1.smarthome.capability.Lockable;

public class SmartLock extends Device implements Lockable, BatteryPowered {
    private boolean locked;
    private int batteryLevel;

    public SmartLock(String id, String name, String room, int batteryLevel) {
        super(id, name, room);
        if (batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Batterinivå måste vara mellan 0 och 100.");
        }
        this.batteryLevel = batteryLevel;
        this.locked = true;
    }

    @Override
    public void lock() {
        this.locked = true;
    }

    @Override
    public void unlock() {
        this.locked = false;
    }

    @Override
    public boolean isLocked() {
        return locked;
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public String getStatus() {
        return String.format("%s (%s): %s, batteri %d %%",
                getName(), getRoom(), locked ? "låst" : "olåst", batteryLevel);
    }
}
