---
name: spacers-structures
description: "Strukturen entwerfen und bauen (Dungeons, Höhlen, Ruinen, Stationen, Wracks): Nutzerwünsche, „Schön bauen“, Plan+Writer je Chunk, Platzierung, Prüfen."
---

# Eigene Strukturen (SpaceRS, 26.3)

Vorlage: Lavaröhre `de.spacers.world.LavaTube` (Struktur + Writer) und `LavaTubeLayout` (Plan), Entwurf
`docs/planeten/mond-dungeon.md`, Test `LavaTubeLayoutTest`.

## Wünsche des Nutzers (aus Teil 12b, 04.12.2026)

- **Erst Entwurf, dann bauen.** Ein Dungeon bekommt einen Entwurf (`docs/planeten/<körper>-<name>.md`) mit Idee,
  Aufbau, Gegnern, Belohnung; der Nutzer gibt ihn frei. Neue Gegner ändern, was gebaut wird: Vorschläge mit Werten und
  Beute zur Auswahl stellen (AskUserQuestion, Mehrfachauswahl), nicht selbst festlegen.
- **Abwechslung ist Pflicht.** Keine immer gleiche Form: Die Hauptröhre darf nicht jedes Mal derselbe Bogen sein, und
  die Bosskammer darf nicht immer an derselben Stelle liegen. Jeder Seed soll ein anderes Netz ergeben. Im JUnit-Test
  messen, z. B. „Bosskammer in allen 8 Richtungen vom Eingang“.
- **Netz statt Schlauch:** viele Abzweigungen, Seitenröhren, Sackgassen; Röhren **schneiden sich manchmal**
  (Kreuzungen, Schleifen).
- **Viele Räume, nicht nur an Röhrenenden:** auch Durchgangshallen, durch die eine Röhre läuft. Mehrere Räume mit
  **Spawnern neuer Gegner** (eigene Mobs mit GeckoLib-Modell, keine Vanilla-Mobs) und Kiste als Lohn.
- **Genau eine Bosskammer je Dungeon**, und die **nur am Ende einer Röhre** (nie als Durchgangsraum).
- Größe: so groß, wie es ohne Verkettung geht (≈ 240 Blöcke Durchmesser, siehe unten).
- Planetenbezug als Spielmechanik (Mondsprung über Spalten, Vakuum, Anzug nötig); Rätsel klein und mit Vanilla-Mitteln.
- Große Arbeiten teilen: Struktur und Gegner/Modelle in getrennten Sessions, Zwischenstände committen.

## Aufbau im Code

1. **Plan als reine Rechnung** (`…Layout`, ohne Minecraft-Klassen): aus Seed + Eingang alle Röhren (Punkte im
   Abstand 1 mit Richtung, Radius), Räume (Mitte, halbe Größe, Rückwand-Achse, Art, Mob), Spalten, Nischen, Rippen,
   Bosskammer. Mehrere Versuche mit `new Random(seed * 31 + attempt)`; Regeln prüfen, sonst nächster Versuch.
   `valid` = alle Mindestzahlen erfüllt. Rechenzeit ≈ 3 ms je Plan; er läuft bei jedem Strukturstart und beim Laden.
2. **Struktur mit einem Bauteil:** `Structure` mit `simpleCodec`, in `findGenerationPoint` Höhe holen
   (`ctx.chunkGenerator().getBaseHeight(x, z, Heightmap.Types.WORLD_SURFACE_WG, ctx.heightAccessor(), ctx.randomState())`),
   Plan bauen, `new GenerationStub(pos, b -> b.addPiece(new Piece(…)))`. Biom prüft Vanilla an der Lage des Stubs.
   Das Bauteil speichert nur Seed, Eingang, Bodenhöhe (NBT) und baut den Plan beim Laden neu.
3. **Writer in `postProcess`** schreibt je Chunk nur, was in `box` liegt, in festen Durchgängen (spätere schneiden in
   frühere): Mäntel aller Röhren → Bosskammer-Mantel → Raum-Mäntel → Luft der Röhren → Luft der Räume → Luft der
   Kammer → Eingang → Rippen, Spalten, Nischen → Rauminhalt (Spawner, Kisten, Rätsel) → Siegel. Vor jeder Form
   `touches(x, z, r)` gegen die Chunk-Box, sonst wird es langsam.
4. Registrieren: `Registries.STRUCTURE_TYPE` (`() -> () -> CODEC`), `Registries.STRUCTURE_PIECE`
   (`(StructurePieceType.ContextlessType) Piece::new`); JSON `worldgen/structure/<id>.json` (`biomes` als Tag
   `#spacers:has_structure/<id>`, `step`), `tags/worldgen/biome/has_structure/<id>.json`, `worldgen/structure_set/`.

## Regeln, die lange gesucht wurden

- **8-Chunk-Grenze:** Vanilla verweist Bauteile nur 8 Chunks um den Startchunk; alles darüber fehlt still. Alles
  ≤ 116 Blöcke vom Eingang (`REACH`), Bosskammer ≤ REACH − Radius − 2. Röhren beim Laufen ab REACH − 30 nach innen lenken.
- **Netz wachsen lassen:** erste Röhre vom Eingang; dann 8–12 Abzweigungen von zufälligen Röhren (Abstand zu anderen
  Abzweigungen ≥ 10 Punkte, Winkel 50–110° zur Mutterröhre); Zufallsweg mit einer Krümmung, die alle 10–30 Schritte
  neu gewürfelt wird (±0,06 rad/Block). ≈ 30 % Verbindungsröhren lenken auf einen Punkt einer anderen Röhre (25–80
  Blöcke weg) und enden dort.
