# Entwurf: Aliens – die Kethra, ihre Stationen, Wracks und die Geometer

Status: **Entwurf zur Auswahl** (10.12.2026). Nichts davon wird gebaut, bevor der Nutzer die Entscheidungen unten
getroffen hat. Namen sind Arbeitstitel. Betrifft nur schon freigegebene Körper (Mond, Mars, Phobos, Deimos) und den
Systemraum; alles auf weiteren Körpern braucht deren Steckbrief (`docs/ENTWURF.md` 6.6).

## Idee in einem Satz

Ein Nomadenvolk, die **Kethra**, ist vor Generationen einem Signal ins Sonnensystem gefolgt: dem Monolithen auf
Phobos, gebaut von den längst verschwundenen **Geometern**, die auch die Kerne unter dem Mond hinterlassen haben.
Heute handeln die einen Kethra aus Stationen im Orbit, die anderen plündern, und ihre Wracks liegen auf Mond und Mars.
Wer ihre Schrift lesen lernt, folgt einer Spur von Wrack zu Wrack bis zur Wahrheit über das Signal.

## Was die Recherche gezeigt hat (und was wir davon nehmen)

| Vorbild | Was dort wirkt | Für SpaceRS |
|---|---|---|
| No Man's Sky (Gek, Korvax, Vy'keen) | fremde Sprache Wort für Wort lernen, Monolithen mit Lore | Kethra-Schrift zuerst unlesbar, Übersetzer macht sie lesbar |
| Outer Wilds (Nomai) | Geschichte nur aus Texten in Ruinen, Reihenfolge frei, Texte sind zugleich Hinweise | Logbücher verraten Orte; man kann sie in beliebiger Reihenfolge finden |
| Elite Dangerous (Guardians, Thargoiden) | uraltes verschwundenes Volk + lebende Fremde, Schlachtfelder als Lore | Geometer (alt, weg) + Kethra (heute, zwei Seiten) |
| Starsector (Derelicts, Remnant) | Wracks verraten weitere Wracks, die Spur endet an einer großen Station; alte Abwehr bewacht Beute | **Spur**: jedes Logbuch kann ein Navi-Ziel freischalten |
| Stellaris (Precursor-Ketten) | Fundstellen als Kapitel einer Geschichte, am Ende eine große Belohnung | Erfolge als Kapitel, am Ende die Arche |
| Space Engineers (Economy) | Handelsstationen, Piraten immer feindlich, Ruf öffnet Rabatte | Händler-Clan freundlich, Plünderer-Clan feindlich, einfacher Ruf |
| Starfield (Derelicts) | handgebaute Wracks erzählen kleine Tragödien; vorlagenhafte Absturzstellen fallen negativ auf | jedes Wrack mit eigener kleiner Geschichte, Form wie beim Frachter mit Seed-Abwechslung |
| Dark Souls / Hollow Knight | Lore in Gegenstandstexten und Umgebung, man darf sie ignorieren | Lore steckt in Tooltips und Wänden, nie Pflicht |

## Die Geschichte (Zeitstrahl, Spieler erfährt sie nur in Bruchstücken)

1. **Vor Jahrmillionen – die Geometer.** Niemand weiß, wie sie aussahen; man kennt nur ihre Bauten: vollkommene
   Körper aus dunklem Basalt mit leuchtenden Fugen. Der **Kern** (Ikosaeder) und seine **Trabanten** (Oktaeder) unter
   dem Mond sind von ihnen, ebenso der **Monolith** auf Phobos. Der Monolith ist ein Leuchtfeuer, das bis heute
   „singt“ (ein Funksignal in alle Richtungen).
2. **Vor ≈ 400 Kethra-Generationen – die Kethra brechen auf.** Ihre Heimatwelt ist verloren (warum, bleibt offen), sie
   leben nur noch in Schiffen. Sie folgen dem Lied des Monolithen und erreichen unser System.
