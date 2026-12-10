# Auftrag: Teil 13f (1/2) – Brockenroller und Staubspringer auf Phobos und Deimos

Für: Sonnet, Aufwand **extra hoch** (zwei GeckoLib-Kreaturen mit Modell, gemalter Textur, Animationen, eigener KI
und Spawnregel; klar beschrieben, aber viel zusammenhängende Arbeit), neue Session. Erstellt: 09.12.2026 von Opus.
Der zweite Teil (Leuchtfalter) ist `teil13f-leuchtfalter.md`, erst danach abarbeiten.

## Ziel
Zwei Gegner leben an der Oberfläche von Phobos und Deimos und spawnen im Dunkeln (nachts, in Stickney und den
Rillen, auf der Rückseite): der **Brockenroller**, getarnt als Felsbrocken, der heranrollt und mit starkem Rückstoß
rammt, und der **Staubspringer**, der in weiten Sätzen springt und auf dem Spieler landet.

## Zuerst lesen
- Entwurf `docs/planeten/phobos-kreaturen.md` (freigegeben; Tabelle und „Entschieden“ gelten genau so).
- Skill `spacers-creatures` (Wünsche des Nutzers: lebendig wie in Minecraft Dungeons, gemalte Texturen in gleicher
  Auflösung, Leuchten, Partikel, Kopf folgt dem Spieler; Ablauf „So wird es gebaut“), `geckolib-entities-263`,
  `life-support` (Atmen im Vakuum), `server-tests-263`, `headless-client`. Jede unbekannte 26.3-Signatur mit
  `api-263-lookup` prüfen, nie raten.
- Vorlagen: `src/main/java/de/spacers/mob/MarsMob.java` (Klassen `Crawler`, `Worm`, Spawnregel `caveSpawn`),
  `client/LivelyRenderer`, Registrierung und Spawn-Platzierung in `Content.java` (nach `RUST_CRAWLER` und `caveSpawn`
  suchen), Renderer in `client/SpaceRSClient`, Modelle in `tools/textures.py` (`MOBS`, `MOB_ANIMS`, `MARS_MOBS`),
  Mars-Biome mit Spawns `data/spacers/worldgen/biome/mars_lowlands.json`.
- Schwerkraft: Lebewesen haben dort 1/20 g (`world/LowGravity`, Attribut `gravity` × 0,05). Sprünge und Rückstoß
  wirken dadurch weit; das ist gewollt.

## Schritte
1. **Klasse `mob/PhobosMob.java`** (wie `MarsMob`): Spawnregel `surfaceSpawn` für Monster: fester Block darunter,
   sonst `Monster.checkMonsterSpawnRules` (die Dimension hat `monster_spawn_light_level` 0, also nur bei Licht 0);
   Spawner immer erlaubt. Beide Gegner atmen im Vakuum (Tag `can_breathe_under_water`, siehe Mars-Mobs) und halten
   die Kälte aus.
2. **Brockenroller** `spacers:boulder_roller` (Klasse `PhobosMob.Roller`, ≈ 1,6 × 1,4 Blöcke):
   - Zustand **zu** (synchronisiertes Feld, gespeichert): liegt still, kein Kopf-Folgen, keine Atem-Animation, sieht
     aus wie ein Felsbrocken aus Phobosgestein (Textur passend zu `block/phobos_stone.png`). Treffer von Geschossen
     prallen ab (kein Schaden, Ton `minecraft:entity.item.break` o. ä.), Nahkampf macht halben Schaden.
   - Kommt ein Spieler (nicht Kreativ/Zuschauer) auf 6 Blöcke heran: **aufklappen** (Animation ≈ 1 s: Panzerplatten
     heben sich, darunter glühende Fugen und zwei Augen – Leuchtteile nur an Bones, die im geschlossenen Zustand
     verdeckt sind; Beine fahren aus), dann Angriff.
   - Angriff: rollt in weiten, flachen Sätzen heran (Sprung Richtung Ziel, sich drehender Panzer im Flug), Treffer
     5 Schaden plus **starker Rückstoß** (waagrecht ≈ 1,6, senkrecht ≈ 0,4 Blöcke/Tick; bei 1/20 g fliegt man
     10–15 Blöcke). Staubwolke beim Aufprall (Partikel aus `phobos_dust`).
   - Nach 8 s ohne Ziel in Reichweite: zuklappen, liegen bleiben.
   - Werte: 24 Leben, Rüstung 6, Tempo ≈ 0,22. Beute (Beutetabelle): `spacers:phobos_stone` 1–3, `minecraft:coal` 0–2.
3. **Staubspringer** `spacers:dust_hopper` (Klasse `PhobosMob.Hopper`, ≈ 0,9 × 1,3, lange Hinterbeine wie Floh
   und Känguru, kleiner Kopf mit leuchtenden Augen):
   - Gruppen zu 2–3. Greift an, indem er aus 8–16 Blöcken Entfernung einen **Satz in hohem Bogen** auf den Spieler
     macht (Geschwindigkeit so berechnen, dass er bei 1/20 g dort landet; aus der Schwerkraft des Mobs rechnen,
     nicht fest), beim Landen 4 Schaden, **Blindheit 2 s** und eine Staubwolke (viele `phobos_dust`-Partikel, Ton).
   - Nach der Landung 1,5 s am Boden (verwundbar, Atem-/Keuch-Animation), dann ein Satz weg (6–10 Blöcke) und erneut.
   - In der Luft: Beine angezogen, nach der Landung federn; Leerlauf mit Fühlerzucken und Kopfschief (selten).
   - Werte: 16 Leben, Tempo ≈ 0,3. Beute: `minecraft:string` 0–2, `spacers:phobos_dust` 1–2.
