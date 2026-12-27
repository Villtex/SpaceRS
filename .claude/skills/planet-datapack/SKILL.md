---
name: planet-datapack
description: "Landbaren Himmelskörper bauen (nur mit freigegebenem Steckbrief): Dimension, Gelände/Dichtefunktionen, Biome, Himmel, Wetter, Schwerkraft."
---

# Landbaren Himmelskörper bauen (Stand Teil 13zz12, Mond bis Triton)

Erst Steckbrief `docs/planeten/<name>.md` freigeben lassen (CLAUDE.md). Übergang, Systemraum, Umzug: Skill
`space-dimensions`. Vorlagen: der Mond (`data/spacers/**/moon*`, Vanilla-Rauschen + Krater) und der Mars (`**/mars*`, Höhenfeld in Java).

## Dateien je Körper

| Datei | Inhalt |
|---|---|
| `spacers/celestial_body/<id>.json` | `dimension`, `atmosphere` (Kugel, in der der Übergang passiert; ohne Luft knapp über `radius`), `gravity`, `air_density` (0 → schwarzes Ausblenden), `space_boundary`, `circumference`, `jump_height` (Blöcke, optional), `color`, `ring`, `locked_width` (gebundener Mond: Breite des Planeten am Himmel, °) |
| Himmelsbild | neue Zeile im Atlas: Name in `CELESTIAL_ATLAS` (`tools/textures.py`, planets()) und `SystemRenderer.ATLAS` gleich einfügen, `python3 -c "import sys; sys.path.insert(0,'tools'); import textures; textures.planets()"` im Projektordner |
| Kleines auf der Kugel (Flecken, Polwirbel) | Atlaszeile ist `MAP_W` × `MAP_H` (1024 × 512, `SystemRenderer.ROW_EDGE` passend). Formen nahe am Pol in einer Ebene um den Pol zeichnen (Winkel vom Pol · cos/sin Länge), sonst werden sie auf der Kugel verzerrt; Lage aus denselben Zahlen wie die Welt (x ↔ Länge 2πx/Umfang). Vorschau: Kugel von oben aus der Atlaszeile in Python rendern (Teil 13x) |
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
  über den `Registrar` für `Registries.DENSITY_FUNCTION_TYPE` in `Content`. Seed: `context.createRandom(id).nextLong()`.
  Die Mathematik in eine Klasse ohne Minecraft-Importe legen (JUnit, sonst `NoClassDefFoundError`).

## Gelände als Höhenfeld in Java (Mars, Teil 13a)

Für feste Formen (Vulkane, Gräben, Tafelberge, Polkappen) die ganze Höhe in einer reinen Java-Klasse rechnen
(`world/MarsTerrain`: eigenes Wertrauschen + Zellen mit je höchstens einer Form, SplitMix-Hash, JUnit) und über eine
Enum-Dichtefunktion mit zwei Konstanten ausgeben (`world/MarsDensity`: `HEIGHT`, `REGION`, je ein `MapCodec.unit`,
zweimal registriert). Router: `chunk_surface_level` und `final_density` aus der Höhe, `continents` = Gebietscode / 10;
Biomquelle `multi_noise` mit `continentalness [k/10 − 0,05, k/10 + 0,05]` je Gebiet.
- **Nahtfrei:** Jede Form muss samt Rand in ihrer Zelle bleiben (Mitte mit Abstand ≥ Reichweite vom Zellrand), sonst
  Kanten an Zellgrenzen. Formen, die über mehrere Zellen reichen, über die 3×3 Nachbarzellen summieren.
- **Vorher als Karte ansehen:** kleine Java-Klasse im Scratchpad gegen `build/classes/java/main` (JDK 25 aus
  `/root/.gradle/jdks/*/bin`, das System-`java` ist zu alt), Höhe schattiert + Gebiet eingefärbt als PNG → schneller als
  jeder Client-Test. Maßstab: 50 Blöcke/Pixel für den ganzen Körper, 4–7 für eine Form.
- Höhe am Server je Säule: Binärsuche mit `execute in spacers:<id> if block x y z minecraft:air` über eine offene
  RCON-Verbindung (`tools/rcon.py` als Modul, `packet(sock, id, 2, cmd)[1]`), nach `forceload add` ein paar Sekunden
  warten, sonst „No blocks were filled“/Luft.

## Kleine Monde (Phobos/Deimos, Teil 13d)

- Zwei Körper mit einem Code: eine Klasse `world/PhobosTerrain` (je Körper `height`/`region`), eine Enum-Dichtefunktion
  `world/PhobosDensity` mit vier Konstanten, registriert per Schleife über `values()` (`f::codec`). Alle JSONs des
  Körpers (Dimension, Typ, Zeitleiste, noise_settings, material_rule, Biome, Erz, Biom-Modifier, Beute, Block-Assets,
  Tags) per kurzem Python-Skript aus den Mars-/Mond-Dateien abgeleitet, statt von Hand.
