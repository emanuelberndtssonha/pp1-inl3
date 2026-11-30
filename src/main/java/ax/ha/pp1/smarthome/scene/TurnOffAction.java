// TurnOffAction.java
package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Switchable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.List;

public class TurnOffAction implements ScenarioAction {
    private final String targetRoom;

    public TurnOffAction() {
        this(null);
    }

    public TurnOffAction(String targetRoom) {
        this.targetRoom = targetRoom;
    }

    @Override
    public int execute(SmartHome home) {
        List<Device> targets = (targetRoom == null)
                ? home.getAllDevices()
                : home.getDevicesInRoom(targetRoom);
        int count = 0;
        for (Device device : targets) {
            if (device instanceof Switchable s) {
                s.turnOff();
                count++;
            }
        }
        return count;
    }
}