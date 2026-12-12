---
name: ship-physics
description: "Schiffsphysik und -steuerung: Starrkörper, Schwerkraft, Kollision mit Gelände, Triebwerke, Treibstoff, Flugassistent, Kreisel, Piloten-HUD."
---

# Schiffsphysik und Steuerung (Stand Teil 17h)

Werft, Lage, Befehle: Skill `ship-shipyard`; Entities auf dem Schiff: Skill `ship-riding`.

## Wo was liegt (`src/main/java/de/spacers/ship/`)

| Datei | Inhalt |
|---|---|
| `RigidBody` | reines Java + JOML (JUnit `RigidBodyTest`): `addBlock(x,y,z,kg)`, `mass()`, `centreOfMass()` (lokal, ab Anker-Blockmitte), `inertia()` (um den Schwerpunkt, Würfel je Block), `applyForce(F, r)` (r = Abstand zum Schwerpunkt, Weltachsen), `acceleration()` m/s², `angularAcceleration(rot)` rad/s² (Weltachsen, rechte Hand), `applyTorque`, `torque()`, `clearForces()` |
| `ShipPhysics` | `body(level, ship)` liest die Werft (Masse: Schiffsteile eigene Werte in `Parts.MASS` (Triebwerk 1 t, Tank 1,5 t, Kabel 50 kg …), sonst `DENSITY` je `SoundType`; Verbrauch je Tick mit Übertrag `fuelOwed`, Kollisionskästen der Außenblöcke lokal); `step(level, ship, body)` = ein Tick: Kräfte → Geschwindigkeit → Drehung → Sweep → neue Lage |
| `Pose.turnedAround(pivot, deg)` | Lage um einen lokalen Punkt (Schwerpunkt) gedreht; Punkt bleibt stehen (JUnit) |
| `ShipyardData.tickMotion(level)` | `held` → altes Befehlsverhalten (Drehung um den Anker), sonst `ShipPhysics.step`; `bodies` = Cache je Schiff |
| `mixin/ServerLevelMixin` | `updatePOIOnBlockStateChange` (HEAD) → `Shipyard.blockChanged` verwirft den Körper |

## Einheiten und Festlegungen

- Schwerkraft und Luft je Dimension: `ShipPhysics.gravity(level)`, `drag(level, y)` aus dem Himmelskörper (Skill
  `space-dimensions`); im Systemraum 0 und keine Luft (kein Bremsen ohne Gegenschub).
- 1 Block = 1 m, 1 Tick = 0,05 s (`ShipPhysics.TICK`). `Ship.drift` = Geschwindigkeit in Blöcken/Tick,
  `Ship.spin` = Drehvektor °/Tick um Weltachsen (rechte Hand). Beschleunigung a (m/s²) → `drift += a * TICK²`;
  α (rad/s², `RigidBody.angularAcceleration(rot)` = (R·I·Rᵀ)⁻¹·τ, ohne Kreiselterm) → `spin += deg(α) * TICK²`.
- Lage: `Pose.turnedAround(com, spin)` (Quaternion normalisiert). Drehung gegen Gelände: voll → sonst nur Gieranteil
  (Deviationsmomente kippen ein gierendes Schiff sonst minimal in den Boden) → sonst keine.
- Kollisionshülle eines gedrehten Kastens: Halbachsen e = |R|·h (`Matrix3d.rotation(q)`, Zeile i = m0i, m1i, m2i);
  bei reinem Gieren bleiben Höhen exakt.
- Schwerkraft 9,81 m/s² als Kraft m·g im Schwerpunkt; Luftwiderstand ×0,98 je Tick (Endgeschwindigkeit ≈ 1,2
  Blöcke/Tick, unter der Sprunggrenze `Ship.isJump` = 2 Blöcke/Tick, sonst teleportiert der Server Mitfahrer).
- Unter `REST` = 1e-4 wird Geschwindigkeit 0 und die Lage nicht verändert: ein ruhendes Schiff hat exakt gleiche Lage,
  also kein Sync-Paket (`ShipyardData.changed` nur bei Lageänderung).
- **Treibstoff wiegt mit (17c):** `ShipPhysics.wet(level, ship, body)` = Kopie des trockenen `RigidBody` plus Tankinhalt je Tank
  (Kerosin 0,8, Wasserstoff 0,07 kg/mB); `step` rechnet mit dieser Kopie (Kräfte nie auf `body.rigid()`), Kerosin-Tank 16.000 mB = 12,8 t.
