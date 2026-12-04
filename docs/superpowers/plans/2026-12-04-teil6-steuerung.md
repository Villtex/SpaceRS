# Teil 6 – Steuerung: Detailplan

> **For agentic workers:** REQUIRED SUB-SKILL: superpowers:executing-plans (in dieser Session, Ponytail). Schritte mit `- [ ]`.

**Ziel:** Ein Schiff mit Steuerstand, Triebwerken und Tanks startet in der Overworld, fliegt und landet; leerer Tank =
kein Schub; Speichern/Laden mitten im Flug (M2).

**Architektur:** Drei neue Blöcke in der Werft werden beim Bau des Körpers (`ShipPhysics.body`) eingesammelt
(Triebwerke mit Schubrichtung, Tanks, Steuerstände). Ein Klick auf den Steuerstand setzt den Spieler auf eine
unsichtbare Sitz-Entity, die wie andere Entities mitfährt (Teil 4). Die Eingabe ist Vanillas
`ServerPlayer.getLastClientInput()` (WASD, Springen, Sprinten; Schleichen = aussteigen); dazu ein eigenes Payload für
„Flugassistent an/aus“ und eins vom Server an den Piloten für das HUD. `ShipPhysics.step` verteilt den gewünschten
Schub auf die Triebwerke, zieht Treibstoff aus den Tanks und gibt die Kräfte an `RigidBody`.

**Spec:** `docs/PLAN.md` Teil 6, `docs/ENTWURF.md` 5 (Flugmodell, harte Regeln 1 und 2), 7 (Schiffsbau), 12.

## Global Constraints

- Mod-ID `spacers`, Paket `de.spacers`; Spieltexte `en_us` + `de_de`; Doku/Commits Deutsch.
- Nur Gieren (Teil 7 bringt sechs Freiheitsgrade); keine Rezepte (Teil 12).
- **Stil (Nutzer, 04.12.2026): Texturen und GUI/HUD im „Modern“-Stil von SQ-Nuclear** – Texturen 16×16 flach, Palette
  Kante hell `717b88`/dunkel `353c45`, Fläche `4f5762`/`545d68`, Vertiefung `24292f`, LEDs `43e88d`/`7bd4ff`, Akzent
  `d77942`; erzeugt mit `tools/textures.py`. HUD wie `TermKit` modern: Fläche `202022`, Kopf `19191B`, Rand `38383C`,
  Text `DDDDE0`/gedämpft `8E8E96`, Balken grün `46C46A`/bernstein `E8A33D`/rot `E05A5A`.
- Transfer-API (`ResourceHandler<FluidResource>`, Transaktionen), keine alten Forge-Typen.
- Jede 26.3-Signatur mit javap prüfen.

## Festlegungen (in Entwurf 12 eintragen)

| Wert | Zahl |
|---|---|
| Schub je Triebwerk | 200 kN (Kraft entgegen der Düse; Düse zeigt beim Setzen in Blickrichtung) |
| Verbrauch | 5 mB/Tick bei vollem Schub, anteilig |
| Tank | 16.000 mB je Block, alle Tanks eines Schiffs = ein Vorrat |
| Steuerstand | Kreisel 200 kN·m Giermoment, Wendegeschwindigkeit höchstens 2°/Tick |
| Höchstgeschwindigkeit | 1,5 Blöcke/Tick (30 m/s), unter der Sprunggrenze von `Ship.isJump` |
| Tasten | W/S vor/zurück (Blickrichtung des Steuerstands), A/D gieren, Springen hoch, Sprinten runter, Schleichen aussteigen, `V` Flugassistent |
| Flugassistent | gespeichert am Schiff (Standard an), wirkt auch ohne Piloten (Schweben) |

Schubverteilung je Achse (vorwärts, seitlich, hoch; im Schiff): Taste gedrückt → alle Triebwerke dieser Richtung voll;
sonst mit Assistent die Kraft, die die Geschwindigkeit auf der Achse in einem Tick aufhebt (hoch: plus Gewicht),
begrenzt auf den verfügbaren Schub; ohne Assistent nichts. Fehlt Treibstoff, werden alle Drosseln anteilig gekürzt.

