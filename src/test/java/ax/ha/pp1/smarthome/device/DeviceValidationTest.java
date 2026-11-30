package ax.ha.pp1.smarthome.device;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeviceValidationTest {

    @Test
    void rejectsEmptyOrBlankIdentifiers() {
        assertThrows(IllegalArgumentException.class, () -> new BasicLight("", "Lampa", "Hall"));
        assertThrows(IllegalArgumentException.class, () -> new BasicLight("id-1", "   ", "Hall"));
        assertThrows(IllegalArgumentException.class, () -> new BasicLight("id-1", "Lampa", null));
    }

    @Test
    void rejectsInvalidBrightnessAndTemperature() {
        DimmableLight light = new DimmableLight("l-1", "Golvlampa", "Vardagsrum");
        assertThrows(IllegalArgumentException.class, () -> light.setBrightness(-1));
        assertThrows(IllegalArgumentException.class, () -> light.setBrightness(101));

        assertThrows(IllegalArgumentException.class, () -> new Thermostat("t-1", "Termostat", "Sovrum", 4.9));
        Thermostat thermo = new Thermostat("t-1", "Termostat", "Sovrum", 20.0);
        assertThrows(IllegalArgumentException.class, () -> thermo.setTargetTemperature(30.1));
    }

    @Test
    void rejectsInvalidBatteryAndBlindPosition() {
        assertThrows(IllegalArgumentException.class, () -> new SmartLock("lock-1", "Lås", "Hall", -5));
        assertThrows(IllegalArgumentException.class, () -> new MotionSensor("ms-1", "Sensor", "Hall", 105));

        SmartBlind blind = new SmartBlind("b-1", "Persienn", "Vardagsrum");
        assertThrows(IllegalArgumentException.class, () -> blind.setOpenPercentage(120));
    }

    @Test
    void motionSensorOnlyDetectsWhenActive() {
        MotionSensor sensor = new MotionSensor("ms-1", "Sensor", "Hall", 80);
        sensor.detectMotion();
        assertFalse(sensor.isMotionDetected());

        sensor.activate();
        sensor.detectMotion();
        assertTrue(sensor.isMotionDetected());
    }
}