- **Bosskammer am Ende einer Röhre:** Kandidaten = Röhrenenden (keine Verbindungsröhren) mit Weg ≥ 80 vom Eingang,
  gemischt. Röhre auf die nächste Achse drehen (≤ 0,1 rad/Block), 12 Blöcke gerade, Kammer 17 dahinter. Dann ist der
  Eingang achsparallel und eine Siegelwand (2 Lagen, Kammerbasalt drumherum) einfach. Abstand aller anderen Röhren zur
  Kammer ≥ Radius + 3 + Röhrenradius. Der Weg dorthin (`main`) trägt die Pflicht-Hindernisse (Spalten).
- **Räume:** zuerst 2–4 Durchgangshallen (eigene Röhre ±15 Punkte freistellen, sonst passen sie nie), dann Räume
  an Röhrenenden (Röhre bis zur Raumwand kürzen; passt es nicht, bis 12 Blöcke zurück versuchen). Abstand Raummitte
  zu fremden Röhrenpunkten ≥ halbe Größe × 1,42 + Röhrenradius + 1,5. Spawner bis zur Mindestzahl zuerst. Räume mit
  Tür in der Rückwand nur an Röhrenenden; in Hallen Kisten an die Seitenwand (die Röhre läuft längs).
- Mindestzahlen über viele Seeds messen und an den häufigsten Fehlern lockern (Diagnose-Test vorübergehend, nicht
  committen). Ziel: praktisch jeder Seed gültig.
- Kisten: `StructurePiece.createChest(level, box, random, pos, lootKey, state)`. Spawner: `Blocks.SPAWNER` setzen,
  dann `SpawnerBlockEntity#setEntityId(type, random)`. Eigene Mobs ohne Spawn-Placement spawnen aus Spawnern auch im
  Licht (nur nicht auf „Friedlich“). Mobs im Vakuum: `canBreatheUnderwater()` → true (dann lässt `Air` sie in Ruhe).
- Geplante Ticks gehen im Worldgen (`level.scheduleTick`), z. B. eine Wand, die auf Spieler wartet, ohne Block-Entity.
- Rätsel mit Redstone: Drahtzustände (`EAST_REDSTONE` …) beim Setzen selbst angeben; Holz-Druckplatte → Draht →
  Eisentür funktioniert, eine Platte direkt neben der Tür wäre zu einfach.

## Feste Anlage an einem Ort als Feature (Magmakammer, Teil 13c)

Ein Ort, keine Wiederholung, kein Struktur-Block: ein **Feature**, das nur den Teil des eigenen Chunks schreibt.
- 26.3: `Feature` ist ein **Interface** (`codec()`, `place(WorldGenLevel, ChunkGenerator, RandomSource, BlockPos)`),
  ein Record mit `MapCodec.unit(...)`; angemeldet über den `Registrar` für `Registries.FEATURE_TYPE` in `Content`.
  Daten: `worldgen/feature/<id>.json` = `{"type": "spacers:<id>"}`, `worldgen/placed_feature/<id>.json` mit
  `"placement": []` (einmal je Chunk, Ursprung = Chunk-Ecke), Biom-Modifikator `neoforge:add_features` mit
  `"step": "top_layer_modification"` (läuft nach Erzen und Höhlen).
- Chunk aus dem Ursprung: `ChunkPos.containing(origin)`, früh abbrechen, wenn der Chunk die Anlage nicht berührt.
- Höhe einer fremden Säule (noch nicht erzeugter Chunk) aus der Geländerechnung mit dem Seed der Welt:
  `level.getLevel().getChunkSource().randomState().sampleBlockValueUncached(MarsDensity.HEIGHT, x, 0, z)`; für die
  eigene Säule reicht `level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z)`.
- Geplante Ticks (Rufer, Altar) mit `level.scheduleTick(pos, block, 20)` im Feature; `onPlace` läuft dort nicht.
- Prüfen: Rechnung `kind(dx, y, dz, boden, oben)` mit JUnit (Hülle dicht: keine Luft neben `NONE`; Rampe ablaufen),
  am Server Stichproben mit `execute in <dim> if block …`. Stichproben nicht genau auf den Rand legen.

## Schön bauen (Nutzerwunsch, 11.12.2026: „merke dir, wie man Bauwerke schön macht“)

Gilt für jedes Bauwerk (Stationen, Wracks, Ruinen, Dungeon-Eingänge). Vorbild: Grian/Mojang „How do mega builds“.
Reihenfolge: **Silhouette → Palette → Tiefe → Dach → Details**; Verzierung rettet keine schlechte Form.
- **Silhouette:** nie ein Kasten. Kanten mit Treppen abschrägen (`StairBlock.FACING` zur Achse, `HALF` BOTTOM oben,
  TOP unten), vorstehende Rippen/Rahmen, Teile auf Beinen (Mauerblöcke) statt auf vollem Sockel.
- **Palette:** 3–5 Blöcke mit ihren Varianten (Block, Treppe, Stufe, Mauer). Fläche hell/mittel (Maschinengehäuse),
  Rahmen dunkel (poliertes Tiefenschiefer), **eine** Akzentfarbe nur an einer Stelle (gelb um den Eingang).
