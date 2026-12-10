# Entwurf: Aliens – die Kethra, zwei Fraktionen mit Ruf, Stationen und Wracks

Status: **Entwurf zur Auswahl** (10.12.2026). Nichts davon wird gebaut, bevor der Nutzer die Entscheidungen unten
getroffen hat. Namen sind Arbeitstitel. Betrifft nur schon freigegebene Körper (Mond, Mars, Phobos, Deimos) und den
Systemraum; alles auf weiteren Körpern braucht deren Steckbrief (`docs/ENTWURF.md` 6.6).

Nutzer (10.12.2026) zur ersten Fassung: Lore mit Infotafeln, Übersetzer und Spur **gestrichen**. Fraktionen mit
Händlern und Bösen **gut**. Neu gewünscht: **Ruf-System**, mit dem man sich auch mit den Plünderern anfreunden kann;
die verkaufen dann andere Sachen als die Händler.

## Idee in einem Satz

Ein Nomadenvolk, die **Kethra**, lebt in zwei verfeindeten Fraktionen im Sonnensystem: Die **Händlergilde** handelt
aus einer Station im Marsorbit, der **Aschenclan** plündert von seinem Nest auf Deimos aus. Man kann sich mit einer der
beiden anfreunden (oder mit keiner), und je nach Seite bekommt man ganz andere Ware.

## Was die Recherche gezeigt hat (und was wir davon nehmen)

| Vorbild | Was dort wirkt | Für SpaceRS |
|---|---|---|
| Space Engineers (Economy 2) | Handelsstationen, Piraten feindlich, Ruf öffnet Rabatte und Aufträge, Kopfgeld auf NPC-Gegner | Gilde als Handelsstation, Kopfgeld über Aschenmarken |
| Empyrion (NPC-Fraktionen) | Stufen feindlich/neutral/freundlich, erst „freundlich“ öffnet Händler | Vier Ruf-Stufen, jede schaltet Ware frei |
| Trade Anchor (Devlog) | Ruf bei einer Fraktion verschiebt den Ruf bei deren Feinden | Gewinn bei der einen kostet bei der anderen |
| Starsector (Derelicts, Remnant) | Wracks mit Beute, alte Abwehr bewacht sie | Wracks mit Beute, Plünderer-Hinterhalte |
| Starfield (Derelicts) | handgebaute Wracks; vorlagenhafte Absturzstellen fallen negativ auf | Wracks mit Seed-Abwechslung wie der Frachter |
| No Man's Sky | Völker mit eigenem Ansehen, Ware je nach Volk | Gilde und Aschenclan führen völlig verschiedene Ware |
| Minecraft (Piglins, Dorfbewohner) | neutrale Mobs greifen erst an, wenn man sie reizt; Handelsbildschirm kennt jeder | Plünderer werden ab „Neutral“ wie Piglins; Vanilla-Handelsbildschirm |

## Hintergrund (nur für die Gestaltung, wird im Spiel nicht erzählt)

Die Kethra haben keine Heimatwelt mehr und sind dem Monolithen auf Phobos gefolgt (gebaut von den verschwundenen
Geometern, die auch die Kerne unter dem Mond hinterlassen haben). Viele Schiffe sind abgestürzt; seitdem streiten
sich Gilde und Aschenclan um die Wracks. Der gestrandete Frachter auf Phobos ist ein Opfer des Aschenclans.

## Die Kethra (Aussehen als Vorschlag; eigener Kreaturen-Entwurf nach Skill `spacers-creatures` folgt)

- Schlank, etwas größer als ein Spieler, vier Arme (zwei kräftige, zwei feine), langer Hals; der Kopf ist eine
  Art **Laterne** mit warm leuchtendem Inneren, das beim „Sprechen“ pulsiert. Klick- und Zirplaute, dazu steigen
  Zaubertisch-Glyphen als Partikel auf.
- **Stil der Kethra-Technik:** Flickwerk aus grünspanigem Kupfer, bernsteinfarbenem Licht, Stoffbahnen. Drei Stile
  bleiben klar getrennt: **Menschen** graublau (Maschinengehäuse), **Kethra** Kupfer/Bernstein, **Geometer**
  Basalt/Weiß.
- **Gilde:** helle Tücher, Bernsteinlicht. **Aschenclan:** schwarzrot bemalte Platten, Teile menschlicher Schiffe
  angeschraubt, Glut statt Bernstein.

## Die zwei Fraktionen