- Chunk-Prüfung (`loaded`) läuft **vor** `thrust` (sonst verbrennt ein wartendes Schiff Treibstoff); unter Weltboden − 64 wird
  nur die Abwärtsgeschwindigkeit auf Planeten gekappt (im Systemraum nicht). Verlässt ein Schiff den Mitnahme-Bereich,
  behält es die Bewegung des Körpers als Drift (`ShipyardData.carried`).
  RCON-Prüfung im Systemraum: Schiff in Overworld `move` über y 1000 (→ Systemraum, neue ID, Erdseite), dort
  `execute in spacers:system run forceload add …` (Schiff und Ziel; Erde fährt 0,364 Blöcke/Tick), `tick freeze` +
  `tick step 20`, Lage vor/nach; `hold`/`move` 5000 Blöcke weg/`release` → Drift bleibt. Autopilot-Flag nur über
  `save-all flush` und `shipyard.dat` (gzip) sichtbar.
- Bodenreibung ×0,5 je Tick, solange der Sweep die Abwärtsbewegung stoppt.
- Neue Kraft (Triebwerk, Teil 6): in `step` nach `clearForces()` per `applyForce(F, r)` dazu; F und r in Weltachsen:
  `rot.transform(lokal)`, r = `rot.transform(pos − com)`.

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

## Schiff gegen Schiff (17h)

- `ShipyardData.tickMotion` baut je Tick `Hull`s (Weltkästen + Hüllkasten) aller Schiffe (nur bei ≥ 2), nach jedem
  Schritt neu für das bewegte Schiff. `step(…, hulls, contacts)`: `collide`/`overlaps`/Bodenprobe sehen die Hüllen wie
  Gelände; `sweep` merkt je Achse, welches Schiff gestoppt hat → `Contact(other, axis, speed, mass)` → `knock` setzt beide
  Geschwindigkeiten aus `Impulse.bump` (JUnit; gehalten = unendliche Masse). Nur Hüllkästen im Sweep-Bereich nehmen
  (große Schiffe nebeneinander = tausende Kästen).
- Testen: **Stein/Erde/Eis werden beim `assemble` nicht mitgenommen** (17b, Tag `spacers:terrain`) – Testschiffe aus
  Holz bauen; Eis u. Ä. erst danach per `setblock`/`fill` in die Werft (Werft-Pos aus `list`: Anker). Stoß ohne Reibung
  im Systemraum: `execute in spacers:system run forceload add …`, `fill … oak_planks`, `assemble`, `drift`, `tick step`.
- `tick sprint N` kehrt sofort zurück: erst in einem späteren `rcon.py`-Aufruf lesen, sonst ist der Stand alt.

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
| `Thrust.axis(input, assist, v, hold, m, posCap, negCap)` | Kraft auf einer Schiffsachse (JUnit `ThrustTest`); `hold` = Gewicht · (Welt-oben im Schiff · Achse) |
| Kreisel (Teil 7) | je Schiffsachse (Nicken = seitlich, Gieren = −y, Rollen = vorn; rechte Hand): Ziel ±`MAX_TURN` bei Taste, sonst mit Assistent 0 bzw. Aufrichten (`LEVEL_RATE` 10 % der Neigung je Tick, nicht am Boden); Drehmoment = I_aa·Δω/Tick − Triebwerks-Drehmoment dieses Ticks (sonst kippt ein Schiff mit schiefem Schwerpunkt langsam weg), begrenzt auf `GYRO_TORQUE` |
| `SteerPayload(byte)` | Nicken/Rollen-Tasten (Pfeile) vom Piloten jeden Tick → `Seat.keys` → `Control.keys` |
| `ShipPhysics.thrust` | je Tick: Eingabe → Kraft je Achse (vor = Blickrichtung des Steuerstands, seitlich, hoch) → Drosseln, Treibstoff aus `Body.tanks` (`burn`, Transaktion), Kräfte je Triebwerk an seiner Position; Kreisel (`RigidBody.applyTorque`) |
| `ShipPhysics.Body` | zusätzlich `engines` (lokale Position, Schubrichtung = Gegenteil der Düse), `tanks` (Werft-Positionen), `cockpits` |
| `Seat` | Sitz-Entity am Steuerstand; schreibt je Tick `ShipyardData.controls` (Pilot + vorn); ohne Passagier/Steuerstand weg |
| `ShipSync.tick` | nach der Bewegung `PilotPayload` (Treibstoff, Kapazität, S/G) an jeden Piloten, dann `controls.clear()` |
| `AssistPayload` / `/spacers ship assist <id> true/false` | Flugassistent umschalten (am `Ship` gespeichert) |
| `client/ShipHud` | HUD-Ebene (über `EFFECTS`), Tasten V und Pfeile (Nicken/Rollen); Tastenhilfe zweizeilig |