- **Dunkel sparsam:** Rahmen nur als Rand. Ganze Stirnseiten oder Bänder aus dunklem Block wirken schwer und verdecken
  Fenster: Stirnseite = Gehäuse-Paneel im dunklen Rahmen; Fensterbank/-sturz als dünne Stufe, nicht als Treppe.
- **Tiefe:** mindestens einen Block vor- oder zurückspringen (Rippen, Vordach auf Pfosten, Bögen über Stegen).
  Große Flächen unterbrechen: Sockelband, Fensterband, Rippen alle 5 Blöcke.
- **Dach in Ebenen:** Aufbauten (Lüftungskasten, Antenne, Paneele), nie flach und leer.
- **Erkennbare Dinge statt Abstraktion:** Funktionsteile mit echten Blöcken des Mods/Vanilla zeigen (Solarpanel
  `spacers:solar_panel`, Fässer, Leiter, Erzeuger). Blaues Glas als „Solarflügel“ hat der Nutzer nicht erkannt.
- **Geschichte erzählen:** verlassen = Staub an den Wänden, abgebrochene Masten, fehlende Paneele, ein einziges Licht;
  Kleinteile daneben (Fässer, Trümmer) machen die Größe lesbar. Innen nicht leer: Läufer, Vorräte, Möbel.
- **Ort:** ein Bauwerk wirkt in passender Umgebung (Station am Rand eines großen Kraters statt neben einem kleinen).
- **Licht in großen Räumen:** Stufe 7 (Selenit) am Boden lässt eine Kuppel mit 15 Blöcken Radius ohne Nachtsicht
  schwarz, hellere Texturen allein helfen nicht; Leuchten mit Stufe 15 in die Wand (Kern-Arena, 17o). Abbaubare
  Leuchten in unzerstörbaren Wänden mit unzerstörbarem Block umgeben (`LavaTube.encase`), sonst ein Weg hinein.
- **Prüfen:** im Testclient von drei Seiten und nah am Eingang ansehen (Nachtsicht, `tp … facing …`), Bilder an den
  Nutzer; was schwer, leer oder unklar wirkt, sofort nachbessern. Pro Runde neue Chunks (`locate` an neuer Stelle).

## Bauwerk am Hang (Eisstation, Teil 13k)

- `findGenerationPoint` sucht im Raster (±24, Schritt 6) mit `ctx.randomState().sampleBlockValueUncached(<Höhe>, x, 0, z)`
  den steilsten Anstieg über 18 Blöcke in 4 Achsrichtungen, nur von Punkten im gewünschten Biom (Region-Dichtefunktion).
  Exakte Höhen der zwei Enden mit `getBaseHeight`; der Plan bekommt nur den Höhenunterschied (`rise`).
- Plan in lokalen Achsen (u bergauf, v quer), Bauteil dreht mit `Direction up`/`up.getClockWise()` (Umkehrung = Transponierte).
- Stelzen/Fundament: im Writer von der Zelle nach unten füllen, solange `canBeReplaced()` (≤ 24 Blöcke).
- Dichte Räume: nur die geschlossene Drucktür (`Content.PRESSURE_DOOR`, seit 17p) dichtet ab, Vanilla-Türen nicht; JUnit prüft, dass Innenluft nur an Wand/Tür/Möbel grenzt; am Server mit
  Strom im Erzeuger (`data merge block … {energy:100000}`) und einem Schwein innen und außen.

## Platzierung

- `random_spread`: Abstand nach Biom-Anteil wählen (nur Startpunkte im passenden Biom werden gebaut: bei 30 % Mare
  88 Chunks für ≈ einen je 2.500²). Polgebiete o. Ä. in `findGenerationPoint` ausschließen.
- „Der erste nahe am Nullpunkt“: zweites `structure_set` mit `concentric_rings` (`count` 3, `spread` 3, `distance` d → Ring
  bei 4d ± 1,25d Chunks; `preferred_biomes` verschiebt den Punkt bis 112 Blöcke ins Biom).

## Prüfen

1. JUnit am Plan: Reichweite, Mindestzahlen, Regeln (Bosskammer am Röhrenende, keine Tür-Räume als Halle) und
   **Abwechslung** (Richtungen der Bosskammer, Anteil Hallen/Kreuzungen) über 300 Seeds.
2. Server (Skill `server-tests-263`): `execute in spacers:moon run locate structure spacers:<id>`, Gebiet
   `forceload add` (zwei Rechtecke, ≤ 256 Chunks je Befehl), `save-all flush`, dann
   `python3 tools/structure_map.py run/server/world/dimensions/spacers/moon/region <x> <z> <boden> 118 build/map.png`
   und das Bild ansehen. Einzelne Blöcke: `tools/mca.py` (`World(dir).block(x, y, z)`; Paletten in 26.3 als
   `{'id':…, 'properties':…}`). Kisten: `data get block` (LootTable), Rätsel: Item per `summon` auf die Platte.
   Lage aus dem Plan (z. B. Bosskammer): NBT mit `World(region).start(x, z, "spacers:<id>")`, dann den Plan mit dem
   JDK 25 als Einzeldatei rechnen: `~/.gradle/jdks/eclipse_adoptium-25-*/bin/java -cp build/classes/java/main D.java`
   (`new LavaTubeLayout(Seed, HoleX, HoleZ, false).domeX`; Java 21 lehnt die Klassen ab).
3. Client (Skill `headless-client`): Überleben mit Anzug, Bilder von Eingang, Röhre, Räumen; Mechaniken wie Sprung über
   Spalten mit `xdotool keydown ctrl w … space` und Gegenprobe (Mond-Modifikatoren per `attribute … modifier remove`).
   Nachtsicht (`effect give … night_vision`) für Formbilder, ohne für Licht.

