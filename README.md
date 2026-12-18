# SpaceRS

Weltraum-Mod für **Minecraft 26.3 / NeoForge**: Raumschiffe aus echten Blöcken bauen und damit ohne Auswahlmenü direkt
ins All und zu anderen Planeten fliegen.

**Stand (18.12.2026):** **13za Kallisto-Gelände erledigt (18.12.2026):** Dimension `spacers:callisto` (35.000 × 35.000, 1,24 m/s², keine Luft, Tag −110 °C, Nacht −190 °C, 60-Minuten-Tag, Weltraumgrenze 600), Jupiter fest am Himmel (≈ 23°, mit Bändern und Phasen, Finsternisse im Jupiterschatten), die anderen Monde am Himmel. Höhenfeld `world/CallistoTerrain` (JUnit, 6 Tests): flache Kraterebene mit Zentralgruben, Valhalla (helle Becken-Eis-Mitte auf y 66, vier Rücken 7–10 hoch, außen Steilstufen 14–20 hoch mit Graben davor, gemessen per RCON) und Asgard, Palimpseste, sechs Kraterketten, Felder von Eiszacken 8–25 hoch; Reif auf Kraterrändern, Zackenspitzen und im Polgebiet als eigenes Feature (`world/HoarfrostFeature`, nach echter Blockhöhe, weil das Dichteraster schmale Zacken verschmiert). Blöcke Kallistostaub, Eisgestein, Reif, Becken-Eis; Eisgestein + Eimer → Wassereimer (Crafter geprüft), Wasser gefriert beim Ausgießen (Testclient). Valhalla und Asgard auch auf der Kugel im All. ([Jupiter](docs/bilder/teil13za-jupiter-am-himmel.png), [Valhalla](docs/bilder/teil13za-valhalla.png), [Eiszacken](docs/bilder/teil13za-eiszacken.png)). Offen: Anflug mit echtem Schiff (`docs/TODO.md` 17m). Davor: **13z4 Sturmleviathan erledigt (18.12.2026):** Neben dem Steigrohr auf dem Raffineriedeck steht der **Sturmaltar**; ein Helium-3 darauf ruft den **Sturmleviathan** (`mob/StormLeviathan`, 400 Leben, höchstens 20 Schaden je Treffer), einen riesigen Sturmrochen mit wogenden Flügelflossen, Kopflappen, Peitschenschwanz mit Stachel und Wolkenschleppe. Er kreist im Abstand 48 um den Altar und stößt alle 10 s auf einen Spieler herab (8 Schaden). Phase 1: wirft je 2 Wolkenjäger ab (höchstens 4). Phase 2 (unter 60 % Leben): Böen (6-s-Zyklus, 2 s Ruhe) drücken Spieler nach außen und im Kreis – nicht, wer sich an einer Kette oder Leiter hält oder auf einem Schiff steht –, Schiffe in der Arena treiben mit 8 m/s² weg. Phase 3 (unter 30 %): die Sturmorgane auf dem Rücken leuchten, alle 4,5 s schlägt nach einem Warnring aus Funken ein Blitzatem ein (7 Schaden, Langsamkeit), dazu fällt Eishagel. Ist kein Spieler in der Arena (64 Blöcke), heilt er nach 5 s und zieht nach 60 s ab. Beute: Leviathan-Trophäe und 24–40 Helium-3, Fortschritt „Auge des Sturms“. Gemessen: Kreisradius ≈ 40–43 bei Ring 42 (jetzt 48), Stoß 16,8 → 10,8 Leben ohne Resistenz, freier Spieler in Phase 2 ≈ 1 Block in 0,5 s nach außen, an einer Kette 8 s ohne Bewegung, Schiff aus 15 Titanhüllen in 0,5 s x +1,7 / z +0,86 (nach außen und im Kreis), nach 1.200 Ticks ohne Spieler verschwunden. Das Gasegel aus 13z3 ist jetzt heller (Haut zu 85 % deckend statt fast schwarz) ([Bild](docs/bilder/teil13z4-sturmleviathan.png)). Davor **13z3 Gasegel erledigt (18.12.2026):** In der Gasraffinerie nisten **Gasegel** (`JupiterMob.GasLeech`, 16 Leben, 3 Schaden): aufgeblähte, durchscheinende Egel mit leuchtender Gasblase, friedlich (saufen an den Tanks, wehren sich nur, wenn getroffen), solange der Brenner nicht brennt; brennt er, greifen sie Spieler an und lassen wieder ab, wenn er erlischt. Beim Tod platzen sie mit einer Stichflamme (Wesen in 2 Blöcken brennen 4 s, keine Blockschäden, andere Gasegel nicht). Beute: Wasserstoffeimer (30 %), Helium-3 (10 %, nur vom Spieler). Eigener Spawner an der Raffinerie (höchstens 6 in 40 Blöcken, Tag und Nacht, nur mit Spieler in 90 Blöcken). Gemessen am Server: Rückschlag auf NoAI-Zombie (1000 Leben) 3 Schaden je Treffer; Tod in 1,5 Blöcken setzte Zombie in Brand, Nachbarn in 3 Blöcken und anderes Gasegel nicht, Deckblock blieb Luft; mit Spieler 6 Gasegel in 40 s, bei unbrennendem Brenner kein Ziel, nach `setblock … lit=true` 3 Ziele auf den Spieler, nach Erlöschen keines ([Bild](docs/bilder/teil13z3-gasegel.png)). Teil 13z2 (Jupiter-Kreaturen, zweiter Teil) erledigt: Tief unten in den Wasserwolken hängen sich gepanzerte **Tiefenfresser** an Schiffe und beißen Hüllenblöcke heraus (Kisten, Tanks und Maschinen lassen sie in Ruhe); mit jedem Bissen wächst ihnen eine Platte aus Schiffsmetall, und schwer verletzt tauchen sie unter die Druckgrenze ab. In den Gewitterwolken laden sich **Blitzaale** an Blitzen und an den Akkus angedockter Schiffe auf und entladen sich dann auf alles in 4 Blöcken. In den Ammoniakwolken umschwirren Schwärme von **Eisschwärmern** den Spieler und frieren ihn ein, und über den Polen gleiten lautlose **Polarlichtgeister** heran, die den Sauerstoff aus dem Anzug saugen ([Bild](docs/bilder/teil13z2-jupiter-kreaturen.png)). Davor Teil 13z1 (Jupiter-Kreaturen, erster Teil) erledigt: In den Ammoniak- und braunen Wolken treibt der **Floater**, eine riesige Gasblase (10 × 5 Blöcke) mit Bändern wie der Planet, langsam mit dem Wind seines Bandes. Auf seinem Rücken kann man stehen – solange jemand oben steht, hält er still. Mit einem leeren Eimer gibt er Wasserstoff (alle 5 Minuten, Blasen aus den Ventilen zeigen: bereit); getroffen sinkt er eine Weile. Um ihn schweben Schwärme leuchtender **Sinklinge**, die er aus der Luft seiht. Rudel von **Wolkenjägern** (tintenfischartige Raubflieger) kreisen im Nebel, stoßen herab (5 Schaden, nur kleiner Stoß – ein Sturz vom Schiff wäre tödlich) und schießen davon; sie jagen auch Floater. Ein eigener Spawner hält um jeden Spieler in den Wolken die Arten seiner Schicht vorrätig, Jäger nachts, am Tag selten ([Bild](docs/bilder/teil13z1-jupiter-kreaturen.png), [auf dem Floater](docs/bilder/teil13z1-auf-dem-floater.png)). Davor Teil 13y2 (Jupiter-Bauwerke an festen Orten): Im stillen Auge des Roten Flecks (x 0, z 9.200, y 400) hängt eine verlassene Gasraffinerie unter einem riesigen weiß-orangen Heißgasballon. Wer über die Leiter zum Brenner hinaufsteigt und ihn mit einem Treibstoffeimer anzündet, bekommt etwa zwei Minuten lang Wasserstoff in die Tanks aller Schiffe am Andockplatz (50 mB/s) und ab und zu Helium-3 ins Fass neben dem Brenner. In den Augen der 13 Ringzyklone an den Polen schweben zerbrochene Tanker mit Kugeltanks und Logbuch. Ketten hängen jetzt bei allen Jupiter-Bauwerken senkrecht, schräge Leinen sind lückenlose Gitterlinien ([Leinen](docs/bilder/teil13y2-leinen.png)), und im Observatorium liegt eine Karte zur Raffinerie ([Raffinerie](docs/bilder/teil13y2-raffinerie.png), [Brenner](docs/bilder/teil13y2-brenner.png), [Wrack](docs/bilder/teil13y2-wrack.png), [im Nebel](docs/bilder/teil13y2-im-nebel.png)). Davor Teil 13y1 (verstreute Jupiter-Bauwerke) erledigt: Jupiter reicht jetzt bis y 1.023, und in seinen Wolken schweben drei Bauwerke. Knapp über der Druckgrenze hängt eine versunkene Sonde am zerrissenen Fallschirm, in den Wasserwolken steht ein Blitzkraftwerk, dessen Blitzfänger alle paar Sekunden einen Blitz anzieht und die Akkus im Haus lädt, und über den Polwolken ein Observatorium mit Kuppel und Fernrohr unter dem Polarlicht, dicht mit Bett und Vorräten ([Sonde und Kraftwerk](docs/bilder/teil13y1-sonde-kraftwerk.png), [Observatorium](docs/bilder/teil13y1-observatorium.png), [im Nebel](docs/bilder/teil13y1-im-nebel.png)). Davor: Im Systemraum fällt man erst unter y −10.000 aus der Welt statt schon unter −128 (man kommt z. B. unter Jupiters Südpol, [Bild](docs/bilder/teil13x-suedpol.png)). Davor Teil 13x (polare Zyklone und Polarlicht) erledigt: Ab 65° Breite enden auf Jupiter die Bänder. Am Nordpol stehen acht Wirbel im Achteck um einen mittleren, am Südpol fünf im Fünfeck. Sie ziehen Schiffe hinein, und im Auge bläst ein Aufwind (10 m/s²), der beim Aufstieg aus der Tiefe hilft. Über den Wolken der Polgebiete wogt ein blau-violettes Polarlicht mit rosa Saum. Auf der Kugel bilden Spiralstürme dicht an dicht Achteck und Fünfeck; dafür hat der Himmelsatlas jetzt die vierfache Auflösung ([Nordpol](docs/bilder/teil13x-zyklone-kugel.png), [Polarlicht](docs/bilder/teil13x-polarlicht.png)). Davor Teil 13w (Großer Roter Fleck) erledigt: Südlich des Äquators (x 0, z 9.200, 5.400 × 3.600 Blöcke) dreht ein Wirbel gegen den Uhrzeigersinn. Er trägt Schiffe am Ring 1,5-mal so stark wie der Äquatorstrom im Kreis und drückt sie nach außen; im Auge ist es still und klar (Sicht 64 statt 24), und der Gasschöpfer fängt dort dreimal so viel Helium-3. Der Nebel ist ziegelrot, zur Mitte heller, die Wolkenoberkante liegt bis 50 Blöcke höher. Auf der Jupiterkugel im Systemraum ist der Fleck als rotes Oval zu sehen, und wer darauf zufliegt, kommt dort an: Die Eintrittsstelle folgt jetzt bei allen Körpern der Drehung der Kugel ([Kugel](docs/bilder/teil13w-fleck-kugel.png), [Ring und Auge](docs/bilder/teil13w-fleck-ring-auge.png)).
(Shaderpack Complementary) und Distant Horizons 3.4.0 auf Client und Server ([Sodium](docs/bilder/teil15-sodium.png),
[Iris](docs/bilder/teil15-iris.png), [DH auf dem Mars](docs/bilder/teil15-dh-mars.png)); Iris-Shader schaltet SpaceRS auf Mond
und im Systemraum ab (sonst Overworld-Himmel des Packs, Nutzerwahl, [Vergleich](docs/bilder/teil15-iris-vergleich.png)). Neu: Im Überleben
setzt Shift + Rechtsklick auf den Steuerstand das Schiff zusammen, der Boden darunter bleibt liegen
([Bild](docs/bilder/teil15-zusammensetzen.png)). Das Jar mit `LICENSE` und `NOTICE.md` startet auf einem frischen
Server; ein englischer Spieler-Teil steht unten. Teil 15c (07.12.2026): Im Überleben setzt jetzt ein
**Werftportal** das Schiff zusammen, eine Kranbrücke auf zwei Schienenreihen schweißt es Scheibe für Scheibe
([Bild](docs/bilder/teil15c-werftportal.png)), vorher zeigt ein Prüfbildschirm Hologramm und Kennzahlen
([Bild](docs/bilder/teil15c-pruefen.png)); Shift-Klick nur noch im Kreativmodus. Teil 15b (11.12.2026): eigene Sounds für Triebwerk,
Steuerstand, Sprung und Maschinen, Umgebungsgeräusche und Musik auf Mond und Mars; Triebwerke, Tanks, Kabel, Sprungantrieb und Steuerstand im
Maschinenstil ([Bild](docs/bilder/teil15b-schiffsbloecke.png)); leichtere Schiffsteile, Verbrauch ohne Aufrunden.
Ölkette erledigt (Zusatz, 06.12.2026): In der Oberwelt liegen Ölfelder unter Teertümpeln und (selten)
Ölsand in Wüsten und an Stränden. Eine Pumpe (3×3-Multiblock, nickt beim Fördern) holt Rohöl aus dem Boden, die
Raffinerie mit Destillationssäule macht daraus Kerosin, den Treibstoff des Raketentriebwerks; Strom kommt vom
Verbrennungsgenerator (Kohle, Holz oder Rohöl) oder Solarpanels. Der Elektrolyseur macht jetzt Wasserstoff für das
Titan-Triebwerk. Pumpe und Raffinerie sind GeckoLib-Modelle im neuen Maschinenstil (aus SQ-Nuclear und Immersive
Engineering abgeleitet). Ölfelder finden: Teertümpel rauchen, die Erde darum ist ölgetränkt, über Feldern im Meer
treibt ein Ölteppich; die Seismik-Station (Multiblock mit Fallgewicht) zeigt eine Karte mit dem Öl je Chunk im
Umkreis, der Kartograf verkauft Ölfeldkarten.
Teil 14c (Sprungantrieb) erledigt: Ein Sprungantrieb auf dem Schiff (Block, per Kabel aufgeladen, 2 MFE)
bringt das Schiff im Systemraum mit Taste J sofort zum Haltepunkt am Ziel des Navigationscomputers, samt Pilot und
Mitfahrern. Kosten wachsen mit der Entfernung: 5 FE je Block und ein Sprungkristall je angefangene 10.000 Blöcke aus
dem Inventar des Piloten (Erde → Mond ≈ 39.000 FE, 1 Kristall); die HUD-Zeile „Sprung“ zeigt sie, grün wenn bezahlbar
([bereit](docs/bilder/teil14c-sprung-bereit.png), [Ankunft](docs/bilder/teil14c-sprung-ankunft.png)). Antrieb und
Kristall haben vorerst kein Rezept.
Teil 14b (Autopilot) erledigt: Im Systemraum schaltet Taste N im Steuerstand den Autopiloten ein. Er fliegt
das Schiff mit dessen eigenen Triebwerken und Treibstoff zum Ziel des Navigationscomputers, umfliegt dabei andere Körper
(auch den, von dem es abfliegt), wendet zum Bremsen und hält gut 100 Blöcke vor der Atmosphäre an; Eintritt und Landung
fliegt der Spieler ([HUD](docs/bilder/teil14b-autopilot.png)). Abbruch durch jede Flugtaste.
Teil 14a (Navigationscomputer) erledigt: Ein Navigationscomputer auf dem Schiff (Monitor mit Tastatur)
öffnet einen Bildschirm mit zwei Tabs – „Ziele“ (alle Himmelskörper mit Steckbrief) und „Systemkarte“ (das
Sonnensystem schräg von oben wie in Galacticraft, mit Schiff, Kurslinie und Zoom in die Monde)
([Bildschirm](docs/bilder/teil14a-navigationscomputer.png)). Der gesetzte Kurs steht im Piloten-HUD mit Ziel,
Entfernung und Ankunftszeit, im Systemraum zeigt ein Marker die Richtung zum Ziel
([HUD](docs/bilder/teil14a-hud-systemraum.png)).
Teil 13d (Phobos- und Deimos-Gelände) erledigt: Die beiden Marsmonde sind landbar (`spacers:phobos`,
`spacers:deimos`): 1/20 g, Sprung 2,5 Blöcke, Weltraumgrenze y 400, ringsum begehbar (4.000 bzw. 3.000 Blöcke).
Phobos hat den Riesenkrater Stickney mit bläulichem Staub und Erdrutsch-Streifen, Scharen langer Rillen, viele kleine
Krater und Felsbrocken; Deimos ist glatt mit zugeschütteten Kratern. Kohliger Chondrit gibt Kohle. Mars steht fest am
Himmel – im Zenit über der Mitte, auf der Rückseite unter dem Horizont – mit Phasen über den Tag
([Karte](docs/bilder/teil13d-karte.png), [Stickney](docs/bilder/teil13d-stickney-karte.png),
[Rillen](docs/bilder/teil13d-rillen.png), [Mars am Horizont](docs/bilder/teil13d-mars-am-horizont.png),
[Deimos](docs/bilder/teil13d-deimos-himmel.png)). Teil 13e: ein Monolith östlich von Stickney. Teil 13g: seltene gestrandete Frachter (≈ 28 Blöcke lang, geneigt, in drei Teilen, zwei Kisten) auf Phobos und Deimos ersetzen das Sondenwrack ([Seite](docs/bilder/teil13g-frachter-seite.png), [Heck](docs/bilder/teil13g-frachter-heck.png), [andere Lage](docs/bilder/teil13g-frachter-lage-b.png)).
Teil 13i, Graphit-Stufe: 4 Graphit + Faden → 2 Kohlefaser; daraus mit Olivin, Titan und dem Titan-Triebwerk das Hochleistungstriebwerk (doppelter Schub, gleicher Verbrauch). Der Hitzeschutz (Kohlefaser, Graphit, Magmakern) rüstet den Raumanzug am Schmiedetisch (mit Kohlefaser) auf 500 °C statt 150 °C: der Merkur-Tag (430 °C) ist damit zu überstehen.
Teil 13h, Merkur: landbar (`spacers:mercury`), 430 °C am Tag, −180 °C nachts, Tag 60 Minuten; Caloris-Becken, Steilstufen, Gipfelringkrater, Mulden, Schlote, Eis in Polkratern, Graphit-Erz ([Karte](docs/bilder/teil13h-merkur-karte.png)).
Teil 13j, Merkur-Kreaturen: Glutgräber, Klippenschreiter, Aschespucker, Graphitfresser und die friedliche Muldenschnecke, die Hitze abhält ([Bild](docs/bilder/teil13j-merkur-kreaturen.png)).
Merkur-Nachtrag: Sonne 2,5× so groß, Venus und Erde als helle Punkte am Himmel, flache Höhlen, unregelmäßige Mulden ([Sonne](docs/bilder/merkur-sonne.png), [Mulden](docs/bilder/merkur-mulden.png)).
Teil 13k, Eisstation: verlassene Bergbaustation am Rand der Polkrater des Merkurs mit dichtem Wohnmodul und Luftschleuse, Förderarm zum Eis, Glutgräber-Spawner im Schacht ([Bild](docs/bilder/teil13k-eisstation.png)). Höhlen und Schatten sind kühler (Merkur 125 °C).
Teil 13l, Venus: landbar (`spacers:venus`), 460 °C, dichte Luft (Dichte 3), feste Dämmerung unter geschlossenen Wolken, Solarstrom ein Zehntel; Lavaebenen, Kanäle, Tesserae, Coronae, Pfannkuchenkuppeln, Schildvulkane mit Lavasee im Maat Mons, Maxwell Montes unter Metallreif mit Tellur-Erz ([Karte](docs/bilder/teil13l-venus-karte.png), [Maat Mons](docs/bilder/teil13l-venus-maat-mons.png)).
Teil 13m, Venus-Vulkane: Schildvulkane und kleine Kegel brechen aus (Warnung mit wachsender Rauchsäule und Grollen, Explosionen mit Rauchpilzen zum Auftakt und immer wieder im Krater, Aschesäule mit Vulkanblitzen, Lavafontäne aus leuchtenden Lavasträngen, die hochspritzen, zurückfallen und am Boden abkühlen, Lava läuft die Flanken hinunter, brennende Lavabomben platzen beim Einschlag, danach erstarrt alles zu Basalt); Säuregeysire mit Schaden und Rüstungsabnutzung ([Ausbruch](docs/bilder/teil13m-venus-ausbruch.png), [Bombenhagel](docs/bilder/teil13m-venus-ausbruch-gross.png), [Lavafontäne](docs/bilder/teil13m-venus-lavafontaene.png), [Rauchpilz](docs/bilder/teil13m-venus-rauchpilz.png), [Geysir](docs/bilder/teil13m-venus-saeuregeysir.png)).
Teil 13m, Venus-Wolken: dichte gelbe Wolkenschicht zwischen y 400 und 750 (Sicht 16 Blöcke) mit Blitzen und Donner, darüber heller Dunst, vom Boden aus ferne Blitze ([Bild](docs/bilder/teil13m-venus-wolken-blitz.png)).
Teil 13n, Tellur und Schwefel: Hochleistungs-Solarpanel aus Solarpanel und Tellur (doppelte Leistung), Schießpulver aus Schwefel und Kohle, Schwefelsäure aus Schwefel, Wassereimer und Glasflasche (noch ohne Nutzen).
Teil 13o, Venus-Kreaturen (erste vier): Wolkenqualle (gibt Schwefelsäure), Glutrochen, Lavaschlinger, Spaltenlauerer.
Teil 13p, Venus-Kreaturen (letzte drei): Säureläufer an den Säuregeysiren (Biss zerfrisst Rüstung, heilt am Schlot), Rissbrut (Schwarm von 8–12 auf den Pfannkuchenkuppeln, ein Schwertschwung räumt ab), Reiffresser auf den Maxwell Montes (frisst Metallreif und Tellur-Erz, Geschosse prallen ab) ([Bild](docs/bilder/teil13p-venus-kreaturen.png), [Schwarm](docs/bilder/teil13p-rissbrut-schwarm.png)).
Teil 13q, Cleopatra-Wächter: Boss der Venus, eine riesige Gottesanbeterin aus Metallreif, liegt zusammengefaltet im eingeebneten inneren Ring des Kraters Cleopatra (Maxwell Montes) und erwacht durch Tellur am Altar; Sensenschlag und Reif-Splitter (Langsamkeit), Spiegelflügel (nur Nahkampf), Lavarisse im Boden; Trophäe, Tellur, Erfolg „Spiegelbruch“ ([Bild](docs/bilder/teil13q-cleopatra-waechter.png)).
Teil 13r, Landekapseln: geschmolzene Venus-Sonden der früheren Expedition auf den Ebenen (etwa eine je 640²), aufrecht, gekippt oder auf der Seite, mit Kiste, abgesprengtem Hitzeschild und Fallschirm ([Bild](docs/bilder/teil13r-landekapseln.png)).
Teil 13s, Schwefelmine: verlassene Mine an den Flanken der Venus-Vulkane mit Förderturm, Maschinenhaus, Schienenbrücke zur Halde und einem Stollennetz mit Säureläufer-Spawnern, Erzkammern und einem Säuregeysir am Ende ([Bild](docs/bilder/teil13s-schwefelmine.png)).
Teil 13t, Wolkenstation: verlassene Forschungsstation unter der Venus-Wolkendecke (Deck y ≈ 286–290, etwa eine je 4.000–5.000²), drei Traggasballons und ein geplatzter mit abgesackter Deckecke, dichte Laborröhre mit Schleuse und Kiste, Landefeld, Solarflügel, Säuretrichter, Ankerkette zum Boden; vier Wolkenquallen bleiben an der Station ([Bild](docs/bilder/teil13t-wolkenstation.png)).
Teil 13u, Jupiter-Kern: Jupiter ist als Tauchziel ohne Boden erreichbar (`spacers:jupiter`, 2,4 g, Sprung 0,5, Tag 10 Minuten). Schichten von oben: Dunst mit Sternen (−110 °C), weiße Ammoniakwolken über den hellen Zonen und ockerfarbene über den dunklen Gürteln, rotbraune Wolken, graue Wasserwolken mit Hagel und Blitzen (treffen Schiffe), darunter ab y 80 die glühende Druckgrenze, die Schiffe zerdrückt und Lebewesen tötet. Die Luft wird nach unten exponentiell dichter. Windbänder treiben Schiffe abwechselnd nach Osten und Westen ([Schichten](docs/bilder/jupiter-schichten-13u.png), [Himmel](docs/bilder/jupiter-himmel-13u.png)).
Teil 13f, Leuchtfalter: Auf Phobos und Deimos gleitet der friedliche Leuchtfalter (`spacers:glow_moth`) tags und
nachts über den Boden und umkreist nachts Lichtquellen. Kohle füttert und vermehrt ihn, mit einer Glasflasche gibt er
Glowstone-Staub (Flasche bleibt), danach glimmen seine Flügel 5 Minuten nur schwach
([Bild](docs/bilder/teil13f-leuchtfalter.png), [bereit und leer](docs/bilder/teil13f-leuchtfalter-pause.png)).
Teil 13f, Gegner: Im Dunkeln leben auf den Marsmonden der Brockenroller (ein Felsbrocken, der Pfeile abprallen
lässt, beim Nähern aufklappt und mit Rückstoß rammt) und der Staubspringer (springt im Bogen auf den Spieler, Blindheit,
Staubwolke) ([Roller](docs/bilder/teil13f-brockenroller.png), [Springer](docs/bilder/teil13f-staubspringer.png)).
Teil 13c (Mars-Kreaturen) erledigt: Unter den Grubenketten der Vulkane ziehen sich Lavaröhren mit
Olivin an den Wänden, in der Nordkappe liegen Eishöhlen. Im Dunkeln leben Rostkriecher, Röhrenwurm, Staubweber,
Reifschweber und der friedliche Luftmolch (gibt Sauerstoff in die Flasche). 100 Blöcke unter der Caldera des großen
Vulkans liegt die Magmakammer mit dem **Magmakammer-Koloss** ([Kammer](docs/bilder/teil13c-magmakammer.png),
[Koloss](docs/bilder/teil13c-koloss.png)): Er wirft Glutbrocken und stampft, lässt die Lava steigen und bricht am Ende
in Fontänen aus. Er lässt sich mit Olivin am Magma-Altar erneut rufen; als Beute gibt es Magmakern und Trophäe.
Teil 13b (Mars-Wetter und -Himmel) erledigt: Auf dem Mars ist Regen ein Staubsturm – Sicht 32 Blöcke im
rostbraunen Nebel, Sandkörner als Schlieren im böigen Ostwind, große weiche Staubwolken, Staubteufel (auch einzeln an
klaren Tagen), Staubschleier und Schlieren auf dem Visier, heulender Wind ([Sturm](docs/bilder/teil13b-staubsturm.png),
[Rückenwind](docs/bilder/teil13b-staubsturm-rueckenwind.png)). Im Sturm liefern Solarpanele ¼ (auf dem Mars ohnehin
nur die Hälfte, 1/Abstand²), fliegende Schiffe treiben nach Westen ab. Phobos und Deimos ziehen mit Phasen über den
Himmel ([Bild](docs/bilder/teil13b-phobos.png)), Wasser gefriert zu Eis, die Sauerstoffkerze (Perchlorat + Eisen) füllt
eine Flasche.
Teil 13a (Mars-Gelände) erledigt: Der Mars ist eine eigene Dimension (`spacers:mars`, Anflug über die
Atmosphärenkugel, 0,38 g, −10/−80 °C, blassbrauner Himmel, bläulicher Sonnenuntergang). Das Gelände ist nach einer
Recherche zum echten Mars gebaut: glattes Tiefland im Norden, verkratertes Hochland im Süden mit Tafelbergen an der
Grenze, Schildvulkane bis zur Bauhöhe mit Calderen, Steilwand am Fuß und Grubenketten, lange Grabenbrüche mit
Stufenwänden aus Marston-Schichten, an deren Ostende Chaos-Gelände und Abflusskanäle mit Stromlinien-Inseln, vom Wind geschliffene Rücken ([Bild](docs/bilder/teil13a-windruecken.png)), Schuttfächer über Eis, dunkle Basaltdünen, Polkappen aus Polar- und Trockeneis mit Chasma Boreale
([Karte](docs/bilder/teil13a-karte.png), [Schlucht](docs/bilder/teil13a-schlucht.png),
[Caldera](docs/bilder/teil13a-caldera.png), [Dünen](docs/bilder/teil13a-duenen.png),
[Nordkappe](docs/bilder/teil13a-nordkappe.png)). Rohstoffe: Hämatit (2 Roheisen), Olivin im Vulkan, Perchlorat im
Sand, Bodeneis in hohen Breiten.
Teil 11b (Temperatur, Hitzeschild) erledigt: Der Mond ist am Tag +120 °C heiß und nachts −170 °C kalt,
im All hängt die Temperatur vom Abstand zur Sonne ab; ohne Anzug friert oder brennt man, der Raumanzug hält −200 bis
+150 °C ([Bild](docs/bilder/teil11b-temperatur.png)). Wer aus dem All in die Erdatmosphäre einfliegt, glüht 5 s lang;
ungeschützte Außenblöcke an der Front verbrennen ([Bild](docs/bilder/teil11b-wiedereintritt.png)). Der Hitzeschild
ist ein Multiblock (3×3 Kacheln, Steuerung, Energieanschluss, Emitter obendrauf): geladen schützt er beim Eintritt das
ganze Schiff, verbraucht Strom und hüllt es in eine Schildblase mit Plasma-Bugwelle
([Multiblock](docs/bilder/hitzeschild-multiblock.png), [Plasma](docs/bilder/hitzeschild-plasma.png)).
Teil 12b erledigt (Monddungeon, Gegner, Kern mit drei Phasen): Unter den Mare liegen Lavaröhren mit Einsturzloch,
Spalten für den Mondsprung, Seitenkammern mit Beute und Rätsel und einer versiegelten Kuppel
(`/locate structure spacers:lava_tube`, [Bilder](docs/bilder/teil12b-lavaroehre.png),
[Siegelwand](docs/bilder/teil12b-siegelwand.png)). Seit dem Nachtrag ein Röhrennetz mit Kreuzungen, Hallen und wechselnder Lage der Bosskuppel. In den Spawner-Hallen erscheinen vier Gegner mit GeckoLib-Modellen: Regolith-Milbe, Basaltwächter, Selenit-Irrlicht und Staubgeist ([Bild](docs/bilder/teil12b-gegner.png), [Wächter](docs/bilder/teil12b-basaltwaechter.png)). In der Kuppel wartet der Kern, ein schwebender Ikosaeder mit Bossleiste, geschützt von kreisenden Trabanten; sind sie zerstört, öffnet er sich und nimmt Schaden ([Bild](docs/bilder/teil12b-kern.png)). Ab 60 % Leben zieht er Spieler mit Gezeiten an und hebt die Schwerkraft auf, ab 25 % erlöschen die Ringe, Schattensplitter kommen aus dem Dunkel. Sieg: Mondkern, Kern-Trophäe ([Bild](docs/bilder/teil12b-trophaee.png)) und Fortschritt „Finsternis“; die Kammer wird abbaubar.
Teil 12c (Mondrohstoffe) erledigt: Auf dem Mond gibt es Eisenerz, Ilmenit (im Mare, → Titan), Helium-3 im
Regolith und Mondeis im Polgebiet (Mondeis + Eimer → Wasser). Aus Titan: Titan-Triebwerk (500 kN), Titan-Tank
(64.000 mB) und Sauerstoffflaschen (10 min mehr). Akku und Stromkabel verbinden Panels und Maschinen. JEI und Jade
laufen mit ([Bild](docs/bilder/teil12c-titan-jei-jade.png)); JEI zeigt auch, was Elektrolyseur, Raffinerie, Pumpe und
Generator verarbeiten.
Teil 12a (Grundkette) erledigt: Alles bis zum Mondflug ist herstellbar – Rezepte für Schiffsblöcke,
Raumanzug und Sauerstofferzeuger, stehendes Solarpanel (Strom bei Tag, [Bild](docs/bilder/teil12a-solarpanels.png)), Elektrolyseur als 3×3×3-Multiblock wie in SQ-Nuclear
(Wasser + Strom → Raketentreibstoff, Eimer an den Anschlüssen, [Bild](docs/bilder/teil12a-elektrolyseur.png)),
Sauerstofferzeuger braucht Strom; Fortschritte von „Eisen“ bis „Ein kleiner Schritt“ schalten die Rezepte frei.
Teil 11a (Sauerstoff, M5) erledigt: Im Vakuum (Mond, Systemraum) erstickt man; ein Raumanzug
(GeckoLib-Rüstung, 10 min Sauerstoff, Anzeige neben der Hotbar) oder ein dichter Raum mit Sauerstofferzeuger – auf dem
Boden oder an Bord – hält einen am Leben ([Bild](docs/bilder/teil11a-anzug-raum.png)). Alle Texturen jetzt 32×32.
Teil 10 (Mond, M4): Der Mond ist landbar – eigene Dimension mit Hochland, Mare und Kratern aus
Regolith, Mondgestein und Mare-Basalt, Schwerkraft 1,62 m/s² für Schiffe, für Lebewesen ein Sechstel (Sprung 2 Blöcke),
schwarzer Himmel mit der Erde ([Bilder](docs/bilder/teil10-mond.png)); geflogen Overworld → Mond → Overworld mit Pilot.
Teil 9: Im Systemraum kreisen Sonne, acht Planeten und neun
Monde als Kugeln mit Sonnenlicht (Platzhalterfarben, Saturn mit Ring) vor einem Sternenhimmel
([Bilder](docs/bilder/teil9-systemraum.png)); Schiffe nahe einem Körper werden mitgenommen. Über der Bauhöhe wird der
Overworld-Himmel bis zur Weltraumgrenze schwarz ([Bilder](docs/bilder/teil9-overworld-himmel.png)). Der Reiseantrieb
(Taste B) bringt ein Schiff im freien Raum auf bis zu 10 Blöcke/Tick (gemessen: ≈ 5.070 Chunks, unter 11 ms/Tick).
Davor: Werft, Darstellung, Klicks, Mitfahren (Teil 1–4), Physik (Teil 5), Steuerung (Teil 6, M2), sechs
Freiheitsgrade (Teil 7), Weltraumgrenze und Systemraum (Teil 8), Sonnensystem (Teil 9).