- Staubschicht je Biom: `stone_depth` mit `offset` = Tiefe und `add_surface_depth: true` (Vanillas Oberflächenrauschen
  macht die Tiefe unruhig: Phobos 3 → 3–6 Blöcke, Deimos 10 → ≈ 13).
- Felsbrocken: Vanilla-Feature `minecraft:block_blob` (`can_place_on` `matching_blocks`, `state`), Platzierung
  `rarity_filter`/`count`, `in_square`, `heightmap MOTION_BLOCKING`, Schritt `local_modifications`. Schon 1 je Chunk
  wirkt dicht.
- `CelestialBody` hat 16 Codec-Felder (Grenze von `RecordCodecBuilder`): ein neues Feld braucht einen geteilten Codec.
  Deshalb gilt `gravity` für Schiffe und Lebewesen gleich.
- Gebundener Mond: `SystemRenderer.planetInSky` stellt den Planeten nach Ort (Länge/Breite aus x/z und `circumference`):
  Richtung `(−sin lon, cos lat·cos lon, sin lat·cos lon)`, Zenit bei x = 0, z = 0. Mittags steht die Nachtseite
  des Planeten über der Mitte (richtig: der Mond steht zwischen Sonne und Planet).

## Oberflächenregeln (26.3, javap-geprüft)

Bedingungen: `minecraft:stone_depth`, `minecraft:biome` (`biome_is`: Liste oder ein Biom), `minecraft:y_above`
(`anchor {absolute}`, `surface_depth_multiplier`, `add_stone_depth`), `minecraft:not` (`invert`),
`minecraft:steep` (ohne Felder; Fels an Steilhängen), `minecraft:noise_threshold` (`noise` z. B. `minecraft:surface`,
`min_threshold`, `max_threshold`, `is_3d`). Gesteinsbänder (Schluchtwände, Polschichten): Folge aus
`y_above y+dicke → andere`, `y_above y → Bandblock` je Band, per Skript erzeugt. Vanilla-Höhlen: Biom
`"carvers": ["minecraft:cave"]` reicht (schnitzt auch eigene Blöcke).
- **Jede Biom-Regel mit Rückfall abschließen** (`sequence` aus Schichtregel + `{"type":"minecraft:block",
  "result_state": <Grundgestein>}`): sonst fällt ein Block unter der Biomschicht auf die letzte, allgemeine Staubregel
  durch, wenn deren `add_surface_depth` tiefer reicht (Merkur: Staub unter dem Basalt).
- Biome per RCON finden statt nach der Karte: die Karte im Scratchpad rechnet mit festem Salz, die Welt mit dem
  Weltseed → `execute in spacers:<id> positioned x y z run locate biome spacers:<biom>`.
- Erz nur an der Oberfläche (dünne Sandschicht): Platzierung `minecraft:heightmap` (`WORLD_SURFACE_WG`) statt
  `height_range`. Eigener Pol-Filter: `spacers:polar` mit `min_z`.

## Feine Oberflächen und Details nach echter Blockhöhe (Kallisto, Teil 13za)

- **Es gibt kein automatisches Dichteraster** (berichtigt in 13zg): 26.3 füllt je Block (`NoiseBasedChunkGenerator.doFill`);
  interpoliert wird nur, was in `minecraft:interpolated` steht. Europa stimmt auf 631.442 Blöcken genau mit der Rechnung
  überein, auch 1–3 Blöcke breite Formen. Grob (4×4×4) sind nur die Biome.
- Muster: reine Rechenklasse liefert je Säule `Point(height, region, frost, ground)` (`ground` = ohne die schmalen Formen);
  ein Feature (`world/HoarfrostFeature`, `"placement": []`, Schritt `top_layer_modification`, Biom-Modifier) läuft je Chunk
  über alle 256 Säulen, holt das Salz aus dem kompilierten Sampler (`CallistoDensity.salt(level.getLevel().getChunkSource().randomState())`)
  und setzt den obersten Block (`WORLD_SURFACE_WG` − 1). Bedingung für Zacken: Form vorhanden (`height − ground > 1`) **und**
  echte Höhe − `ground` ≥ Schwelle, sonst trifft es auch verschmierte Steilstufen.
- `minecraft:steep` in der Oberflächenregel zeigt an Zackenflanken und Stufenwänden das Gestein (dort kein Staub).
- Gebundene Monde: in Tests oft **Finsternis** (Mond im Schatten des Planeten, `CelestialBody.eclipse`): mittags dunkel, Temperatur
  zwischen Tag und Nacht. Mit `tick sprint 30000` herausspulen.
- `tools/textures.py`, `planets()`: Die Schleife zeichnet Icons mit der Variablen `n` (Bildgröße); eigene Schleifen dort nicht
  `n` nennen, sonst werden alle folgenden Icons falsch. Prüfen: `git status` darf nur das eigene Icon und `celestial/bodies.png` zeigen.
