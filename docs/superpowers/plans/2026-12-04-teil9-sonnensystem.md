# Teil 9 – Sonnensystem sichtbar, Reisen: Detailplan

> **For agentic workers:** REQUIRED SUB-SKILL: superpowers:executing-plans (in dieser Session selbst umgesetzt).

**Goal:** Alle freigegebenen Himmelskörper kreisen im Systemraum und sind dort als Kugeln zu sehen; Sternenhimmel;
Overworld-Himmel wird über der Bauhöhe dunkel; Reiseantrieb mit Grenzen nach gemessener Chunk-Last.

**Architecture:** Umlauf = reine Funktion der Spielzeit (`level.getGameTime()`), Server und Client rechnen gleich;
die Registry `spacers:celestial_body` geht an den Client. Schiffe nahe an einem Körper werden um dessen Bewegung
verschoben (wie ein Mitfahrer). Darstellung im Systemraum über `SubmitCustomGeometryEvent` mit eigener Pipeline
(Position+Farbe, Rückseiten weg, Tiefentest ohne Tiefe schreiben): jeder Körper wird in seiner Richtung auf einen
Abstand innerhalb der Sichtweite projiziert (Winkelgröße bleibt), von fern nach nah gezeichnet. Overworld-Himmel über
eine Positions-Ebene der Vanilla-Umgebungsattribute (Mixin in `EnvironmentAttributeSystem.addDynamicLayers`).

**Spec:** `docs/ENTWURF.md` 6.3, 6.5, 6.7; Steckbriefe `docs/planeten/*.md` (freigegeben 04.12.2026).

## Stand

Alle Tasks erledigt (04.12.2026); Ergebnis und Messwerte im Status von `docs/PLAN.md`, Teil 9.

## Teilung

- **9a** Körper, Umläufe, Mitnehmen, Darstellung, Sterne, Overworld-Himmel.
- **9b** Reiseantrieb, Messung der Chunk-Last (TPS, geladene Chunks), Geschwindigkeitsgrenzen.

## Global Constraints

- Werte nur aus den freigegebenen Steckbriefen. Neue JSON-Felder optional (`optionalFieldOf`), alte Dateien laden.
- Keine Konfigurationswerte; Zahlen als Konstanten. Code/Kommentare Englisch, Doku Deutsch.
- Umlauf in der xz-Ebene, gegen den Uhrzeigersinn von oben: Winkel = `phase + 360° · Zeit / period`,
  Lage = Eltern-Mitte + `distance · (cos, 0, sin)`.

## Review Focus

- Elternkörper im Kreis → `centre` darf nicht endlos laufen (Tiefe begrenzen).
- Schiff an der Grenze des Mitnahme-Bereichs: kein Sprung, nur die Mitnahme fällt weg.
- Rückkehr in die Atmosphäre eines bewegten Körpers: Abstand zur Mitte zur aktuellen Zeit.
- Kamera sehr nah an einem Körper (knapp außerhalb der Atmosphäre): Kugel nicht vor der Nahebene abgeschnitten.
- Client ohne Registry-Eintrag (Datapack eines anderen Servers): nichts zeichnen, kein Absturz.

---

### Task 1: Datenformat, Umläufe, Registry an den Client

**Files:** `ship/CelestialBody.java`, `SpaceRS.java`, `data/spacers/spacers/celestial_body/*.json` (18 Körper),
`docs/planeten/*.md` (16 neue Steckbriefe „nur sichtbar“), Test `CelestialBodyTest`.

- Felder: `period` (Ticks, 0 = steht), `phase` (Grad), `color` (RGB-Int, Standard grau), `ring` (Außenradius, 0 = kein).
- `static Vector3d orbit(double distance, double period, double phase, double time)`; `centre(bodies, time)` mit
  Tiefe ≤ 8. Echtzeit-Umläufe: Erde 12 h = 864.000 Ticks, Rest aus der Steckbrief-Tabelle.
- `NewDatapackRegistryEvent.worldRegistry(key, CODEC, CODEC)`.
- Test: `orbit(100, 400, 0, 0)` = (100, 0, 0); `orbit(100, 400, 0, 100)` = (0, 0, 100); `period 0` → (distance, 0, 0).

### Task 2: Mitnehmen und Übergänge zur aktuellen Zeit

**Files:** `ship/ShipyardData.tickMotion`, `ship/Space.java`.

- Im Systemraum: freies Schiff im Bereich `INFLUENCE = 2 ×` Atmosphäre (sonst Radius) des kleinsten Körpers, der es
  enthält, wird um `centre(t+1) − centre(t)` verschoben (Mitfahrer folgen über `ShipSync.carry`).
- `Space` nutzt `centre(bodies, gameTime)`.
- Prüfen (RCON): Schiff 300 Blöcke über der Erde, 200 Ticks → Abstand zur Erdmitte gleich, Weltlage gewandert.

### Task 3: Darstellung im Systemraum

**Files:** neu `client/SystemRenderer.java`, `client/SpaceRSClient.java`.

- Extract: Kamera, Spielzeit + Teilschritt, Körper (Mitte, Radius, Farbe, Ring) aus der Client-Registry.
- Submit: Sterne (feste Zufallsrichtungen, ~1.500 kleine Vierecke), dann Körper von fern nach nah; Projektion auf
  Abstand `d = min(echter Abstand, PROXY)` mit Radius `r·d/Abstand`; Unterteilung nach Winkelgröße; Licht =
  Farbe · (0,1 + 0,9 · max(0, n·zur Sonne)), Sonne voll hell; Ring als Kreisband (beide Seiten).
- Prüfen: Screenshots (Skill `headless-client`) im Systemraum nahe der Erde, mit Blick zur Sonne, Mond, Saturn.

### Task 4: Overworld-Himmel über der Bauhöhe

**Files:** neu `mixin/EnvironmentAttributeSystemMixin.java`, `spacers.mixins.json`.

- Für Dimensionen mit Körper und `space_boundary`: `t = clamp((y − maxY) / (Grenze − maxY))`; `SKY_COLOR` und
  `FOG_COLOR` → Richtung Schwarz um `t`, `STAR_BRIGHTNESS` → `max(Wert, t)`.
- Prüfen: Screenshots bei y 300, 650, 950.

### Task 5 (9b): Reiseantrieb und Messung

- Erst messen: Schiff mit Spieler im Systemraum per `drift` mit 2, 5, 10, 20, 50 Blöcken/Tick; TPS (`/tick query`),
  geladene Chunks; daraus Grenze. Danach Reiseantrieb (Taste, nur im Systemraum, außerhalb der Mitnahme-Bereiche).
