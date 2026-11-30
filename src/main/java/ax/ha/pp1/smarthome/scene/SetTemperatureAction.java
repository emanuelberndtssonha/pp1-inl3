package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.capability.TemperatureAdjustable;
import ax.ha.pp1.smarthome.device.Device;
import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.List;

public class SetTemperatureAction implements ScenarioAction {
    private final String targetRoom;
    private final double temperature;

    public SetTemperatureAction(double temperature) {
        this(null, temperature);
    }

    public SetTemperatureAction(String targetRoom, double temperature) {
        this.targetRoom = targetRoom;
        this.temperature = temperature;
    }

    @Override
    public int execute(SmartHome home) {
        List<Device> targets = (targetRoom == null)
                ? home.getAllDevices()
                : home.getDevicesInRoom(targetRoom);
        int count = 0;
        for (Device device : targets) {
            if (device instanceof TemperatureAdjustable t) {
                t.setTargetTemperature(temperature);
                count++;
            }
        }
        return count;
    }
}