package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Activatable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.List;

public class ActivateAction implements ScenarioAction {
    private final String targetRoom;

    public ActivateAction() {
        this(null);
    }

    public ActivateAction(String targetRoom) {
        this.targetRoom = targetRoom;
    }

    @Override
    public int execute(SmartHome home) {
        List<Device> targets = (targetRoom == null)
                ? home.getAllDevices()
                : home.getDevicesInRoom(targetRoom);
        int count = 0;
        for (Device device : targets) {
            if (device instanceof Activatable a) {
                a.activate();
                count++;
            }
        }
        return count;
    }
}