package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.device.*;
import ax.ha.pp1.smarthome.home.SmartHome;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScenarioTest {
    private SmartHome home;
    private DimmableLight livingLight;
    private DimmableLight bedroomLight;
    private SmartLock frontLock;

    @BeforeEach
    void setUp() {
        home = new SmartHome();
        livingLight = new DimmableLight("v-lampa", "Golvlampa", "Vardagsrum");
        livingLight.setBrightness(90);
        bedroomLight = new DimmableLight("s-lampa", "Sänglampa", "Sovrum");
        bedroomLight.setBrightness(70);
        frontLock = new SmartLock("h-las", "Ytterdörr", "Hall", 90);
        frontLock.unlock();

        home.addDevice(livingLight);
        home.addDevice(bedroomLight);
        home.addDevice(frontLock);
    }

    @Test
    void lockActionOnlyAffectsLocks() {
        Scenario lockAll = new Scenario("Lås allt");
        lockAll.addAction(new LockAction());

        int affected = lockAll.execute(home);
        assertEquals(1, affected);
        assertTrue(frontLock.isLocked());
    }

    @Test
    void roomScopedDimActionDoesNotAffectOtherRoomsOrLocks() {
        Scenario movie = new Scenario("Filmkväll");
        movie.addAction(new DimAction("Vardagsrum", 20));

        int affected = movie.execute(home);
        assertEquals(1, affected);
        assertEquals(20, livingLight.getBrightness());
        assertEquals(70, bedroomLight.getBrightness());
        assertFalse(frontLock.isLocked());
    }
}