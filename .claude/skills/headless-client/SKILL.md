---
name: headless-client
description: "Testclient (runClient) ohne Bildschirm starten für Screenshots, Client-Pakete, Sodium/Iris/DH. Nur wenn eine Client-Prüfung wirklich nötig ist."
---

# Testclient ohne Bildschirm

Nur wenn der Code die Frage nicht klärt: Start dauert mehrere Minuten, der Software-Renderer (llvmpipe) ist langsam.

## Was nicht geht

- Reines `Xvfb`: NeoForges frühes Fenster und Minecraft (SDL3) scheitern mit „Couldn't find matching GLX visual“
  (Minecraft will einen sRGB-Framebuffer, das Xvfb-GLX von Ubuntu 24.04 hat keinen). Vulkan gibt es nicht.

## Rezept

```bash
apt-get update && apt-get install -y xdotool mesa-utils libgl1-mesa-dri libglx-mesa0 libegl1 libegl-mesa0 imagemagick
Xvfb :99 -screen 0 1280x720x24 +extension GLX +render -noreset &
# frühes Fenster aus (scheitert unter Xvfb); run/ ist nicht in Git
sed -i 's/earlyWindowControl = true/earlyWindowControl = false/' run/client/config/fml.toml
DISPLAY=:99 LIBGL_ALWAYS_SOFTWARE=1 SDL_VIDEO_FORCE_EGL=1 nohup ./gradlew :runClient > <scratchpad>/client.log 2>&1 &
```
- `SDL_VIDEO_FORCE_EGL=1` ist der entscheidende Teil: über EGL liefert Mesa sRGB. Ohne `libegl1` (braucht vorher
  `apt-get update`) kommt `Failed to create backend OpenGL`.
- Ohne vorherigen Start `run/client/config/fml.toml` einfach mit `earlyWindowControl = false` anlegen (FML ergänzt den Rest).
- `run/client/config/fml.toml` gibt es erst nach dem ersten Start: einmal starten, beenden, dann ändern.
- Frisches `run/client`: der Willkommensbildschirm (Sprachausgabe) hält auch `--quickPlayMultiplayer` auf, „Continue“
  bei (638,670) im 1280×720-Bild anklicken.
- Bereit, wenn `Created: ... atlas`-Zeilen im Log stehen und kein `Failed to create backend`. Log nicht ganz lesen.
- Screenshot: `DISPLAY=:99 import -window root <scratchpad>/shot.png`, dann mit Read ansehen.
  Ausschnitt vergrößern: `convert shot.png -crop BxH+X+Y -scale 250% zoom.png`.
- Eingaben: `xdotool` (`mousemove`, `click 1`, `type`, `key`) auf `DISPLAY=:99`.
- Beenden: `pkill -f net.neoforged; pkill Xvfb`. Nur den Client: Java-Prozess mit Arbeitsverzeichnis `run/client`
  killen (`for p in $(pgrep java); do [ "$(readlink /proc/$p/cwd)" = "$PWD/run/client" ] && kill $p; done`).

## NeoForge und Fabric nebeneinander (Fabric F5)

- Zwei Server: `:runServer` (RCON 25575, Port 25565) und `:fabric:runServer` (25576, 25566; Ordner `fabric/run/server`), gleicher `level-seed`. Zwei Bildschirme: `Xvfb :99`, `Xvfb :98`.
- Fabric-Client **ohne `CI`** starten, sonst nimmt Loom einen eigenen Bildschirm, den niemand sonst lesen darf:
  `env -u CI DISPLAY=:98 LIBGL_ALWAYS_SOFTWARE=1 SDL_VIDEO_FORCE_EGL=1 setsid nohup ./gradlew :fabric:runClient --args="--quickPlayMultiplayer localhost:25566 --username Dev --width 1280 --height 720" > <log> 2>&1 < /dev/null &`.
  `--args` geht nur bei Loom, für NeoForge weiter die vorübergehende Zeile in `build.gradle`. `options.txt` nach `fabric/run/client/`.