## Kleine Strukturen für `/locate` und Karten (Ölfeld, 06.12.2026)

- Was eine Karte oder `/locate` finden soll, als Struktur statt Feature bauen; reicht ein Chunk, genügt ein
  `StructurePiece` (Vorlage `oil/OilField`: Mitte, Tiefe, Höhe, Seed im NBT; alles in `postProcess` aus dem Seed).
- In `postProcess` die `_WG`-Höhenkarten nehmen; Land/Wasser über `getFluidState` an der Oberfläche unterscheiden.
- Bestehende Welten bekommen in schon erzeugten Chunks keine neue Struktur: zum Testen Welt löschen (nach `stop`).
  `place structure` auf fertigen Chunks loggt „Unprimed heightmap … _WG“ (harmlos, nur beim Befehl).

## Gedrehtes Kleinbauwerk (Landekapsel, Teil 13r)

- Beliebig gedreht/gekippt ohne Löcher: Form im eigenen Rahmen als **stetige Körper** (Kugelschale, Ring, Zylinder)
  beschreiben und je Weltzelle mit der Umkehrabbildung prüfen (`VenusProbeLayout.local`); Einzelzellen (Kiste, Licht)
  vorwärts abbilden und runden. JUnit: `local(world(p)) == p`.
- **Dünne Teile zerfallen gekippt** (Stufen-Schüssel, Mast mit Radius 0,5 → schwebende Stücke): mindestens 1 Block
  dick, Radius ≥ 0,7. Licht als Block in der Hülle (Kupferlampe mit `LIT`) statt Laterne, die Halt braucht.
- Schnell ansehen ohne neue Welt: Spieler (Zuschauer, Nachtsicht) zum Chunk `tp`en, dann
  `execute in <dim> run place structure spacers:<id> <x> 100 <z>` (Anker = Chunkmitte); Bodenhöhe per RCON mit
  `execute in <dim> if block x y z minecraft:air` von oben abtasten (Venus-Höhenkarten am Server unzuverlässig), dann
  vier Bilder (drei Seiten, oben) zu einem Raster montieren (`convert … +append/-append`).

## Mine auf Raster mit Gebäuden am Hang (Schwefelmine, Teil 13s)

- Gerade Stollen: Netz auf einem Raster (Knoten alle 12 Blöcke), zufälliger Baum + Schleifen + Stummel; Stützen und
  Schienen sind dann einfache Abstände zum Knoten (`SulfurMineLayout`). Abwechslung: Geysirkammer an einem Blatt mit
  ≥ 4 Abschnitten Weg, zufällig gemischt.
- **Luft als Intervall je Säule** (`span(u, v)`), Ausmauerung = jede andere Zelle mit Luft in den 3 × 3 Nachbarsäulen
  innerhalb y ± 1. Kein eigener Wand-Code je Form; Ausnahmen: vor dem Eingang (u < 0) und über dem Schacht (ab der
  Oberfläche nur der Kragen, sonst ein Deckel – im Spiel gefunden).
- JUnit per **Flutfüllung** vom Eingang über begehbare Arten: erreicht jede Kiste, jeden Spawner, den Schlot, den
  Schacht; Dichtheit des Hauses ebenso (trifft sie `NONE`, ist es undicht).
- **Jedes Gebäude neben dem Anker braucht seine eigene Bodenhöhe** (`getBaseHeight` an seiner Mitte in
  `findGenerationPoint`, ins NBT): auf Anker-Höhe stand das Maschinenhaus 20 Blöcke hoch auf Stelzen.
- Lage einer erzeugten Struktur lesen: `World(region).start(x, z, "spacers:<id>")` (`tools/mca.py`, x/z aus `locate`)
  gibt die NBT des Bauteils (Anker, Richtung `Up`: 0 S, 1 W, 2 N, 3 O). Blöcke suchen: `w.block` in einer Schleife.
- **Förderturm/Gerüst (Nutzer, 11.12.2026: „Fix den Turm“):** gerade bauen; „schief“ als Versatz um einen Block wirkt
  abgebrochen. Eisengitter-Ringe verbinden sich zu Gekritzel: Querriegel aus Stufen nehmen. Erkennbar wird ein
  Fördergerüst erst mit Strebe (Treppen-Diagonale) und großer Seilscheibe (Ring aus Blöcken, Gitter-Speichen,
  Schleifstein als Nabe) – ein einzelner Schleifstein ist aus der Ferne unsichtbar.
- Venus-Vulkane sind flach (Anstieg über 15 Blöcke meist < 5): „am Hang“ gibt nur wenig Höhe; die Mine geht deshalb
  10 Blöcke unter den Eingang.

## Schwebendes Bauwerk (Wolkenstation, Teil 13t)

- Fertige Teile wiederverwenden: eigenes `Art`-Enum mit denselben Namen wie das fremde `Kind`, dann
  `Art.valueOf(kind.name())` (Laborröhre = `IceStationLayout.module`, gedreht über `12 - u`).
- Drehung/Spiegelung als `Frame(fwd, side)` mit `side = fwd.getClockWise()` oder `getCounterClockWise()`; gerichtete
  Blöcke (Türen, Treppen, Betten) aus `fwd`/`side` setzen, nicht aus der Gradzahl.