- [`docs/ENTWURF.md`](docs/ENTWURF.md) – grober Entwurf: Idee, Ziele, Ansätze für das Schiffssystem, Weltraum/Planeten,
  Inhalte, Technik, Meilensteine, offene Fragen
- [`docs/RECHERCHE.md`](docs/RECHERCHE.md) – andere Weltraum- und Schiffsbau-Mods, was es für 26.3 gibt, Quellen
- [`docs/WERKZEUGE.md`](docs/WERKZEUGE.md) – Skills aus SQ-Nuclear-263/HeroMC, Plugins, MCP-Server, Build-Umgebung
- [`docs/PLAN.md`](docs/PLAN.md) – Arbeitsplan in Teilen 0–17 mit Regeln und Status (Start: „starte Teil N“)
- [`CLAUDE.md`](CLAUDE.md) – Kurzregeln für Claude (wird bei jedem Sessionstart geladen, kurz halten); Details in [`docs/ARBEITSWEISE.md`](docs/ARBEITSWEISE.md) (Tokens sparen, Sonnet-Aufträge, Skills anlegen, graphify, Ponytail)

Claude-Plugin **Ponytail** (einfachste Lösung, keine ungefragten Abstraktionen) ist in `.claude/settings.json`
für dieses Repo aktiviert und wird bei Bedarf beim Sessionstart nachinstalliert.