- Flächen auf der Kugel (Ringbecken): Länge `arctan2(pz, px)`, Breite aus `py`; Ort aus der Welt `lon = 2πx/Umfang`,
  `lat = −2πz/Umfang` (Norden = −z); Winkelabstand per Kugel-Kosinussatz × Umfang/2π = Blöcke.

## Jupitermonde (ab Teil 13zd)

- Dichtefunktionen für Ganymed und Io (Höhenfelder) liegen in `world/JovianDensity` (Salz je Mond; `IoRule` setzt die Blöcke je Säule). Europa hat eine eigene `world/EuropaDensity` (Schichten, Materialregel).
- Datapack eines neuen Mondes per Skript schreiben, nicht von Hand. Ganymed kam aus den Kallisto-Dateien; für Europa wollte
  der Nutzer Kallisto ausdrücklich **nicht** als Vorlage (22.12.2026): eigenes Gelände, eigene Blöcke.
- **Zerbrochene Kruste** (Ganymed 13zd2, `GanymedeTerrain`): nächste Zelle eines gestörten Rasters = Scholle, Abstand zur Mittelsenkrechten
  zum Nachbarn = Band entlang der Grenze (Vorrang nach Hash, so schneidet eins das andere), Lage quer dazu = Furchen. Auf der Kugel
  dasselbe in numpy (`textures.ganymede_globe`, uint64-Hash, Rauschen eingeschlossen). Polarlicht: `JupiterSkyFx.extract`.
- **Materialregel: `ground.get()` rechnet bei jedem Aufruf neu.** Wert je Säule merken (`GanymedeRule`, `EuropaDensity.Rule`), sonst wird die
  Erzeugung bis zu zehnmal langsamer. Messen: `forceload add` von 10×10 Chunks je Mond, Zeit der RCON-Antwort vergleichen.
- **Prototyp vor dem Bauen:** Geländeklasse im Scratchpad als Karte und als Blick vom Boden (Strahl je Bildspalte, Seiten- und Deckfläche je
  Block) rendern und dem Nutzer neben dem alten Stand zeigen; das stimmte mit dem Spiel fast genau überein.
- Begehbarkeit (Klüfte, Täler) mit einer Breitensuche im JUnit prüfen (Stufen ≤ 2 = Sprunghöhe), nicht nach Augenmaß.
- Jupiter steht für |Länge| > 90° unter dem Horizont: Himmelsbilder nahe x = 0 machen.
- **Lavaseen** (Io): Spiegel je See als ganze Zahl aus einer glatten Grundhöhe in der Mitte, alles andere im Kessel mindestens so hoch; ein JUnit
  prüft, dass kein Nachbar tiefer liegt (`IoTerrainTest.lavaIsHeldIn`). Krustenplatten: Abstand zur Zellgrenze (`IoTerrain.seam`).
- **Salz zur Laufzeit nur über `<Mond>Density.salt`/`ioSalt`** (13zk): Das Spiel verpackt jede Funktion ohne y in einen `SliceFunction.YSampler`; `getSampler(f)
  instanceof Sampler` ist dann falsch und gab still 0 (Ausbrüche am falschen Ort, unbemerkt, weil man an festen Orten prüfte). `JovianDensity.compiled`
  packt ihn aus; neue Monde in den GameTest `terrain_salts` aufnehmen und auch einen **zufälligen** Ort ansehen.
- **Ausbrüche, die man von weit sieht:** Partikel brauchen am Server keine geladenen Chunks (bis 512 Blöcke), Brocken und Explosionen schon.
  Entities in geladenen, aber nicht tickenden Chunks bleiben stehen: vorher `level.isPositionEntityTicking(pos)` fragen.
  Nächsten Ausbruch ausrechnen (SplitMix-Hash in Python nachbauen) und mit `tick sprint` hinspulen, Spieler dabei in der Oberwelt.
- Große Gaswolken vor schwarzem Himmel: `BlendFunction.LIGHTNING`, `DepthStencilState(…, false)`, Layer nicht durchscheinend
  (`LavaParticles.GAS_PIPELINE`), Deckkraft je Partikel ≈ 0,1.
## Mehrere Schichten, Ozean unter Eis, eigene Materialregel (Europa, Teil 13zg)

- `sea_level` + `default_fluid` füllen alles Nicht-Feste darunter mit Wasser, auch unter einer Eisdecke. Dichte als 3D-Funktion
  ±1 aus einer Säule (`Column.solid(y)`), kein Gradient nötig. Unter y −54 füllt Vanilla **Lava**: Grund höher halten.
- Blöcke nach Rechnung statt nach Biom: `MaterialRule` mit `MapCodec.unit` in `Registries.MATERIAL_RULE_TYPE` registrieren
  (`EuropaDensity.Rule`), im JSON `{"type": "spacers:europa"}` nach `minecraft:bedrock_floor`. Das Salz kommt über eine
  Dichtefunktion (`context.getDensitiesInChunk(f, false)`), je Säule zwischenspeichern.
