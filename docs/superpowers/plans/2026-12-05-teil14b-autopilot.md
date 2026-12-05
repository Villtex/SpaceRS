# Teil 14b – Autopilot Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Im Systemraum fliegt ein Autopilot das Schiff mit dessen eigenen Triebwerken bis kurz vor die Atmosphäre des am
Navigationscomputer gewählten Körpers und hält dort an.

**Architecture:** Neues Flag `autopilot` am `Ship` (gespeichert, mit `ShipsPayload` zum Client). Neue Klasse
`de.spacers.ship.Autopilot`: reine Rechnung (Haltepunkt, Soll-Geschwindigkeit) plus Server-Teil (Abschalten, Soll-
Geschwindigkeit in Weltkoordinaten). `ShipPhysics.thrust` nimmt mit Autopilot statt der Tasten die Abweichung von der
Soll-Geschwindigkeit (`Thrust.axis` mit `assist=true` und `v − v_soll`) und giert die stärkere der Längs-Triebwerks-
seiten in Schubrichtung. Taste N im Steuerstand, Zeile im HUD.

**Tech Stack:** Java 25, NeoForge 26.3, JOML, JUnit 5.

**Spec:** `docs/superpowers/specs/2026-12-05-teil14b-autopilot-design.md`

## Global Constraints

- Nur im Systemraum (`CelestialBody.SYSTEM`) einschaltbar, nur mit Ziel am Navigationscomputer (`ShipPhysics.target`).
- Kein Schummeln: dieselben Triebwerke, derselbe Treibstoff (`burn`), derselbe Kreisel, dieselben Geschwindigkeits-
  grenzen (`MAX_SPEED`, `TRAVEL_SPEED`) wie beim Fliegen von Hand.
- Haltepunkt: `reach + min(100, reach / 2)` vom Mittelpunkt (`NavMenu.reach`); `/2`, damit er bei kleinen Monden
  (Phobos 80, Deimos 60) innerhalb des Mitnahme-Bereichs (`Space.INFLUENCE` · reach) liegt.
- Code/Kommentare/`en_us` Englisch, dazu `de_de`; Doku und Commits Deutsch.

## Festlegungen beim Planen (in `docs/ENTWURF.md` 12 eintragen, Task 4)

- Kein Vorhalt auf die Bahn: Der Haltepunkt wird jeden Tick neu aus der aktuellen Lage des Körpers bestimmt. Im
  Mitnahme-Bereich ist `drift` ohnehin relativ zum Körper; draußen ist der Körper (≤ 0,6 Blöcke/Tick) gegen 10
  Blöcke/Tick vernachlässigbar. Weicht vom Entwurf („Zielpunkt mit Vorhalt“) ab, Wirkung gleich.
- Nur Gieren, kein Nicken/Rollen: Das Schiff bleibt waagrecht (Mitfahrer stehen), Höhenunterschiede fliegen die
  Hoch/Runter-Triebwerke.
- Bremsen durch Wenden: Die stärkere Seite der Längstriebwerke (vorn oder hinten schiebend) zeigt in die nötige
  Schubrichtung; eine Wende (180° bei `MAX_TURN`) wird beim Bremsweg mit eingerechnet.
- Der Rand eines Mitnahme-Bereichs kappt die Geschwindigkeit ohnehin auf `MAX_SPEED`; die Rechnung nutzt das.
- Ankunft: Autopilot aus, Flugassistent an (hält das Schiff).

## Review Focus

1. Ziel ist ein kleiner Mond (Phobos): Haltepunkt muss im Mitnahme-Bereich liegen, sonst treibt das Schiff ab –
   Test `standoffInsideInfluence` (Task 1).
2. Schiff ohne Rückwärts-Triebwerke: muss wenden und trotzdem vor der Atmosphäre stehen – Testflug Task 4 mit einem
   Schiff nur mit Heck-Triebwerken.
3. Schwaches Schiff, das aus 1,5 Blöcken/Tick nicht rechtzeitig bremsen kann: Soll-Geschwindigkeit innen darf nie über
   dem liegen, was bis zum Haltepunkt abzubremsen ist – Test `slowsBeforeStop` (Task 1).
4. Pilot steht auf: Autopilot fliegt weiter (Vorwärts aus dem Steuerstand) – Testflug Task 4 ohne Pilot.
5. Treibstoff leer / Navigationscomputer abgebaut während des Flugs: Autopilot aus, Schiff treibt – RCON in Task 4.
6. Weg führt durch die Atmosphäre eines anderen Körpers: nicht abgedeckt (Nicht-Ziel), in `docs/TODO.md` notieren.

---

### Task 1: Rechnung (reines Java)

**Files:**
- Create: `src/main/java/de/spacers/ship/Autopilot.java`
- Test: `src/test/java/de/spacers/ship/AutopilotTest.java`

