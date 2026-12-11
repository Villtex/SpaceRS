# Teil 17b – Schiff wächst über `min..max` – Plan

**Goal:** Schiffe wachsen beim Anbauen mit, die Werft hat kein Gelände, Zusammensetzen/Zerlegen löst Updates und
geplante Ticks aus, gekippte Schiffe werden gekippt zerlegt, der Flood-Fill nimmt nie Gelände mit.

**Spec:** `docs/PLAN.md` Teil 17 → 17b; `docs/TODO.md` Teil 1, 2, 5, 6, 7.

## Tasks

1. **Mitwachsen** (`Shipyard.blockChanged`, `ServerLevelMixin`): Bekommt eine Werft-Position außerhalb von
   `min..max` einen Nicht-Luft-Block, wächst der Kasten bis dorthin (`Ship.withBounds(min, max)`, `data.put`,
   neue Chunks forcen). Grenze `MAX_REACH` waagerecht um den Anker; `BlockItemMixin` verbietet Setzen darüber hinaus.
   Physik, Rendering (Client baut neu bei geändertem `min/max`), Hitzeschild, Mitfahren lesen alle `min..max` → damit
   erledigt: „Blöcke außerhalb zählen nicht“, „Triebwerk am Heck“, „Werft-Blöcke außerhalb nicht gezeichnet“.
   Prüfen: RCON – Floß, `setblock` neben das Schiff in der Werft, `spacers ship list` zeigt größeren Kasten, Masse
   (`/spacers ship` Ausgabe oder Physik) zählt ihn; Block über `MAX_REACH` wird nicht übernommen.
2. **Leere Werft-Chunks** (neues `ChunkGeneratorMixin`): `NoiseBasedChunkGenerator.buildTerrain` liefert für
   `Shipyard.isYardChunk` den leeren Chunk zurück, `ChunkGenerator.applyBiomeDecoration` bricht dort ab (keine
   Features/Strukturteile). Prüfen: RCON in neuer Welt – Werft-Chunk Overworld bei y 0..100 nur Luft.
   Alte Welten: bereits erzeugte Werft-Chunks behalten Gelände (Grenze in TODO).
3. **Updates und Ticks** (`Shipyard.copy`, `assemble`, `disassemble`): geplante Block-/Flüssigkeits-Ticks am Ziel
   neu einplanen (`hasScheduledTick` → `scheduleTick(to, …, 1)`, Restzeit geht verloren); auf der Weltseite nach dem
   Umsetzen Form-Updates (`Block.updateFromNeighbourShapes`) für gesetzte Blöcke und `updateNeighborsAt` +
   `updateNeighbourShapes` für frei gewordene/neue Positionen. In der Werft keine Nachbar-Updates (Sand fiele).
   Prüfen: RCON – Floß neben Wasser zusammensetzen → Wasser fließt nach; Zaun am Rand verbindet sich nach dem Zerlegen.
4. **Gekippt zerlegen** (`Pose.snapped()`, JUnit `PoseTest`; `Shipyard.disassemble`): Lage auf die nächste der
   24 achsparallelen Drehungen runden (Bild von OBEN = nächste Achse, Bild von NORDEN = nächste dazu senkrechte Achse).
   Aufrecht → wie bisher `Rotation`; sonst Zustände selbst drehen: `Direction`-Eigenschaften und `Axis`-Eigenschaften
   über die Drehung (nur wenn der Wert erlaubt ist), oben/unten (`HALF`, `SLAB_TYPE`) tauschen, wenn OBEN nach UNTEN
   zeigt; Verbindungen richten die Form-Updates aus Task 3. Prüfen: JUnit (kleine Neigung → aufrecht, Rolle 170° →
   180°, Gieren 95° → 90°), RCON (Schiff mit Treppe um 180° rollen, zerlegen → Treppe kopfüber).
5. **Flood-Fill ohne Gelände** (`Shipyard.collect`): `TERRAIN` immer ausnehmen, auch beim Befehl.
   Prüfen: RCON – Floß auf Gras per Befehl zusammensetzen, Boden bleibt.

Abschluss: Doku (PLAN-Status, README, TODO, Skill `ship-shipyard`), Review, `graphify update .`, Commit, Push.
