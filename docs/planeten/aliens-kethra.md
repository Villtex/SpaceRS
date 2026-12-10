# Entwurf: Aliens – Händlergilde (Kethra) und Aschenclan (Vorr), Ruf, Stationen und Wracks

Status: **freigegeben** (Nutzer, 10.12.2026; Entscheidungen unten). Das Aussehen der beiden Arten bekommt vor dem
Bau einen eigenen Kreaturen-Entwurf zur Auswahl (Skill `spacers-creatures`); Aufträge kommen später als eigener
Entwurf. Namen sind Arbeitstitel. Betrifft nur schon freigegebene Körper (Mond, Mars, Phobos, Deimos) und den
Systemraum; alles auf weiteren Körpern braucht deren Steckbrief (`docs/ENTWURF.md` 6.6).

## Idee in einem Satz

Zwei fremde Völker leben im Sonnensystem: die **Kethra** handeln als **Händlergilde** aus einer Station im Marsorbit,
die **Vorr** plündern als **Aschenclan** von ihrem Nest auf Deimos aus. Mit jeder Fraktion hat man einen eigenen Ruf;
man kann sich mit beiden anfreunden, und jede verkauft ganz andere Ware.

## Was die Recherche gezeigt hat (und was wir davon nehmen)

| Vorbild | Was dort wirkt | Für SpaceRS |
|---|---|---|
| Space Engineers (Economy 2) | Handelsstationen, Piraten feindlich, Ruf öffnet Rabatte und Aufträge, Kopfgeld auf NPC-Gegner | Gilde als Handelsstation, Kopfgeld über Aschenmarken, später Aufträge |
| Empyrion (NPC-Fraktionen) | Stufen feindlich/neutral/freundlich, erst „freundlich“ öffnet Händler | vier Ruf-Stufen, jede schaltet Ware frei |
| Starsector (Derelicts, Remnant) | Wracks mit Beute, Gegner bewachen sie | Wracks mit Beute, Plünderer-Hinterhalte |
| Starfield (Derelicts) | handgebaute Wracks; vorlagenhafte Absturzstellen fallen negativ auf | Wracks mit Seed-Abwechslung wie der Frachter |
| No Man's Sky | Völker mit eigenem Ansehen, Ware je nach Volk | Gilde und Aschenclan führen völlig verschiedene Ware |
| Minecraft (Piglins, Dorfbewohner) | neutrale Mobs greifen erst an, wenn man sie reizt; Handelsbildschirm kennt jeder | Plünderer werden ab „Neutral“ wie Piglins; Vanilla-Handelsbildschirm |

## Hintergrund (nur für die Gestaltung, wird im Spiel nicht erzählt)

Die Kethra haben keine Heimatwelt mehr und sind dem Monolithen auf Phobos gefolgt (gebaut von den verschwundenen
Geometern, die auch die Kerne unter dem Mond hinterlassen haben). Viele ihrer Schiffe sind abgestürzt. Die Vorr sind
der Flotte als Aasfresser gefolgt und schlachten die Wracks aus. Der gestrandete Frachter auf Phobos ist ihr Opfer.

## Die zwei Arten (Aussehen als Vorschlag; Kreaturen-Entwurf zur Auswahl folgt)

| | **Kethra** (Händlergilde) | **Vorr** (Aschenclan) |
|---|---|---|
| Gestalt | schlank, etwas größer als ein Spieler, vier Arme (zwei kräftige, zwei feine), langer Hals, Kopf wie eine **Laterne** mit warmem Licht innen | gedrungen und breit, kleiner als ein Spieler, vier Beine und zwei Greifarme, **Panzer wie ein Krebs** mit angeschweißten Schrottplatten |
| Leuchten, Partikel | Bernsteinlicht, das beim „Sprechen“ pulsiert; Zaubertisch-Glyphen steigen auf | Glut in Augen und Kiemenschlitzen, Rauch aus Rückenrohren |
| Laute | Klicken und Zirpen | tiefes Brummen, Schnauben |
| Bewegung | gleitender, ruhiger Gang | schwere Sätze, nutzen geringe Schwerkraft für weite Sprünge |
| Technik-Stil | Flickwerk aus grünspanigem Kupfer, Stoffbahnen, Bernsteinlampen | Schrott: Teile menschlicher und Kethra-Schiffe, schwarzrot bemalt |

