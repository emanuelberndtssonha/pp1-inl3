package ax.ha.pp1.smarthome.home;

import ax.ha.pp1.smarthome.device.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SmartHomeTest {
    private SmartHome home;

    @BeforeEach
    void setUp() {
        home = new SmartHome();
        home.addDevice(new BasicLight("hall-lampa", "Taklampa", "Hall"));
        home.addDevice(new SmartLock("hall-las", "Ytterdörr", "Hall", 15));
        home.addDevice(new MotionSensor("hall-sensor", "Rörelsesensor", "Hall", 80));
        home.addDevice(new DimmableLight("vardag-lampa", "Golvlampa", "Vardagsrum"));
    }

    @Test
    void rejectsDuplicateDeviceIds() {
        assertThrows(IllegalArgumentException.class,
                () -> home.addDevice(new BasicLight("hall-lampa", "Annan lampa", "Kök")));
    }

    @Test
    void findsDeviceByIdAndFiltersByRoom() {
        assertTrue(home.getDevice("vardag-lampa").isPresent());
        assertTrue(home.getDevice("finns-inte").isEmpty());

        List<Device> hallDevices = home.getDevicesInRoom("Hall");
        assertEquals(3, hallDevices.size());
    }

    @Test
    void findsLowBatteryDevicesBelowTwentyPercent() {
        List<Device> lowBattery = home.getLowBatteryDevices(20);
        assertEquals(1, lowBattery.size());
        assertEquals("hall-las", lowBattery.get(0).getId());
    }
}