- `stoneDepthAbove()`/`stone_depth` zählt durch **Wasser weiter** (nur Luft setzt zurück): Am Meeresgrund unter Eis passt die
  Tiefe nie, Schlick und Schlote fehlten. Bodenhöhe selbst mitgeben.
- Biom nach Höhe: Router `depth` als Gradient (1 unten, 0 oben), Ozean-Biom mit `depth` 1.
- Dunkles Wasser: `visual/water_fog_color` braucht einen Kanal = 0 (`#000a14`), sonst hellt Vanilla die Farbe auf volle Helligkeit
  auf; in die Dimension setzen, nicht nur ins Biom (Farben mischen sich an der Biomgrenze).
- Prüfen: `forceload`, `save-all flush`, Säulen aus der Java-Klasse als Text ausgeben und mit `tools/mca.py` Block für Block
  vergleichen, dazu die Blockarten zählen (so fiel der fehlende Schlick auf).
- Orte, die auf der Himmelskugel stimmen sollen, aus festem Salz rechnen und denselben SplitMix-Hash in `tools/textures.py`
  nachbauen (`europa_globe`).

## Seen auf verschiedener Höhe, dichte Luft, Dunst (Titan, Teil 13zq)

- **Flüssigkeit über die Materialregel statt `sea_level`:** Säule bis zum Spiegel fest rechnen (`top()`), die Regel setzt oben Flüssigkeit
  (`TitanDensity.Rule`). So steht jeder See auf eigener Höhe, und tiefe Gruben bleiben trocken. JUnit: kein Nachbar tiefer als der Spiegel.
- **Eigene Flüssigkeit, die nicht trägt:** 26.3 bewegt Lebewesen in fremden Flüssigkeiten nur, wenn `isWaterLike` gesetzt ist oder `FluidType.move`
  `true` liefert; sonst stehen sie starr (so im Rohöl). Sprungtaste gibt dort je Tick +0,04 (`jumpInFluid`), in `move` abziehen. Vorlage `neoforge/NeoFluids.Methane`.
- Wer nicht schwimmen kann oder ohne Schaden fällt, braucht einen Weg hinaus: Breitensuche mit Stufen ≤ 2 aus jedem See und jeder Grube (JUnit).
- **Fallgeschwindigkeit begrenzen** ohne Tick-Code: Attribut `air_drag_modifier` (`LowGravity.titanDrag`); gilt am Client mit.
- **Himmel je Höhe:** Farben, Sterne, Licht als Ebenen im `EnvironmentAttributeSystemMixin`, Sicht in `RenderFog`; Sonne über `SkyRendererMixin`,
  Planet über `SystemRenderer.clear`. Eigenes Wetter allein aus Ort und Spielzeit (`TitanAir.rain`), Vanilla-Wetter per `LevelMixin` aus.
  Zellen immer mit den Nachbarn rechnen, sonst regnet es auf den Zellgrenzen (z = 0!) nie.
- Partikel prüfen Schiffsdächer mit `Shipyard.hit` (Schiffsblöcke stehen in keiner Höhenkarte) und enden knapp **über** dem Boden, sonst schwarz.
- Lauf im Testclient: Spieler aus dem Zuschauermodus fliegt in Kreativ weiter; erst `survival`, dann `creative`.
- Salz der Welt offline: `XoroshiroRandomSource(seed).forkPositional().fromHashOf("spacers:titan")`; damit Karten und Blockvergleich rechnen.

## Gekippter Planet, Himmel nach Ort, Land unter Wolken (Uranus, Teil 13zx/13zy)

- Körperfeld `tilt`: `CelestialBody.axis`, `toMap` (Systemraum → Karte), `toSky` (Systemraum → Himmel über x/z: Ost, oben, Süd). Damit den ganzen
  Himmel zeichnen (`SystemRenderer.overUranus`), Vanillas Sonne über `SystemRenderer.vanillaSun` aus. Die Karte läuft im Uhrzeigersinn um die Kugel,
  `toSky` ist deshalb eine Spiegelung, keine Drehung: nur für Richtungen, nicht für Quaternionen.
- Kein Tagesgang, Licht nach Ort: `has_fixed_time`, `timelines: []`, `sky_light_level` 15, dann Ebenen im `EnvironmentAttributeSystemMixin`
  (Farben, Sterne, `SKY_LIGHT_FACTOR`); Solarpanele in `SolarPanelBlock.output` eigens. 0,08 Himmelslicht ist unspielbar schwarz, 0,22 zeigt Umrisse.
- **Schiefe Körper im Höhenfeld:** konvexer Körper = Ebenen, je Säule eine Spanne (`UranusTerrain.plane`); billig und sieht nach Kristall aus.
  Dichte und Materialregel in 3D fragen Block für Block: letzte Säule je Thread merken (`UranusDensity.LAST`).