- Zwei Server und zwei Clients brauchen zusammen rund 10 GB; bis beide im Spiel sind, vergehen etwa 90 s.
- `python3 tools/duo.py szenen.txt <ordner>`: dieselben Befehle, Tasten und Klicks an beide, je Szene ein Bild (links NeoForge). Beispielzeile:
  `titan | 4 | execute in spacers:titan positioned 40 0 40 positioned over motion_blocking run tp Dev ~ ~6 ~ 30 0`. Vorher `gamemode spectator Dev`, dann fällt nichts.
- Große Maschinen baut im Kreativmodus ein Rechtsklick mit `spacers:<maschine>_blueprint`. Trefferzonen und Boxen sehen: `!key F3+b`.

### Mit den Release-Jars statt runServer/runClient (Fabric F6)

`tools/fresh_install.py` (Skill `server-tests-263`) legt je Loader Server und Client an, `options.txt` und `fml.toml` sind schon richtig. Client:
`DISPLAY=:99 LIBGL_ALWAYS_SOFTWARE=1 SDL_VIDEO_FORCE_EGL=1 setsid nohup <ordner>/client/start.sh --quickPlayMultiplayer localhost:25565 > <log> 2>&1 < /dev/null &`
(Fabric `:98`, 25566). Server nach 22 s, beide Clients nach 30 bis 40 s im Spiel; `duo.py` geht unverändert.

- **Nie `!click 1` im Kreativmodus ins Spielbild:** baut den Block im Fadenkreuz ab (Steuerstand weg). Rechtsklick geht ohne: `!down 3 ; !up 3`.
- Testschiff symmetrisch bauen, Schub/Gewicht > 1 (HUD-Zeile T/W), sonst trudelt es. Zwischen `ship assemble` und `hold` mit `tick freeze` anhalten.
- Mitfahren messen: Abstand Spieler–Schiffsmitte (`data get entity Dev Pos` gegen `ship list`) vor und nach Drehung, Grenze, Neu-Login gleich.
- Shader (Iris-Taste K) auf zwei Clients zugleich: unter 1 Bild/s, neue Blöcke erscheinen erst nach über einer Minute. Szene ohne Shader aufbauen, dann K, 45 s warten.
- JEI: Suchfeld behält den Fokus und schluckt `u`/`r`; erst Escape, `e`, dann Maus auf den Slot. Unsere Seite ist der zweite Reiter.

## Im Spiel

- Das Fenster ist 854×480 im 1280×720-Bild (Spielbild bei +213+120). Erster Start: „Continue“ bei etwa 638,567.
- Einzelspieler: Singleplayer (≈637,323) → Game Mode zweimal = Creative → Create New World (≈480,567); ~90 s.
- Befehle: `xdotool key slash; xdotool type --delay 15 "<cmd>"; xdotool key Return`. Ergebnisse als `[CHAT]` im Log.
- Auf einen Block schauen: `tp @s x y z <yaw> <pitch>`, Rechtsklick `xdotool click 3`. Im Spiel dreht
  `xdotool mousemove_relative -- -360 0` die Kamera (gut, wenn der Spieler sitzt und `tp` ihn absetzen würde); vor `tp`
  die Maus in die Mitte stellen (`mousemove 640 360`), sonst dreht der nächste Klick mit.
- **Rechtsklick kommt erst nach einem vorangegangenen `click 1` an** (Fokus). Im Kreativmodus baut `click 1` den Block
  im Fadenkreuz ab: stattdessen `key Escape`, dann „Back to Game“ (≈638,275) anklicken.
- Szene stabil halten: `gamerule doDaylightCycle false`, `time set noon`; Mobs mit `{NoAI:1b,NoGravity:1b}`.
- Ziehen in einer GUI: `mousedown 1`, mehrere `mousemove`, `mouseup 1`.
- Ein vorübergehendes `LOGGER.info` im Screen-Code zeigt, was ankommt (nie committen).

## Dem Testserver beitreten (Szene per RCON bauen)

- Server starten (Skill `server-tests-263`, `online-mode=false`), `rcon whitelist off` **vor** dem Client (sonst „not white-listed“
  und der Client verbindet sich nicht neu).