3. **Der Absturz der Flotte.** Wer tief über das Mare des Mondes flog, wurde vom Gezeitensog eines Kerns
   heruntergezogen (die Phase 2 des Kern-Kampfs ist genau dieser Sog). Daher die Wracks auf dem Mond: „Wir sind nicht
   abgestürzt. Wir wurden geholt.“ Das Archenschiff der Flotte zerschellt auf dem Mars.
4. **Die Spaltung.** Der **Händler-Clan** glaubt, das Erbe der Geometer müsse studiert und getauscht werden, und baut
   eine Station im Marsorbit. Der **Aschenclan** (Plünderer) nimmt sich, was er findet, auch von anderen Völkern, und
   hat sein Nest auf Deimos.
5. **Vor Kurzem – eine menschliche Expedition.** Der gestrandete Frachter auf Phobos gehört ihr. Er wurde vom
   Aschenclan abgeschossen; das Logbuch des Kapitäns ist der erste Hinweis auf die Kethra.
6. **Die Auflösung (in der Arche):** Die Kerne sind keine Gefängnisse, sondern **Prüfungen**. Die Geometer haben das
   Leuchtfeuer für „die, die die Monde der roten Welt erreichen“ gesetzt, und der Mondkern, den man beim Kern gewinnt,
   ist ihr Geschenk. Die Arche hält eine Geometer-Sternkarte: der Haken für das spätere zweite Sternsystem (Sprungantrieb).

## Die Kethra (Aussehen als Vorschlag; eigener Kreaturen-Entwurf nach Skill `spacers-creatures` folgt)

- Schlank, etwas größer als ein Spieler, vier Arme (zwei kräftige, zwei feine), langer Hals; der Kopf ist eine
  Art **Laterne** mit warm leuchtendem Inneren, das beim „Sprechen“ pulsiert.
- **Sprache ohne Worte:** Klick- und Zirplaute, dazu steigen beim Sprechen **Glyphen** auf (die Vanilla-Partikel des
  Zaubertischs, das „Standard Galactic Alphabet“). Ihre Schrift ist dieselbe Glyphenschrift (Vanilla-Schriftart `alt`).
- **Stil der Kethra-Technik:** Flickwerk aus allem, was sie fanden: grünspaniges Kupfer, bernsteinfarbenes Licht,
  Stoffbahnen, dazwischen erbeutete Geometer-Platten (Basalt mit Leuchtfugen) als Energiequelle. Damit sind drei
  Stile klar getrennt: **Menschen** graublau (Maschinengehäuse), **Kethra** Kupfer/Bernstein, **Geometer** Basalt/Weiß.
- Händler tragen helle Tücher, der Aschenclan schwarzrot bemalte Platten und Teile menschlicher Schiffe.

## Was man findet

### Wracks auf den Planeten

| Wrack | Wo | Häufigkeit (Vorschlag) | Kleine Geschichte |
|---|---|---|---|
| **Rettungskapsel** (≈ 8 Blöcke) | Mond, Mare, oft nahe Einsturzlöchern der Lavaröhren | ≈ eine je 1.500 × 1.500 | Einzelner Pilot, Strichliste an der Wand (Tage gezählt), letzte Tafel |
| **Kethra-Kreuzer** (≈ 30–40 Blöcke, in Teilen) | Mars: Tiefland, Dünenfelder, Schluchten; halb unter Sand | ≈ eine je 3.000 × 3.000 | Mannschaft, verbarrikadierte Tür, ein Raum mit noch brennender Lampe; manchmal plündert gerade der Aschenclan (Hinterhalt) |
| **Die Arche** (einmalig, ≈ 120 Blöcke) | Mars, zwischen den Tafelbergen an der Grenze Hochland/Tiefland (dort, wo echt **Cydonia** liegt) | genau eine, `/locate` geht | Das große Schiff der Flotte. Von oben im Staub sieht die halb verschüttete Hülle aus wie ein **Gesicht**: Anspielung auf das „Gesicht auf dem Mars“ |

