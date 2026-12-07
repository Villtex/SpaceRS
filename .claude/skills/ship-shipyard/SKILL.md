---
name: ship-shipyard
description: Beim Arbeiten an Schiffen von SpaceRS benutzen – Werft (Plätze, Anker, Lage), Umrechnung Werft ⇄ Welt (Pose), Zusammensetzen/Zerlegen von Blöcken mit Block-Entities, Werft-Chunks laden (TicketController), Schiffsdaten speichern (SavedData), Befehle /spacers ship. Greift in Teil 2 (Darstellung), 3 (Klicks), 4 (Mitfahren), 5 (Physik), 8 (Dimensionswechsel).
---

# Werft und Schiffe (Stand Teil 5)

Entities auf Schiffen (Kollision, Mitfahren, Ein-/Ausloggen): Skill `ship-riding`. Physik (Fallen, Landen, Kräfte):
Skill `ship-physics`.

## Wo was liegt (`src/main/java/de/spacers/ship/`)

| Datei | Inhalt |
|---|---|
| `Pose` | Lage: Ankerposition (Blockmitte, Welt) + Quaternion `rot` (Werft → Welt, nie verändern; Teil 7); `Pose(x,y,z,float yaw)`, `Pose.of(x,y,z,gieren,nicken,rollen)`, `toWorld(local)`, `toLocal(world)`, `moved`, `turnedAround(pivot, drehvektor°)`, `yaw()/pitch()/roll()`, `quarterTurns()`, `yawChange(turn, yRot)` (Gieranteil für Entities), `lookToLocal(yRot, xRot)` (Blick in die Werft). Reines Java + JOML, JUnit `PoseTest` |
| `Ship` | Record: `plot` (= ID), `anchor` (Werft-Block), `min`/`max` (Werft), `pose`, `spin` (Drehvektor °/Tick um Weltachsen, rechte Hand; Teil 7), `drift` (Blöcke/Tick, Teil 4), `held` (Teil 5: nur Befehle bewegen es; sonst Physik, spin/drift = Geschwindigkeit); `local(yardPos)` = Offset zum Anker; `toWorld/toYard(pose, Vec3)` für Punkte; `CODEC` |
| `ShipyardData` | SavedData je Dimension (`level.getDataStorage()` ist je Dimension), `get(level)`, `put`, `remove`, `freePlot`, `tickSpin`; `changed` = seit dem letzten Sync geändert (jede Änderung über `put`/`remove`, sonst kommt sie nicht beim Client an) |
| `Shipyard` | `assemble(level, start)`, `disassemble(level, ship)`, Werft-Konstanten, `TICKETS`; `plotOf(x)`, `shipAt(level, x, z)`, `toWorld(level, x, y, z)`, `toYard(level, yardPos, world)` (Teil 3) |
| `ShipSync`, `ShipsPayload` | Übertragung an Clients (Teil 2) – Details im Skill `ship-render-263` |
| `ShipCommands` | `/spacers ship` mit `assemble <pos>`, `disassemble <id>`, `move <id> <x y z>`, `rotate <id> <yaw> [<pitch> <roll>]`, `spin <id> <x y z>` (°/Tick, Gieren im Uhrzeigersinn = `0 -1 0`), `drift <id> <dx dy dz>` (Blöcke/Tick), `hold <id>`, `release <id>`, `list` |

## Festlegungen

- Werft je Dimension bei x = z = 27.000.000, Platz i bei x + i·512; Schiff ≤ 120 Blöcke vom Anker (241 breit),
  ≤ 20.000 Blöcke. Werft-y = Welt-y beim Zusammensetzen.
- Gierwinkel positiv = im Uhrzeigersinn von oben (Osten → Süden), wie `Rotation.CLOCKWISE_90` und Entity-yRot.
  In JOML: `rotationYXZ(-gieren, nicken, rollen)`, Euler zurück mit `getEulerAnglesYXZ` (y negieren).
  `Rotation.values()[quarterTurns()]` dreht Blockzustände; Zerlegen nimmt nur den Gieranteil (Schiff wird aufrecht).