- In `build.gradle` beim `client`-Run vorübergehend
  `programArguments.addAll('--quickPlayMultiplayer', 'localhost', '--username', 'Dev')`, nach dem Test
  `git checkout build.gradle`.
- Größeres Fenster und lesbare GUIs: zusätzlich `'--width', '1280', '--height', '720'` (füllt das Xvfb-Bild, Screenshot
  ohne Zuschnitt). In `run/client/options.txt` (nach dem ersten Start, Client beendet): `guiScale:2` (bei 3 sind große
  GUIs wie die Schiffskonsole höher als 720 px), `tutorialStep:none` (sonst verdeckt der Bewegungs-Toast die rechte Seite).
  `xdotool windowsize` im laufenden Spiel hilft nicht (Bild wird nicht neu skaliert). Fenster mit
  `xdotool windowmove $(xdotool search --name Minecraft | head -1) 0 0` nach oben links.
- Gamerules heißen in 26.3 anders: `advance_time`, `spawn_mobs`, `advance_weather` (nicht `doDaylightCycle` …).
- Schweben ohne Fliegen: Barriere unter den Spieler (`fill … minecraft:barrier replace air`), dann `tp`. Nicht
  `levitation` (steigt endlos).
- Blick und Reichweite: Rechtsklick trifft nur bis ~5 Blöcke; bei mehrteiligen Geräten öffnet nur der **Controller**
  (z. B. `spacers:ship_controller`) die GUI, Hüllenblöcke geben `PASS`. Controller finden: `data get block x y z id` in
  einer kleinen Schleife über die Umgebung.
- Eine offene GUI fängt Tasten: Zifferntasten tauschen Slots, Tippen landet im JEI-Suchfeld. Vor `tp`/Rechtsklick
  `key Escape` – aber ein Escape zu viel öffnet das Spielmenü („Back to Game“ ≈ 640,215 bei 1280×720/Skala 2).
- Szene per RCON bauen, Spieler mit `tp Dev x y z <yaw> <pitch>` ausrichten. Animierte Dinge (GeckoLib, Triebwerksflamme, Schiffsbewegung)
  mit einer Bildserie statt einem Einzelbild prüfen.
- Bei schwarzem Bild: `run/client/crash-reports/` ansehen (Subagent `log-reader`); ein Absturz in einem Bildschirm beendet den Client.

## Erprobte Szenarien

- RCON: `execute if block …` liefert keine Ausgabe; Blöcke suchen mit `data get block x y z id` (letzte Zeile der
  Antwort ist leer: `tail -2`). Befehle, die einen Spieler brauchen: `execute as Dev at Dev run <befehl>`.
- **Schiff in Bewegung**: Schiff per RCON aus Blöcken bauen (Controller `spacers:ship_controller`, Triebwerke),
  Spieler daneben mit `tp Dev x y z <yaw> <pitch>` ausrichten, Schub auslösen und eine Bildserie aufnehmen
  (alle ~0,5 s `import`), statt eines Einzelbilds.
- **Items mit Komponenten**: `item replace entity Dev hotbar.2 with spacers:<item>[<komponente>=<wert>]`; Items mit
  Ladung (Akku, Sauerstoffflasche) müssen *gefüllt* sein, sonst bleibt die Anzeige leer. Rechtsklick (Himmel ansehen,
  vorher `click 1`) löst die Item-Aktion aus.
- **Aufbauten per Rechtsklick**: der erste Rechtsklick auf freien Boden baut sofort; ein zweiter meldet ggf. „in the way“
  (das eigene Bauwerk). Wo der Controller liegt: `data get block … id` rund um die Klickstelle.
- **Rechte**: `data merge block <controller> {owner:[I;1,2,3,4]}` + `deop Dev` testet die Nutzungsrechte; danach
  `op Dev` nicht vergessen.
- Item-Modelle mit Zustand (Anzeigen, Zeiger): Hotbar-Feld ausschneiden (`-crop 60x40+455+675 -scale 400%`) bei
  mehreren `tp … <yaw>`-Richtungen und nebeneinander legen (`convert a.png b.png +append`).