## For players (English)

> **Work in progress:** SpaceRS is not released yet. Things below may still change.

SpaceRS lets you build spaceships from ordinary blocks and fly them from the ground into space and to the Moon and
Mars, without loading screens or a planet menu. Requires **Minecraft 26.3**, **NeoForge 26.3.0.119** or newer and
**GeckoLib 5.5.7**. Sodium, Iris, Distant Horizons, JEI and Jade are optional.

**Getting started**
1. Follow the advancement tab *SpaceRS*: iron and copper lead to the Solar Panel, the Electrolyzer and the Cockpit.
   Kerosene comes from oil (Pumpjack on an oil field, then the Refinery); tar pits and oil slicks mark oil fields.
2. Build your ship anywhere, even on the ground: a hull, a **Cockpit**, at least one **Rocket Engine** (the nozzle
   points where you look when placing it) and a **Fuel Tank** filled with kerosene.
3. **Build it in a Shipyard Gantry:** lay two parallel rows of **Gantry Rails** (as long as the ship) with the ship
   between them and put the **Shipyard Gantry Controller** right in front of one row, facing away from the rails. Give
   it power (25 FE per block) and right-click it: a hologram shows what comes along (blue), the ground that stays
   (orange) and blocks cut off at the rails (red), and a check screen shows a small turnable hologram with mass, thrust
   against weight, fuel, power and warnings. Press **Start welding**: the gantry rises over the ship and welds it slice
   by slice. All
   blocks connected to the Cockpit between the rails become the ship; natural ground (dirt, stone, sand, ice, ores,
   plants, Moon and Mars rock) stays where it is. Then right-click the Cockpit to sit down. In creative mode
   Shift + right-click on the Cockpit assembles at once.