- Gespeichert als `qx…qw` (optional, alte Stände laden mit Gierwinkel 0), `spin` heißt im Codec `turn`.
- Welt-Block eines Werft-Blocks: `BlockPos.containing(pose.toWorld(ship.local(yard)))`.

## 26.3-API (javap-geprüft)

- Blöcke ohne Nebenwirkungen umsetzen: `level.setBlock(pos, state, Block.UPDATE_CLIENTS | Block.UPDATE_SKIP_ALL_SIDEEFFECTS)`
  (816 = KNOWN_SHAPE | SUPPRESS_DROPS | SKIP_BLOCK_ENTITY_SIDEEFFECTS | SKIP_ON_PLACE). Ohne
  `UPDATE_SKIP_BLOCK_ENTITY_SIDEEFFECTS` wirft das Entfernen einer Kiste ihren Inhalt aus (`preRemoveSideEffects`).
- Block-Entity kopieren: `tag = be.saveWithFullMetadata(level.registryAccess())`, nach `setBlock` am Ziel
  `level.setBlockEntity(BlockEntity.loadStatic(to, state, tag, registryAccess))` (kann `null` liefern).
- Chunks halten: NeoForge `new TicketController(id)` im Mod-Bus-Event `RegisterTicketControllersEvent` registrieren,
  `forceChunk(level, ownerBlockPos, cx, cz, add, ticking=true)`. Wird von NeoForge gespeichert, übersteht Neustart.
- SavedData: `new SavedDataType<>(Identifier, Supplier, Codec)`, `level.getDataStorage().computeIfAbsent(TYPE)`.
- Befehle: `Commands.literal(..).requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))`.
- JUnit sieht keine Minecraft-Klassen, nur JOML (`testImplementation 'org.joml:joml:1.10.9'`): reine Mathematik in
  Klassen ohne MC-Importe halten.
- Ziel außerhalb der Welt (y über Bauhöhe, |x| > 30 Mio.) liest sich als Luft, `setBlock` setzt dort aber nichts:
  vorher `level.isInWorldBounds(pos)` prüfen, sonst gehen Blöcke verloren.

## Prüfen per RCON (Floß aus Teil 1)

```
forceload add 96 96 112 112
fill 100 0 100 104 0 104 minecraft:oak_planks
setblock 101 1 101 minecraft:chest{Items:[{Slot:0b,id:"minecraft:diamond",count:5}]}
setblock 103 1 103 minecraft:furnace[facing=north]{Items:[{Slot:0b,id:"minecraft:iron_ore",count:64},{Slot:1b,id:"minecraft:coal",count:64}]}
spacers ship assemble 102 0 102          # Anker = Mitte (102 0 102) → Werft 27000000 0 27000000
data get block 27000001 1 27000001 Items # Ofen in der Werft
spacers ship move 0 200.5 5.5 200.5
spacers ship rotate 0 90
spacers ship disassemble 0               # lokal (x,z) → (-z,x) bei 90°
```
Blöcke an Zielen, die niemand forceloaded, sind nach dem Befehl wieder entladen („That position is not loaded“): zum
Lesen `forceload add` auf Ziel und Werft. Gelände-Test: `assemble` auf den Boden einer Flachwelt muss mit „More than
20000 connected blocks“ abbrechen, ohne etwas zu ändern.

## Zusammensetzen im Überleben (Teil 15a)

- Seit Teil 15c nur noch im Kreativmodus (`player.isCreative()`), im Überleben Meldung `message.spacers.use_gantry`.
- Shift + Rechtsklick auf `spacers:cockpit` ohne Schiff (`CockpitBlock.useWithoutItem`) →
  `Shipyard.assemble(level, pos, player)`; Blöcke im Tag `spacers:terrain`
  (`data/spacers/tags/block/terrain.json`) bleiben liegen, jeder Block muss `level.mayInteract(player, p)` bestehen. Fehler (`CommandSyntaxException`) als Overlay-Meldung über
  `ComponentUtils.fromMessage(e.getRawMessage())`.
