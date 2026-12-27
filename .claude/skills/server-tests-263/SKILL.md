---
name: server-tests-263
description: "Verhalten ohne Spieler am Testserver prüfen: RCON (tools/rcon.py), forceloaded Chunks, Block-Entity-Daten, FakePlayer, GameTests, Release-Jar."
---

# Verhalten ohne Spieler prüfen (26.3)

Server: `./gradlew :runServer`. `run/server/server.properties` (nicht in Git) braucht:
```
enable-rcon=true
rcon.password=dev
rcon.port=25575
online-mode=false
white-list=false
pause-when-empty-seconds=-1
```
und `run/server/eula.txt` mit `eula=true`. Befehle: `python3 tools/rcon.py '<befehl>' ['<befehl>' …]`, beenden mit
`python3 tools/rcon.py stop`. Fertig, wenn im Log `Done (` steht. Log nicht selbst lesen:
`grep -E "ERROR|Exception" run/server/logs/latest.log | head` oder Subagent `log-reader`.

Server im Hintergrund starten (`run_in_background`), dann warten bis `Done (` – kein `sleep` im Vordergrund.

## Ticken ohne Spieler

- Block-Entities, Entities und Zufallsticks laufen nur in geladenen Chunks: zuerst `forceload add <x1> <z1> <x2> <z2>`.
  Geplante Ticks (Wasser fließt, Verstärker, Sand) laufen in nur per `forceload` geladenen Chunks ohne Spieler **nicht**
  (`inBlockTickingRange`); dafür GameTests oder einen Bereich mit eigenem tickendem Ticket (Werft) nehmen.
- Aufbauten per `setblock`/`fill`, Schiffe und mehrteilige Aufbauten am besten aus einer Struktur-Datei (`place template spacers:<id> x y z`,
  Dateien unter `data/spacers/structure`).
- Zustand lesen: `data get block x y z` (Energie, Treibstofftank, Fortschritt), `data get entity @e[type=…,limit=1]`.
- **Geplante Ticks überleben den Neustart:** Wird ein Chunk gespeichert, während `scheduleTick` läuft, und danach nicht mehr geändert, feuert der Tick bei jedem Serverstart wieder. Im `tick` des Blocks `level.blockEntityChanged(pos)` aufrufen (`SeaSpeakerBlock`).
- Zeit vorspulen: `tick sprint <ticks>` (läuft so schnell wie möglich), `tick freeze`/`tick step <n>` für genaue Schritte.
  `tick sprint` kehrt sofort zurück: Befehle in derselben RCON-Sitzung danach sehen noch den alten Stand – erst in
  einem zweiten `rcon.py`-Aufruf lesen (oder `tick step`).
- Spawn-Chunks bleiben in 26.3 ohne Spieler nicht geladen: auch für Befehle am Ursprung erst `forceload add 0 0`.
- `fill … hollow` leert das Innere (Luft)! Für eine Hülle um etwas Vorhandenes `fill … outline`.
- Schaden ohne Spieler: `/damage <ziel> <n> <typ> by <angreifer>`.
- Explosionen/Abstürze: in einer frischen Testwelt weit weg vom Spawn; vorher `save-all`, danach Blöcke zählen
  (`execute if blocks …` oder `fill … replace` mit Rückgabezahl).

## Rezepte über einen Crafter

```
setblock 0 64 0 minecraft:crafter[orientation=up_east]
data merge block 0 64 0 {Items:[{Slot:0b,id:"…",count:1},…]}   # Slots 0–8 zeilenweise
setblock 0 63 0 minecraft:redstone_block                         # Puls → Ergebnis fällt oben heraus
data get entity @e[type=item,sort=nearest,limit=1,x=0,y=65,z=0] Item
```
Vor jedem Test `kill @e[type=item]`. Maschinen-Rezepte: Eingang per `data merge block` füllen, ticken, Ausgang lesen.

## Temporärer Testbefehl mit FakePlayer

Für Rechtsklick, Menüs, Rechte (Schiffsbesitzer/Teams): einen Befehl (`RegisterCommandsEvent`) mit
`FakePlayerFactory.get(level, profile)` anlegen und **nie committen** (vor dem Commit `git diff` prüfen).
- Der FakePlayer tickt nicht: Item-Logik direkt aufrufen (`item.use`, `useOn`), Attribute ggf. von Hand setzen.
- Ein FakePlayer öffnet keine Menüs (`openMenu` liefert leer): Menü selbst erzeugen und `clickMenuButton(player, id)`.
- Zufallsverteilungen mit 10.000 Wiederholungen im Befehl auszählen und mit dem erwarteten Wert vergleichen.

## GameTests

