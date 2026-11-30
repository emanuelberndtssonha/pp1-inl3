# Del C: AI-jämförelse

## Prompten
"Hela Lindqvist kravtext"
skapa en design i Java, med klasser, gränssnitt och motivering. högst en a4 lång

## Jämförelse

1. ChatGPT Använder sig utav en Lamp klass medans jag använder basic samt dimmableLight GPTs svar checkar inte om lampan kan dimmas

2. GPT använder smarthome som därav har en lista av scenarier medans jag inte har smarthome att kolla scenarion alls.
3. gpt har en egen klass ör rum som innehåller en lista med devices och låter smarthome kolla den listan medans jag har rummet som ett textfält i basklassen Device medans smarthome har alla enheter i en gemensam map.

| Skillnad | Min design | AI:ns design | Vilken är bättre, och varför? |
|---|---|---|---|
| olika mängd klasser för lampor | två klasser beroende på | en klass | min är bättre då den kollar ifall de går att dimma.|
| Beroende smarthome & scenario| enkelriktat | dubbelriktad| Min är bättre då den undviker cirkulära beroenden|
| Rumsrepresentattion| rum är ett String attribut i Device| egen room klass som innehåller egen List<device> i smart home| Min är bättre, enklare struktur utan dubbleringar|

## Svårast och tid

a och b var svårt. Det tog mest tid med b då det var mycket att behöva klura ut men a tog också väldigt lång tid då jag inser att jag inte kan det i tillräcklig nivå. så då tog det tid.

A= 3-4h
b= 4-5h
c= 1h