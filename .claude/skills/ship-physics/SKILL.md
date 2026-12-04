---
name: ship-physics
description: Beim Arbeiten an der Physik und Steuerung der Schiffe von SpaceRS benutzen – Starrkörper (Masse, Schwerpunkt, Trägheitstensor, Kräfte an Positionen), Schwerkraft, Luftwiderstand, Drehung um den Schwerpunkt, Kollision Schiff gegen Gelände, Körper neu bauen bei Blockänderung, Fall/Landung am Server messen; Steuerstand/Sitz, Triebwerke, Treibstofftanks, Schubverteilung, Flugassistent, Kreisel, Piloten-HUD, Flug am Testclient steuern. Greift in Teil 6 (Schub, Triebwerke, Flugassistent, optische Neigung), 7 (sechs Freiheitsgrade), 8/9 (Weltraum ohne Schwerkraft/Luft).
---

# Schiffsphysik und Steuerung (Stand Teil 6)

Werft, Lage, Befehle: Skill `ship-shipyard`; Entities auf dem Schiff: Skill `ship-riding`.

## Wo was liegt (`src/main/java/de/spacers/ship/`)

| Datei | Inhalt |
|---|---|
| `RigidBody` | reines Java + JOML (JUnit `RigidBodyTest`): `addBlock(x,y,z,kg)`, `mass()`, `centreOfMass()` (lokal, ab Anker-Blockmitte), `inertia()` (um den Schwerpunkt, Würfel je Block), `applyForce(F, r)` (r = Abstand zum Schwerpunkt, Weltachsen), `acceleration()` m/s², `yawAcceleration()` rad/s² **im Uhrzeigersinn positiv** (wie Gierwinkel), `clearForces()` |
| `ShipPhysics` | `body(level, ship)` liest die Werft (Masse aus `DENSITY` je `SoundType`, Kollisionskästen der Außenblöcke lokal); `step(level, ship, body)` = ein Tick: Kräfte → Geschwindigkeit → Drehung → Sweep → neue Lage |
| `Pose.turnedAround(pivot, deg)` | Lage um einen lokalen Punkt (Schwerpunkt) gedreht; Punkt bleibt stehen (JUnit) |
| `ShipyardData.tickMotion(level)` | `held` → altes Befehlsverhalten (Drehung um den Anker), sonst `ShipPhysics.step`; `bodies` = Cache je Schiff |
| `mixin/ServerLevelMixin` | `updatePOIOnBlockStateChange` (HEAD) → `Shipyard.blockChanged` verwirft den Körper |

## Einheiten und Festlegungen

- 1 Block = 1 m, 1 Tick = 0,05 s (`ShipPhysics.TICK`). `Ship.drift` = Geschwindigkeit in Blöcken/Tick,
  `Ship.spin` = °/Tick. Beschleunigung a (m/s²) → `drift += a * TICK²`; Gier α (rad/s²) → `spin += deg(α) * TICK²`.
- Schwerkraft 9,81 m/s² als Kraft m·g im Schwerpunkt; Luftwiderstand ×0,98 je Tick (Endgeschwindigkeit ≈ 1,2
  Blöcke/Tick, unter der Sprunggrenze `Ship.isJump` = 2 Blöcke/Tick, sonst teleportiert der Server Mitfahrer).
- Unter `REST` = 1e-4 wird Geschwindigkeit 0 und die Lage nicht verändert: ein ruhendes Schiff hat exakt gleiche Lage,
  also kein Sync-Paket (`ShipyardData.changed` nur bei Lageänderung).
- Bodenreibung ×0,5 je Tick, solange der Sweep die Abwärtsbewegung stoppt.
- Neue Kraft (Triebwerk, Teil 6): in `step` nach `clearForces()` per `applyForce(F, r)` dazu; r = Weltposition des
  Triebwerks minus Welt-Schwerpunkt (`pose.toWorld(com)`).

## Kollision gegen Gelände

- Nur Außenblöcke (ein Nachbar füllt seinen Block nicht ganz) mit nicht leerer Kollisionsform; jeder Kasten wird an der
  Lage als achsenparallele Hülle des gedrehten Kastens genommen (Gieren ändert die Höhe nicht → Landen exakt).
- Sweep wie Vanilla `Entity.collide`: `Shapes.collide(Axis, box, shapes, d)` für Y, dann X (Kästen um dy verschoben),
  dann Z; Minimum über alle Kästen. Drehung vorher getrennt: überschneidet die gedrehte Lage Gelände → keine Drehung.
- **Nicht `level.getBlockCollisions`**: sucht eine Zelle weiter in jede Richtung (bis 5×5×5 je Blockkasten) – Floß
  900 Blöcke ruhend 3,2 ms/Tick. Eigene Abfrage `blockShapes` über die berührten Zellen + eine Lage darunter (Zäune)
  → 0,2 ms.
- Ungeladene Chunks lesen sich als Luft: vorher `level.hasChunksAt(minX, minZ, maxX, maxZ)`, sonst Stillstand.
- Block-Änderungen: `Level.markAndNotifyBlock` ruft `updatePOIOnBlockStateChange` bei jeder Änderung, auch mit
  `UPDATE_SKIP_ALL_SIDEEFFECTS` – guter Haken für „Werft-Block geändert“ am Server.

