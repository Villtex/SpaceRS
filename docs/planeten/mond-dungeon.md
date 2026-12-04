# Entwurf: Monddungeon „Lavaröhre“ und Mondboss „Der Kern“

Status: **freigegeben** (Nutzer, 04.12.2026; alle Vorschläge übernommen). Ergänzt den Steckbrief [`mond.md`](mond.md).
Gebaut wird er in Teil 12b (`docs/PLAN.md`).

## Idee in einem Satz

Unter den dunklen Mare liegen alte Lavaröhren. In einer davon schwebt ein fremdes, geometrisches Ding, „der Kern“. Es
spielt mit dem, was den Mond ausmacht: Umlaufbahnen, Gezeiten, Schwerkraft und Finsternis.

## Wo und wie oft

- Nur im Biom **Mare**, Eingang ist ein rundes **Einsturzloch** (echtes Vorbild: die „Skylights“ der Mondlavaröhren),
  ≈ 12 Blöcke Durchmesser, 30–40 Blöcke tief. Von oben gut zu sehen, auch aus dem tief fliegenden Schiff.
- Etwa **ein Dungeon je 2.500 × 2.500 Blöcke** (auf dem ganzen Mond 30.000 × 15.000 also ≈ 70), der erste höchstens
  ≈ 1.500 Blöcke vom Äquator-Nullpunkt, damit man ihn ohne Suche findet. `/locate structure spacers:lava_tube` geht.
- Kein Dungeon in den Polgebieten (|z| > 6.000) und keiner im Hochland.

## Aufbau des Dungeons

```
 Einsturzloch (Licht fällt hinein)
      │
      ▼  30–40 Blöcke tief, Landung auf Regolith-Schutthügel
 ┌──────── Röhre (Mare-Basalt, 7–9 breit, gewunden, 120–180 lang) ─────────┐
 │  Seitenkammern 2–4: Vorrat, Erzader, Rätsel, Sprungpassage              │
 │  Spalten im Boden (nur mit Mondsprung 2 Blöcke überwindbar)             │
 └───────────────► Siegelwand ──► Kammer des Kerns (Kuppel Ø 31, Höhe 21)  ┘
```

1. **Einstieg:** Man landet mit dem Schiff am Loch, springt hinein (Fallschaden wie 1/6 der Höhe, 40 Blöcke ≈ 3 Herzen
   Schaden) oder fliegt ein kleines Schiff hinunter. Ohne Raumanzug geht es nicht (Vakuum, Teil 11).
2. **Röhre:** dunkel, gewunden, aus Mare-Basalt mit Basalt-„Rippen“ an der Decke. Kaum Licht, nur leuchtende
   **Selenit-Kristalle** (neuer Block, Lichtstufe 7) in Nischen. Spalten im Boden sind so breit, dass man sie nur mit
   dem niedrigen Mondsprung schafft, auf der Erde nicht: Die Mondschwerkraft wird zur Spielmechanik.
3. **Seitenkammern** (2–4 zufällig aus einem Satz):
   - *Vorratskammer:* Kiste mit Beute (s. u.).
   - *Erzkammer:* freiliegende Ilmenit-Ader (Titan, Teil 12).
   - *Gezeitenkammer:* kleines Rätsel mit Druckplatten, öffnet eine Nische mit einer Kiste.
   - *Eisgrotte:* nur, wenn der Dungeon nahe an einem Pol liegt (Mondeis).
4. **Siegelwand:** unzerstörbare Wand aus „Siegelbasalt“ vor der Kammer. Sie öffnet sich, wenn ein Spieler davor steht
   (kein Schlüssel, kein Fortschritts-Schloss; Bauen und Abbauen bleibt im Dungeon sonst normal).
5. **Kammer des Kerns:** halbkugelige Kuppel, Boden mit Ringen aus Selenit. Wände und Boden der Kammer sind
   unzerstörbar, solange der Kern lebt (kein Durchgraben, kein Turmbauen über die Kuppel). Nach dem Sieg werden sie normaler
   Mare-Basalt.

## Der Kern (Boss)

Ein schwebender, langsam rotierender **Ikosaeder** (20 Dreiecksflächen), etwa 4 Blöcke groß, aus dunklen Basaltplatten
mit leuchtenden Fugen. Innen ein heller Kern, der durch die Fugen scheint. Kein Gesicht, keine Gliedmaßen. Die Platten
öffnen und schließen sich je nach Phase. Er gibt keinen Laut von sich, nur ein tiefes Brummen. Lebenspunkte etwa wie
der Wither (300), Bossleiste „Der Kern“ in Weiß.

### Phase 1 – Umlauf (100 % → 60 %)

- Um den Kern kreisen **4 Trabanten** (kleine Oktaeder, eigene Gegner, je 20 Leben). Solange ein Trabant lebt, ist der
  Kern geschützt (Treffer prallen ab, ähnlich den Schilden des Lichs in Twilight Forest).
- Die Trabanten schießen langsame **Regolith-Geschosse** (Splitter, die beim Aufschlag kurz Blindheit geben).
- Alle zerstört → der Kern öffnet seine Platten für ≈ 8 s und nimmt Schaden, danach kommen neue Trabanten (ab 2 Runden
  nur noch 3, dann 2).