4. Fly up past the space border (y ≈ 1,000 above the Overworld) to reach the solar system. Set a target on the
   **Navigation Computer** and fly into the target's atmosphere to land. Bring a **Space Suit**: there is no air on
   the Moon, in space or (enough) on Mars, and re-entry burns unprotected blocks without a **Heat Shield**.

**Controls in the Cockpit** (all rebindable under Controls → SpaceRS)

| Key | Action |
|---|---|
| W / S | thrust forward / backward |
| A / D | turn left / right |
| Space / Left Ctrl | up / down |
| Arrow keys | pitch and roll |
| V | flight assist on/off (holds position, levels the ship) |
| B | travel drive (open space only) |
| N | autopilot to the navigation target (open space only) |
| J | jump drive to the navigation target |
| Left Shift | leave the cockpit |

**Shaders (Iris)**: shader packs only know the Overworld, Nether and End. On the Moon and in space SpaceRS therefore
turns shaders off so the black sky with stars and planets shows; they come back on Earth and Mars. A pack that lists
`spacers:moon` or `spacers:system` in its `dimension.properties` keeps its shaders there.

**Known limits**: ships are not drawn as Distant Horizons LODs beyond normal render distance.

## Bauen und Starten

Java 25 lädt Gradle selbst (Foojay). Minecraft 26.3, NeoForge 26.3.0.119.