## Prüfen am Server (Flachwelt, Skill `server-tests-263`)

`server.properties`: `level-type=minecraft\:flat` (Boden: oberster Block y −61, frei ab −60).
```
forceload add 80 80 130 130
fill 100 -30 100 104 -30 104 minecraft:oak_planks     # frei schwebend bauen: assemble auf dem Boden zieht Gelände mit
spacers ship assemble 102 -30 102                      # neue Schiffe sind frei → fallen sofort
spacers ship hold 0 ; spacers ship move 0 102.5 -29.5 102.5 ; tick freeze ; spacers ship release 0
tick step 1 ; spacers ship list                        # je Aufruf ein Tick, Lage auf 3 Stellen
```
- **`LevelTickEvent` läuft auch bei `/tick freeze`**: Schiffsbewegung nur bei `level.tickRateManager().runsNormally()`.
- Erwartung 5×5-Floß aus 30 Blöcken Höhe: 60 Ticks, Schritte wachsen um ≈ 0,024; Lage danach −59,500 und bleibt.
- Kosten: `tick query` (P50) mit `hold` gegen `release` vergleichen, je 6 s warten (Mittel über 100 Ticks).
- Mitfahrer: `gamemode survival Dev`, `tp` aufs Deck, `release`; danach `data get entity Dev Pos`/`Health`.

## Steuerung (Teil 6)

| Datei | Inhalt |
|---|---|
| `Thrust.axis(input, assist, v, hold, m, posCap, negCap)` | Kraft auf einer Schiffsachse (JUnit `ThrustTest`) |
| `ShipPhysics.thrust` | je Tick: Eingabe → Kraft je Achse (vor = Blickrichtung des Steuerstands, seitlich, hoch) → Drosseln, Treibstoff aus `Body.tanks` (`burn`, Transaktion), Kräfte je Triebwerk an seiner Position; Kreisel (`RigidBody.applyYawTorque`) |
| `ShipPhysics.Body` | zusätzlich `engines` (lokale Position, Schubrichtung = Gegenteil der Düse), `tanks` (Werft-Positionen), `cockpits` |
| `Seat` | Sitz-Entity am Steuerstand; schreibt je Tick `ShipyardData.controls` (Pilot + vorn); ohne Passagier/Steuerstand weg |
| `ShipSync.tick` | nach der Bewegung `PilotPayload` (Treibstoff, Kapazität, S/G) an jeden Piloten, dann `controls.clear()` |
| `AssistPayload` / `/spacers ship assist <id> true/false` | Flugassistent umschalten (am `Ship` gespeichert) |
| `client/ShipHud` | HUD-Ebene (über `EFFECTS`), Taste V; `ClientShips.Entry.tilt()` optische Neigung |

- Eingabe = Vanillas `ServerPlayer.getLastClientInput()` (kein eigenes Paket); Schleichen steigt Vanilla-seitig aus.
- **Aufsitzen nur auf speicherbare Entities**: `Entity.startRiding` lehnt am Server ab, wenn
  `!vehicle.getType().canSerialize()` → Sitz-Typ ohne `noSave()`. Der Sitz speichert seinen Steuerstand nicht und
  verschwindet nach dem Laden im ersten Tick.
- `Ship.carry` setzt Passagiere mit (`positionRider` + Gierwinkel), sonst hinkt der Pilot im Client einen Tick nach.
- Assistent am Boden: Abwärtsprobe `collide(…, (0,-0.05,0))`, dann kein Schweben (sonst Verbrauch im Stand).
- Grenzen: `MAX_SPEED` 1,5 Blöcke/Tick, Drehung ±6°/Tick – beide unter `Ship.isJump` (2 Blöcke, 10°).
- Fallen: ein Triebwerk außerhalb `min..max` zählt nicht (Schiff wächst nicht mit) – zum Testen Deck-Blöcke ersetzen.

### Prüfen

- Server (RCON): Schiff frei schwebend bauen (Deck, `spacers:engine[facing=down]` darunter, `spacers:cockpit[facing=north]`,
  `spacers:fuel_tank`), Tank füllen: `data merge block <werft-pos> {stacks:[{id:"spacers:fuel",amount:16000}]}`
  (Werft-Position = Anker + Abstand zur Mitte beim Zusammensetzen), `assemble`, `spacers ship list` / `data get block … stacks`.
- Client (Skill `headless-client`): Spieler über den Steuerstand `tp Dev x y z 0 89`, Fokus (Escape, „Back to Game“),
  `xdotool mousedown 3; mouseup 3` → sitzt. Fliegen mit `xdotool keydown space` / `w` / `a` / `ctrl` … `keyup`,
  dazwischen `spacers ship list`. `F5` für die Außenansicht. Schweben verbraucht ≈ 6 mB/Tick (52-t-Testschiff):
  ein Client-Neustart dauert länger, vorher Tank füllen.