- **Kämpfen per Befehl** (Bosse, Mobs): Ziel-Mobs, die sich bewegen, sind mit `tp … facing entity` + `click 1` kaum zu
  treffen (die Blickrichtung rechnet nicht von den Augen). Besser: festen Blick `tp Dev x y z <yaw> <pitch>` auf ein
  großes, ruhiges Ziel; Treffer auf kleine Ziele mit `damage <ziel> <n> minecraft:player_attack by Dev` (echter
  Spieler als Angreifer). Geschosse mit Blindheit machen Screenshots schwarz: für Bilder kurz `gamemode creative`.

- **Schiff über Dimensionen** (Navigationscomputer, HUD im Systemraum): Testschiff frisch neben dem Spieler bauen
  (`fill` Deck, `setblock` Cockpit/Gerät, `spacers ship assemble`, sofort `spacers ship hold <id>`), auf das Deck `tp`,
  Cockpit anklicken, dann `spacers ship move <id> x 1010 z` (über der Weltraumgrenze → Systemraum, Pilot kommt mit).
  `tp` auf ein Schiff, das per `move` weit gesprungen ist, lässt den Spieler oft durchfallen. Ein `move` *über* eine
  Grenze im selben Tick nimmt Spieler nicht mit. **Wiedereintritt ohne Hitzeschild verbrennt Blöcke** (Cockpit weg →
  Pilot fällt, Navigationscomputer weg → kein Ziel): kein Fehler, Teil 11b. Ship-Positionen im Systemraum mit
  `execute in spacers:system run spacers ship list`; Bahnpositionen aus `celestial_body/*.json` und `time query gametime`
  nachrechnen (`SphereMap.orbit`).

- **Hitzeschild-Plasma ohne Testcode** (Fabric F6, einfachster Weg): Schiff mit Schild (Strom per `data merge block <werft-pos> {energy:{energy:100000}}`), Pilot im Sitz,
  mit `drift` über die Grenze ins All, auf Abstand 2.230 zur Erdmitte setzen, `drift` −1 zur Erde. Nach dem Wechsel `tick rate 4`, nach 6 s `tick freeze`: Das Plasma
  bleibt stehen, der Spieler kann als Zuschauer herumfliegen (Bild aus 13 Blöcken).
- Ein Schiff im All nie zwischen zwei Aufrufen treiben lassen: Es fällt in die Atmosphäre und verbrennt. Länger prüfen immer über der Oberwelt mit `hold`.
- **Effekte beim Wiedereintritt ansehen**, älterer Weg: den echten Flug mit Spieler an Bord vermeiden (Spieler
  bleibt bei schneller Drift zurück, landet im Systemraum, stirbt). Besser einen **temporären** Befehl in
  `ShipCommands`, der `ShipyardData.get(level).reentry.put(plot, Reentry.TICKS)` setzt (nie committen), Schiff in der
  Overworld bauen, `hold`, Drift ≥ 0,11 Blöcke/Tick (darunter gilt „nach unten“), Spieler auf Barrieren daneben.
  `tp` per RCON bleibt in der Dimension des Spielers: `execute in minecraft:overworld run tp Dev …`; nach dem Tod
  „Respawn“ bei (644, 346) im 1280×720-Bild.
- Client neu starten, während der Server läuft: `setsid nohup ./gradlew :runClient …` (sonst beendet das Stoppen der
  aufrufenden Shell den Client mit).

