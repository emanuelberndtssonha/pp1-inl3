package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Dimmable;

public class DimmableLight extends Device implements Dimmable {
    private int brightness;

    public DimmableLight(String id, String name, String room) {
        super(id, name, room);
        this.brightness = 0;
    }

    @Override
    public void turnOn() {
        if (this.brightness == 0) {
            this.brightness = 100;
        }
    }

    @Override
    public void turnOff() {
        this.brightness = 0;
    }

    @Override
    public boolean isOn() {
        return brightness > 0;
    }

    @Override
    public void setBrightness(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Ljusstyrka måste vara mellan 0 och 100.");
        }
        this.brightness = percent;
    }

    @Override
    public int getBrightness() {
        return brightness;
    }

    @Override
    public String getStatus() {
        if (!isOn()) {
            return String.format("%s (%s): av", getName(), getRoom());
        }
        return String.format("%s (%s): på, %d %%", getName(), getRoom(), brightness);
    }
}