| | **Händlergilde** | **Aschenclan** |
|---|---|---|
| Sitz | Karawanserei im Marsorbit (Station) | Nest auf Deimos (umgebautes Wrack in einer großen Senke) |
| Ruf am Anfang | Neutral | Feind |
| Wer handelt | Händler in der Markthalle | Hehler im Schwarzmarkt-Raum des Nests; bei „Freund“ die **Schrottkönigin** selbst |
| Kaufen gern | Rohstoffe der Planeten: Helium-3, Titan, Olivin, Selenit | Treibstoff, Sauerstoff, Essen, Waffen, Händlersiegel |
| Verkaufen | ordentliche Technik (s. u.) | Hehlerware, Waffen, Kampf- und Bewegungszeug (s. u.) |
| Währung | **Geometer-Splitter** (beide nehmen sie; liegen in Wracks, fallen bei Gegnern, gibt es für Rohstoffe) | dieselbe |

## Ruf

Jeder Spieler hat je Fraktion einen Wert von −100 bis +100 (Spielerdaten, kein Gruppenruf).

| Stufe | Wert | Verhalten der Fraktion |
|---|---|---|
| **Feind** | ≤ −30 | greift an, sobald sie dich sieht; Stationswachen schießen; kein Handel |
| **Neutral** | −29 … 29 | lässt dich in Ruhe, solange du sie nicht angreifst (wie Piglins); Grundangebot |
| **Bekannt** | 30 … 69 | lässt dich in den inneren Bereich (Gilde: oberes Deck; Aschenclan: Schwarzmarkt-Raum öffnet sich); mehr Ware |
| **Freund** | ≥ 70 | ihre Leute helfen dir in der Nähe gegen Angreifer; beste Ware, ein wenig Rabatt |

**Wie sich der Ruf ändert (Vorschlag):**

| Tat | Gilde | Aschenclan |
|---|---|---|
| mit der Fraktion handeln | +1 je Handel | +1 je Handel |
| **Aschenmarke** (Beute von Plünderern) bei der Gilde abgeben (Kopfgeld) | +3 | −3 |
| **Händlersiegel** (Beute von Gilden-Wachen) beim Aschenclan abgeben | −3 | +3 |
| **Tribut** am Schrein vor dem Nest (Splitter, Treibstoff) – der Weg aus „Feind“ | – | +2 je Gabe |
| einen Plünderer töten | +1 | −5 |
| eine Wache oder einen Händler der Gilde schlagen / töten | −10 / −25 | 0 / +5 |
| die **Schrottkönigin** besiegen | +30 | −60 |

- **Kopplung:** Was man bei der einen Fraktion gewinnt, verliert man zur Hälfte bei der anderen. Mit beiden befreundet
  zu sein geht so praktisch nicht; mit beiden neutral schon. Die Wahl einer Seite ist eine echte Entscheidung.
- **Anzeige:** Nachricht beim Wechsel der Stufe („Der Aschenclan duldet dich jetzt.“), die Stufe steht im Titel des
  Handelsbildschirms.
- Kein langsames Zurückfallen des Rufs (einfach halten); später möglich, falls es sich zu leicht anfühlt.

## Was sie verkaufen

| Stufe | Händlergilde | Aschenclan |
|---|---|---|
| Neutral | Treibstoff und Sauerstoff nachfüllen; Kethra-Bauklötze (Kupferplatten, Bernsteinlampe); **kauft** Planeten-Rohstoffe für Splitter | **Hehlerware**: gestohlene menschliche Schiffsteile (Triebwerk, Tank, Steuerstand) billiger, als man sie baut |
| Bekannt | **Sternkarten** (Navigationsziel zu einem Wrack mit Beute); Ersatzteile zum fairen Preis | **Enterhaken** (zieht dich an einen Block, bei geringer Schwerkraft weit); **Splitterwerfer** (Fernwaffe) |
| Freund | **Sprungkristall** (hat heute kein Rezept, `docs/PLAN.md` Teil 15); Rabatt; Wachen beschützen dich an Bord der Station | **Plünderer-Rüstung** (kaum Rückstoß); **zahme Bergungsdrohne** (sammelt Items wie ein Hilfsgeist und bringt sie dir); die Schrottkönigin handelt statt zu kämpfen |

Grundsatz: Die Gilde gibt **Fortschritt und Reichweite** (Sprungkristall, Ziele, Nachschub), der Aschenclan gibt
**Kampf, Bewegung und Abkürzungen** (Waffen, Enterhaken, billige Teile, Drohne).

