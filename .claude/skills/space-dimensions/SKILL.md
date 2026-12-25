---
name: space-dimensions
description: "Dimensionen und Himmelskörper: Systemraum, celestial_body-Format, Dimensionswechsel mit Schiff/Passagieren, Schwerkraft/Luft je Dimension."
---

# Systemraum, Himmelskörper, Dimensionswechsel (Stand Teil 9)

Neue Planeten nur mit freigegebenem Steckbrief (`docs/planeten/<name>.md`, CLAUDE.md). Gelände, Himmel, Lebewesen-Schwerkraft und
Weltgrenze eines landbaren Körpers: Skill `planet-datapack` (Mond, Teil 10). Werft: Skill `ship-shipyard`;
Physik: `ship-physics`; Mitfahren: `ship-riding`.

## Wo was liegt

| Datei | Inhalt |
|---|---|
| `data/spacers/dimension_type/space.json`, `dimension/system.json` | Systemraum: Höhe −64…320, `skybox: none`, schwarzer `sky_color`/`fog_color`, `has_fixed_time`; Generator `minecraft:flat` mit `layers: []`, Biom `the_void` |
| `data/spacers/spacers/celestial_body/<id>.json` | Himmelskörper (Registry `spacers:celestial_body`, Pfad = `data/<ns>/<registry-namespace>/<registry-name>/`) |
| `ship/CelestialBody` | Record + Codec; `SYSTEM` (Dimension), `all(level)`, `of(level)` (Körper der Dimension), `centre(registry, zeit)` (Eltern rekursiv, Tiefe ≤ 8) |
| `SphereMap.orbit(d, period, phase, t)` | Umlauf: Winkel = phase° + 360°·(t mod period)/period, Lage (d·cos, 0, −d·sin) = von oben gegen den Uhrzeigersinn (JUnit `OrbitTest`; Tests ohne Minecraft-Klassen, sonst `NoClassDefFoundError` datafixers) |
| `Space.bodyMotion(level, pose)` | Mitnahme: innerster Körper, in dessen `INFLUENCE` (2) × Atmosphäre (sonst Radius) die Lage liegt → `centre(t+1) − centre(t)`; `ShipyardData.tickMotion` addiert das freien Schiffen; `null` = freier Raum |
| `client/SystemRenderer` | Körper und Sterne im Systemraum (unten „Darstellung“) |
| `mixin/EnvironmentAttributeSystemMixin` | Himmel: Positions-Ebene in `addDynamicLayers` (unten) |
| `ship/SphereMap` | reine Mathematik (JUnit `SphereMapTest`): `toSphere(x, z, umfang)` → Richtung, `toSurface(dir, umfang)` → {x, z}. Länge = x (läuft um), Breite = −z (Norden = +y), z auf ±Umfang/4 abgeschnitten |
| `CelestialBody.spin(bodies, t)` | Drehung der Kugel um ihre Achse (`axis`, bei Uranus gekippt; `toMap` fasst beides zusammen; Planet 2π·t/24.000, Sonne 25-mal langsamer, Mond: Länge 0 zum Planeten). Renderer und `Space` nutzen sie: Eintritt `toSurface(toMap·d)`, Austritt `toMapᵀ·toSphere(...)`, so liegt, was die Karte zeigt, dort, wo man ankommt (Teil 13w) |
| `ship/Space` | `tick(level, data)` nach der Physik (aus `ShipSync.tick`): über `space_boundary` → Systemraum; im Systemraum in der Atmosphärenkugel → Dimension des Körpers. `move(from, ship, to, pose)` = Umzug |
| `Shipyard.transfer(from, ship, to, pose)` | ganzer Kasten `min..max` (auch Luft) in freien Platz der Zieldimension; neue Schiffs-ID = Platz |
| `ShipPhysics.gravity(level)`, `drag(level, y)` | aus dem Körper; über `level.getMaxY()` linear dünner bis zur Grenze; Systemraum 0 / keine Luft |
| `mixin/ChunkMapMixin` | `save(ChunkAccess)`: leere Systemraum-Chunks außerhalb der Werft → `false` (nicht gespeichert) |
| `TransitionPayload`, `ShipHud.renderFade` | weißes Ausblenden 1,5 s (GUI-Ebene `registerAboveAll`) |

## Datapack-Format

```json
{ "dimension": "minecraft:overworld", "parent": "spacers:sun", "distance": 50000, "radius": 2000,
  "atmosphere": 2200, "gravity": 9.81, "air_density": 1.0, "space_boundary": 1000, "circumference": 100000 }
```
Teil 9 dazu: `"period": 864000` (Ticks, Echtzeit-Stunden · 72.000; 0 = steht), `"phase": 0` (Grad),
`"color": "#3C6FB4"` (`ExtraCodecs.STRING_RGB_COLOR`), `"ring": 6200` (Außenradius, Saturn). Nur `radius` ist Pflicht. Ohne `dimension` nur sichtbar (Sonne). Neue Felder optional anhängen (`optionalFieldOf`),
damit alte Dateien laden. Registry registriert in `SpaceRS` über `NewDatapackRegistryEvent.worldRegistry(key, codec)`
mit `networkCodec` (= `CODEC`) → beim Client über `level.registryAccess().lookup(KEY).orElse(null)` (fremder
Server ohne Registry: nichts zeichnen).