- Lange senkrechte Teile (Ankerkette zum Boden): Bodenhöhe in `findGenerationPoint` holen, im NBT speichern, Box bis dahin.
- Mobs, die beim Bau entstehen und bleiben: in `postProcess` nur im Chunk der Mitte, `setPersistenceRequired()`,
  `setHomeTo(pos, r)` (wird gespeichert, Zufallsflug bleibt in der Heimat).
- Herabhängender Stoff als geschlossener Woll-Vorhang wirkt wie eine Wand: nur einzelne Fetzen mit Lücken.

## Mehrere kleine Bauwerke in einer Struktur, Jupiter ohne Boden (Teil 13y1)

- Mehrere Bauwerksarten ohne Boden: **ein** `StructureType` mit Feld `kind` (`RecordCodecBuilder.mapCodec(i -> i.group(
  settingsCodec(i), Kind.CODEC.fieldOf("kind")…))`), je Art eine Struktur-JSON mit `"kind"` und eigenem `structure_set`
  (`world/JupiterBuild`). Gemeinsame Zellarten in einem reinen Enum (`JupiterArt`, mit `Plan`-Interface, `segment`, `hash`),
  je Art ein Plan; Höhe = festes Band + `floorMod(seed >>> 7, spread)` in `findGenerationPoint`.
- Lage eines per `place structure` erzeugten Bauwerks ohne NBT-Lesen nachrechnen: gleiche Formel wie im Code mit dem
  Welt-Seed (`seed`) und `ChunkPos.pack()` in Python (64-Bit-Arithmetik von Hand).
- **Bauhöhe anheben** (Jupiter 1.088): alles prüfen, was `level.getMaxY()` liest – Luftdichte (`CelestialBody.thickness`)
  und Weltraum-Aufhellung (`EnvironmentAttributeSystemMixin`) rechnen ab `CelestialBody.airTop` (319).
- **Im dichten Nebel ansehen:** Formen vorübergehend ohne Nebel prüfen (Abfrage einer Datei `run/client/nofog` in
  `JupiterSkyFx.fog`, nie committen; Client-Neustart nötig), danach Bilder mit Nebel für den Nutzer.
- Block-Entities beim Bau füllen: nach `setBlock` in `postProcess` `level.getBlockEntity(at)` (Akkus halb bis ganz voll,
  `BatteryBlockEntity.charge`).
- Energie aus einer Welt-Quelle (Blitzfänger) **gesamt je Ereignis** begrenzen und auf alle Abnehmer verteilen, sonst
  bringt Stapeln von Akkus unbegrenzt Strom.

## Struktur an festem Ort, mit `/locate` und Karte (Teil 13y2)

- Feature findet weder `/locate` noch `exploration_map`. Stattdessen Struktur mit `random_spread` und
  `separation` = `spacing` − 1: dann ist der Versatz immer 0, die Kandidaten liegen auf einem Raster von `spacing` Chunks.
  `spacing` so wählen, dass der Zielchunk darauf liegt (Fleckmitte Chunk 575 → `spacing` 575), oder ein feines Raster
  (8) nehmen und in `findGenerationPoint` nur den Rasterchunk am nächsten zum Ziel annehmen (`JupiterArt.fixedChunk`),
  Anker dann genau aufs Ziel setzen (≤ 4 Chunks vom Startchunk, bleibt in der 8-Chunk-Grenze).
- Karte in der Beute: Item `minecraft:filled_map` mit `exploration_map` (`destination` = Struktur-Tag,
  `skip_existing_chunks` false, `zoom` 2), danach `filtered` auf `map_id` (sonst leere Karte) und `set_name` `item_name`
  übersetzbar. Die Suche läuft in Rastern: bei `spacing` 8 reicht `search_radius` 50 nur 6.400 Blöcke weit.
- Buch in der Beute: `set_components` mit `written_book_content` (`title` ≤ 32 Zeichen, Seiten als `{"translate": …}`),
  Anzeigename per `set_name` `custom_name` (`italic` false), weil der Buchtitel nicht übersetzbar ist.
- Bauwerk wieder in Gang setzen ohne Block-Entity: Zustand als `IntegerProperty` (Stufen), geplanter Tick je Sekunde,
  Zufallschance je Tick zum Herunterzählen; Nachbarblöcke (Lagerfeuer `LIT`) beim Wechsel mitschalten. Geplante Ticks
  laufen nur mit Spieler in der Nähe: im Testclient prüfen.

## Ketten, Leinen, Streben (Nutzer, 17.12.2026: „Ketten nicht verbunden“)

- **Ketten nur senkrecht.** Ein Kettenblock verbindet sich nur oben/unten; schräg gesetzt (Abstand zur Strecke ≤ 0,5)
  zerfällt die Kette in lose Stücke. Hängendes hängt gerade (Deck an senkrechten Ketten bis zur Hülle darüber).
- **Schräge Linien Fläche an Fläche** zeichnen: `JupiterArt.crosses(u, y, w, a, b)` nimmt jede Zelle, durch die die
  Strecke läuft; Gitter (`BARS`, Verbindungen aus den Nachbarn des Plans setzen) für Leinen/Seile, volle Blöcke für
  Streben und Ausleger. Wände (`POST`) bekommen im Worldgen keine Seitenverbindungen: für Schräges nicht nehmen.
- **Nicht um drei Achsen drehen**, was gerade Kanten hat (Kasten, Zylinder): jede Fläche wird zackig („Tanker sieht
  schlecht aus“). Eine Neigung um eine Achse plus 4 Richtungen reicht; Kugeln bleiben in jeder Lage sauber.