**Interfaces:**
- Produces: `static double standoff(double reach)` → `reach + min(100, reach / 2)`.
- Produces: `static double speed(double distance, double inner, double speed, double nearAccel, double farAccel)` –
  Soll-Geschwindigkeit (Blöcke/Tick) auf den Haltepunkt zu. `distance` bis zum Haltepunkt, `inner` = Strecke vom Rand
  des Mitnahme-Bereichs bis zum Haltepunkt (0, wenn schon drin oder kein Bereich), `speed` = aktuelle Geschwindigkeit,
  Beschleunigungen in Blöcke/Tick² (`near` ohne, `far` mit Reiseantrieb). Rechnung:
  - `turn = speed * TURN_TICKS` (`TURN_TICKS = 180 / ShipPhysics.MAX_TURN`), je Tick bei Bremsbeginn noch geflogen.
  - innen (`distance <= inner` oder `inner == 0`): `sqrt(2 · BRAKE · near · max(0, distance − turn))`.
  - außen: `edge = min(MAX_SPEED, sqrt(2 · BRAKE · near · inner))`,
    `sqrt(edge² + 2 · BRAKE · far · max(0, distance − inner − turn))`.
  - `BRAKE = 0.5` (halbe Bremskraft als Reserve). Ergebnis begrenzt auf `TRAVEL_SPEED`.

- [ ] **Step 1: Tests schreiben** (`AutopilotTest`)
  - `standoffInsideInfluence`: für reach 60, 80, 660, 1500, 2200 gilt `standoff(r) < Space.INFLUENCE * r` und
    `standoff(r) > r`; `standoff(660) == 760`, `standoff(80) == 120`.
  - `stopsAtPoint`: `speed(0, 0, 0, 0.01, 0.1) == 0`.
  - `slowsBeforeStop`: innen, `near = 0.005`: für d = 10, 50, 200 ist `speed(d, 1000, 0, 0.005, 0.05)²/(2·0.005) <= d`
    (aus Soll-Geschwindigkeit mit voller Bremskraft rechtzeitig still).
  - `fastFarAway`: `speed(20000, 500, 0, 0.005, 0.05) == ShipPhysics.TRAVEL_SPEED`.
  - `edgeSpeedCapped`: `speed(500, 500, 0, 1, 1) <= ShipPhysics.MAX_SPEED`.
  - `turnCountsWhenFast`: `speed(1000, 0, 10, 0.01, 0.1) < speed(1000, 0, 0, 0.01, 0.1)`.
- [ ] **Step 2:** `./gradlew test --tests de.spacers.ship.AutopilotTest -q` → schlägt fehl (Klasse fehlt).
- [ ] **Step 3:** `Autopilot` mit den zwei Methoden schreiben (`final class`, privater Konstruktor, Konstanten wie oben).
- [ ] **Step 4:** Tests laufen grün.
- [ ] **Step 5:** Commit „Teil 14b (work in progress): Autopilot-Rechnung mit Tests“.

### Task 2: Flag am Schiff, Server-Logik, Schub

**Files:**
- Modify: `src/main/java/de/spacers/ship/Ship.java` (Feld `boolean autopilot` als letztes Record-Feld,
  `Codec.BOOL.optionalFieldOf("autopilot", false)`, alle `with*`-Methoden, neue `withAutopilot(boolean)`)
- Modify: `src/main/java/de/spacers/ship/Shipyard.java:134,174` (neue Ships: `false` bzw. `ship.autopilot()`)
- Modify: `src/main/java/de/spacers/ship/ShipPhysics.java` (`Body` + `@Nullable Direction facing` des ersten
  Steuerstands; `travelling` auch mit `ship.autopilot()`; `step` ruft `Autopilot.update`; `thrust` siehe unten)
- Modify: `src/main/java/de/spacers/ship/Autopilot.java`
- Modify: `src/main/java/de/spacers/ship/ShipCommands.java` (`/spacers ship autopilot <id> <on>` wie `assist`, für RCON)

**Interfaces:**
- Consumes: `Autopilot.standoff`, `Autopilot.speed` (Task 1).
- Produces: `Ship.autopilot()`, `Ship.withAutopilot(boolean)`.
- Produces: `static Ship Autopilot.update(ServerLevel level, Ship ship, ShipPhysics.Body body, ShipyardData.@Nullable Control control)`
  – gibt das Schiff mit `autopilot=false` (bei Ankunft zusätzlich `assist=true`) zurück, wenn: nicht im Systemraum,
  kein Ziel (`ShipPhysics.target`), Ziel nicht im Register, kein Steuerstand (`facing == null`), Treibstoff 0
  (`ShipPhysics.fuel`), Pilot drückt eine Flug- oder Drehtaste (`Input` vorwärts/rückwärts/links/rechts/springen/
  sprinten oder `control.keys() != 0`), oder angekommen (≤ 3 Blöcke vom Haltepunkt und `drift` < 0,05). Sonst
  unverändert. Abschalten sagt es dem Piloten in der Aktionsleiste (Schlüssel `message.spacers.autopilot.<grund>`:
  `arrived`, `fuel`, `target`, `manual`).
- Produces: `static Vector3d Autopilot.velocity(ServerLevel level, Ship ship, ShipPhysics.Body body, double nearAccel, double farAccel)`
  – Soll-Geschwindigkeit, Welt, Blöcke/Tick: Richtung zum Haltepunkt
  `C + normalize(Schiff − C) · standoff(reach)`, Betrag `speed(...)`. `inner = max(0, INFLUENCE·reach − standoff)`,
  wenn das Schiff außerhalb von `INFLUENCE·reach` ist, sonst 0.
