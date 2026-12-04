---
name: planet-datapack
description: Beim Bauen eines landbaren Himmelskörpers oder eigener Strukturen (Dungeons, Teil 12b) von SpaceRS benutzen (Teil 10 Mond, Teil 13 weitere Körper) – Dimension und dimension_type, Gelände mit Vanillas Rauschgenerator in 26.3 (neues Dichtefunktions-System, noise-Format, material_rule, Biome, eigene Dichtefunktion wie spacers:craters), Zeitleiste und Himmel (Tag/Nacht, Sterne, Elternkörper am Himmel), Schwerkraft und Sprung für Lebewesen, Weltgrenze, Prüfen per RCON und Client. Nur mit freigegebenem Steckbrief.
---

# Landbaren Himmelskörper bauen (Stand Teil 10, Mond)

Erst Steckbrief `docs/planeten/<name>.md` freigeben lassen (CLAUDE.md). Übergang, Systemraum, Umzug: Skill
`space-dimensions`. Vorlage für alles hier: der Mond (`data/spacers/**/moon*`, `worldgen/**/moon*`).

## Dateien je Körper

| Datei | Inhalt |
|---|---|
| `spacers/celestial_body/<id>.json` | `dimension`, `atmosphere` (Kugel, in der der Übergang passiert; ohne Luft knapp über `radius`), `gravity`, `air_density` (0 → schwarzes Ausblenden), `space_boundary`, `circumference`, `jump_height` (Blöcke, optional) |
| `dimension_type/<id>.json` | Kopie von Vanilla `overworld.json`, Umgebung unter `attributes` (s. u.), `timelines` als Liste |
| `timeline/<id>_day.json` | Tag/Nacht ohne Vanillas Himmelsfarben (s. u.) |
| `dimension/<id>.json` | `minecraft:noise`, `settings` = eigene `noise_settings`, `biome_source` `minecraft:multi_noise` mit `biomes: [{biome, parameters:{temperature, humidity, continentalness, erosion, depth, weirdness, offset}}]` |
| `worldgen/noise_settings/<id>.json` | `default_block`, `default_fluid`, `disable_mob_generation`, `legacy_random_source`, `material_rule` (Verweis), `noise {height,min_y}`, `noise_router`, `sea_level`, `spawn_target: []` (`aquifers`, `debug_functions` dürfen fehlen) |
| `worldgen/noise/<n>.json` | **neues Format:** `{"base_amplitude": 1.0, "base_octave": -7, "octave_count": 4, "amplitude_modifiers": [...]}` |
| `worldgen/density_function/<id>/*.json` | benannte Teilfunktionen (Verweis `spacers:<id>/<name>`) |
| `worldgen/material_rule/<id>.json` | Oberflächenregeln (früher `surface_rule` in den noise_settings) |
| `worldgen/biome/<n>.json` | Kopie von `the_void.json`; **Biom-`sky_color`/`fog_color` überdecken die Dimension** → dort auch schwarz setzen; `features` als 11 leere Listen |

Vanilla-Vorlagen: `unzip -q -o /root/.gradle/caches/neoformruntime/artifacts/minecraft_26.3_client.jar 'data/*' -d <scratchpad>/vdata`.

## Gelände (26.3)

- Router-Felder: `chunk_surface_level, continents, depth, erosion, final_density, ridges, temperature, vegetation`
  (Zahl oder Funktion). Die Biomquelle liest `continents` usw. → eine Rauschfunktion für Biom **und** Höhe nutzen.
- Funktionstypen heißen anders: `minecraft:gradient` mit `axis`, `from_coordinate`, `to_coordinate`, `from_value`,
  `to_value` (statt `y_clamped_gradient`); `minecraft:cache` (statt `cache_2d`/`flat_cache`); `minecraft:noise` mit
  `noise`, `xz_scale`, `y_scale` (0 = 2D). `add`, `mul`, `clamp` (`input`, `min`, `max`) wie bisher.
- Höhe in Blöcken bauen, dann Dichte = (Höhe − y)/32: `add(gradient(y, −64→320, 2.0→−10.0), mul(höhe, 0.03125))`
  (Gradient = −y/32). `chunk_surface_level` = dieselbe Höhe.
