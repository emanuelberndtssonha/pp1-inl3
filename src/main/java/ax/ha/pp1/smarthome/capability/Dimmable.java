package ax.ha.pp1.smarthome.capability;

public interface Dimmable extends Switchable {
    void setBrightness(int percent);
    int getBrightness();
}
