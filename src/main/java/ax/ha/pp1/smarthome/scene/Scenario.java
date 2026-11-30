package ax.ha.pp1.smarthome.scene;

import ax.ha.pp1.smarthome.home.SmartHome;

import java.util.ArrayList;
import java.util.List;

public class Scenario {
    private final String name;
    private final List<ScenarioAction> actions = new ArrayList<>();

    public Scenario(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Scenarionamn får inte vara tomt.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addAction(ScenarioAction action) {
        if (action == null) {
            throw new IllegalArgumentException("Åtgärd får inte vara null.");
        }
        actions.add(action);
    }

    public int execute(SmartHome home) {
        int affectedCount = 0;
        for (ScenarioAction action : actions) {
            affectedCount += action.execute(home);
        }
        return affectedCount;
    }
}
