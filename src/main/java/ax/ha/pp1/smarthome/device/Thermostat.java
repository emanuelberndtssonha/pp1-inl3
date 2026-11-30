package ax.ha.pp1.smarthome.device;

import ax.ha.pp1.smarthome.capability.TemperatureAdjustable;

public class Thermostat extends Device implements TemperatureAdjustable {
    private double targetTemperature;

    public Thermostat(String id, String name, String room, double initialTemp) {
        super(id, name, room);
        setTargetTemperature(initialTemp);
    }

    @Override
    public void setTargetTemperature(double celsius) {
        if (celsius < 5.0 || celsius > 30.0) {
            throw new IllegalArgumentException("Temperatur måste vara mellan 5 och 30 grader.");
        }
        this.targetTemperature = celsius;
    }

    @Override
    public double getTargetTemperature() {
        return targetTemperature;
    }

    @Override
    public String getStatus() {
        return String.format("%s (%s): %.1f °C", getName(), getRoom(), targetTemperature);
    }
}