Drei Stile bleiben klar getrennt: **Menschen** graublau (Maschinengehäuse), **Kethra** Kupfer/Bernstein, **Vorr**
Schrott/Glut, **Geometer** Basalt/Weiß.

## Die zwei Fraktionen

| | **Händlergilde** (Kethra) | **Aschenclan** (Vorr) |
|---|---|---|
| Sitz | Karawanserei im Marsorbit (Station) | Nest auf Deimos (ausgeschlachtetes Wrack in einer großen Senke) |
| Ruf am Anfang | Neutral | Feind |
| Wer handelt | Händler in der Markthalle | Hehler im Schwarzmarkt-Raum des Nests; bei „Freund“ die **Schrottkönigin** selbst |
| Kaufen gern | Rohstoffe der Planeten: Helium-3, Titan, Olivin, Selenit | Treibstoff, Sauerstoff, Essen, Waffen, Händlersiegel |
| Verkaufen | Fortschritt und Reichweite (s. u.) | Kampf, Bewegung und Abkürzungen (s. u.) |
| Währung | **Geometer-Splitter** (beide nehmen sie; liegen in Wracks, fallen bei Gegnern, gibt es für Rohstoffe) | dieselbe |

## Ruf

Jeder Spieler hat je Fraktion einen Wert von −100 bis +100 (Spielerdaten, kein Gruppenruf). Die beiden Werte sind
**unabhängig** (Nutzer): Man kann mit Aufwand mit beiden befreundet sein. Wer einer Fraktion schadet, verliert bei
ihr Ruf; das reicht als Spannung.

| Stufe | Wert | Verhalten der Fraktion |
|---|---|---|
| **Feind** | ≤ −30 | greift an, sobald sie dich sieht; Stationswachen schießen; kein Handel |
| **Neutral** | −29 … 29 | lässt dich in Ruhe, solange du sie nicht angreifst (wie Piglins); Grundangebot |
| **Bekannt** | 30 … 69 | lässt dich in den inneren Bereich (Gilde: oberes Deck; Aschenclan: Schwarzmarkt-Raum öffnet sich); mehr Ware |
| **Freund** | ≥ 70 | ihre Leute helfen dir in der Nähe gegen Angreifer; beste Ware, ein wenig Rabatt |

**Wie sich der Ruf ändert (Vorschlag, Zahlen beim Bauen abstimmen):**

| Tat | Gilde | Aschenclan |
|---|---|---|
| mit der Fraktion handeln | +1 je Handel | +1 je Handel |
| **Aschenmarke** (Beute von Plünderern) bei der Gilde abgeben (Kopfgeld) | +3 | – |
| **Händlersiegel** (Beute von Gilden-Wachen) beim Aschenclan abgeben | – | +3 |
| **Tribut** am Schrein vor dem Nest (Splitter, Treibstoff) – der Weg aus „Feind“ | – | +2 je Gabe |
| einen Vorr des Aschenclans töten | – | −5 |
| eine Wache oder einen Händler der Gilde schlagen / töten | −10 / −25 | – |
| **Krone der Schrottkönigin** (Beute des Bosses) bei der Gilde abgeben | +30 | – |
| die Schrottkönigin besiegen | – | −60 |

- **Anzeige:** Nachricht beim Wechsel der Stufe („Der Aschenclan duldet dich jetzt.“), die Stufe steht im Titel des
  Handelsbildschirms.
- Kein langsames Zurückfallen des Rufs (einfach halten); später möglich, falls es sich zu leicht anfühlt.

## Was sie verkaufen

| Stufe | Händlergilde | Aschenclan |
|---|---|---|
| Neutral | Treibstoff und Sauerstoff nachfüllen; Kethra-Bauklötze (Kupferplatten, Bernsteinlampe); **kauft** Planeten-Rohstoffe für Splitter | **Hehlerware**: gestohlene menschliche Schiffsteile (Triebwerk, Tank, Steuerstand) billiger, als man sie baut |
| Bekannt | **Sternkarten** (Navigationsziel zu einem Wrack mit Beute); Ersatzteile zum fairen Preis | **Enterhaken** (zieht dich an einen Block, bei geringer Schwerkraft weit); **Splitterwerfer** (Fernwaffe) |
| Freund | **Sprungkristall** (hat heute kein Rezept, `docs/PLAN.md` Teil 15); Rabatt; Wachen beschützen dich an Bord der Station | **Plünderer-Rüstung** (kaum Rückstoß); **zahme Bergungsdrohne** (sammelt Items wie ein Hilfsgeist und bringt sie dir); die Schrottkönigin handelt statt zu kämpfen |

