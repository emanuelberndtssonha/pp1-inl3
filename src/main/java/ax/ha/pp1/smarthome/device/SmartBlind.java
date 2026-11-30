// 2. src/main/java/ax/ha/pp1/smarthome/device/SmartBlind.java
package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.Openable;

public class SmartBlind extends Device implements Openable {
    private int openPercentage;

    public SmartBlind(String id, String name, String room) {
        super(id, name, room);
        this.openPercentage = 0;
    }

    @Override
    public void open() {
        this.openPercentage = 100;
    }

    @Override
    public void close() {
        this.openPercentage = 0;
    }

    @Override
    public void setOpenPercentage(int percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Öppningsgrad måste vara mellan 0 och 100.");
        }
        this.openPercentage = percent;
    }

    @Override
    public int getOpenPercentage() {
        return openPercentage;
    }

    @Override
    public String getStatus() {
        return String.format("%s (%s): %d %% öppen", getName(), getRoom(), openPercentage);
    }
}