- Lange Risse gleicher Breite: Nulllinie eines Rauschens, Abstand = |Wert| / Steigung (`UranusTerrain.line`).
- Übergang prüfen: Schiff per `move` knapp in die Kugel, Ankunft mit der Rechnung in Python vergleichen (Achse, `spin`), dann über y 1.000 zurück.
- `tools/textures.py planets()` dauert über eine Minute: nur aufrufen, wenn sich ein Himmelsbild ändert, im Hintergrund.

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

## Höhlen mit Vanilla-Carver (Merkur, 26.3)

- Ordner heißt `worldgen/carver/<id>.json` (nicht `configured_carver`), Felder flach ohne `config`: `count`,
  `probability`, `y`, `floor_level`, `horizontal_radius_multiplier`, `vertical_radius_multiplier`,
  `room_vertical_radius_multiplier`, `thickness`, `weird_thickness_bias` (Vorlage: Vanilla `carver/cave.json` im
  Minecraft-Jar `$J`). Kein `replaceable`/`lava_level` mehr: geschnitten wird alles außer `#minecraft:uncarvable`.
- Im Biom `"carvers": ["spacers:<id>"]`. Flache Höhlen: vertikal 0,4–0,6, horizontal 1,2–2,0 (`mercury_cave.json`).

## Strukturen

Eigene Strukturen (Dungeons, Lavaröhre): Skill `spacers-structures`.

## Himmel und Zeit

- `dimension_type.attributes`: `minecraft:visual/sky_color`, `fog_color` `#000000`, `visual/star_brightness` 1.0
  (Sterne auch am Tag), `visual/moon_phase` `"new_moon"` + `visual/moon_angle` 180 (Vanilla-Mond weg),
  `gameplay/water_evaporates` true; keine `cloud_color` (Standard durchsichtig = keine Wolken).
- Eigene Zeitleiste: `clock` `minecraft:overworld`, `period_ticks` 24000, `tracks` nur aus Vanilla `day.json` kopiert
  (`visual/sun_angle`, `star_angle`, `gameplay/sky_light_level`, `visual/sky_light_factor`, `sky_light_color`).
  **Keine `time_markers`**: je Uhr nur einmal erlaubt (Fehler „…wake_up_from_sleep was defined multiple times“).
- **Andere Tageslänge** (Merkur 60 min, Teil 13h): `period_ticks` 72000 und alle Keyframe-`ticks` × 3; die Uhr bleibt
  `minecraft:overworld`. Mittag dann bei Tick 18.000 (`time set 18000`). Temperatur (`life/Heat`) und Solarpanels
  folgen von selbst (beide lesen die Himmelsverdunkelung).
- Elternkörper am Himmel zeichnet `client/SystemRenderer.planetInSky` (fest 55° über Süd, 20°, Licht aus
  `camera.attributeProbe().getValue(EnvironmentAttributes.SUN_ANGLE, partial)`: Richtung (−sin a, cos a, 0)).

- Monde eines Körpers (Phobos/Deimos) zeichnet `planetInSky` auch: alle Kinder des aktuellen Körpers, Richtung
  `(−sin m, cos m·cos k, cos m·sin k)` mit `m = Sonnenwinkel − 2π·t/Umlaufzeit − Phase`, Neigung k je Mond.

- **Sonnengröße:** Vanillas Sonne wird über `SkyRendererMixin` (`@ModifyArg` Index 2 an
  `applyCelestialBodyTransform(PoseStack, float, float)` in `renderSun`, Vanilla 100/30) mit
  `CelestialBody.sunScale(level)` skaliert (Erdabstand / Abstand; Monde wie ihr Planet). Planeten mit den nächsten
  Bahnen als Punkte: `SystemRenderer.neighbours`.

- **Feste Zeit, geschlossene Wolkendecke** (Venus, Teil 13l): `has_fixed_time: true`, `timelines: []`, `skybox: "none"`
  (keine Sonne/Sterne/Planeten), Helligkeit über `gameplay/sky_light_level` (Venus 9), Sicht über
  `visual/fog_start_distance`/`fog_end_distance`, Nether-Regeln `gameplay/fast_lava`, Betten über `bed_rule`
  `can_sleep: never`. Vorlage `dimension_type/venus.json`.
- Biom-JSON braucht `"carvers"` (auch leer `[]`), sonst „No key carvers“. Loot-Funktionen in `modifier` heißen
  `{"type": "minecraft:set_count", …}` (nicht `function`).
- `tools/textures.py` nur aus dem Projektordner aufrufen (`python3 -c "import sys; sys.path.insert(0,'tools'); import
  textures; textures.venus()"`): `OUT` ist relativ, sonst landen die Bilder unter `tools/src/…`.

## Körper ohne Boden (Jupiter, Teil 13u)

