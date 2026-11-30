package ax.ha.pp1.smarthome;

import ax.ha.pp1.smarthome.device.*;
import ax.ha.pp1.smarthome.home.SmartHome;
import ax.ha.pp1.smarthome.scene.*;

import java.util.List;

public class Main {
    private static final List<String> ROOMS = List.of("Hall", "Vardagsrum", "Sovrum", "Kök");

    public static void main(String[] args) {
        SmartHome home = new SmartHome();

        BasicLight hallLight = new BasicLight("hall-tak", "Taklampa", "Hall");
        hallLight.turnOn();
        SmartLock frontDoor = new SmartLock("hall-ytterdorr", "Ytterdörr", "Hall", 85);
        frontDoor.unlock();
        MotionSensor hallSensor = new MotionSensor("hall-sensor", "Rörelsesensor", "Hall", 15);

        DimmableLight livingFloor = new DimmableLight("vardag-golv", "Golvlampa", "Vardagsrum");
        livingFloor.setBrightness(80);
        Thermostat livingThermo = new Thermostat("vardag-termostat", "Termostat", "Vardagsrum", 21.5);
        SmartLock patioDoor = new SmartLock("vardag-altan", "Altandörr", "Vardagsrum", 45);
        patioDoor.unlock();

        DimmableLight bedLight = new DimmableLight("sov-tak", "Taklampa", "Sovrum");
        bedLight.setBrightness(50);
        Thermostat bedThermo = new Thermostat("sov-termostat", "Termostat", "Sovrum", 20.0);

        BasicLight kitchenLight = new BasicLight("kok-tak", "Taklampa", "Kök");
        kitchenLight.turnOn();
        SmartPlug coffeeMaker = new SmartPlug("kok-kaffe", "Kaffebryggare", "Kök");
        coffeeMaker.turnOn();

        SmartBlind livingBlind= new SmartBlind("vardag-persienn", "Persienn", "Vardagsrum");
        livingBlind.open();

        home.addDevice(hallLight);
        home.addDevice(frontDoor);
        home.addDevice(hallSensor);
        home.addDevice(livingFloor);
        home.addDevice(livingThermo);
        home.addDevice(patioDoor);
        home.addDevice(bedLight);
        home.addDevice(bedThermo);
        home.addDevice(kitchenLight);
        home.addDevice(coffeeMaker);
        home.addDevice(livingBlind);

        System.out.println("=== UTGÅNGSLÄGE ===");
        printHome(home);

        System.out.println("\n=== ENHETER MED LÅGT BATTERI (< 20 %) ===");
        for (Device d : home.getLowBatteryDevices(20)) {
            System.out.println("- " + d.getStatus());
        }

        // Scenario: Filmkväll
        Scenario movieNight = new Scenario("Filmkväll");
        movieNight.addAction(new DimAction("Vardagsrum", 20));
        movieNight.addAction(new TurnOffAction("Kök"));

        int affectedMovie = movieNight.execute(home);
        System.out.printf("%n=== EFTER SCENARIO: %s (%d enheter påverkades) ===%n",
                movieNight.getName(), affectedMovie);
        printHome(home);

        // Scenario: Godnatt
        Scenario goodnight = new Scenario("Godnatt");
        goodnight.addAction(new TurnOffAction());
        goodnight.addAction(new LockAction());
        goodnight.addAction(new SetTemperatureAction(18.0));
        goodnight.addAction(new ActivateAction());

        int affectedGoodnight = goodnight.execute(home);
        System.out.printf("%n=== EFTER SCENARIO: %s (%d enheter påverkades) ===%n",
                goodnight.getName(), affectedGoodnight);
        printHome(home);
    }

    private static void printHome(SmartHome home) {
        for (String room : ROOMS) {
            System.out.println("[" + room + "]");
            for (Device device : home.getDevicesInRoom(room)) {
                System.out.println("  " + device.getStatus());
            }
        }
    }
}