## Orte

### Wracks auf den Planeten

| Wrack | Wo | Häufigkeit (Vorschlag) | Was drin ist |
|---|---|---|---|
| **Rettungskapsel** (≈ 8 Blöcke) | Mond, Mare | ≈ eine je 1.500 × 1.500 | eine Kiste, Splitter |
| **Kethra-Kreuzer** (≈ 30–40 Blöcke, in Teilen) | Mars: Tiefland, Dünenfelder, Schluchten; halb unter Sand | ≈ eine je 3.000 × 3.000 | 2–3 Kisten; manchmal plündert gerade der Aschenclan (Hinterhalt, bei „Feind“) |
| **Die Arche** (einmalig, ≈ 120 Blöcke) | Mars, zwischen den Tafelbergen an der Grenze Hochland/Tiefland (dort, wo echt **Cydonia** liegt) | genau eine, `/locate` geht | großes Wrack mit vielen Räumen und guter Beute; von oben sieht die halb verschüttete Hülle aus wie das echte „Gesicht auf dem Mars“ |

- Jedes Wrack hat einen **Notsender**: ein Block, der Partikel nach oben pulst, aus dem tief fliegenden Schiff zu sehen.
- Bau wie der Frachter: Plan als reine Rechnung, Seed-Abwechslung (Lage, Spiegelung, Drehung, fehlende Teile).

### Stationen im All

Eine Station ist ein Schiff ohne Triebwerke in der Werft (`docs/ENTWURF.md` 7). Schiffe nahe einem Körper bleiben
schon heute bei ihm (`Space.bodyMotion`), eine Station im Marsorbit zieht also mit dem Mars mit.

| Station | Wo | Was dort ist |
|---|---|---|
| **Lauschposten** (verlassen) | Mondorbit | klein, dunkel, ohne Luft; Kisten, erster Blick auf Kethra-Technik, eine Sternkarte zur Karawanserei |
| **Karawanserei** (Gilde) | Marsorbit | Landedeck mit Leuchtfeuer, Luft und eigene Schwerkraft, Markthalle mit 3–5 Händlern, Wachen, oberes Deck ab „Bekannt“ |

### Das Nest des Aschenclans (Deimos)

- In einer der zwei großen Senken auf Deimos (echt heißen die benannten Krater **Swift** und **Voltaire**; Deimos
  heißt „Schrecken“). Ein umgebautes Kethra-Wrack, halb in den Staub gegraben; Gänge, Räume mit Spawnern und Kisten
  (Muster der Lavaröhre), dazu ein **Schwarzmarkt-Raum** und vor dem Eingang der **Tribut-Schrein**.
- Je nach Ruf ein anderer Ort: Bei „Feind“ ein Dungeon, ab „Neutral“ laufen die Plünderer friedlich herum, ab
  „Bekannt“ öffnet sich der Schwarzmarkt.
- **Boss: die Schrottkönigin** in einem Laufpanzer aus menschlichen Schiffsteilen (Maschinengehäuse,
  Triebwerksglocken). Phase 1 Panzer (Enterhaken, Flammenstoß aus der Glocke), Phase 2 zu Fuß (schnell, ruft
  Drohnen). Kampf nur bei „Feind“ oder wenn man sie angreift; neu rufbar wie der Koloss. Bei „Freund“ handelt sie.

## Kämpfen

Zu Fuß (Vorschlag für den ersten Ausbau; Schiffskampf siehe Entscheidung 1):

| Gegner (Aschenclan) | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|
| **Plünderer** | Nahkampf, wirft einen Enterhaken und zieht den Spieler heran (bei geringer Schwerkraft weit) | 24 Leben, 5 Schaden | Splitter, Aschenmarke |
| **Splitterschütze** | hält Abstand, schießt Geometer-Splitter (leuchtende Spur) | 18 Leben, 4 Schaden | Splitter, Aschenmarke |
| **Schildträger** | erbeutetes Hüllenstück als Schild vorn, nur von der Seite verwundbar | 40 Leben, 6 Schaden | Splitter, Eisen, Aschenmarke |
| **Bergungsdrohne** | kleiner Flieger, stiehlt einen Gegenstand aus dem Inventar und flieht; besiegen gibt ihn zurück | 8 Leben | der gestohlene Gegenstand |

- **Gilden-Wache** (Gegenseite): kämpft nur, wenn man bei der Gilde „Feind“ ist oder auf der Station angreift;
  Beute Splitter, Händlersiegel.