- Jedes Wrack hat einen **Notsender**: ein Block, der Partikel nach oben pulst und aus dem tief fliegenden Schiff zu
  sehen ist (so findet man Wracks, ohne sie zu suchen).
- Bau wie der Frachter: Plan als reine Rechnung, Seed-Abwechslung (Lage, Spiegelung, Drehung, fehlende Teile).

### Stationen im All

Eine Station ist ein Schiff ohne Triebwerke in der Werft (`docs/ENTWURF.md` 7). Schiffe nahe einem Körper bleiben
schon heute bei ihm (`Space.bodyMotion`), eine Station im Marsorbit zieht also mit dem Mars mit.

| Station | Wo | Was dort ist |
|---|---|---|
| **Lauschposten** (verlassen) | Mondorbit | Klein, dunkel, ohne Luft. Die Kethra haben von hier die Erde beobachtet. Lore, eine Kiste, das erste Navi-Ziel zum Mars. Erster Kontakt ohne Handel |
| **Karawanserei** (Händler-Clan) | Marsorbit | Landedeck mit Leuchtfeuer, Luft und eigene Schwerkraft (Geometer-Platten!), Markthalle mit 3–5 Händlern, Wachen, Relikt-Schrein mit Lore |
| (später) Plünderer-Stationen | Asteroidengürtel | erst mit dessen Steckbrief |

### Das Nest des Aschenclans (Deimos)

- In einer der zwei großen Senken auf Deimos (echt heißen die zwei benannten Krater **Swift** und **Voltaire**; Deimos
  heißt „Schrecken“). Ein umgebautes Kethra-Wrack, halb in den Staub gegraben, mit Gängen, Räumen mit Spawnern und
  Kisten (Muster der Lavaröhre).
- **Boss: die Schrottkönigin** (Vorschlag): sitzt in einem Laufpanzer aus menschlichen Schiffsteilen
  (Maschinengehäuse, Triebwerksglocken). Phase 1 Panzer (Enterhaken, Flammenstoß aus der Glocke), Phase 2 zu Fuß
  (schnell, ruft Drohnen). Neu rufbar wie der Koloss.

## Handeln

- **Händler-Entity** mit dem Vanilla-Handelsbildschirm (wie Dorfbewohner), damit nichts Neues gelernt werden muss.
- **Währung: Geometer-Splitter.** Fallen bei Plünderern und Wächtern, liegen in Wracks und Ruinen. Damit hängen Kampf
  und Handel zusammen. Dazu nehmen sie Rohstoffe der Planeten (Helium-3, Titan, Olivin, Selenit).
- **Was sie verkaufen:**
  - **Übersetzer** (macht Kethra-Schrift lesbar, s. u.) – das Erste, was man kaufen will.
  - **Sternkarten**: schalten im Navigationscomputer ein Ziel frei (Wrack, Nest, Arche).
  - **Sprungkristall**: hat heute kein Rezept (`docs/PLAN.md`, Teil 15); die Kethra wären die Quelle.
  - Treibstoff und Sauerstoff nachfüllen (Raststation im All), Kethra-Bauklötze (Kupferplatten, Bernsteinlampe).
- **Ruf** (einfach, drei Stufen je Spieler): Händler angreifen → Station feindlich, Wachen greifen an, bis man eine
  Strafe in Splittern zahlt. Plünderer und die Schrottkönigin besiegen, Logbücher abgeben → „Freund“: bessere Preise
  und ein zusätzliches Angebot.

## Kämpfen

Zu Fuß (Vorschlag für den ersten Ausbau; Schiffskampf siehe Entscheidung 1):