- In SpaceRS (26.3) sind GameTests datengetrieben und ohne Strukturdatei: Funktion in einem
  `Registrar<Consumer<GameTestHelper>>` auf `Registries.TEST_FUNCTION`, Test in `instances(env, out)`
  (`out.accept(id, new FunctionGameTestInstance(key,
  new TestData<>(env, Identifier.withDefaultNamespace("empty"), maxTicks, setupTicks, required)))`). Vorlage `de.spacers.MothTests`.
  `helper.makeMockPlayer(GameType)` startet bei 0/0/0 **außerhalb** des geladenen Bereichs: dort entstehen keine Item-Entities;
  erst `player.setPos(helper.absoluteVec(…))`. Entity speichern/laden: `TagValueOutput.createWithContext(ProblemReporter.DISCARDING,
  level.registryAccess())`, `entity.saveWithoutId(out)`, `copy.load(TagValueInput.create(…, out.buildResult()))`.
- Der GameTest-Server hat **keine eigenen Dimensionen** (`getLevel(…)` ist null): die Dimension an der Aufrufstelle abfragen und die Logik
  direkt testen (Vorlage `ship/RamTest`).
- Ohne Spieler in der Nähe laufen Zufalls-Wanderziele der Mobs nicht (`noActionTime`): ein Mob „steht still“, obwohl er
  tickt. Ziele mit eigener Steuerung (Lichtsuche des Falters) laufen trotzdem.

```
./gradlew :runGameTestServer                                   # alle Tests; Bericht run/gametest/report.xml
./gradlew :runGameTestServer -Ptests='spacers:shiptests.*'     # Auswahl, Platzhalter; einzelne Tests in Sekunden
L=<scratchpad>/gt.log; … > $L 2>&1; grep -E "GAME TESTS COMPLETE|required tests failed" $L
grep -A60 "required tests failed" $L | grep "   - " | sed 's/.*   - spacers://'   # Liste der Fehlschläge
```
Monitor-Filter: nicht auf `GameTestServer` (Fortschrittsbalken jede Sekunde) – nur
`GAME TESTS COMPLETE|required tests|crashed|Crash report saved`.

- **Statische Felder mit `ItemStack`** in Testklassen scheitern beim Registrieren („Components not bound yet“): Klassen
  ohne Initialisierung laden (`Class.forName(n, false, cl)`) oder die Stapel erst im Test bauen.
- **Koordinaten**: in 26.3 relativ zur Vorlage selbst; ältere Versionen rechneten eine Ebene darunter (Tutorials
  beachten). Eine Boden-Vorlage entsprechend anheben.
- **Schiffe und Mobs, die weiter als ein paar Blöcke laufen** (Schiffe schon, wenn sie über eine Chunk-Grenze ragen; die Testlage ist zufällig): Chunks der Testfläche mit `setChunkForced` laden und auf `isPositionEntityTicking` an den Ecken warten, sonst bleiben sie
  am Chunkrand stehen (`ServerTests.arena`, `cinderHoop`).
- **Fehlschläge einzeln gegenprüfen**: einzeln grün, im vollen Lauf rot = Nachbarn/Reihenfolge (eine Welt für alle).
- Ein fehlschlagender Test zeigt oft einen echten Fehler im Hauptcode (Optional-/ResourceKey-Vergleiche, nie laufende
  `onRemove`-Teile, verlorene Item-Komponenten). Vor dem Anpassen eines Tests erst den Hauptcode prüfen; Anpassungen
  nur an der Form, nie an der Erwartung.

## Stolperfallen

- **Spawns zählen: erst die Weltgrenze prüfen** (`execute in <dim> run worldborder get`). Kleine Körper haben eine
  kleine Grenze (Phobos 4.000 breit, ±2.000); außerhalb spawnt nichts, am Rand nur innen – sieht aus wie „Spawnen
  kaputt“. Zählen mit `execute as Dev at Dev if entity @e[type=…,distance=..128]` (kein Treffer = leere Antwort);
  `@e` ohne `distance` sucht trotz `execute in` in allen Dimensionen.
- **Natürliches Spawnen braucht einen Spieler** in der Nähe (Chunks mit `forceload` reichen nicht, `tick sprint` ohne
  Spieler spawnt nichts): Testclient beitreten (Skill `headless-client`), `gamemode creative`, in die Dimension `tp`en
  und ~8.000 Ticks `tick sprint` (Friedliche versuchen es nur alle 400 Ticks). `execute in <dim> run time set …` stellt die
  Uhr der Dimension (bei uns die Oberwelt-Uhr). Paarung prüfen: zwei Tiere mit `{InLove:600}` nebeneinander beschwören.