## Aufträge (später, eigener Entwurf)

Nutzerwunsch: Später geben beide Fraktionen Aufträge, zum Beispiel **eine Anzahl Gegner der anderen Fraktion töten**.
Ideen für den Entwurf: Auftragsbrett in der Karawanserei und im Nest; Arten Kopfgeld (N Gegner der anderen Fraktion),
Lieferung (N Rohstoffe), Bergung (Kiste aus einem Wrack holen, Ziel per Sternkarte); Lohn Ruf und Splitter. Ein
Kopfgeld-Auftrag senkt so von selbst den Ruf bei der anderen Fraktion (Gegner töten kostet dort Ruf).

## Orte

### Wracks auf den Planeten

| Wrack | Wo | Häufigkeit (Vorschlag) | Was drin ist |
|---|---|---|---|
| **Rettungskapsel** (≈ 8 Blöcke) | Mond, Mare | ≈ eine je 1.500 × 1.500 | eine Kiste, Splitter |
| **Kethra-Kreuzer** (≈ 30–40 Blöcke, in Teilen) | Mars: Tiefland, Dünenfelder, Schluchten; halb unter Sand | ≈ eine je 3.000 × 3.000 | 2–3 Kisten; manchmal schlachten Vorr es gerade aus (Hinterhalt, bei „Feind“) |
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
  heißt „Schrecken“). Ein ausgeschlachtetes Kethra-Wrack, halb in den Staub gegraben; Gänge, Räume mit Spawnern und
  Kisten (Muster der Lavaröhre), dazu ein **Schwarzmarkt-Raum** und vor dem Eingang der **Tribut-Schrein**.
- Je nach Ruf ein anderer Ort: Bei „Feind“ ein Dungeon, ab „Neutral“ laufen die Vorr friedlich herum, ab „Bekannt“
  öffnet sich der Schwarzmarkt.
- **Boss: die Schrottkönigin**, eine große Vorr in einem Laufpanzer aus menschlichen Schiffsteilen
  (Maschinengehäuse, Triebwerksglocken). Phase 1 Panzer (Enterhaken, Flammenstoß aus der Glocke), Phase 2 zu Fuß
  (schnell, ruft Drohnen). Kampf nur bei „Feind“ oder wenn man sie angreift; neu rufbar wie der Koloss. Bei „Freund“
  handelt sie.

## Kämpfen

Zu Fuß (Nutzer); Schiffskampf kommt später als eigener Entwurf.

| Gegner (Vorr, Aschenclan) | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|
| **Plünderer** | Nahkampf, wirft einen Enterhaken und zieht den Spieler heran (bei geringer Schwerkraft weit) | 24 Leben, 5 Schaden | Splitter, Aschenmarke |
| **Splitterschütze** | hält Abstand, schießt Geometer-Splitter (leuchtende Spur) | 18 Leben, 4 Schaden | Splitter, Aschenmarke |
| **Schildträger** | erbeutetes Hüllenstück als Schild vorn, nur von der Seite verwundbar | 40 Leben, 6 Schaden | Splitter, Eisen, Aschenmarke |
| **Bergungsdrohne** | kleiner Flieger (Vorr-Technik), stiehlt einen Gegenstand aus dem Inventar und flieht; besiegen gibt ihn zurück | 8 Leben | der gestohlene Gegenstand |

- **Gilden-Wache** (Kethra): kämpft nur, wenn man bei der Gilde „Feind“ ist oder auf der Station angreift; Beute
  Splitter, Händlersiegel.
- Wie alle Kreaturen: GeckoLib, gemalte Texturen, Leuchten (Bernstein bei den Kethra, Glut bei den Vorr), Partikel.

## Neue Inhalte (Liste)