- Leere Dimension: `noise_settings` mit `default_block` `minecraft:air`, `final_density` −1, alle Router-Felder 0,
  `material_rule` → `{"type": "minecraft:block", "result_state": "minecraft:air"}`; `multi_noise` mit einem Biom.
- Was über der Bauhöhe liegt (Schichten bis y 1.000), geht nur für Schiffe und Entities: `fill`/`assemble` dort meldet
  „out of this world“ → unter der Bauhöhe bauen, dann `spacers ship move <id> x y z`.
- Luft nach Tiefe: Körperfeld `scale_height` (16. und letztes Feld im Codec!). Werte nach Höhe ohne Datenfeld
  (Temperatur, Wind, Nebel) in einer reinen Rechenklasse (`world/JupiterAir`) und an `Heat`, `ShipPhysics.wind`,
  Client-Nebel anschließen.
- Sterne in Wolken ausblenden: eigene `STAR_BRIGHTNESS`-Ebene im `EnvironmentAttributeSystemMixin` **nach** der
  Weltraum-Ebene (die hellt über der Bauhöhe auf, `max`); Monde/Planeten in `SystemRenderer.planetInSky` überspringen;
  im Nebel `fogData.skyEnd` 0, sonst scheint die schwarze Himmelskuppel dunkel durch.
- Gefahren am Schiff wie beim Wiedereintritt über `Reentry.frontBlocks` (läuft über den ganzen Kasten: nicht jeden
  Tick, sondern alle 20 Ticks mit 20-facher Chance). Schaden, der Rüstung durchschlagen soll, ins Tag
  `data/minecraft/tags/damage_type/bypasses_armor.json`.

## Zweiter Gasplanet, gezeichnete Wolkendecke (Saturn, Teil 13zu)

- Neuer Gasplanet = Konstante in `world/GasGiant` (Gefahren, Schöpfer, Temperatur, Wind fragen dort) + reine Klasse wie `SaturnAir` + `client/…SkyFx`. `noise_settings` und Zeitleiste
  des Jupiters lassen sich direkt verweisen; eigenes Biom, sonst kommen Jupiters Bauwerke.
- **Landschaft als Himmelsbild** (`SaturnSkyFx`): Ecken in echten Koordinaten rechnen und einzeln auf die Fernebene schieben (`Brush.corner`): Kanten bleiben gerade, Schiffe davor. Von hinten nach vorne
  malen; Löcher in der Decke, indem jeder Strahl an der Kante unterbrochen wird und die Ecken eigene Strahlen bekommen.
- **Mehrere Render-Typen in fester Reihenfolge:** `getSubmitNodeCollector().order(n)` mit negativen Zahlen (Himmelskörper −9, Wolken −4 bis −1), dann bleibt Schiffsglas davor richtig.
- Nur Eckfarben sehen nach Sanddünen aus: zweite Lage mit kachelnder Schleier-Textur (`celestial/wisps.png`, zwei Größen, bei flachem Blick ausgeblendet) macht Wolken daraus.
- Einfarbiger Nebel zeigt keinen Wind: ziehende Fetzen (`DustParticles.Shred`) in der Farbe des Nebels.
- Etwas am Pol, das man als Form erleben soll, gehört neben den Pol der Karte; Ein- und Austritt darauf abbilden (`SaturnAir.arrival/departure`, `Space`).

## Wandernder Sturm, Fronten, glatte Trichter (Neptun, Teil 13zz5)

- Was wandert, allein aus `getGameTime()` rechnen (`NeptuneAir.spot`, `front`): Server, Himmel, Kugel und HUD stimmen ohne Paket überein. `GasGiant.wind/clouds` bekommen dafür die Zeit mit.
- **Bewegliches auf der Kugel** nicht in den Atlas, sondern als Netz in `SystemRenderer.darkSpot`: auch im Tiefen-Durchgang zeichnen (Radius × 1,001), sonst überdeckt die zweite Kugel es aus der Nähe.
- Glatte Löcher in der Wolkendecke brauchen keine Wände wie das Sechseck: Strahlen mit geometrisch wachsenden Schritten (8 bis 60.000 Blöcke), Höhe je Ecke aus `top(x, z)`, von fern nach nah gemalt.
- Rauschen feiner als die Maschen flimmert in der Ferne: feine Oktave mit dem Abstand ausblenden, Fasern über die Textur `wisps.png` statt über Ecken.
- Etwas, das durch den Nebel leuchten soll (Front): eigenes Netz im Himmels-Durchgang (`order(-1)`), kennt keinen Nebel und liegt hinter Schiffen.
- Schneller als 30 Blöcke/s muss sein, was ein treibendes Schiff überholen soll (`ShipPhysics.MAX_SPEED`). Kräfte, die drehen sollen, brauchen eine Pause des Reaktionsrads, sonst hält es kleine Schiffe fest.
- **Meer ohne Wasserblöcke:** dichter Nebel + `NeptuneAir.lift` (Schiffe) + `Weightless.is` (Lebewesen, Gegenstände). So bleiben Schiffe innen trocken; echtes Wasser liefe durch jedes Schiff.
- Schwebende Körper: `RingTerrain.Body` umsetzen und `RingDensity` stempeln lassen (0,15 ms je Chunk). Körper aus Ebenen immer zusätzlich auf eine Kugel begrenzen, sonst laufen sie spitz aus dem Kasten und werden an Chunkgrenzen abgeschnitten (JUnit fand es).
- Nur einen Körper im Atlas prüfen: `planets()` in ein Skript schneiden (Kopf bis `sun = …`, dann der eine Block) dauert 1 s statt über einer Minute.

