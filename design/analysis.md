# Del A: Genomspelningar

(Gör först en substantiv- och verbanalys av kravtexten som stöd för klassdiagrammet. Den lämnas inte in. Spela sedan igenom de två händelserna nedan i klassdiagrammet.)

## Genomspelning: Godnatt

1. Klientkoden i Main anropar goodnightScenario.execute(home) direkt på Scenario objektet i paketet "scene" och skickar med SmartHome-instansen som parameter 
2. Scenariot itererar igenom sin lista av ScenarioAction objekt (TurnOffAction, LockAction, SetTemperatureAction, ActivateAction) och anropar action.execute(home) på varje åtgärd i tur och ordning.
3. Hur åtgärden når lamporna: TurnOffAction har targetRoom = null (gäller hela hemmet) och hämtar därför alla enheter via home.getAllDevices(). För varje Device kontrollerar åtgärden if (device instanceof Switchable s) – utan att känna till några konkreta enhetsklasser. Eftersom BasicLight, DimmableLight (via arv från Switchable) och SmartPlug alla implementerar Switchable, anropas s.turnOff() på dem. Lås, termostater och sensorer uppfyller inte instanceof Switchable och ignoreras.

## Genomspelning: persiennen

1. Ett nytt gränssnitt (t.ex. Openable med metoderna open(), close() och setPosition(int percent)) läggs till i paketet capability.
2. En ny konkret enhetsklass SmartBlind skapas i paketet device. Den ärver från klassen Device (och får därmed id, name, room samt krav på getStatus()) och implementerar Openable (samt vid behov BatteryPowered).
3. En ny åtgärdsklass SetBlindPositionAction skapas i paketet scene och implementerar ScenarioAction.
4. Ingen befintlig kod ändras: SmartHome, Device, Scenario och samtliga befintliga enheter och åtgärder förblir helt orörda.