4. **Modelle, Texturen, Animationen** in `tools/textures.py` wie die Mars-Mobs (in `MOBS`/`MOB_ANIMS`, Namen in eine
   neue Liste `PHOBOS_MOBS` für den gemalten Stil wie `MARS_MOBS`), Farben aus der Palette von Phobos (dunkles
   Rotgrau `5c4f47`, Gestein `443c37`, bläulicher Staub `53575c`); Glut des Rollers orange-rot, Augen des Springers
   blassblau. `python3 tools/textures.py` erzeugt Modell, Animation, Textur, Leuchtmaske. Spawn-Eier wie die anderen.
   Sprachdateien `en_us` und `de_de` (Deutsch: „Brockenroller“, „Staubspringer“).
5. **Spawns** in den Biomen (`data/spacers/worldgen/biome/`): Kategorie `monster`
   - `phobos_plains`, `phobos_stickney`: Roller Gewicht 60 (1 Stück), Springer Gewicht 100 (2–3).
   - `deimos_plains`, `deimos_streaks`: Roller Gewicht 15 (1), Springer Gewicht 100 (2–3).
   Platzierung `ON_GROUND` mit `PhobosMob::surfaceSpawn` (wie `caveSpawn` in `Content.java`).
6. `docs/TODO.md`, Abschnitt „Phobos und Deimos (Teil 13d)“: „Kreaturen: Teil 13f“ ergänzen um den Stand
   (Gegner fertig, Leuchtfalter folgt) und alles, was offen bleibt.

## Nicht anfassen
- Gelände, Dimensionen, Himmel (`PhobosTerrain`, `SystemRenderer`), Mars-Mobs, `LowGravity`.
- Keinen Leuchtfalter (eigener Auftrag), keinen Boss, keine neuen Items außer Spawn-Eiern.
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch, Serverstart ohne Fehler.
- Am Server (RCON, Skill `server-tests-263`): `time set midnight`, Chunks in `spacers:phobos` laden; nach
  `tick sprint 2000` gibt es dort natürlich gespawnte Roller und Springer (`execute in spacers:phobos if entity
  @e[type=spacers:dust_hopper]` meldet „passed“); bei `time set noon` auf offener Fläche spawnen keine neuen.
  `attribute … minecraft:gravity get` zeigt ≈ 0,004. Roller ohne Spieler bleibt zu (`data get entity … ` zeigt den
  Zustand).
- Am Testclient (Skill `headless-client`, Spieler im Überlebensmodus mit Resistenz): Bildserie Roller zu → auf →
  Rammstoß (Spieler fliegt weit), Springer im Bogen und Landung mit Staubwolke; Bilder nach
  `docs/bilder/teil13f-brockenroller.png`, `teil13f-staubspringer.png`.
- Status in `docs/PLAN.md` (Statuszeile 13, Abschnitt 13d–f) und `README.md` (ein Satz am Absatz zu Teil 13d),
  `graphify update .`.

## Commit
`Teil 13f: Brockenroller und Staubspringer auf Phobos und Deimos`; früh Zwischenstände committen, wenn sie bauen
(„work in progress“); auf `main` pushen (Regeln in CLAUDE.md, „Branches“).

## Ergebnis

Erledigt am 10.12.2026 (Sonnet, `main`).

- **Gebaut:** `mob/PhobosMob` mit `Roller` (Brockenroller) und `Hopper` (Staubspringer) über einer gemeinsamen
  Sprung-Basis (`Leaper`, Sprunggeschwindigkeit aus der eigenen Schwerkraft `getGravity()`, horizontaler Luftwiderstand
  aufgehoben). Roller: geschlossen reglos, Pfeile prallen ab, Nahkampf halber Schaden; öffnet bei einem Spieler ≤ 6
  Blöcke, rollt in flachen Sprüngen, Rammstoß 5 Schaden und Rückstoß, schließt nach 8 s ohne Ziel. Springer: Gruppen,
  Anlauf, Bogen auf den Spieler (8–16 Blöcke), 4 Schaden, Blindheit 2 s, Staubwolke, 1,5 s Keuchen, Sprung 6–10
  Blöcke weg. Modelle, Texturen, Leuchtmasken, Animationen und Spawn-Eier in `tools/textures.py` (`PHOBOS_MOBS`),
  Lang `en_us`/`de_de`, Beute, Spawns in den vier Biomen, Tag `can_breathe_under_water`.
- **Geprüft:** Build grün; Server startet ohne Datenfehler; Schwerkraft beider Mobs 0,00399; Roller ohne Spieler zu;
  nachts nach `tick sprint 2000` 61 Springer und 10 Roller auf Phobos, mittags nach `tick sprint 2000` keine;
  Rammstoß trägt den Spieler ≈ 15,7 Blöcke (tickgenau im Serverlog); Blindheit nach der Landung; Bilder
  `docs/bilder/teil13f-brockenroller.png`, `teil13f-staubspringer.png`.
- **Abweichung (selbst festgelegt, `docs/ENTWURF.md` Abschnitt 12):** Die Spawnregel prüft selbst „Licht ≤ 7, kein
  Blocklicht“, weil Vanillas Regel mit Licht 0 auf Phobos nachts im Freien nie erfüllt wird (Himmelslicht ≈ 4).
- **Offen** (`docs/TODO.md`, „Phobos-Gegner“): Dichte (die beiden Mobs füllen das Monster-Limit), Höhe des Springer-
  Bogens bei 1/20 g, Deimos und Pfeile nicht geprüft, kein Ton getestet. Der Leuchtfalter ist der andere Auftrag.