## Luftloser Mond aus Eis, Strömung, die trägt (Triton, Teil 13zz11/12)

- **Echte Orte:** Lage aller benannten Formen als Datei, `https://asc-planetarynames-data.s3.us-west-2.amazonaws.com/<BODY>_nomenclature_center_pts.zip` (dbf); die Webseite des USGS hatte ein
  abgelaufenes Zertifikat. Die Koordinaten in Fachartikeln weichen um Grade ab.
- **Kugelkarte aus der Geländeklasse** statt in numpy nachgebaut: `tools/TritonMap.java` schreibt ein PNG, `planets()` tastet es nach Länge/Breite ab. Weniger Code, stimmt immer.
- Neuer Mond = `dimension`, `dimension_type`, Zeitleiste, `noise_settings`, `material_rule`, Dichtefunktion, Biome per Skript aus Io ableiten; dazu `Mars.pourWater`, `Titan.smothers`, `terrain_salts`.
- Sonne im Westen: in der Zeitleiste die beiden Werte von `sun_angle` und `star_angle` tauschen (0 → 360 statt 360 → 0).
- Zellen wie auf einer Melone: nächste und zweitnächste Zellmitte, Abstand zur Mittellinie (`TritonTerrain.cell`); Versatz 0,62, sonst sieht es nach Bienenwabe aus.
- **Gas, das trägt** (`Triton.flow`): dieselbe Rechnung am Server (Dinge, Tiere, Schiffe) und am Client (eigener Spieler in `PlayerMixin.travel`); `getGravity` 0, dann fliegt auch niemand wegen „Fliegen“ vom Server.
  Orte aus festem Salz, sonst bräuchte der Client den Weltseed. Schlafende Schiffe in `ShipyardData.tickMotion` wecken.
- **Säulen, die man weit sieht** (`TritonSkyFx`): Mittellinie aus Knoten, je Knoten quer zum Blick gestellt; Punkte jenseits der Fernebene zum Auge hin ziehen (Faktor 0,88 · far / Abstand). Dunkler Staub ist vor
  schwarzem Himmel unsichtbar: heller zeichnen. Nahe der Mittellinie ausblenden, sonst Splitter. Farbanteile auf 1 begrenzen, sonst läuft die Farbe über (türkis).
- Durchsichtiger Boden: je Block Alpha ≈ 0,24 und kaum Muster, sonst wird ein See daraus zum Kettenhemd.

## Schwebende Brocken statt Boden (Saturnringe, Teil 13zm)

- `world/RingTerrain`: Liste der Körper (`Body` mit Kasten und `at(dx, dy, dz)`) je Chunk aus versetzten Rastern; `RingDensity` stempelt sie
  ins `DensityVolume` (schnell, 12 ms je Chunk) statt jeden Block einzeln zu fragen. Zweite Funktion mit Blockcode für die Materialregel
  (`getDensitiesInChunk(f, false)` geht auch in 3D). Brocken = Kugel, von neun Zufallsebenen beschnitten: sieht sofort nach Eis aus.
- **Prototyp in einer Minute:** Geländeklasse + kleiner Voxel-Strahlengang in Java im Scratchpad (Draufsicht und Blick vom Boden je Ort, < 1 s);
  Zinnen, Pan und Wellen waren so fertig, bevor ein Client lief.
- Formen auf der Kugel/im Ring aus dem All: `np_hash`, `np_noise` in `tools/textures.py` rechnen genau wie `MarsTerrain`.

## Wetter (Teil 13b, Mars-Staubsturm)

- In 26.3 ist das Wetter **serverweit** (`MinecraftServer.getWeatherData`); jede Dimension mit Himmelslicht und ohne
  Decke blendet daraus ihr eigenes `rainLevel` ein/aus und schickt es an ihre Spieler. Ein Körper mit eigenem Wetter
  deutet also Regen um: `level.getRainLevel(1)` nur in seiner Dimension (`world/Mars.storm`). Biome mit
  `has_precipitation: false`, dann zeichnet Vanilla keinen Regen; Himmel, Sonne und Licht dunkelt es trotzdem ab
  (`WeatherAttributes.RAIN`: Himmelslicht −¼, wirkt auf Solarpanele).