- `material_rule`: `minecraft:sequence` aus `"minecraft:bedrock_floor"`, Bedingung `minecraft:stone_depth`
  (`offset` 2, `surface_type` `floor`, `add_surface_depth` false, `secondary_depth_range` 0 = oberste 3 Blöcke),
  `minecraft:biome` mit `biome_is`; Ergebnis `{"type": "minecraft:block", "result_state": "ns:block"}`.
- **Eigene Dichtefunktion** (Beispiel `world/CraterDensity`): Paket `net.minecraft.world.level.levelgen.densityfunction`
  (komplett neu: Compiler, Sampler, Puffer). `DensityFunction` mit `compileSampler(CompileContext)` → `DensitySampler`
  (`sampleValue(ctx, x, y, z)`, `sampleVolume(ctx, DensityBuffer, DensityVolume)`; Reihenfolge z, x, y innen; 2D:
  `buffer.setRange(index, volume.sizeY(), wert)`), `rewriteChildren` → `this`, `range()` = `Interval.of(min, max)`,
  `domainAxes()` = `AXIS_X | AXIS_Z` für 2D, `codec()` = `MapCodec.unit(...)`. Registrieren:
  `DeferredRegister.create(Registries.DENSITY_FUNCTION_TYPE, MODID)`. Seed: `context.createRandom(id).nextLong()`.
  Die Mathematik in eine Klasse ohne Minecraft-Importe legen (JUnit, sonst `NoClassDefFoundError`).

## Erze und Features (Teil 12c)

- **Jeder feste Block eines Körpers muss ins Tag `minecraft:blocks_motion_in_heightmap`**
  (`data/minecraft/tags/block/blocks_motion_in_heightmap.json`). 26.3 baut die Höhenkarten `OCEAN_FLOOR(_WG)`
  nur aus diesem Tag (Vanilla listet jeden Block einzeln). Fehlt ein Block, liegt `OCEAN_FLOOR_WG` auf dem Grundgestein;
  Vanillas Erz-Feature (`minecraft:ore`) setzt dann **nichts**, ohne Fehlermeldung (es prüft `yStart <= OCEAN_FLOOR_WG`).
  Betrifft auch Bauwerke und alles, was nach dieser Höhenkarte platziert. Prüfen: Im Platzierungsfilter
  `ctx.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z)` loggen.
- Erze: `worldgen/feature/<n>.json` (`"type": "minecraft:ore"`, Ziele `{"predicate_type": "minecraft:block_match",
  "block": …}`), `worldgen/placed_feature/<n>.json` (count, in_square, height_range uniform, biome) und ein
  Biom-Modifier `data/spacers/neoforge/biome_modifier/<n>.json` (`neoforge:add_features`, `"step": "underground_ores"`,
  wie HeroMC/Tinkers). Eigene Bedingung (z. B. nur Polgebiet): `PlacementFilter` mit `MapCodec.unit`, registriert in
  `Registries.PLACEMENT_MODIFIER_TYPE` (`spacers:polar`, `world/PolarFilter.java`).
- Zählen am Server: `gamerule max_block_modifications 2000000`, Bereich forceloaden, dann
  `execute in spacers:moon run fill … minecraft:glass replace spacers:<erz>` → „Successfully filled N“. Werte Mond:
  Eisen ≈ 64/Chunk im Hochland, Mondeis ≈ 260/Chunk nur bei |z| > 7.500.

## Strukturen (Teil 12b, Lavaröhre)

- Eigener Typ: `Structure` mit `simpleCodec`, `StructureType` + `StructurePieceType.ContextlessType` registrieren
  (`Registries.STRUCTURE_TYPE`/`STRUCTURE_PIECE`), JSON `worldgen/structure/<id>.json` (`biomes` als Tag
  `#ns:has_structure/<id>`, `step`), `worldgen/structure_set/<id>.json`. Vorlage: `de.spacers.world.LavaTube`
  (ein Bauteil, Plan aus Seed in `postProcess` je Chunk; NBT nur Seed/Lage).
- **Reichweite:** Vanilla verweist Bauteile nur 8 Chunks um den Startchunk – alles muss ≤ ≈ 120 Blöcke vom Start
  bleiben, sonst fehlen Teile still. Lange Anlagen als Bogen/Spirale planen.
- Höhe beim Planen: `ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState())`.
  Biom prüft Vanilla selbst an der Lage des `GenerationStub`.
