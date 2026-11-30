package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Dimmable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.List;

public class DimAction implements ScenarioAction {
    private final String targetRoom;
    private final int brightness;

    public DimAction(int brightness) {
        this(null, brightness);
    }

    public DimAction(String targetRoom, int brightness) {
        this.targetRoom = targetRoom;
        this.brightness = brightness;
    }

    @Override
    public int execute(SmartHome home) {
        List<Device> targets = (targetRoom == null)
                ? home.getAllDevices()
                : home.getDevicesInRoom(targetRoom);
        int count = 0;
        for (Device device : targets) {
            if (device instanceof Dimmable d) {
                d.setBrightness(brightness);
                count++;
            }
        }
        return count;
    }
}