- Eingabe = Vanillas `ServerPlayer.getLastClientInput()` (kein eigenes Paket); Schleichen steigt Vanilla-seitig aus.
- **Aufsitzen nur auf speicherbare Entities**: `Entity.startRiding` lehnt am Server ab, wenn
  `!vehicle.getType().canSerialize()` → Sitz-Typ ohne `noSave()`. Der Sitz speichert seinen Steuerstand nicht und
  verschwindet nach dem Laden im ersten Tick.
- `Ship.carry` setzt Passagiere mit (`positionRider` + Gierwinkel), sonst hinkt der Pilot im Client einen Tick nach.
- Assistent am Boden: Abwärtsprobe `collide(…, (0,-0.05,0))`, dann kein Schweben (sonst Verbrauch im Stand).
- Grenzen: `MAX_SPEED` 1,5 Blöcke/Tick, Drehung ≤ 6°/Tick (Betrag des Vektors) – beide unter `Ship.isJump` (2 Blöcke, 10° Winkel zwischen den Quaternionen).
- **Reiseantrieb (Teil 9):** `Ship.travel` (Taste B → `AssistPayload(true)`, HUD-Zeile „TRAVEL“: AUS / BEREIT (an, wirkt hier nicht) / AN, Zustand vom
  Server über `PilotPayload.travelling`);
  `ShipPhysics.travelling` = an, im Systemraum und `Space.bodyMotion == null`. Dann `TRAVEL_BOOST` (×10) auf
  Triebwerksschub **und** Kreisel-Drehmoment (sonst reißt der verstärkte Schub das Schiff um ≈ 70° hoch), Verbrauch
  durch denselben Faktor geteilt (sonst 32.000 mB in 20 s leer); Grenze `TRAVEL_SPEED` 10 statt `MAX_SPEED`. Am Rand
  eines Mitnahme-Bereichs kappt der normale `MAX_SPEED` sofort. Über 10 bleibt der Pilot zurück (`docs/NOTIZEN.md`).
- **Autopilot (Teil 14b):** `Ship.autopilot` (Taste N → `AssistPayload(AUTOPILOT)`; Befehl `spacers ship autopilot <id> <an>`).
  `Autopilot.update` am Anfang von `step` schaltet ab (Grund in der Aktionsleiste, `message.spacers.autopilot.*`);
  `Autopilot.velocity` = Soll-Geschwindigkeit (Welt, Blöcke/Tick), in `thrust` regelt `Thrust.axis` mit `assist=true`
  auf `v − soll` statt `v`. Gieren der stärkeren Längsseite in die fehlende Richtung, Längsschub erst ab 45° Ausrichtung
  (sonst dreht die Abweichung mit der Wende mit → Endlos-Drehen am Ziel). Soll immer auf die Physik-Grenze kappen
  (`travelling` ? `TRAVEL_SPEED` : `MAX_SPEED`), sonst Vollschub ohne Wirkung. Andere Körper im Haltepunkt-Abstand
  umfliegen (Einwärts-Anteil weg, Tangente mit voller Geschwindigkeit, 0,2 auswärts): Der Abflugpunkt liegt nur 30 über
  der Atmosphäre. Reine Rechnung in `Approach` (JUnit) – **JUnit hat keine Minecraft-Klassen**: Eine Klasse, die
  `Component` o. Ä. benutzt, lässt sich im Test nicht laden (`NoClassDefFoundError`), darum Rechnung immer in eigener
  Klasse wie `Thrust`/`Approach`.
