package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Switchable;

public class BasicLight extends Device implements Switchable{
    private boolean on;

    public BasicLight(String id, String name, String room) {
        super(id, name, room);
        this.on = false;
    }

    @Override
    public void turnOn() {
        this.on = true;
    }
    @Override
    public void turnOff() {
        this.on = false;
    }
    @Override
    public boolean isOn() {
        return on;
    }
    @Override
    public String getStatus() {
        return String.format("%s (%s): %s", getName(), getRoom(), on ? "på" : "av");
    }
}