- JUnit: jede Kette hat oben und unten einen Block (`chainsHangStraight`).

## Basis mit Strom und Luft (Kallisto-Forschungsbasis, Teil 13zb)

- **Strom in einen dichten Raum:** Kabel dichten nicht (`OxygenGeneratorBlockEntity.seals`), ein Kabel durch Wand/Boden
  lässt die Luft entlang der Kabelkette entweichen. Akku in den Boden, Kabel darunter, Sauerstofferzeuger daneben im Boden:
  der Akku schiebt aus seiner Front (nur waagrecht! `FACING` kennt kein `up`, sonst Absturz im Worldgen) in den Erzeuger.
- Quelle mit geplantem Tick je Sekunde: eine Sekunde Strom auf einmal geben und Abnehmer wiederholt fragen, solange sie
  nehmen (Akku nimmt je Aufruf nur 200).
- **Schräge Schüssel ohne Löcher:** Fläche vorwärts abtasten (Schritt 0,2) und die Zellen in einer statischen Map
  sammeln (`CallistoBaseLayout.DISH_CELLS`), Rand dunkel; die Rückwärtsprüfung „Abstand zur Fläche ≤ d“ gab einen Klumpen.
- Lampen, die mit einer Maschine angehen: Kupferlampen mit `LIT` setzen (bleiben ohne Redstone so), beim Umschalten nur
  geladene Chunks und Abschnitte mit `LevelChunkSection.maybeHas` durchsuchen.
- `setblock` eines Blocks über denselben Block ruft `onPlace` mit `old.is(this)`: kein Tick. Zum Testen erst Luft setzen.

## Station unter Eis und Wasser (Europa, Teil 13zh)

- **Druckkugeln:** Luft bis Radius 5,05, Schale bis 6,1: sechsfach benachbart immer dicht. Tunnel, Schacht und Leiterbrunnen vor
  den Kugeln prüfen, Schale zuletzt; Inneres je Kugel in eigenen Koordinaten.
- **Vorschau ohne Spiel:** Plan mit einem kleinen Isometrie-Zeichner (Java2D, je `Kind` eine Farbe, wahlweise aufgeschnitten bei
  z = 0) als PNG ausgeben; spart mehrere Client-Runden.
- Wasserkammern und Tauchbecken als `WATER` in den Plan, JUnit-Flutfüllung mit derselben Regel wie der Erzeuger (Wasser nur nach
  unten dicht). Nasse Blöcke (`CABLE`, Ketten, Gitter) nach dem Flüssigkeitszustand der Stelle auf `waterlogged` setzen.
- Fester Bauplatz: im Gelände einen ruhigen Kreis vorsehen (`EuropaTerrain.CLEAR`), statt auf Glück mit dem Seed zu hoffen.
- **Gitter als Turmstreben wirken zerfranst:** volle Blöcke (Maschinengehäuse) entlang `JupiterArt.crosses`.
- Kugel mit Radius 5 braucht vier Kupferlampen an der Decke, eine im Scheitel reicht nicht.

## Turm in Lava, Brücke mit Lücke (Vulkanwarte, Teil 13zk)

- **Sprunglücken messen, nicht rechnen:** Spieler im Testclient mit `xdotool` laufen und springen lassen, Position über eine offene RCON-Verbindung alle
  30 ms lesen. Io: mit Anlauf 9,7 Blöcke, im Gehen 4,6. Lücke mindestens 1,5 Blöcke kleiner bauen.
- Hinter jeder Wand steht Lava: Kupfertruhen, Tuff, Kupfer; kein Holz in ihrer Nähe. Licht: Kupferlampen `unaffected` (Stufe 15), oxidierte leuchten nur mit 4.
- Kabel durch mehrere Geschosse frei neben der Leiter im Schacht führen; der Schacht gehört zum dichten Raum (≤ 2.000 Zellen, JUnit-Flutfüllung).
- Kaputte Maschine als Aufgabe: Multiblock mit fehlenden Gehäusen setzen, die Steuerung sagt selbst, wie viele fehlen; die Teile sicher in eine Kiste legen.
- Bewegtes ohne Entity (Kransonde): Zustand aus der Welt lesen (Kette abwärts bis zur Sonde), je Sekunde ein Block; im Pult nur Richtung und Wartezeit speichern.
- Fester Ort neben dem 8-Chunk-Raster: `JupiterArt.fixedChunk` und Anker aufs Ziel; `/locate` nennt dann die Ecke des Raster-Chunks (hier 40 Blöcke daneben).

## Viele Anlagen an festen Plätzen, schwerelos (Eisminen, Teil 13zo)

- **Plätze als Formel** (`RingTerrain.mine`: nächste Mine zu x/z), unabhängig vom Weltseed, wenn auch der Client sie braucht; Struktur-Set mit `spacing` 4, `separation` 3 und `JupiterArt.fixedChunk(…, 4)`. Das Gelände lässt die Bucht frei
  (`sawed`), das Bauwerk setzt seine Natur (Zinne) selbst.