### Phase 2 – Gezeiten (60 % → 25 %)

- **Gezeitensog:** Alle ≈ 10 s zieht der Kern alle Spieler der Kammer 2 s lang zu sich heran (Sichtbar: Partikelringe
  ziehen sich zusammen). Wer zu nahe kommt, bekommt einen Stoß weg.
- **Schwerkraft-Umkehr:** Zweimal in der Phase hebt er für 3 s die Schwerkraft in der Kammer auf (Spieler schweben
  nach oben). Danach fallen alle; wer hoch oben war, nimmt (Mond-)Fallschaden. Ein Warnton und das Aufleuchten der
  Bodenringe kündigen es 2 s vorher an.
- Der Kern ist dauerhaft offen, bewegt sich aber auf einer Kreisbahn durch die Kuppel.

### Phase 3 – Finsternis (25 % → 0 %)

- **Mondfinsternis:** Die Selenit-Ringe erlöschen, alle Spieler in der Kammer bekommen Dunkelheit (Vanilla-Effekt
  „Darkness“). Nur der Kern leuchtet noch.
- Er ruft **Schattensplitter** (kleine, schnelle Gegner, 6 Leben, je 3–4 alle 15 s), die im Dunkeln schwer zu sehen sind.
- Der Kern nimmt in dieser Phase **doppelten Schaden**, kommt aber näher an die Spieler.

### Spielregeln gegen Ausnutzen

- Der Kern verlässt die Kammer nie. Ist niemand mehr in der Kammer, heilt er sich langsam und kehrt in die Mitte
  zurück.
- Immun gegen Fallschaden, Ersticken, Vakuum und Lava. Pfeile treffen nur, wenn er offen ist.
- Schaden je Treffer begrenzt (höchstens 20), damit sehr starke Waffen ihn nicht sofort besiegen.
- Er erscheint einmal je Dungeon. Wer stirbt, kann zurück und weiterkämpfen (seine Leben bleiben, solange nicht alle
  die Kammer verlassen).

## Belohnung und Fortschritt

- **Mondkern** (Item, einmal je Sieg): Bauteil des **Schwerkraftgenerators**. Das ist künstliche Schwerkraft an Bord
  aus Entwurf 7 und stellt in einem Schiff oder einer Station Erdschwerkraft her. Optional zusätzlich Bauteil eines
  besseren Kreisels.
- **Trophäe:** kleiner Ikosaeder-Block zum Aufstellen (dreht sich langsam).
- Kistenbeute in der Röhre: Titan (Ilmenit), Helium-3-Proben (später Fusion), Treibstoff-Kanister, Selenit.
- Erfolg „Finsternis“ (Kern besiegt). Kein Fortschritts-Schloss: Der Mars ist auch ohne Sieg erreichbar, der Kern
  macht es nur bequemer.

## Neue Inhalte (Liste)

| Art | Inhalt |
|---|---|
| Blöcke | Selenit-Kristall (leuchtet), Siegelbasalt (unzerstörbar, öffnet sich), Kammerbasalt (unzerstörbar bis zum Sieg), Kern-Beschwörer (unsichtbar, ruft den Kern beim ersten Betreten), Trophäe |
| Gegner | Kern (Boss), Trabant, Schattensplitter |
| Items | Mondkern, Regolith-Geschoss (nur als Geschoss) |
| Struktur | `spacers:lava_tube` (Einsturzloch, Röhrenstücke, Seitenkammern, Kuppel) |
| Sonstiges | Bossleiste, Erfolg, Beutetabellen, Klänge (Brummen, Warnton) |

## Technische Umsetzung (angelehnt an HeroMC)

Vorbild sind die Bosse aus Twilight Forest und Better Dungeons in `villtex/heromc` (`mods/twilightforest`,
`mods/betterdungeons`, Skill `mobs-263`). Beide sind Portierungen von 1.5.2. Übernommen werden die Muster, nicht der
Code. Alle Signaturen werden beim Bauen mit `api-263-lookup` geprüft.