- Am Client: Sicht und Farbe in `SpaceRSClient.fog` (`e.data().environmentalEnd`, auch `skyEnd` und `cloudEnd`, nur bei
  `FogType.ATMOSPHERIC`; Farbe `e.color()`); Partikel in `SpaceRSClient.tick`
  um die Kamera erzeugen; Bildschirm-Schleier als GUI-Ebene in `SpaceRSClient.hud` (`overCamera`); Ton als
  `AbstractTickableSoundInstance` (looping, relative, `Attenuation.NONE`, `canStartSilent` true), Lautstärke im Tick.
  Partikel-Pipeline: Skill `render-api-263`, Abschnitt „Eigene Partikel-Pipeline“.
- Wind, der auf Server und Client gleich sein muss (Schiffe, Partikel): reine Rechnung aus `level.getGameTime()`
  (`world/Wind`), kein Paket nötig.
- Wasser auf kaltem Körper: `gameplay/water_evaporates` (kein Schmelzwasser aus Eis) plus
  `PlayerInteractEvent.RightClickItem` für den Wassereimer, der stattdessen Eis setzt (`world/Mars.pourWater`).
- Töne erzeugen: `tools/sounds.py` (numpy-Bandpass, nahtlose Schleife, ffmpeg libvorbis). Im Container gibt es kein
  Audiogerät: nur Laden prüfen, Spektrum und Nahtstelle offline.

## Ereignisse ohne Zustand (Venus-Ausbrüche, Teil 13m)

- Wiederkehrende Ereignisse an festen Orten (Ausbrüche): aus `level.getGameTime()` + Seed des Orts rechnen (Zyklus,
  ja/nein, Punkte), nichts speichern; nur Orte nahe Spielern bearbeiten (`tick(ServerLevel)` in `platform/Hooks.levelTick`, alle 20 Ticks). Das
  Geländesalz zur Laufzeit: `VenusDensity.salt(level.getChunkSource().randomState())` (liest es aus dem kompilierten
  Sampler). Prüfen: Zeitpunkt vorübergehend loggen, mit `tick sprint 36000` (≈ 2.900 Ticks/s) vorspulen.
- Kleine Dinge an genauen Blöcken (Geysir-Schlote): Feature ohne Platzierung (`"placement": []`, einmal je Chunk) mit
  Positionen aus dem Weltseed; Biome taugen dafür nicht (nur 4×4-Raster). Block startet sich per `randomTick`, wenn
  `level.getBlockTicks().hasScheduledTick` nichts hat, danach geplante Ticks.
- Fliegende Blöcke: `FallingBlockEntity.fall(level, pos, state)` an einer **Luft**-Stelle (ersetzt den Block dort),
  dann `setDeltaMovement`, `setHurtsEntities`, `disableDrop`.
- Testgegner für Schaden: nicht den Glutgräber (eingegraben = unverwundbar); `data get entity … Health` alle 15 s.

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
- **Stellen offline finden (17l):** Salz einer Dichtefunktion = `new XoroshiroRandomSource(seed).forkPositional()
  .fromHashOf("spacers:<name>").nextLong()` (Seed: RCON `seed`; String-Form, weil `Identifier` FML braucht). Kleine Klasse
  im Paket `de.spacers.world` im Scratchpad, mit JDK 25 aus `/root/.gradle/jdks/*/bin` gegen `build/classes/java/main`,
  das neoform-Jar und alle Jars aus `~/.gradle/caches/modules-2` (ohne neoforge) übersetzen; dann z. B.
  `MarsTerrain.height(x, z, salt)` – stimmt im Spiel blockgenau. Danach nur die gefundenen Chunks `forceload`en,
  `save-all flush` und mit `tools/terrain_map.py` (Höhenbild, Blöcke markieren) bzw. `tools/mca.py` (`start` gibt die
  Stück-Daten einer Struktur) ansehen.
- Anflug ohne Spieler: Floß im Systemraum bauen, `tomoon`-Rechnung (Mitte = Eltern-Mitte + Umlauf, Skill
  `space-dimensions`), `move` 40 Blöcke außerhalb der Kugel, `drift` hinein. Ohne Spieler bleiben Schiffe an
  ungeladenen Chunks stehen und Mitfahrer in entladenen Chunks liegen → Weg mit `forceload` abdecken.
- **Mitfahrer in frischen Chunks** (lange gesucht): `level.getEntities` findet Entities nur in Chunks, deren Entities
  ticken. Ein Chunk mit fertigen Blöcken (`hasChunksAt`) ist das noch nicht → ein Schiff, das hineinfährt, lässt Sitz und
  Mitfahrer zurück. `ShipPhysics.step` wartet deshalb auf `areEntitiesActuallyLoadedAndTicking`.
- Client: Sprunghöhe mit `xdotool keydown space` und `data get entity Dev Pos[1]` alle 20 ms; Fallschaden mit
  `effect give Dev minecraft:hunger 30 255` (sonst heilt die Sättigung vor dem Ablesen).