- **Zersägtes/Zerbrochenes** = dieselbe Form, Schnitte verschoben abtasten (`cuts`, `lift`): Bruchflächen passen von selbst zusammen.
- **Vorschau mit dem System-JDK**, bevor Gradle läuft: reine Klassen mit `javac -sourcepath` und einem Stub für `org.jspecify`; Isometrie und Seitenansichten (nächste Zelle je Strahl) zeigen Lücken, die von oben unsichtbar sind.
- Kabelweg mit Lücke: Pfad als Liste rechnen, Stücke entfernen, im JUnit von beiden Enden fluten. Animiertes Blockmodell größer als ein Block (−16…32) mit `.mcmeta`: `ice_saw`.
- Geben Blitze Strom: `CableBlock.push` (fragt langsame Abnehmer mehrfach).

## Station in einer Kluft, Aufzug (Horchposten, Teil 13ze)

- **Kluft ausmessen, dann den Plan darauf legen:** Querschnitt je z und Tiefe mit einem kleinen Java-Programm aus `GanymedeTerrain` ausgeben (die Klasse läuft ohne Minecraft: `javac -sourcepath src/main/java`). Großstruktur aus festem Salz = Plan ohne Seed.
- **Dichtheit im JUnit ab dem Sauerstofferzeuger fluten, nicht ab dem Raum:** Ein Kabel unter dem Erzeuger im Boden ist ein Leck. Akku in den Boden über das Kabelende, Erzeuger daneben.
- **Hängendes:** Querträger von Rand zu Rand, daran senkrechte Ketten; waagrechte Ketten (`AXIS`) für Drähte zwischen Masten gleicher Höhe und für Halteseile ins Eis (`canBeReplaced` prüfen, dann enden sie am Eis). Schräge Gitterseile wirken ausgefranst.
- **Aufzug:** `WinchCage`: Entity mit flachem Kasten (nur der Boden, `canBeCollidedWith`), Mitfahrer als stehende Passagiere, Tasten am Server über `ServerPlayer.getLastClientInput()`, `updateInterval(1)`; Seil = Bone mit `setScaleY`. Eigene Hinweiszeile erst nach 2,5 s senden, sonst überdeckt sie Vanillas „Absteigen“-Zeile.
- Entity neben einem Block „genau einmal“ halten: Block prüft je Sekunde, aber erst wenn `ServerLevel.areEntitiesLoaded` (Entities laden nach dem Chunk), und entfernt überzählige.
- Isometrie-Vorschau mit Gelände (Java2D, je `Kind` eine Farbe, aufgeschnitten) hat drei Client-Runden gespart.

## Hafen am Meer, Dinge die sich selbst versorgen, Licht über weite Strecken (Titan, Teil 13zs)

- **Bauplatz ins Gelände schneiden** (`TitanTerrain.harbour`): abgerundetes Rechteck über `hypot(max(0, …), max(0, …)) − r` plus grobes Rauschen; gerade Kante nur dort, wo eine Kaimauer steht. Mit dem Kartenprogramm (Java2D aus `TitanTerrain`, ohne
  Minecraft) ansehen, dann erst den Plan darauf legen. JUnit prüft Ebene und Seegrund für mehrere Seeds.
- **Bekannte Form umgedreht** (Boot kieloben): Superellipse `|v/w|^2,5 + (h/t)^2,5 ≤ 1`, Schale = außen minus 1,12 dünner; Bug über `slim`. Farbstreifen (hell, rote Wasserlinie, dunkelrot) machen es lesbar; dieselbe Funktion mit `h = 5 − y` gibt das aufrechte Boot.
- **Wendeltreppe:** halbe Stufen aus dem Winkel um die Spindel (`half`, 16 je Umlauf = 8 Blöcke hoch), der Boden oben nur über den letzten Stufen offen. JUnit läuft den Weg zu Fuß ab (`walk`), das fand zwei Fehler.
- **Selbstlaufende Anlage:** ein unzerstörbares Pult, das den Plan kennt, bedient echte Maschinen über ihre Capabilities (`HarbourConsoleBlock`): Nutzer startet den Generator, die Pumpe hält ihn am Laufen; große Verbraucher erst ab einem Vorrat.
- **Weithin sichtbares** (Leuchtfeuer): Zustand als `SavedData`, ein Bit per Payload an alle in der Dimension; Bild maßstäblich an die Kamera holen (`p × k`), eigene additive Pipeline **ohne** Nebel (`SystemRenderer.GLOW`, `ShieldFx` nebelt) und
  `getSubmitNodeCollector().order(1)`, sonst wechselt die Reihenfolge zwischen Render-Typen von Start zu Start.
- Testwelt: Tankinhalt per `data merge` nie mit `stacks:[]` leeren (Absturz), sondern `stacks:[{}]`. `tp … facing` und F5: vorher sicherstellen, dass die Ich-Ansicht an ist, sonst schaut man rückwärts.

## Gewachsenes statt Gebautes (Gerippe, Teil 13zv)

- Nutzerwunsch dazu (25.12.2026): „Was creepies“. Unheimlich wirkt, was einen ansieht (Schädel genau in der Blickachse des Raums, Pfeifen links und rechts davon), was zu groß ist, und was fehlt (kein Licht, keine Antwort).
- **Knochen als Kurven mit Radius** (`SkeletonLayout.bone`: Punkte u, y, w, r; Catmull-Rom, Kapsel je Stück) einmal in ein statisches Feld rechnen; Faserrichtung des Knochenblocks = Hauptrichtung des Stücks. Statische Tabellen **vor** dem `static`-Block anlegen.
- **Vorschau in 3 s:** Gitter als Bytes ausgeben, mit numpy ein DDA-Strahl je Pixel (außen schräg, innen mit Perspektive aus Augenhöhe). So wurde der Blick auf den Schädel eingestellt, bevor ein Client lief.
- Boden zum Kämpfen: Rand zwei Blöcke hoch ziehen, JUnit läuft alle erreichbaren Felder ab und prüft, dass keins an einen Absturz grenzt.
- Vanillas `pale_hanging_moss` (`TIP` am Ende) macht aus jedem Gerüst etwas Altes.

