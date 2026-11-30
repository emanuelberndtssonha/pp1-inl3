# AI:ns design
Designförslag – Smarthussystem för familjen Lindqvist
Jag föreslår en objektorienterad lösning i Java där systemet byggs upp med klasser, gränssnitt och arv. Designen ska vara flexibel så att nya typer av smarta enheter kan läggas till utan att befintlig kod behöver ändras.

1. Klasser
   Device (abstrakt klass)

Basklass för alla enheter i huset.

Attribut:

id – unikt ID för varje enhet.

name – enhetens namn.

room – vilket rum enheten tillhör.

Metoder:

- getStatus() – visar enhetens aktuella status.

Lamp (klass som ärver Device)

Attribut:

isOn – om lampan är tänd.

brightness – ljusstyrka i procent (0–100), om lampan kan dimmas.

Metoder:

turnOn()

turnOff()

setBrightness(int percent)

Thermostat (ärver Device)

Attribut:

- temperature – inställd temperatur.

Metoder:

- setTemperature(double degrees) – tillåter värden mellan 5 och 30 grader.

SmartLock (ärver Device)

Attribut:

isLocked

batteryLevel

Metoder:

lock()

unlock()

MotionSensor (ärver Device)

Attribut:

isActive

batteryLevel

Metoder:

activate()

deactivate()

SmartPlug (ärver Device)

Attribut:

- isOn

Metoder:

turnOn()

turnOff()

Room

Representerar husets rum.

Attribut:

name

List<Device> devices

Metoder:

addDevice(Device device)

getDevices()

Scenario

Representerar ett scenario som kan styra flera enheter samtidigt.

Attribut:

name

List<ScenarioAction> actions

Metoder:

addAction(ScenarioAction action)

execute()

ScenarioAction

Representerar en åtgärd som ska utföras på en viss enhet. Varje åtgärd kontrollerar att enheten stöder den aktuella funktionen innan den utförs.

SmartHome

Hanterar hela huset.

Attribut:

List<Room> rooms

List<Scenario> scenarios

Metoder:

addRoom()

getDevicesInRoom()

getDevicesWithLowBattery() – returnerar enheter med mindre än 20 % batteri.

executeScenario(String name)

2. Gränssnitt
   För att skilja mellan olika funktioner används gränssnitt:

Switchable – innehåller turnOn() och turnOff(). Används av lampor och smarta uttag.

Dimmable – innehåller setBrightness(int percent). Används av dimbara lampor.

Lockable – innehåller lock() och unlock(). Används av smarta lås.

AdjustableTemperature – innehåller setTemperature(double degrees). Används av termostater.

Activatable – innehåller activate() och deactivate(). Används av rörelsesensorn.

BatteryPowered – innehåller getBatteryLevel(). Används av lås och rörelsesensorer.

3. Scenarier och utbyggbarhet
   Scenarier använder gränssnitten för att kontrollera vilka funktioner en enhet har. Exempelvis kan ett scenario försöka dimma en lampa genom att kontrollera om den implementerar Dimmable. Om enheten inte stöder funktionen hoppas åtgärden över utan att programmet kraschar.

Exempel på scenarier:

Godnatt: Släcker alla lampor, stänger av uttaget, låser dörrarna, ställer termostaterna på 18 grader och aktiverar rörelsesensorn.

Filmkväll: Dimrar vardagsrummets dimbara lampor till 20 % och släcker lamporna i köket.

Nya scenarier ska kunna skapas genom att lägga till åtgärder, utan att ändra befintliga klasser.

4. Motivering av designen
   Designen följer flera objektorienterade principer:

Inkapsling: Varje klass ansvarar för sin egen data och sina funktioner.

Arv: Gemensamma egenskaper samlas i basklassen Device, vilket minskar kodupprepning.

Polymorfism: Alla enheter kan hanteras som Device, trots att de har olika funktioner.

Interface Segregation: Små, separata gränssnitt gör att enheter bara behöver implementera funktioner de faktiskt har.

Open/Closed Principle: Nya enhetstyper, exempelvis smarta persienner, kan läggas till utan att befintlig kod behöver skrivas om.

Senare kan systemet byggas ut med exempelvis en History-klass för händelseloggning och ett EnergyMonitor-gränssnitt för energiförbrukning.

Sammanfattning: Lösningen ger ett flexibelt och utbyggbart smarthussystem där olika enheter kan styras individuellt eller genom gemensamma scenarier. Den kan enkelt demonstreras med ett terminalprogram i Java.