- Wie alle Kreaturen: GeckoLib, gemalte Texturen, Leuchten (Bernstein bei der Gilde, Glut beim Aschenclan), Partikel.

## Neue Inhalte (Liste, Umfang je nach Auswahl)

| Art | Inhalt |
|---|---|
| Kreaturen | Gilden-Händler, Gilden-Wache, Plünderer, Splitterschütze, Schildträger, Bergungsdrohne (wild und zahm), Hehler, Schrottkönigin (Boss) |
| Items | Geometer-Splitter, Aschenmarke, Händlersiegel, Sternkarte, Enterhaken, Splitterwerfer, Plünderer-Rüstung |
| Blöcke | Kethra-Kupferplatten (wenige Varianten), Bernsteinlampe, Notsender, Tribut-Schrein |
| Strukturen | Rettungskapsel (Mond), Kethra-Kreuzer (Mars), Arche (Mars, einmal), Nest (Deimos) |
| Stationen | Lauschposten (Mondorbit), Karawanserei (Marsorbit), als Werft-Schiffe aus Vorlage |
| Sonstiges | Ruf je Spieler und Fraktion (Spielerdaten), Handelsangebote je Stufe, Texte `en_us`/`de_de`, Beutetabellen |

## Reihenfolge (Vorschlag, je ein eigener Teil)

1. **Wracks:** Splitter, Rettungskapsel (Mond), Kethra-Kreuzer (Mars), Notsender, Beute. Noch keine Kreatur nötig.
   Eignet sich als Sonnet-Auftrag (Aufwand hoch, wie der Frachter).
2. **Kreaturen-Entwurf Kethra** (Aussehen zur Auswahl), dann **Gilde**: Händler, Wachen, Karawanserei im Marsorbit,
   Lauschposten im Mondorbit, **Ruf-System**, Handel mit Stufen.
3. **Aschenclan:** Gegner, Nest auf Deimos mit Schwarzmarkt und Tribut-Schrein, Schrottkönigin, eigene Ware.
4. **Die Arche** in Cydonia.
5. Später, eigener Entwurf: Schiffskampf (Waffenblöcke, Plünderer-Schiffe mit dem vorhandenen Autopiloten),
   Plünderer-Stationen im Asteroidengürtel.

## Offene Entscheidungen (Nutzer)

1. **Kämpfen:** nur zu Fuß, Schiffskampf später als eigener Entwurf (empfohlen) – oder Schiffskampf jetzt mitplanen?
2. **Wer sind die Aliens:** ein Volk mit zwei Fraktionen (empfohlen) – oder zwei verschiedene Arten?
3. **Ruf-Kopplung:** Gewinn bei der einen kostet bei der anderen (empfohlen) – oder beide unabhängig?
4. **Was davon:** Wracks (Mond, Mars), Stationen (Lauschposten, Karawanserei), Arche, Nest auf Deimos mit Boss.

## Quellen

Space Engineers: [Economy 2](https://support.keenswh.com/spaceengineers/pc/announcement/update-1-209-economy-2) ·
Empyrion: [NPC Faction Standing](https://empyriononline.com/posts/285679/) ·
Trade Anchor: [Devlog Ruf und Handel](https://lemuria.org/devlogs/ta-06/) ·
Starsector: [Domain Exploration Derelict](https://starsector.wiki.gg/wiki/Domain_Exploration_Derelict),
[Remnant Battlestation](https://starsector.wiki.gg/wiki/Remnant_Battlestation) ·
Starfield: [Encounters und Wracks](https://wccftech.com/starfield-dev-teases-encounters-with-legendary-ships-and-abandoned-shipwrecks/),
[Entern](https://www.pcgamer.com/for-the-best-starfield-experience-dont-blow-up-enemy-ships-board-them) ·
No Man's Sky: [Korvax](https://nomanssky.fandom.com/wiki/Colossal_Archive_Lore_-_Korvax) ·
Elite Dangerous: [Guardian-Thargoid Battlefield](https://elitedangerous.com/news/galnet/guardian-thargoid-battlefield-discovered) ·
Minecraft-Mods: [Rapa Cosmo (Händler-Aliens)](https://modrinth.com/mod/tXmWyvGy),
[Interstellar Structures (UFO-Wracks)](https://www.curseforge.com/minecraft/data-packs/interstellar-structures) ·
Echt: [Gesicht auf dem Mars / Cydonia](https://www.esa.int/ESA_Multimedia/Images/2006/09/Face_on_Mars_in_Cydonia_region)
