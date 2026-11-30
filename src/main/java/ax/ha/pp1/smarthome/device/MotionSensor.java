package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Activatable;
import ax.ha.pp1.smarthome.capability.BatteryPowered;

public class MotionSensor extends Device implements Activatable, BatteryPowered {
    private boolean active;
    private boolean motionDetected;
    private int batteryLevel;

    public MotionSensor(String id, String name, String room, int batteryLevel) {
        super(id, name, room);
        if (batteryLevel < 0 || batteryLevel > 100) {
            throw new IllegalArgumentException("Batterinivå måste vara mellan 0 och 100.");
        }
        this.batteryLevel = batteryLevel;
        this.active = false;
        this.motionDetected = false;
    }

    @Override
    public void activate() {
        this.active = true;
    }

    @Override
    public void deactivate() {
        this.active = false;
        this.motionDetected = false;
    }

    @Override
    public boolean isActive() {
        return active;
    }

    public void detectMotion() {
        if (this.active) {
            this.motionDetected = true;
        }
    }

    public void clearMotion() {
        this.motionDetected = false;
    }

    public boolean isMotionDetected() {
        return motionDetected;
    }

    @Override
    public int getBatteryLevel() {
        return batteryLevel;
    }

    @Override
    public String getStatus() {
        String state = active ? (motionDetected ? "aktiverad (rörelse!)" : "aktiverad") : "avaktiverad";
        return String.format("%s (%s): %s, batteri %d %%",
                getName(), getRoom(), state, batteryLevel);
    }
}