```bash
CI=true ./gradlew build        # Jar nach build/libs, JUnit-Tests (src/test)
./gradlew runServer            # Testserver in run/server (eula.txt mit eula=true anlegen)
./gradlew runClient            # Testclient in run/client; im Container ohne Bildschirm: Skill headless-client
./gradlew runGameTestServer    # GameTests (Namespace spacers), Bericht run/gametest/report.xml
```

## Aufbau

- `src/main/java/de/spacers/SpaceRS.java` – Hauptklasse (Mod-ID `spacers`); `Content.java` – Blöcke, Items,
  Treibstoff, Block-Entities, Entities, Kreativ-Tab; `src/test/java` – JUnit für reine Rechnungen
- `src/main/java/de/spacers/ship/` – Schiffe: Lage (`Pose`), Schiffsdaten je Dimension (`Ship`, `ShipyardData`),
  Werft (`Shipyard`), Befehle `/spacers ship …` (`ShipCommands`), Übertragung an Clients (`ShipSync`, `ShipsPayload`),
  Physik (`RigidBody`, `ShipPhysics`, `Thrust`), Steuerung (`CockpitBlock`, `Seat`, `EngineBlock`, `FuelTankBlock`,
  `AssistPayload`, `PilotPayload`), Weltraum (`CelestialBody`, `SphereMap`, `Space`, `TransitionPayload`)