## Darstellung (`SystemRenderer`, Teil 9)

- `ExtractLevelRenderStateEvent`: Mitten relativ zur Kamera zu `gameTime + partialTick`, fern → nah sortiert.
  `SubmitCustomGeometryEvent`: eigener `RenderType.create(name, RenderSetup.builder(RenderPipelines.DEBUG_QUADS)
  .createRenderSetup())` – Position+Farbe, kein Nebel, **schreibt keine Tiefe**, Tiefentest GREATER_EQUAL (Reverse-Z),
  unsortiert → die Reihenfolge der Vertices ist die Malreihenfolge. Vor `ShipRenderer.submit`, damit Schiffe davor liegen.
- Körper liegen 10.000e Blöcke weit, weit hinter `cameraRenderState.depthFar`: zur Kamera hin um
  `s = min(1, 0,9·far / reach)` verkleinern (Winkelgröße bleibt), `reach = √(d² − r²)` (sichtbare Kappe) bzw. `d + ring`.
- Nur zur Kamera zeigende Vierecke (eins reicht, sonst Lücken am Rand); Licht = 0,08 + 0,92·max(0, n·zur Sonne).
  Unter 24 Längen-Segmenten wirkt die Sonne eckig. Ring: hintere Hälfte vor, vordere nach der Kugel.

## Himmel (Umgebungsattribute)

- Vanilla-Biom-Ebenen (`the_void`) färben auch den Systemraum blau → Mixin in die private statische
  `EnvironmentAttributeSystem.addDynamicLayers(Builder, Level)` (TAIL), `builder.addPositionalLayer(attr, (v, pos, w) -> …)`:
  `SKY_COLOR`/`FOG_COLOR` · (1 − t), `STAR_BRIGHTNESS` max(v, t), t = (y − maxY)/(Grenze − maxY); im Systemraum t = 1.
  Layer-Typ `EnvironmentAttributeLayer.Positional<T>` = `(wert, Vec3 pos, biome) -> neu`; Farben sind
  `org.joml.Vector3fc` (neu als `Vector3f` zurückgeben), Sterne `Float` (Lambda dafür casten).

## Umzug (`Space.move`)

1. Mitfahrer sammeln: Entities in `ship.rideArea`, `!isPassenger()`, `ship.carries(toYard)`; `Seat`s getrennt (Pilot).
2. Ziel-Chunks: `to.getChunkSource().addTicketWithRadius(TicketType.PORTAL, chunk, r)` + `to.getChunk(cx, cz)` (lädt sofort).
3. `Shipyard.transfer`, danach **`ShipyardData.get(to).lastPoses.put(plot, pose)`** – sonst fährt im ersten Tick
   niemand mit, das Deck steigt um die Geschwindigkeit, Mobs stecken im Deck und fallen durch (lange gesucht).
4. Mitfahrer: `e.teleport(new TeleportTransition(to, pos, vel, yRot, xRot, TeleportTransition.DO_NOTHING))`
   (Spieler und Mobs, auch über Dimensionen; Mobs werden dabei neu erzeugt). Pilot: `stopRiding`, teleportieren,
   `Seat.sitDown(to, cockpit + Versatz, facing, player)`. `TransitionPayload` vor dem Teleport schicken.
5. `PlayerChangedDimensionEvent` → `ShipSync.onJoin` schickt die Schiffe der neuen Dimension; Werft-Chunks folgen.
6. Danach fährt das Schiff erst weiter, wenn die Entities seiner Chunks ticken (`ShipPhysics.step`), sonst bleiben
   Sitz und Mitfahrer in frisch erzeugten Chunks zurück. Ausblenden: `TransitionPayload(glow)` weiß mit Luft, sonst schwarz.

## Prüfen

- RCON (Skill `server-tests-263`): Floß bauen, `spacers ship hold <id>`, `spacers ship drift <id> 0 0 0`, dann
  `move` knapp unter die Grenze und `drift <id> 0 1 0` (gleichmäßiges Steigen; ein `move` über die Grenze ist ein
  Sprung, Mobs fallen dabei einen Tick und stecken im Deck). Im Systemraum: `execute in spacers:system run spacers ship list`.
  Zurück: `execute in spacers:system run spacers ship drift <id> -1 0 0` Richtung Erdmitte (50.000, 0, 0).
