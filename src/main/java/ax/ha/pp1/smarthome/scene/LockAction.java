// LockAction.java
package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Lockable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.List;

public class LockAction implements ScenarioAction {
    private final String targetRoom;

    public LockAction() {
        this(null);
    }

    public LockAction(String targetRoom) {
        this.targetRoom = targetRoom;
    }

    @Override
    public int execute(SmartHome home) {
        List<Device> targets = (targetRoom == null)
                ? home.getAllDevices()
                : home.getDevicesInRoom(targetRoom);
        int count = 0;
        for (Device device : targets) {
            if (device instanceof Lockable l) {
                l.lock();
                count++;
            }
        }
        return count;
    }
}