- **Monster spawnen nach `gamerule spawn_mobs true` nicht**, wenn der Server mit `spawn_mobs false` gestartet ist:
  Vanilla 26.3 merkt sich „Monster erlaubt“ nur beim Start, bei `difficulty` (nur bei echtem Wechsel) und bei Änderung
  von `spawn_monsters` (`MinecraftServer.updateMobSpawningFlags`). Immer zusammen setzen:
  `gamerule spawn_mobs true`, `gamerule spawn_monsters false`, `gamerule spawn_monsters true`, dann `tick sprint`.
  Kreativ-Spieler zählen für den Spawner (`getNearestPlayer(…, filterOutCreative=false)`). (Venus, Teil 13o.)
- Mobs, die **in Lava/Wasser spawnen**, brauchen `checkSpawnObstruction` überschrieben (nur `isUnobstructed`, wie der
  Strider); Vanillas Version verbietet jede Flüssigkeit im Körper.

- `data merge entity … {Health:…}` ist ein Laden: Es ruft `readAdditionalSaveData`. Was dort synchronisierte Daten
  setzt, umgeht die Logik des Tick (z. B. Boss-Phase ohne `enterPhase`). Beim Laden auf den Ausgangswert setzen und den
  Tick den Wechsel machen lassen. Bosse prüfen: Leben setzen → Phase wechselt; `damage @e[…] N minecraft:player_attack by Dev`.
- **Schiff per RCON fliegen** (z. B. Gasschöpfer, Teil 13v): bauen unter der Bauhöhe (Jupiter: über y 320 „out of this
  world“), `spacers ship assemble`, dann `hold`, `move <id> x y z`, `drift <id> 0.5 0 0`. Ohne Spieler bleibt das Schiff am
  ersten nicht geladenen Chunk stehen (behält aber die Drift): vorher die Strecke laden (`forceload add 0 0 400 15`).
  Blöcke des Schiffs liegen in der Werft: Anker aus `ship list`, Nachbarn relativ dazu (`data get block <werft-pos>`).
- Blockzustand per RCON: `execute in <dim> if block x y z <id>[prop=wert]` → „Test passed/failed“.

- Vor `runServer` mit `pgrep -af "net.neoforged"` prüfen, ob noch ein Server (z. B. eines abgebrochenen Agents) läuft;
  beenden mit `python3 tools/rcon.py stop`. `./gradlew --stop` beendet laufende Server und Clients mit.
- Neue Welt: `rm -rf run/server/world` (nur bei gestopptem Server).
- `loot spawn … mine` prüft `requiresCorrectToolForDrops` nicht.
- Der Crafter wirft Rest-Items als eigene Item-Entities aus: `execute as @e[type=item] run data get entity @s Item`.
- Rezepte mit `c:`-Tags, die evtl. niemand füllt, brauchen eine `neoforge:not`/`tag_empty`-Bedingung, sonst bricht
  das Laden der Registries den Start ab.
- Nicht registrierte Netzwerk-Pakete fallen am Server ohne Spieler nicht auf – im Client prüfen.

## Release-Jars in frischer Installation (vor Releases, nach Loader-Updates)

`runServer` und `runClient` laden die Klassenordner, nicht das Jar. Server und Client wie bei Spielern, je Loader rund 30 s:

```bash
CI=true ./gradlew build
python3 tools/fresh_install.py neoforge <scratchpad>/neoforge     # ebenso fabric; weitere Mod-Jars dahinter kommen auf beide Seiten
<scratchpad>/neoforge/server/start.sh
```

Ports und RCON sind die von `tools/duo.py` (NeoForge 25565/25575, Fabric 25566/25576), Client-Start im Skill `headless-client`.
Mod-Liste: `grep spacers logs/latest.log`. Der Ordner muss neu sein; Mods später in `server/mods` und `client/mods` legen geht auch.
Die Whitelist ist in 26.3 von Haus aus an, das Skript schaltet sie ab.

Neueste NeoForge-Version: `curl -s https://maven.neoforged.net/releases/net/neoforged/neoforge/maven-metadata.xml |
grep -o '<version>26\.3[^<]*' | sort -V | tail -1` (`<latest>` zeigt einen 1.21-Zweig, nicht 26.3).
- Selektoren mit `x=…,y=…,z=…` suchen nur in der Dimension des Ausführenden: für andere Dimensionen
  `execute in <dim> run …` davor, sonst „No entity was found“. Zwei `/damage` hintereinander: der zweite trifft in
  die Unverwundbarkeitszeit (10 Ticks) und meldet „invulnerable“ – zwischen Treffern ≥ 1 s warten.
- Angreifer für `/damage … by` im Vakuum: Rüstungsständer (ersticken nicht, anders als Schweine).
- Server neu starten: `python3 tools/rcon.py stop`, warten bis kein Prozess mit `modFolders` läuft, dann `runServer` neu
  (`run_in_background`). Nie `pkill -f 'gradlew :runServer'` in demselben Befehl, der den Server startet: das Muster trifft
  die eigene Shell. Der Testclient (quickPlay) verbindet sich nicht neu, also auch ihn neu starten.
