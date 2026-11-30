// 3. src/main/java/ax/ha/pp1/smarthome/scene/SetBlindPositionAction.java
package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.Openable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.List;

public class SetBlindPositionAction implements ScenarioAction {
    private final String targetRoom;
    private final int openPercentage;

    public SetBlindPositionAction(int openPercentage) {
        this(null, openPercentage);
    }

    public SetBlindPositionAction(String targetRoom, int openPercentage) {
        this.targetRoom = targetRoom;
        this.openPercentage = openPercentage;
    }

    @Override
    public int execute(SmartHome home) {
        List<Device> targets = (targetRoom == null)
                ? home.getAllDevices()
                : home.getDevicesInRoom(targetRoom);
        int count = 0;
        for (Device device : targets) {
            if (device instanceof Openable o) {
                o.setOpenPercentage(openPercentage);
                count++;
            }
        }
        return count;
    }
}