| Teil | So in HeroMC | So für den Kern |
|---|---|---|
| Boss-Klasse | keine gemeinsame Basis; TF-Bosse erben von `Monster`, KI in `customServerAiStep` mit Zeitzählern (`attackTime`) | `Core extends Monster` (oder `Mob`), schwebend ohne Schwerkraft, eigene KI in `customServerAiStep`; Phase als `SynchedEntityData`-Byte wie `Lich.DATA_SHIELD` |
| Phasen | Lich: Schild-Zähler + Phasen-Byte; Better Dungeons: Lebens-Schwellen im Angriffscode | Phase aus Lebenspunkten (60 %/25 %), Schild = Zahl lebender Trabanten |
| Bossleiste | `ServerBossEvent`, Fortschritt in `aiStep`, Spieler in `startSeenByPlayer`/`stopSeenByPlayer` | genauso, Farbe Weiß |
| Auslöser | TF: Spawner-Block (`BossSpawnerBlockEntity`) ruft den Boss, sobald ein Spieler in Reichweite ist, und wird zu Luft; Better Dungeons setzt Bosse schon beim Generieren | Kern-Beschwörer wie TF (der Kern lebt nicht, solange niemand da ist; nichts bei „Friedlich“) |
| Gegen Ausnutzen | `setHomeTo(pos, radius)`, `setPersistenceRequired()`; Naga: `hurtServer` liefert `false` für Angreifer außerhalb des Heimbereichs, heilt nach 30 s ohne Treffer; Ur-Ghast ignoriert `IN_WALL` | dasselbe: Heimbereich = Kuppel, Treffer von außen zählen nicht, Heilung ohne Spieler, Schaden je Treffer in `hurtServer` begrenzt |
| Mehrteilig | `PartEntity` (Naga, Hydra, Schildkröte), aufwendig beim Rendern | Trabanten und Schattensplitter sind **eigene einfache Entities** (kein `PartEntity` nötig) |
| Modell | Vanilla-`EntityModel` (keine GeckoLib) | GeckoLib (Pflicht-Abhängigkeit des Mods): Ikosaeder mit 20 Platten als Knochen, Animationen „zu“, „offen“, „Finsternis“; Skill `geckolib-entities-263` |
| Arena-Sperre | gibt es in HeroMC nicht | eigener Block mit `destroyTime` −1 (wie Grundgestein), wird beim Tod des Kerns in Mare-Basalt getauscht (Positionen merkt sich der Kern) |
| Struktur | TF: Java-Bauteile aus 1.5.2 ohne Datapack; Better Dungeons: Vanilla-`structure` + `structure_set` (`random_spread`) um alte Bauteile | Vanilla-`structure_set` mit `random_spread` (Abstand ≈ 156 Chunks), eigener `Structure`-Typ mit Java-Bauteilen (Röhre und Kuppel sind Geometrie, Kammern ggf. `.nbt`) |
| Beute, Erfolg, Trophäe | `loot_table/entities/*`, `advancement/*`, `TrophyBlock` + Renderer | Beutetabelle des Kerns, Erfolg über Vanilla-Kriterium `player_killed_entity`, Trophäe als GeckoLib-Block |

Noch zu prüfen beim Bauen: ob das Attribut `gravity` negative Werte zulässt (sonst Schwerkraft-Umkehr über einen
kurzen Schub nach oben statt über das Attribut), und ob die Dunkelheit ohne Wärter-Geräusche ausgelöst werden kann.

## Wann bauen

Braucht den Raumanzug (Teil 11) und Titan/Helium-3 (Teil 12). Als eigener **Teil 12b „Monddungeon und
Kern“** nach den Rohstoffen, vor dem Mars (Teil 13). Gebaut in drei Schritten: (1) Struktur ohne Boss, (2) Kern mit
Phase 1, (3) Phasen 2 und 3, Belohnung.

## Entscheidungen (04.12.2026)

1. Thema: Lavaröhre und abstrakter Ikosaeder „Kern“ mit Umlauf, Gezeiten, Finsternis.
2. Schwierigkeit etwa wie der Wither (300 Leben).
3. Belohnung: Mondkern als Bauteil des Schwerkraftgenerators.
4. Viele Dungeons, je einer mit eigenem Kern (etwa einer je 2.500 × 2.500 Blöcke).
5. **Erweiterung (Nutzer, 04.12.2026):** viel mehr Abzweigungen und Räume, Räume mit Spawnern und neuen Gegnern, aber
   nur **eine** Bosskuppel je Dungeon. Größe: Röhrennetz im Umkreis von ≈ 120 Blöcken um das Loch (Hauptröhre plus
   4–8 Abzweigungen mit Seitenröhren, Sackgassen und Kreuzungen, 6–12 Räume, davon 3–5 mit Spawner und Kiste).

## Gegner der Spawner-Räume (Nutzer, 04.12.2026)

Alle atmen kein Luft (Vakuum), erscheinen nur aus Spawnern im Dungeon (nicht frei auf dem Mond), haben je ein
GeckoLib-Modell.

| Gegner | Art | Werte (Vorschlag) | Beute |
|---|---|---|---|
| **Regolith-Milbe** | klein, schnell, Nahkampf, kommt in Gruppen | 6 Leben, 2 Schaden | Helium-3-Probe (selten) |
| **Basaltwächter** | langsamer Golem aus Mare-Basalt mit Selenit-Augen, stößt Spieler weit weg (gefährlich an Spalten) | 60 Leben, 8 Schaden, starker Rückstoß, kein eigener Rückstoß | Roh-Ilmenit, selten Titan |
| **Selenit-Irrlicht** | schwebender Leuchtkristall, hält Abstand, schießt Lichtsplitter (kurz Blindheit) | 16 Leben, 3 Schaden je Splitter | Selenit |
| **Staubgeist** | halb durchsichtig, wird zeitweise unsichtbar, entzieht dem Anzug Sauerstoff statt Leben | 20 Leben, 1 Schaden + 30 s Sauerstoff je Treffer | Regolith, XP |