- **Himmelskörper im Systemraum ansehen** (Teil 17j): Bahnpositionen aus `celestial_body/*.json` und `time query gametime`
  nachrechnen (`SphereMap.orbit`, Eltern rekursiv), Spieler als Zuschauer `execute in spacers:system run tp Dev <pos>
  facing <körper>`; Phobos wandert ≈ 0,3–0,5 Blöcke/Tick, also gleich nach dem `tp` aufnehmen. `tick freeze` hilft
  nicht (der Client rechnet die Bahnen weiter). Im Systemraum werden nur **Schiffe** übertragen (Block-Displays u. a.
  erscheinen nicht). Ein Schiff innerhalb der `atmosphere`-Kugel eines Körpers wechselt in dessen Dimension – auch per
  `spacers ship move`; zurück mit `execute in <dim> run spacers ship move <id> x <über space_boundary> z`. Den Zuschauer
  betrifft das nicht. Verdeckung prüfen: Schiff seitlich der Bahn (> atmosphere), Kamera auf der anderen Seite knapp
  außerhalb von `radius`, Server `view-distance=16` und `renderDistance:16` (Schiffe ≈ 250 Blöcke weg fehlen sonst).

- **Eine Stelle der Oberfläche im Systemraum treffen** (Teil 13w): Richtung = `toSphere(x, z)` um +spin gedreht
  (x' = x·cos s − z·sin s, z' = x·sin s + z·cos s, s = 2π·t/24.000 für Planeten), dazu der Mittelpunkt aus der Bahn;
  ein Schiff dort mit Abstand < `atmosphere` per `spacers ship move` kommt bei x/z an (± 6 Blöcke je Tick Verzug bei
  Jupiter). Der Systemraum endet erst bei y −10.000 (`EntityMixin`): für den Südpol
  einfach unter den Körper `tp`en (y −4.300 bei Jupiter) und `facing` nach oben.
- **Himmel auf Oberflächen** (Teil 17j2): `tp Dev x y z` per RCON landet in der Overworld (Quelle der Konsole), immer
  `execute in <dim> run tp …`. Auf den Boden: erst `tp` auf y 100 (Chunks laden, ~10 s), dann `execute in <dim> positioned x 0 z
  positioned over motion_blocking run tp Dev ~ ~3 ~ <yaw> <pitch>` (in ungeladenen Chunks landet man im Leeren). Helligkeit
  vergleichen: `convert shot.png -crop 1280x300+0+420 -colorspace gray -format '%[fx:mean]' info:`. Bahnstand (Finsternis,
  Phase) hängt an `gameTime`, nicht an `time set`: mit `tick sprint <n>` hinspulen (≈ 5.000 Ticks/s). Übergangseffekte (1,5 s)
  mit einer Bildserie im Hintergrund (`import` alle 0,25 s) während `spacers ship drift <id> 0 1 0` von y 980 aufnehmen.

## Zweiter Client (Mehrspieler-Prüfung)

- Mit den Release-Jars (`tools/fresh_install.py`): neuen Ordner `client2` anlegen, `assets`, `libraries`, `versions`, `mods` mit `cp -al` hinein, `start.sh` und
  `options.txt` kopieren, in `start.sh` Pfad und `--username Dev2` ändern, eigener Bildschirm (`Xvfb :97`). Ein Loader, ein Server und zwei Clients zugleich passen gut.
- Fahren zwei Spieler auf einem Fahrzeug, zeigt `data get entity … RootVehicle` nichts (Vanilla speichert es nur bei genau einem).
- `./gradlew :runClient` läuft nur einmal. Zweiten Client direkt starten: Kommandozeile des ersten aus
  `/proc/<pid>/cmdline` (`tr '\0' '\n'`) übernehmen, darin `@build/moddev/clientRunProgramArgs.txt` durch eine Kopie
  mit anderem `--username` ersetzen, Arbeitsverzeichnis `run/client2` (mit `options.txt`, `config/fml.toml`), dann
  `mapfile -t A < cmd.txt; (cd run/client2 && DISPLAY=:99 … nohup "${A[@]}" &)`. 15 GB/4 Kerne reichen für zwei.
- Beide Fenster liegen auf `:99` übereinander; `import -window <id>` eines verdeckten Fensters ist schwarz. Wechseln:
  `xdotool windowraise $W; xdotool windowfocus $W`, dann `import -window root`. Fenster-IDs: `xdotool search --pid`.
- Das Fenster ohne Fokus geht ins Pausenmenü: nach dem Wechsel „Back to Game“ (640,215) klicken oder `key Escape`.
  **Die Maus danach bewegen dreht die Kamera**: Blick erst danach per `tp` setzen, dann ohne Mausbewegung klicken.