- `src/main/java/de/spacers/world/` – Planeten: Krater-Dichtefunktion (`Craters`, `CraterDensity`), Schwerkraft für
  Lebewesen (`LowGravity`)
- `src/main/java/de/spacers/client/` – Client: Schiffe des Levels (`ClientShips`), Schiffs-Renderer (`ShipRenderer`),
  Piloten-HUD und Taste Flugassistent (`ShipHud`)
- `src/main/java/de/spacers/mixin/` – Mixins (Werft-Chunks, Klicks, Kollision und Mitfahren), Konfiguration `spacers.mixins.json`
- `graphify-out/` – Wissensgraph des Codes (`graphify query "<frage>"`)
- `src/main/resources/data/spacers/` – Systemraum und Mond (`dimension/`, `dimension_type/`, `timeline/`,
  `worldgen/`), Himmelskörper (`spacers/celestial_body/`)
- `src/main/templates/META-INF/neoforge.mods.toml` – Vorlage, Werte aus `gradle.properties`
- `tools/rcon.py` – Befehle an einen laufenden Testserver senden
- `tools/textures.py` – zeichnet die Texturen im „Modern“-Stil von SQ-Nuclear (`python3 tools/textures.py`)
- `tools/model_preview.py` – zeichnet ein GeckoLib- oder OBJ-Modell aus vier Richtungen als Bild (Vorschau ohne Client)
- `.mcp.json` – MCP-Server `minecraft-dev` (Minecraft-Quellcode dekompilieren und durchsuchen)
- `.claude/agents/log-reader.md` – Subagent (Haiku), der große Logs filtert