- **26.3-Falle:** `#minecraft:dirt` enthält nur Erde, Grobe Erde, Wurzelerde – **kein Grasblock**. Für Boden
  `#minecraft:substrate_overworld` (= dirt + mud + moss_blocks + grass_blocks). Tag-Inhalte im Jar nachsehen:
  `unzip -p build/moddev/artifacts/minecraft-patched-*-merged.jar data/minecraft/tags/block/<tag>.json`.
- Tag prüfen ohne Client: `execute if block x y z #spacers:terrain run say ok` (RCON, Ausgabe im Server-Log);
  nach Änderung `./gradlew processResources` + `reload`.

## Werftportal (Teil 15c)

- `Shipyard.collect(level, start, player, area)` sammelt nur (Grenzen, Spawnschutz, `TOO_LARGE`), `assemble(level, blocks)`
  setzt in einem Tick um. Mit `area` (`BoundingBox`, alle Höhen) bleibt Gelände wie beim Spieler liegen.
- `ship/GantryBlockEntity`: Steuerung schaut zum Spieler, Schienen (`gantry_rail`, `HORIZONTAL_AXIS` = Laufrichtung)
  laufen von `first()` = Block hinter ihr nach hinten; zweite Reihe seitlich gesucht (`span` vorzeichenbehaftet entlang
  `FACING.getCounterClockWise()`), Länge = kürzere Reihe. Phasen IDLE → RAISE (60 t) → WELD (je Scheibe 20 + Blöcke/4
  Ticks, leer 5) → RETURN (60 t); Strom `COST` FE je Block, verteilt auf die Ticks der Scheibe, ohne Strom Pause.
  Am Ende neu sammeln (Spieler kann umgebaut haben) und umsetzen.
- Client-Sync: `getUpdateTag` = `saveCustomOnly`, `getUpdatePacket` = `ClientboundBlockEntityDataPacket.create(this)`,
  `level.sendBlockUpdated` bei Phasen- und Scheibenwechsel; der Client zählt `ticks` zwischen den Paketen selbst weiter.
- Darstellung `client/GantryRenderer` (GeoBlockRenderer): Knochen per `adjustModelBonesForRender` verschieben (Pixel,
  Modell +z = hinter der Steuerung), Brücke aus Blockmodellen: `collector.submitBlockModel(ps, RenderTypes.cutoutMovingBlock(),
  parts, new int[0], light, OverlayTexture.NO_OVERLAY, 0)`, Teile aus `getBlockStateModelSet().get(state).collectParts(random, list)`
  eines nie gesetzten Blocks `gantry_truss`. Sichtbarkeit über `getRenderBoundingBox` und `getViewDistance`.
- Teleskoparm: Knochen `rod` (Innenrohr 12 px, Drehpunkt oben) mit `setScaleY` strecken, Kind `torch` hängt am `arm`
  und wird mit `setTranslateY(getTranslateY() - px)` gesenkt. Ausfahrweite `reach` rechnet der Client je Tick (Spalte
  unter dem Brenner, Form-Oberkante per `getShape(...).max(Y)`), geglättet, interpoliert mit `prevReach`.
- Test ohne Spieler: temporärer FakePlayer-Befehl ruft `be.use(fakePlayer)`, dann `tick sprint`, `data get block … phase`.
- Prüfen vor dem Start: erster Klick → `preview` (Masse `ShipPhysics.density`, Schub der Triebwerke mit `FACING` DOWN,
  Treibstoff der Tanks mit passender Flüssigkeit, `ShipPhysics.gravity`), `GantryPreviewPayload` (Blöcke und Zeilen als
  `Component`, `ComponentSerialization.TRUSTED_STREAM_CODEC`) öffnet `client/GantryScreen` (isometrische Würfel aus
  1-px-Spalten per `fill`, sortiert nach x+y+z); Knopf → `GantryStartPayload` → `start(player)` (nur `checkedBy`, in
  Reichweite). Hologramm `client/GantryHologram`: nur Außenflächen
  (Nachbar nicht in derselben Menge), relativ zur Steuerung gespeichert, gezeichnet mit `ShieldFx.PIPELINE` (additiv,
  ohne Tiefe schreiben) über `submitCustomGeometry`.