## Kompatibilität prüfen (Sodium, Iris, Distant Horizons; Teil 15a)

- Jars für 26.3 über die Modrinth-API finden: `curl -s "https://api.modrinth.com/v2/project/<sodium|iris|distanthorizons>/version?loaders=%5B%22neoforge%22%5D&game_versions=%5B%2226.3%22%5D"`
  (`files[0].url`; für Fabric `fabric` statt `neoforge`; JEI braucht dazu `mezz_config`, Projekt `7tEfOcA7`), nach `run/client/mods/` (DH auch nach `run/server/mods/`: erzeugt dann LODs am Server, prüft
  unsere Dichtefunktionen in fremden Threads). `runClient`/`runServer` laden diese Ordner mit.
- Iris mit Shaderpack: Pack-Zip nach `run/client/shaderpacks/`, `run/client/config/iris.properties` mit
  `enableShaders=true` und `shaderPack=<datei>.zip`. Die Fehler „Unknown variable BIOME_…“ beim Laden kommen vom
  Pack, nicht von uns. llvmpipe schafft Complementary, aber langsam (≈ 30 s bis zum Bild).
- Mixin-Konflikte stehen im Client-Log: `grep "MixinApplyError\|InvalidInjection\|Crash"`. DH ohne DH-Server meldet
  `Payload distant_horizons:msg may not be sent` (harmlos).
- `tp` per RCON, während der Spieler offline ist, wirkt nicht: er kommt an seiner letzten Stelle wieder. `fill`/`setblock`
  per RCON brauchen geladene Chunks („That position is not loaded“): erst den Spieler hinbringen.
- Shift-Klick: `xdotool keydown shift; xdotool click 3; xdotool keyup shift`. Ziel per `tp Dev x y z <yaw> <pitch>`
  nah heran (≈ 1–2 Blöcke), `tp … facing` trifft flache Modelle (Steuerstand) oft nicht.
- Shader in luftlosen Welten: `mixin/IrisMixin` (Iris nur `compileOnly`, `@Pseudo`) gibt Mond/Systemraum eine eigene
  Iris-Dimension und dort `VanillaRenderingPipeline`, außer das Pack ordnet sie zu. Gegenprobe: entpacktes Pack als
  Ordner in `shaderpacks/` mit `spacers:moon` in `shaders/dimension.properties`; dazu ein Start ganz ohne Iris.

## Schneller Ablauf (Teil 13zm)

- **Nie kompilieren, während Server oder Client laufen:** Klassen werden nachgeladen, der Server stürzt mit `ClassNotFoundException` ab. Beide
  beenden, `compileJava processResources`, Server, dann Client starten: zusammen ≈ 45 s.
- `run/client/options.txt` vor dem ersten Start anlegen (`onboardAccessibility:false`, `skipMultiplayerWarning:true`, `tutorialStep:none`,
  `pauseOnLostFocus:false`, `renderDistance:16`): kein Klick nötig. HUD aus: `key F1`.
- Bilder: ein Python-Skript mit offener RCON-Verbindung (`tp`, 8–12 s warten, `import`), mehrere Orte je Aufruf, mit `convert +append` zusammenlegen.
- Lange Schiffsflüge mit Spieler an Bord: `tick rate 100` statt `tick sprint`, danach `tick rate 20`.
- **Immer `CI=true`** vor `runServer`/`runClient`/`runGameTestServer`: ohne dekompiliert Gradle erst minutenlang Minecraft.
- `spacers ship list` bricht die RCON-Verbindung ab, wenn die Antwort zu lang wird (≈ 27 Schiffe): Id und Anker aus der Antwort von
  `ship assemble` lesen. Schiffsblöcke zählen: `fill <anker ±n> spruce_planks replace oak_planks`.
- Reine Java-Klassen (`Spokes`, `RingTerrain`) ohne Spiel befragen: `~/.gradle/jdks/*25*/bin/java -cp build/classes/java/main X.java`.