Projekt-Skills (`.claude/skills/`):

| Skill | Wofür |
|---|---|
| `api-263-lookup` | 26.3-Signaturen mit javap nachschlagen, Umbenennungen gegenüber älteren Versionen |
| `client-render-263` | Client-Code: Renderer, Bildschirme, HUD, Tasten |
| `render-api-263` | Render-API von 26.3: Submit-Pipeline, Render-States, eigene Pipelines, Partikel mit eigenem Shader |
| `geckolib-entities-263` | GeckoLib 5.5.x und Entities |
| `menu-gui-263` | Menüs, Payloads Client↔Server, ModConfigSpec, Attachments |
| `transfer-capabilities-263` | Energie, Flüssigkeiten, Items über die NeoForge-Transfer-API |
| `data-263` | JSON-Formate von 26.3 (Rezepte, Beute, Modelle, Weltgenerierung), Serverstart als Datentest |
| `headless-client` | Testclient im Container ohne Bildschirm, Screenshots, Eingaben mit xdotool, Kompatibilitätstest Sodium/Iris/DH |
| `server-tests-263` | Testserver per RCON, GameTests |
| `graphify` | Wissensgraph des Codes (`graphify-out/`) |
| `ship-shipyard` | Werft, Lage-Umrechnung, Zusammensetzen/Zerlegen (Werftportal, Shift-Klick im Kreativmodus, Tag `spacers:terrain`), Werft-Chunks, Befehle `/spacers ship` |
| `ship-render-263` | Lage-Sync, Werft-Chunks an Spieler nahe am Schiff, Schiffs-Renderer (Mesh, Block-Entities), Klicks auf Schiffe |
| `ship-riding` | Entities auf Schiffen: Kollision, Mitfahren, Sprung-Erkennung, Bewegungsprüfung („moved too quickly“), Ein-/Ausloggen, Zittern messen |
| `ship-physics` | Starrkörper (Masse, Schwerpunkt, Trägheit, Kräfte), Quaternion-Lage, Schwerkraft, Schiff gegen Gelände, Fall messen; Steuerung: Schub, Treibstoff, Kreisel, Flugassistent, Reiseantrieb, Autopilot, Sprungantrieb, Sitz; Chunk-Last messen |
| `space-dimensions` | Systemraum, Himmelskörper-Datapack, Umläufe und Mitnahme, Darstellung der Körper, dunkler Himmel, Weltraumgrenze, Dimensionswechsel mit Schiff und Passagieren |
| `planet-datapack` | Landbaren Himmelskörper bauen: Dimension, Gelände (Rauschgenerator, eigene Dichtefunktion, Oberflächenregeln, Biome), Erze (Biom-Modifier, Höhenkarten-Tag), Zeitleiste und Himmel (auch Monde), Wetter (Staubsturm, Nebel, Wind, Ton), Schwerkraft für Lebewesen, Weltgrenze, Prüfen |
| `spacers-structures` | Eigene Strukturen (Lavaröhre, Dungeons): Wünsche des Nutzers (Abwechslung, Netz mit Kreuzungen, Räume mit Spawnern, eine Bosskammer am Röhrenende), Plan als Rechnung + Writer je Chunk, 8-Chunk-Grenze, Platzierung, Prüfen mit `tools/mca.py`/`tools/structure_map.py` |
| `life-support` | Atmen, Raumanzug (GeckoLib-Rüstung), Sauerstoff, dichte Räume (Sauerstofferzeuger), auch an Bord; Temperatur, Wiedereintritt und Hitzeschild; Prüfen per RCON |
| `spacers-machines` | Maschinen und Multiblöcke: Aufbau aus Layout, Anschlüsse über Block-Capabilities, Solarstrom, Akku und Kabel, Prüfen per RCON (Tanks per `data merge`), JEI/Jade am Testserver |
| `spacers-style` | Texturen und GUI/HUD im „Modern“-Stil von SQ-Nuclear: Palette, `tools/textures.py`, HUD-Farben; Maschinenstil für große GeckoLib-Maschinen, Vorschau `tools/model_preview.py` |
| `spacers-sounds` | Sounds erzeugen (`tools/sounds.py`), `sounds.json`, Musik und Umgebung je Dimension, Maschinengeräusche, Triebwerks-Schleife |
| `spacers-creatures` | Kreaturen: Wünsche des Nutzers (lebendig wie Minecraft Dungeons, gemalte Texturen, Leuchten, Partikel, Bosse an echten Orten), Modell/Animation in `tools/textures.py`, `LivelyRenderer`, Spawns, Prüfen |
| `sonnet-auftrag` | Aufträge für Sonnet-Sessions schreiben und abarbeiten (Opus plant, Sonnet baut): wann es passt, Vorlage `docs/auftraege/` |
