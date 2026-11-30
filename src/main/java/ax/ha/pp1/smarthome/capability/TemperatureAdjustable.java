package ax.ha.pp1.smarthome.capability;


public interface TemperatureAdjustable {
    void setTargetTemperature(double celcius);
    double getTargetTemperature();
}