- Vorübergehende Log-Zeilen immer als eigene Zeile mit `// DEBUG` einfügen, nie um vorhandenen Code wickeln: Beim
  Entfernen per Zeilenfilter geht sonst der Code mit (13p: `addFreshEntity` verschwand mit dem Log).

## Gelernt in 17d

- GameTest-Server hat nur die Oberwelt (`TestData` mit Dimension `spacers:moon` → „Missing level“): Mond/Venus per RCON.
- Aufbauten über die leere Vorlage hinaus: nahe am Ursprung halten (≤ ~16 Blöcke), weiter draußen ticken Block-Entities
  nicht; `TestData`-Langform mit `padding` hält Nachbartests fern. Mock-`ServerPlayer` kann unsere Payloads nicht
  empfangen („may not be sent to the client“) → `FakePlayerFactory.getMinecraft(level)`.
- Inline-Prädikat in 26.3: Schlüssel `type`, z. B. Licht:
  `execute positioned x y z if predicate {type:"minecraft:location_check",predicate:{light:{light:{min:15}}}}`.
- Zählen mit `fill … X replace X` geht nicht (meldet 0, nichts ändert sich): `execute if block` oder ein Zustandspaar
  hin und zurück (Suche per Halbierung, Sauerstofferzeuger `sealed=true/false`).
- Häufigkeit von Strukturen: `locate` auf einem Raster (Schritt ≈ halbe `separation`), eindeutige Fundorte zählen.
- Mit Spieler in der Nähe fließt per `setblock` gesetztes Wasser: Testflächen getrennt halten.

## Leistung messen (17k)

- Tick-Zeit: `python3 tools/rcon.py 'tick query'` (Median P50 vergleichen, vorher/nachher mit gleichen geladenen Chunks;
  `forceload` erhöht die Grundlast). Nach einem Neustart ~15 s warten, die ersten Ticks sind unruhig.
- Wo die Zeit hingeht: JFR am laufenden Server, ohne Neustart:
  `JAVA_TOOL_OPTIONS= jcmd $(pgrep -f devlaunch.Main) JFR.start settings=profile duration=15s filename=<scratchpad>/x.jfr`,
  dann `jfr print --events jdk.ExecutionSample x.jfr` und in Python je Probe des `Server thread` die Frames
  (`re.findall(r'^\s+([\w$.<>]+)\(', ev, re.M)`) zählen: oberster Frame = Eigenzeit, `set(frames)` = inklusive.
- Last bauen: Flöße mit `fill … oak_planks` + `spacers ship assemble`; der Rand muss mit geladen sein (`forceload`),
  sonst wartet ein drehendes/fahrendes Schiff auf die Chunks und steht still. Flachwelt erzeugt Dörfer (Schiffe
  landen darauf).
- Client (llvmpipe): die Bildrate taugt nicht als Maß (bleibt bei ~20); stattdessen die Zeit des eigenen Extract-/Build-
  Codes per vorübergehendem `System.nanoTime()`-Log messen (nie committen).

## Beide Loader prüfen

- `python3 tools/mixin_check.py` nach jeder Mixin-Änderung (Vanilla-Jar kommt aus dem Loom-Cache).
- Beide übersetzen (rund 20 s): `CI=true ./gradlew compileJava --continue > build.log 2>&1; grep -n 'error:' build.log | head`. `build` baut beide Jars.
- **Aufgaben immer mit Doppelpunkt** (`:runServer`, `:fabric:runServer`): `./gradlew runServer` startet beide Loader zugleich.
- Bilder beider Clients nebeneinander: `tools/duo.py`, Ablauf im Skill `headless-client`.
- Server: nach „Done“ im Log auf `FAILED during APPLY|was not applied|Couldn't parse` suchen.
- Mixins des Moduls: `python3 tools/mixin_check.py <vanilla.jar> fabric/src/main/java/de/spacers/fabric/mixin` (Jar unter `~/.gradle/caches/fabric-loom/minecraftMaven`).
- GameTests beider Loader zugleich (rund 45 s): `CI=true ./gradlew :runGameTestServer :fabric:runGametest --parallel --continue`, Auswahl `-Ptests=spacers:<name>`.
  Fabric meldet sie in `FabricTests` über `DynamicRegistrySetupCallback` an, dort auch Tests nur für Fabric.
- **Loader vergleichen:** beide Server zugleich (`:runServer :fabric:runServer --parallel`), Ordner `run/server` und `fabric/run/server`, gleicher `level-seed`, verschiedene
  `server-port`/`rcon.port`; dieselben Befehle an beide, mit `tick freeze` und `tick step <n>` lassen sich Werte auf den Tick vergleichen.