- **Sprungantrieb (Teil 14c):** `Jump.jump(level, ship, pilot)` (Taste J → `AssistPayload(JUMP)`; Befehl
  `spacers ship jump <id>`, ohne Spieler nur Strom). Ziel/Haltepunkt wie der Autopilot (`Autopilot.target`/`point`),
  Kosten in `JumpCost` (JUnit). Antriebe stehen in `Body.drives`, Strom über `ShipPhysics.jumpEnergy` (−1 ohne Antrieb,
  geht per `PilotPayload` ans HUD). Versetzen mit `Space.move(level, ship, level, pose)`: klappt auch im selben Level
  (neuer Werftplatz, neue Schiffs-ID, Pilot wird neu gesetzt). Gegenstände aus dem Inventar nehmen (26.3, javap):
  `inventory.clearOrCountMatchingItems(pred, false /*countOnly*/, n, player.inventoryMenu.getCraftSlots())`;
  zählen `inventory.countItem(item)`; Kreativ `player.hasInfiniteMaterials()`.
- Chunk-Last messen: vorübergehend in `ShipSync.tick` alle 20 Ticks `getChunkSource().getLoadedChunksCount()`,
  `getServer().getCurrentSmoothedTickTime()` loggen (nie committen), `grep MEASURE` im Server-Log. Teil 9: Ruhe
  ≈ 3.445 Chunks/3 ms, 10 Blöcke/Tick mit Pilot ≈ 5.070 Chunks/6,5–10 ms (Sichtweite 8).
- Fallen: ein Triebwerk außerhalb `min..max` zählt nicht (Schiff wächst nicht mit) – zum Testen Deck-Blöcke ersetzen.

### Prüfen

- Server (RCON): Schiff frei schwebend bauen (Deck, `spacers:engine[facing=down]` darunter, `spacers:cockpit[facing=north]`,
  `spacers:fuel_tank`), Tank füllen: `data merge block <werft-pos> {stacks:[{id:"spacers:fuel",amount:16000}]}`
  (Werft-Position = Anker + Abstand zur Mitte beim Zusammensetzen), `assemble`, `spacers ship list` / `data get block … stacks`.
- **Fliegen im Systemraum ohne Spieler:** Freie Schiffe bleiben stehen, wo keine Chunks laden. Zum Testen vorübergehend in
  `ShipyardData.tickMotion` vor `step` `addTicketWithRadius(TicketType.PORTAL, <Chunk der Pose>, 3)` (nie committen) und
  in **Echtzeit** messen: Mit `tick sprint` kommt das Laden nicht hinterher, das Schiff wartet und verbrennt trotzdem
  Treibstoff. Schiff hinbringen: im Overworld `hold`, `move <id> x 1001 z` → Systemraum (Erdseite), dort `release`,
  `drift <id> 0 0 0`. Bahnlagen aus `time query gametime` und `SphereMap.orbit` nachrechnen. Flags (`autopilot`,
  `assist` …) stehen nur mit Nicht-Standardwert in `world/dimensions/spacers/system/data/spacers/shipyard.dat` (gzip,
  nach `save-all`). Wiedereintritt ohne Hitzeschild verbrennt Tank/Navigationscomputer.
  `held` bleibt über `move`/Dimensionswechsel/Sprung erhalten: nach dem Hinbringen `release`, sonst steht das Schiff
  und wird nicht mit dem Körper mitgeführt. Yard-Position eines Blocks nach dem Wechsel = neuer Anker (aus `list`) +
  Abstand zum Zusammensetz-Punkt.
- Client (Skill `headless-client`): Spieler über den Steuerstand `tp Dev x y z 0 89`, Fokus (Escape, „Back to Game“),
  `xdotool mousedown 3; mouseup 3` → sitzt. Fliegen mit `xdotool keydown space` / `w` / `a` / `ctrl` … `keyup`,
  dazwischen `spacers ship list`. `F5` für die Außenansicht. Schweben verbraucht ≈ 3 mB/Tick (32-t-Holzschiff, 4 Triebwerke):
  ein Client-Neustart dauert länger, vorher Tank füllen.
- **Hinsetzen klappt nicht von oben auf dem Steuerstand:** von hinten nähern (`tp Dev <x> <y+1> <z+1> 180 50` bei
  Steuerstand nach Norden), dann Rechtsklick. Verbinden ohne quickPlay: Multiplayer → Direct Connection → „localhost“;
  am Server vorher `whitelist off`.