| Gegner (Aschenclan) | Verhalten | Werte (Vorschlag) | Beute |
|---|---|---|---|
| **Plünderer** | Nahkampf, wirft einen **Enterhaken** und zieht den Spieler heran (bei geringer Schwerkraft weit) | 24 Leben, 5 Schaden | Splitter, Kupfer |
| **Splitterschütze** | hält Abstand, schießt Geometer-Splitter (leuchtende Spur) | 18 Leben, 4 Schaden | Splitter |
| **Schildträger** | trägt ein erbeutetes Hüllenstück als Schild vorn, nur von der Seite verwundbar | 40 Leben, 6 Schaden | Splitter, Eisen |
| **Bergungsdrohne** | kleiner Flieger, **stiehlt einen Gegenstand** aus dem Inventar und flieht; besiegen gibt ihn zurück | 8 Leben | der gestohlene Gegenstand |

- Wo: im Nest auf Deimos, als Hinterhalt an manchen Mars-Wracks, als Wachen der Karawanserei (nur bei schlechtem Ruf).
- Wie alle Gegner: GeckoLib, gemalte Texturen, Leuchten (Bernstein bei Händlern, Glut bei Plünderern), Partikel.

## Wie die Lore erzählt wird

1. **Datentafeln** (Item, je eine Geschichte): Der Tooltip zeigt den Text in Kethra-Glyphen. Mit **Übersetzer** im
   Inventar steht dort der englische bzw. deutsche Text. Gut 20 kurze Fragmente aus verschiedenen Blickwinkeln
   (Pilotin, Händler, Plünderer, Kind an Bord der Arche, der menschliche Kapitän). Ton, zwei Beispiele:
   - „Tag 31. Der Sog kam aus dem Basalt. Ras sagt, das Ding unter dem Mare atmet. Wir sind nicht abgestürzt. Wir
     wurden geholt.“
   - „Tag 40. Luft für neun Tage. Ich zähle trotzdem weiter.“ (daneben die Strichliste an der Wand)
2. **Spur wie in Starsector:** Manche Tafeln enthalten Koordinaten. Rechtsklick an einem Navigationscomputer setzt
   das Ziel (Mondkapsel → Lauschposten → Karawanserei → Arche → Nest). So führt die Geschichte durch die Inhalte,
   ohne Questsystem.
3. **Umgebung:** Strichlisten, Barrikaden, eine einzige noch brennende Lampe, verstreute Fracht, Schleifspuren.
4. **Erfolge als Kapitel:** „Erstkontakt“, „Lesen lernen“, „Die Arche“, „Asche“ (Schrottkönigin besiegt).
5. Vorhandenes bekommt Sätze dazu (Vorschlag): der Monolith (Rechtsklick mit Übersetzer), die Kern-Trophäe, ein
   Logbuch in der Kapitänskiste des Phobos-Frachters.

## Neue Inhalte (Liste, Umfang je nach Auswahl)

| Art | Inhalt |
|---|---|
| Kreaturen | Kethra-Händler, Kethra-Wache, Plünderer, Splitterschütze, Schildträger, Bergungsdrohne, Schrottkönigin (Boss) |
| Items | Geometer-Splitter, Datentafel (eine Item-Art, Text über Komponente), Übersetzer, Sternkarte |
| Blöcke | Kethra-Kupferplatten (wenige Varianten), Bernsteinlampe, Notsender, Geometer-Platte (Energieblock der Station) |
| Strukturen | Rettungskapsel (Mond), Kethra-Kreuzer (Mars), Arche (Mars, einmal), Nest (Deimos) |
| Stationen | Lauschposten (Mondorbit), Karawanserei (Marsorbit), als Werft-Schiffe aus Vorlage |
| Sonstiges | Handelsangebote, Ruf, Erfolge, Texte `en_us`/`de_de`, Beutetabellen |

## Reihenfolge (Vorschlag, je ein eigener Teil)

1. **Lore und Wracks:** Datentafeln, Übersetzer, Splitter, Rettungskapsel (Mond), Kethra-Kreuzer (Mars), Notsender.
   Noch keine Kethra-Kreatur nötig. Der Strukturbau eignet sich als Sonnet-Auftrag (Aufwand hoch, wie der Frachter).