- „Erster nahe am Nullpunkt“: zweites `structure_set` mit `concentric_rings` (`distance` d → Ring bei 4d ± 1,25d Chunks,
  `preferred_biomes` verschiebt den Punkt bis 112 Blöcke ins passende Biom), dazu `random_spread` für den Rest.
  Abstand nach Biom-Anteil wählen (nur jeder Startpunkt im passenden Biom wird gebaut).
- Kisten: `StructurePiece.createChest(level, box, random, pos, lootKey, state)`. Geplante Ticks gehen im Worldgen
  (`level.scheduleTick` in `postProcess`), so wacht z. B. die Siegelwand ohne Block-Entity.
- Prüfen: `locate structure` per RCON, Gebiet `forceload`en, `save-all flush`, dann `tools/mca.py` (liest Region-Dateien
  ohne Zusatzpakete; Paletten in 26.3: Einträge `{'id':…, 'properties':…}` bzw. Strings) und eine Draufsicht mit PIL
  zeichnen. Spieler-Teile (Spalten, Siegelwand) am Testclient.

## Himmel und Zeit

- `dimension_type.attributes`: `minecraft:visual/sky_color`, `fog_color` `#000000`, `visual/star_brightness` 1.0
  (Sterne auch am Tag), `visual/moon_phase` `"new_moon"` + `visual/moon_angle` 180 (Vanilla-Mond weg),
  `gameplay/water_evaporates` true; keine `cloud_color` (Standard durchsichtig = keine Wolken).
- Eigene Zeitleiste: `clock` `minecraft:overworld`, `period_ticks` 24000, `tracks` nur aus Vanilla `day.json` kopiert
  (`visual/sun_angle`, `star_angle`, `gameplay/sky_light_level`, `visual/sky_light_factor`, `sky_light_color`).
  **Keine `time_markers`**: je Uhr nur einmal erlaubt (Fehler „…wake_up_from_sleep was defined multiple times“).
- Elternkörper am Himmel zeichnet `client/SystemRenderer.planetInSky` (fest 55° über Süd, 20°, Licht aus
  `camera.attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, partial)`: Richtung (−sin a, cos a, 0)).

## Lebewesen, Weltgrenze

- `world/LowGravity` setzt bei `EntityJoinLevelEvent` (Spawn, Login, Dimensionswechsel; Mobs werden beim Teleport neu
  erzeugt) flüchtige Modifikatoren aus `gravity`/`jump_height`; prüfen mit `attribute @e[...] minecraft:gravity get`.
- Weltgrenze ist je Dimension (`WorldBorder` = SavedData des Levels): `Space.border` setzt sie beim Laden.
  `WorldBorder.isWithinBounds` steckt in Platzieren, Interagieren, Spawnen … → `WorldBorderMixin` nimmt die Werft aus.

## Prüfen

- Datenfehler: Serverstart, `awk '/Registry loading errors/,/Failed to load datapacks/' run/server/logs/latest.log`.
- Höhenkarte per RCON: Binärsuche je Säule mit `execute in spacers:<id> if block x y z minecraft:air` (Antwort
  „passed“); vorher `forceload add` (höchstens 256 Chunks je Befehl, sonst liest alles als Luft/Decke).
  `locate biome spacers:<biom>` für die Verteilung.
- RCON-Befehle laufen in der Overworld: `execute in spacers:<id> run tp Dev …`.
- Anflug ohne Spieler: Floß im Systemraum bauen, `tomoon`-Rechnung (Mitte = Eltern-Mitte + Umlauf, Skill
  `space-dimensions`), `move` 40 Blöcke außerhalb der Kugel, `drift` hinein. Ohne Spieler bleiben Schiffe an
  ungeladenen Chunks stehen und Mitfahrer in entladenen Chunks liegen → Weg mit `forceload` abdecken.
- **Mitfahrer in frischen Chunks** (lange gesucht): `level.getEntities` findet Entities nur in Chunks, deren Entities
  ticken. Ein Chunk mit fertigen Blöcken (`hasChunksAt`) ist das noch nicht → ein Schiff, das hineinfährt, lässt Sitz und
  Mitfahrer zurück. `ShipPhysics.step` wartet deshalb auf `areEntitiesActuallyLoadedAndTicking`.
- Client: Sprunghöhe mit `xdotool keydown space` und `data get entity Dev Pos[1]` alle 20 ms; Fallschaden mit
  `effect give Dev minecraft:hunger 30 255` (sonst heilt die Sättigung vor dem Ablesen).