## Review Focus

1. Tank leer mitten im Flug → Schiff fällt, landet ohne Durchrutschen.
2. Pilot loggt im Flug aus → Schiff schwebt (Assistent) bzw. fällt; nach Login steht der Spieler am Steuerstand.
3. Server-Neustart mitten im Flug → Lage, Geschwindigkeit, Assistent, Tankinhalt bleiben.
4. Triebwerk außermittig → Schiff giert; Assistent fängt es mit dem Kreisel ab, soweit er reicht.
5. Steuerstand abgebaut, während jemand sitzt → Sitz verschwindet, Spieler steigt aus.

---

### Task 1: Schubverteilung (reine Rechnung, JUnit)

**Files:** Create `src/main/java/de/spacers/ship/Thrust.java`, Test `src/test/java/de/spacers/ship/ThrustTest.java`

**Produces:** `static double axis(double input, double velocity, double hold, double mass, double posCap, double negCap)`
→ Kraft in N auf einer Achse (input ∈ {−1,0,1}; `NaN`-frei; `hold` = zusätzlich zu haltende Kraft, z. B. Gewicht;
Assistent aus ⇔ Aufrufer übergibt `assist=false` als eigene Überladung oder input-Pfad).
Tests: Taste vor → +posCap; Schweben ruhig → m·g; Schweben bei zu wenig Schub → posCap; Bremsen begrenzt auf negCap;
ohne Assistent und ohne Taste → 0.

### Task 2: Blöcke, Flüssigkeit, Registrierung

**Files:** Create `de/spacers/Registry.java` (DeferredRegister: Blöcke `cockpit`, `engine`, `fuel_tank`, Flüssigkeit
`fuel` mit Eimer, Block-Entity `fuel_tank`, Entity `seat`, Creative-Tab), `ship/FuelTankBlockEntity.java`
(`FluidStacksResourceHandler` 16.000 mB, nur `spacers:fuel`), Block-Klassen; Assets (Blockstates, Modelle,
Texturen aus `tools/textures.py`, Item-Modelle, Sprachdateien); Client: `RegisterFluidModelsEvent`, Noop-Renderer für den Sitz.
Prüfen: Server startet, `setblock` aller Blöcke, Eimer in Tank (`data get block` zeigt Menge).

### Task 3: Sitz und Eingaben

**Files:** Create `ship/Seat.java` (Entity), Modify `ship/Ship.java` (Feld `assist`, `carry` setzt Passagiere mit),
`client/ClientShips.java`, Payload `ship/AssistPayload.java` (C→S), Taste in `SpaceRSClient`.
Klick auf Steuerstand → Sitz an der Weltlage über dem Block, Spieler steigt auf; Sitz verschwindet ohne Passagier
oder ohne Steuerstand. Sitz wird nicht gespeichert.

### Task 4: Schub, Treibstoff, Kreisel in der Physik

**Files:** Modify `ship/ShipPhysics.java` (`Body` + Triebwerke/Tanks/Kreisel, `step` mit Steuerung), `ship/RigidBody.java`
(`applyYawTorque`), `ship/ShipyardData.java` (Steuerung je Schiff aus dem Sitz-Tick). JUnit für `applyYawTorque`.
Prüfen am Server: Schiff mit 4 Triebwerken nach unten schwebt (Assistent), Tank leert sich, leer → fällt.

### Task 5: HUD und optische Neigung

**Files:** Payload `ship/PilotPayload.java` (S→C: Treibstoff, Kapazität, Schub/Gewicht), `client/ShipHud.java`
(GUI-Ebene: Geschwindigkeit, Höhe, Treibstoff, Schub/Gewicht, Assistent), `client/ShipRenderer.java` (Neigung aus der
Beschleunigung, höchstens 4°, nur Darstellung).
Prüfen im Client: starten, fliegen, landen, Screenshots; Speichern/Laden im Flug; leerer Tank.

### Task 6: Abschluss

Status in `docs/PLAN.md`/`README.md`, Entwurf 12, `docs/TODO.md`, Skill `ship-physics` erweitern (Steuerung),
`/ponytail-review`, `graphify update .`, Commit, Push.
