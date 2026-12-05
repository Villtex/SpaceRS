# Teil 14c – Sprungantrieb Implementation Plan

**Goal:** Im Systemraum springt ein Schiff mit Sprungantrieb auf Tastendruck sofort zum Haltepunkt des am
Navigationscomputer gewählten Körpers; das kostet Strom und Sprungkristalle, beides wächst mit der Entfernung.

**Entscheidungen des Nutzers (05.12.2026):** Gegenstand ist ein neuer **Sprungkristall** (vorerst ohne Rezept, wie der
Antrieb); Ankunft **im Orbit** am Haltepunkt des Autopiloten (Landen und Wiedereintritt fliegt der Spieler); springen
**nur im Systemraum**.

**Architecture:** Block `spacers:jump_drive` mit Block-Entity (nur Stromspeicher, `SimpleEnergyHandler`, gefüllt über
Kabel/Akku). `ShipPhysics.Body` kennt die Antriebe (`drives`), `ShipPhysics.jumpEnergy` summiert ihren Strom (−1 ohne
Antrieb). Neue Klasse `de.spacers.ship.Jump`: Rechnung (Entfernung zum Haltepunkt, Strom, Kristalle; JUnit) und
`Jump.jump(level, ship, pilot)`: prüfen, bezahlen, `Space.move` im selben Level zum Haltepunkt (Geschwindigkeit und
Drehung 0, Autopilot aus, Flugassistent an). Taste J im Steuerstand (`AssistPayload.JUMP`), HUD-Zeile „Sprung“ mit
Kosten, Befehl `/spacers ship jump <id>` für RCON.

## Festlegungen (in `docs/ENTWURF.md` 12)

- Kosten aus der geraden Strecke Schiff → Haltepunkt: `5 FE` je Block, `1` Kristall je angefangene 10.000 Blöcke
  (mindestens 1). Erde → Mond ≈ 25.000 FE, 1 Kristall; Erde → Mars 100.000–600.000 FE, 2–12; weiteste Sprünge ≈ 2 MFE.
- Ein Antrieb speichert 2.000.000 FE (nimmt bis 1.000 FE/Tick); mehrere Antriebe auf einem Schiff zählen zusammen.
  Masse zählt nicht (Wunsch: Kosten wachsen mit der Entfernung).
- Kristalle zahlt der Pilot aus seinem Inventar (Kreativ: frei; RCON-Befehl ohne Spieler: nur Strom). Kein Slot am
  Antrieb, kein Menü.
- Sofortiger Sprung mit Abblende (schwarz, `TransitionPayload`) und Teleport-Ton, kein Aufladen.

## Tasks

1. `Jump`-Rechnung + `JumpTest` (Strecke, Strom, Kristalle, mindestens 1).
2. Inhalt: Block, Block-Entity, Kristall, Registrierung, Capability, Blockstate/Modell/Item-Modelle, Beutetabelle,
   Texturen (`tools/textures.py`), Texte `en_us`/`de_de`, Kreativ-Tab.
3. Server: `Body.drives`, `ShipPhysics.jumpEnergy`, `Jump.jump`, `AssistPayload.JUMP`, Befehl, Meldungen
   `message.spacers.jump.*`.
4. Client: Taste J, HUD-Zeile, `PilotPayload.jumpEnergy`, Tastenzeile.
5. Prüfen: RCON (Schiff im Systemraum, Antrieb per `data merge` geladen, Ziel Mond → Sprung, Abstand 760 zum
   Mittelpunkt, Strom abgezogen; Abbrüche ohne Ziel/Strom/außerhalb), Testclient (HUD-Zeile, J), Status, Skill,
   Review, Push.