2. **Kreaturen-Entwurf Kethra** (Aussehen zur Auswahl), dann Händler und **Karawanserei** im Marsorbit,
   Lauschposten im Mondorbit, Handel, Sternkarten, Sprungkristall.
3. **Aschenclan:** Gegner, Nest auf Deimos, Schrottkönigin, Ruf.
4. **Die Arche** in Cydonia mit der Auflösung.
5. Später, eigener Entwurf: Schiffskampf (Waffenblöcke, Plünderer-Schiffe mit dem vorhandenen Autopiloten),
   Plünderer-Stationen im Asteroidengürtel, das zweite Sternsystem.

## Offene Entscheidungen (Nutzer)

1. **Kämpfen:** nur zu Fuß, Schiffskampf später als eigener Entwurf (empfohlen) – oder Schiffskampf jetzt mitplanen?
2. **Wer sind die Aliens:** ein Volk mit zwei Clans (empfohlen) – oder zwei verschiedene Arten (Händler und
   Plünderer sehen ganz anders aus) – oder zusätzlich Geometer-Wächter (Maschinen) als dritte Seite?
3. **Was davon:** Rettungskapseln, Kreuzer-Wracks, Arche, Lauschposten, Karawanserei, Nest mit Boss, Logbuch im
   Phobos-Frachter.
4. **Schrift:** erst unlesbare Glyphen, Übersetzer kaufen (empfohlen) – oder gleich lesbar.

## Quellen

No Man's Sky: [Colossal Archive Lore – Korvax](https://nomanssky.fandom.com/wiki/Colossal_Archive_Lore_-_Korvax),
[Sprachen lernen](https://gamepressure.com/nomanssky/how-to-learn-languages/zcb2e3) ·
Outer Wilds: [GDC Narrative Review](https://media.gdcvault.com/GDC+2021/AndrewWoodward_Game+Narrative+Review_OuterWilds+(2).pdf),
[Wikipedia](https://en.wikipedia.org/wiki/Outer_Wilds) ·
Elite Dangerous: [Guardian-Thargoid Battlefield](https://elitedangerous.com/news/galnet/guardian-thargoid-battlefield-discovered) ·
Starsector: [Domain Exploration Derelict](https://starsector.wiki.gg/wiki/Domain_Exploration_Derelict),
[Remnant Battlestation](https://starsector.wiki.gg/wiki/Remnant_Battlestation) ·
Stellaris: [Dev Diary 145 Archaeology](https://admin-forum.paradoxplaza.com/forum/developer-diary/stellaris-dev-diary-145-archaeology.1170190) ·
Space Engineers: [Economy 2](https://support.keenswh.com/spaceengineers/pc/announcement/update-1-209-economy-2) ·
Starfield: [Encounters und Wracks](https://wccftech.com/starfield-dev-teases-encounters-with-legendary-ships-and-abandoned-shipwrecks/),
[Entern](https://www.pcgamer.com/for-the-best-starfield-experience-dont-blow-up-enemy-ships-board-them) ·
Dark Souls: [Narrative Design](https://gamedeveloper.com/design/narrative-design-in-dark-souls) ·
Starbound: [Ancient](https://starbounder.org/Ancient) ·
Minecraft-Mods: [Rapa Cosmo (Händler-Aliens)](https://modrinth.com/mod/tXmWyvGy),
[Interstellar Structures (UFO-Wracks)](https://www.curseforge.com/minecraft/data-packs/interstellar-structures) ·
Echt: [Gesicht auf dem Mars / Cydonia](https://www.esa.int/ESA_Multimedia/Images/2006/09/Face_on_Mars_in_Cydonia_region),
[‘Oumuamua als Sonde?](https://www.scientificamerican.com/blog/life-unbounded/the-oumuamua-legacy/)