- **`@e` sucht in allen Dimensionen**, auch mit `execute in …`: Position der Treffer lesen, nicht nur zählen.
- Client (Skill `headless-client`): Schiff mit Triebwerken bei y 300 bauen (über der Bauhöhe geht `setblock` nicht),
  Pilot setzen, `spacers ship move <id> x 960.5 z` (Spieler werden mitteleportiert), `xdotool keydown space`.
  Im All bremst ein Schiff nur mit Schub gegen die Flugrichtung; Geschwindigkeit dort per `drift` setzen.
- Lage eines Körpers für Tests: `time query gametime`, dann `centre` mit Python nachrechnen (Erde:
  `50000·cos(2π t/864000)`, `−50000·sin(…)`), Schiff mit `move` daneben; Mitnahme = Abstand zur Mitte bleibt gleich.
- Screenshots: Festhalten (`hold`), sonst fällt der Spieler beim `tp` vom fahrenden Floß.
- Gradle im frischen Container: Maven Central antwortet bei vielen parallelen Downloads 429 → einmal
  `./gradlew build --no-parallel --max-workers=1` (nach kurzer Pause), danach normal.

## Ring als eigene Welt (Saturn, Teil 13zm)

- Ein Himmelskörper mit `parent` und Abstand 0 ist dessen Ring (`CelestialBody.isRing`): `radius`/`ring` = Innen-/Außenrand im
  Systemraum, `circumference` = Durchmesser der Welt, `period` = Umlauf. Er taucht weder in Navigation (`NavMenu.targets`) noch im Himmel
  auf; wer über alle Körper läuft (Autopilot, `SystemRenderer`), muss ihn überspringen. `NavMenu.reach` des Planeten = Ringrand.
- Übergang: `ship/RingMap` (rein, JUnit), Welt = Scheibe im Maßstab um x/z 0; Richtung über `rotateY(±spin)` wie bei Kugeln.
- Himmel aus dem Ring: `SystemRenderer.fromTheRing` (wahre Lagen × Maßstab − Kamera, `skybox: none`, eigene Sterne und Sonne) und
  `client/RingSky` (Netz auf der Ringebene, jede Ecke auf die Fernebene geschoben: so bleiben Blöcke davor, was `scale()` nicht kann).
- Nebel an der Sichtgrenze abschalten: `ViewportEvent.RenderFog`, `renderDistanceStart/End` **und** `environmentalStart/End`.
- Spieler schweben über `life/Weightless` (13zn, Skill `life-support`); `Weightless.is(entity)` fragt nach dem Ort, `in(level)` nach der Dimension.
- Schwerelos: `Entity.getGravity` (final, gilt für alles), Fallschaden-Attribut 0, `checkBelowWorld` und die Bodensperre in
  `ShipPhysics.step` ausnehmen. Vanilla wirft Schwebende bei Schwerkraft 0 nicht raus.
- **Wetter:** `Level.canHaveWeather` ist in Vanilla in jeder Dimension mit Himmelslicht wahr, Regen in der Overworld dunkelte überall ab. `LevelMixin` lässt es nur auf
  Erde (`breathable`) und Mars zu; ein neuer Körper hat also keins, bis er dort steht. Prüfen: `weather thunder`, dann
  `execute in <dim> if predicate {type:"minecraft:weather_check",raining:true}`.
- Nachtbilder: Ort gegenüber der Sonne ausrechnen (Bahnwinkel des Planeten aus `time query gametime`, minus Drehung des Rings).

## 26.3-API (javap-geprüft)

- `DimensionType`: Felder als JSON wie Vanilla-`overworld.json`; Umgebung unter `attributes`
  (`minecraft:visual/sky_color`, `fog_color`, `gameplay/bed_rule`), `skybox`: `none|overworld|end`.
- `TeleportTransition(ServerLevel, Vec3 pos, Vec3 vel, float yRot, float xRot, PostTeleportTransition)`;
  `Entity.teleport(transition)` liefert die (neue) Entity.
- `ChunkMap.save(ChunkAccess)Z` privat; `ChunkAccess.getSections()`, `LevelChunkSection.hasOnlyAir()`,
  `getBlockEntitiesPos()`. `ResourceKey.codec(Registries.DIMENSION)`, `ResourceKey.createRegistryKey(id)`,
  `level.registryAccess().lookupOrThrow(key)`.

## Iris-Shader (07.12.2026)

Neue Dimension ohne Luft (`air_density` 0 im Himmelskörper) oder der Systemraum: `mixin/IrisMixin` schaltet dort die
Shader eines Iris-Packs ab (Packs würden den Overworld-Himmel zeichnen). Dimensionen mit Luft behalten den
Overworld-Teil des Packs. Nichts weiter zu tun; Iris-Interna (`Iris.getCurrentDimension`, `createPipeline`) nach
Iris-Updates mit javap prüfen.