| Art | Inhalt |
|---|---|
| Kreaturen | Kethra: Händler, Wache. Vorr: Plünderer, Splitterschütze, Schildträger, Hehler, Bergungsdrohne (wild und zahm), Schrottkönigin (Boss) |
| Items | Geometer-Splitter, Aschenmarke, Händlersiegel, Krone der Schrottkönigin, Sternkarte, Enterhaken, Splitterwerfer, Plünderer-Rüstung |
| Blöcke | Kethra-Kupferplatten (wenige Varianten), Bernsteinlampe, Notsender, Tribut-Schrein |
| Strukturen | Rettungskapsel (Mond), Kethra-Kreuzer (Mars), Arche (Mars, einmal), Nest (Deimos) |
| Stationen | Lauschposten (Mondorbit), Karawanserei (Marsorbit), als Werft-Schiffe aus Vorlage |
| Sonstiges | Ruf je Spieler und Fraktion (Spielerdaten), Handelsangebote je Stufe, Texte `en_us`/`de_de`, Beutetabellen |

## Reihenfolge (je ein eigener Teil, `docs/PLAN.md` Teil 16)

1. **16a Wracks:** Splitter, Rettungskapsel (Mond), Kethra-Kreuzer (Mars), Notsender, Beute. Noch keine Kreatur nötig.
   Eignet sich als Sonnet-Auftrag (Aufwand hoch, wie der Frachter).
2. **16b Kreaturen-Entwurf** für Kethra und Vorr (Aussehen zur Auswahl), danach Modelle und Texturen.
3. **16c Gilde:** Händler, Wachen, Karawanserei im Marsorbit, Lauschposten im Mondorbit, **Ruf-System**, Handel mit Stufen.
4. **16d Aschenclan:** Vorr-Gegner, Nest auf Deimos mit Schwarzmarkt und Tribut-Schrein, Schrottkönigin, eigene Ware.
5. **16e Die Arche** in Cydonia.
6. Später, je eigener Entwurf: **Aufträge** beider Fraktionen; **Schiffskampf** (Waffenblöcke, Vorr-Schiffe mit dem
   vorhandenen Autopiloten); Vorr-Stationen im Asteroidengürtel.

## Entscheidungen (Nutzer, 10.12.2026)

1. Keine Lore mit Infotafeln, Übersetzer oder Spur; Fraktionen mit Händlern und Bösen.
2. **Kampf zu Fuß** jetzt, Schiffskampf später.
3. **Zwei verschiedene Arten:** Kethra (Gilde) und Vorr (Aschenclan).
4. **Ruf unabhängig** je Fraktion; man kann sich auch mit dem Aschenclan anfreunden, der dann andere Ware verkauft.
   Später **Aufträge**, z. B. Gegner der anderen Fraktion töten.
5. **Alle Orte:** Wracks auf Mond und Mars, Lauschposten und Karawanserei, Nest auf Deimos mit Boss, Arche in Cydonia.

## Quellen

Space Engineers: [Economy 2](https://support.keenswh.com/spaceengineers/pc/announcement/update-1-209-economy-2) ·
Empyrion: [NPC Faction Standing](https://empyriononline.com/posts/285679/) ·
Starsector: [Domain Exploration Derelict](https://starsector.wiki.gg/wiki/Domain_Exploration_Derelict),
[Remnant Battlestation](https://starsector.wiki.gg/wiki/Remnant_Battlestation) ·
Starfield: [Encounters und Wracks](https://wccftech.com/starfield-dev-teases-encounters-with-legendary-ships-and-abandoned-shipwrecks/),
[Entern](https://www.pcgamer.com/for-the-best-starfield-experience-dont-blow-up-enemy-ships-board-them) ·
No Man's Sky: [Korvax](https://nomanssky.fandom.com/wiki/Colossal_Archive_Lore_-_Korvax) ·
Elite Dangerous: [Guardian-Thargoid Battlefield](https://elitedangerous.com/news/galnet/guardian-thargoid-battlefield-discovered) ·
Minecraft-Mods: [Rapa Cosmo (Händler-Aliens)](https://modrinth.com/mod/tXmWyvGy),
[Interstellar Structures (UFO-Wracks)](https://www.curseforge.com/minecraft/data-packs/interstellar-structures) ·
Echt: [Gesicht auf dem Mars / Cydonia](https://www.esa.int/ESA_Multimedia/Images/2006/09/Face_on_Mars_in_Cydonia_region)
