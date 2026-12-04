---
name: ship-physics
description: Beim Arbeiten an der Physik der Schiffe von SpaceRS benutzen – Starrkörper (Masse, Schwerpunkt, Trägheitstensor, Kräfte an Positionen), Schwerkraft, Luftwiderstand, Drehung um den Schwerpunkt, Kollision Schiff gegen Gelände, Körper neu bauen bei Blockänderung, Fall/Landung am Server messen. Greift in Teil 6 (Schub, Triebwerke, Flugassistent, optische Neigung), 7 (sechs Freiheitsgrade), 8/9 (Weltraum ohne Schwerkraft/Luft).
---

# Schiffsphysik (Stand Teil 5)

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