## Bauwerk auf unebenem Boden, Teile die sich öffnen (Diamantfänger, Teil 13zz2)

- Neue Arten von `JupiterBuild` können auch stehen: `site()` sucht im Umkreis von 24 Blöcken die ebenste Stelle aus der Geländerechnung; der Plan schneidet eine Mulde (`off`), füllt nach unten auf und dreht sich über Bits im Seed zum Ziel.
- **Vorschau:** `tools/plan_preview.py` (ein Strahl je Pixel, außen schräg oder innen mit Kamera, wenige Sekunden je Bild). Plan mit einem Java-Programm als Bytes ausgeben, Rezept im Kopf der Datei.
- **Bewegliche Großteile** (Kelche): Form als Funktion der Stufe, Pult tauscht je Sekunde nur die Zellen, die sich ändern (`CatcherLayout.turn`); JUnit prüft, dass Schritt für Schritt und auf einmal dasselbe ergeben.
- Lampen: 15 an der Decke ergeben 5 Blöcke tiefer nur 7–10, das wirkt im Stockdunkeln trüb. Auf Augenhöhe in Wände und Möbel setzen.
- Pult ohne Generator: `StationConsoleBlock.feed` (je Sekunde, auch ohne Strom).

## Station im Eisberg, Schiff als Bauwerk (Neptun, Teil 13zz8)

- **Fester Platz in zufälligem Gelände:** nicht das Gelände zurechtschneiden, sondern den Körper mit vielen Seeds durchrechnen (kleines Java-Programm) und den passenden fest eintragen (`NeptuneIce.STATION`, Seed 1688: flaches Dach, keine Spitze im Landeplatz); Nachbarn im Umkreis weglassen.
- **Trockener Raum in einer Umgebung mit eigenen Regeln** (Meer ohne Gewicht): eine Funktion `dry(x, y, z)` im Plan; Schwerelosigkeit, Spawner, Partikel und Ziele der Mobs fragen alle sie.
- **Räume dicht:** alles, was in Eis geschnitten ist, bekommt einen Mantel aus Eis (der Berg ist nicht überall dick genug). Im Spiel an jedem Sauerstofferzeuger `sealed` lesen.
- **Schiff als Bauwerk** (`ship/GhostShip`, `GhostShipLayout`): Plan direkt in einen Werftplatz schreiben, `Shipyard.scrap` räumt ihn weg. Ballast (`trim`) aus dem Plan rechnen, bis Schwerpunkt und Schubmitte übereinander liegen; JUnit prüft das, der GameTest lässt es 100 Ticks frei hängen. Schub/Gewicht mindestens 1,5, sonst steigt es kaum. Solange niemand das Steuer nimmt: `held` und `drift`.
- **JUnit-Klassen in Sekunden statt über Gradle:** `tools/junit_quick.sh <Klasse> …` (3 s; Pläne brauchen kein Minecraft). Am Ende trotzdem `./gradlew :test`.
- **Bauwerk ohne Spiel ansehen:** `tools/VoxelView.java` zeichnet den Plan aus beliebigen Blickwinkeln mit Licht und Nebel (3 s statt 2 min Client). Damit Umriss, Säulen und Licht fertig machen, erst dann in den Client (13zz10: Halle beim ersten Blick im Spiel fertig).
- **Halle im Berg:** Startwert suchen, dessen Berg sie ganz umschließt und am Tor eine senkrechte Wand hat (Schleife über 40.000 Startwerte, 2 s). Licht, das sich ändern soll: `minecraft:light` im Plan, im Spiel die Stufe setzen (`SeaGod.lights`).
- Zuschauer zählen bei „jemand ist in der Nähe“ meist nicht: am Testserver mit Kreativmodus hinfliegen.

## Station auf Stelzen, Schiff im Eis (Winterlager, Teil 13zz14)

- **Echtes Vorbild suchen** (Halley VI): Silhouette, Farbe und Grund für die Stelzen waren damit geschenkt; der erste Blick im `VoxelView` saß.
- **Runder Raum dicht:** Innenraum höchstens so weit wie die nächste Lage darüber (`min(r(y) − Wand, r(y+1) − 0,4)`), sonst hat die Kuppel Löcher. Zwei Schalen: außen Farbe, innen weiß, sonst ist es innen düster.
- **Schiff als Teil eines Bauwerks:** echtes Schiff `held` mit gekippter `Pose` ins Gelände setzen (`ship/CampShip`), Bauen über `GhostShip.raise`. Vor dem Loslassen prüfen, dass nach dem Aufrichten kein Weltblock in ihm steckt (ein Lampenpfosten hielt es fest). Schwerpunkt mit den Massen aus `ShipPhysics` rechnen.
- GameTests mit vielen Chunks: hohe Zeitgrenze (20.000 Ticks), der leere Testserver rast den Chunks davon.
- GameTests räumen Schiffe selbst weg (`RamTest.scrap`): Fabric benutzt die Testwelt weiter, ein stehen gebliebener Garten ließ beim nächsten Lauf `ring_ram` durchfallen. Verdächtige Ausfälle allein und nach Löschen von `fabric/run/gametest/world` wiederholen.