- Änderung in `thrust`, nur wenn `ship.autopilot()`:
  - `fwd = control != null ? control.forward() : body.facing()`.
  - `near = max(cap[fwd], cap[fwd.opposite]) / mass` ohne Boost, `far = near · TRAVEL_BOOST`, umgerechnet in
    Blöcke/Tick² (`· TICK²`).
  - Alle drei Achsen: `Thrust.axis(0, true, v_achse − soll_achse, hold, …)` mit `soll` = `velocity(...)` schiffslokal in
    m/s (statt `v_achse`); `grounded` gilt nicht.
  - Gieren: Ziel-Giergeschwindigkeit = Winkel zwischen der stärkeren Längsseite (vorn, wenn `cap[fwd] >= cap[back]`,
    sonst hinten) und der waagrechten Richtung von `soll − v` (bei |soll − v| < 0,01 die Richtung zum Haltepunkt),
    mal `LEVEL_RATE`, begrenzt auf `MAX_TURN` – an der Stelle von `i == 1` in der Kreiselschleife; Nicken/Rollen wie
    mit Assistent (aufrichten).

- [ ] **Step 1:** `Ship`-Feld, Codec, `with*`; `Shipyard`-Aufrufe; kompilieren
  (`CI=true ./gradlew compileJava -q > build.log 2>&1; grep -n 'error:' build.log | head`).
- [ ] **Step 2:** `Body.facing`, `travelling`, `Autopilot.update`/`velocity`, Änderung in `thrust`, Aufruf
  `ship = Autopilot.update(level, ship, body, control)` am Anfang von `step` (nur wenn `ship.autopilot()`).
- [ ] **Step 3:** Befehl `autopilot`; Texte `message.spacers.autopilot.*` in `en_us`/`de_de`.
- [ ] **Step 4:** `CI=true ./gradlew build` grün (inkl. aller JUnit).
- [ ] **Step 5:** Commit „Teil 14b (work in progress): Autopilot fliegt (Server)“.

### Task 3: Taste und HUD

**Files:**
- Modify: `src/main/java/de/spacers/ship/AssistPayload.java` (`boolean travel` → `int mode`: 0 Assistent,
  1 Reiseantrieb, 2 Autopilot; `ByteBufCodecs.VAR_INT`). Autopilot einschalten nur im Systemraum mit Ziel, sonst
  Aktionsleiste `message.spacers.autopilot.space` bzw. `.target`; ausschalten immer.
- Modify: `src/main/java/de/spacers/client/ShipHud.java` (Taste `AUTOPILOT`, `key.spacers.autopilot`, `KEY_N`; Zeile
  „AUTOPILOT“ AN (grün)/AUS (grau) unter Reiseantrieb; dritte Tastenzeile `hud.spacers.keys2` um `%s autopilot`)
- Modify: `src/main/java/de/spacers/client/SpaceRSClient.java:92` (Taste registrieren)
- Modify: `src/main/resources/assets/spacers/lang/en_us.json`, `de_de.json`

- [ ] **Step 1:** Payload, Taste, HUD-Zeile, Texte.
- [ ] **Step 2:** `CI=true ./gradlew build` grün.
- [ ] **Step 3:** Commit „Teil 14b (work in progress): Autopilot-Taste und HUD“.

### Task 4: Prüfen im Spiel, Abschluss

- [ ] **Step 1 (Server, RCON, `server-tests-263`, `ship-physics`):** Im Systemraum frei schwebendes Schiff nur mit
  Heck-Triebwerken, Tank (per `data merge` gefüllt), Steuerstand, Navigationscomputer (Ziel `spacers:moon` per
  `data merge`) nahe der Erde zusammensetzen; `/spacers ship autopilot <id> true`; alle paar Sekunden
  `/spacers ship list` und Abstand zum Mond-Mittelpunkt notieren. Erwartet: Wende vor dem Bremsen, Halt zwischen 660
  und 1320 vom Mittelpunkt, kein Dimensionswechsel, danach mit dem Mond mitgeführt, Autopilot aus.
- [ ] **Step 2:** Abbrüche: Tank leeren → aus; Navigationscomputer abbauen → aus; Befehl im Overworld → nicht an.
- [ ] **Step 3 (Testclient, `headless-client`):** Einschalten per N als Pilot, HUD-Zeile, Abbruch durch W; Screenshot
  `docs/bilder/teil14b-autopilot.png`.
- [ ] **Step 4:** `docs/ENTWURF.md` 12 (Festlegungen oben), `docs/TODO.md` (Weg durch fremde Atmosphäre, Ankunftszeit
  ohne Bahnbewegung), Status in `docs/PLAN.md` und `README.md`, Skill `ship-physics` um den Autopiloten ergänzen,
  `/ponytail-review`, `graphify update .`, `CI=true ./gradlew build`, Commit „Teil 14b erledigt: Autopilot“, Push.
