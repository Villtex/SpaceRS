# SpaceRS

Weltraum-Mod für **Minecraft 26.3 / NeoForge**: Raumschiffe aus echten Blöcken bauen und damit ohne Auswahlmenü direkt
ins All und zu anderen Planeten fliegen.

**Stand (23.12.2026):** **13zo Eisminen erledigt (23.12.2026):** am Zinnenrand des B-Rings (Radius 43.365) hängen **68 verlassene Eisminen** (`spacers:ice_mine`), im Mittel alle 4.000 Blöcke eine, an festen Plätzen in frei gesägten Buchten, jede anders: eine Eiszinne, unten rau, oben in 3–6 schwebende Scheiben zersägt; darum der Sägering mit vier Sägeblättern, dahinter der Blitzmast; davor eine Station ohne Oben und Unten (Knoten, zwei bis drei Röhren in beliebige Richtungen, eine davon von einem Brocken aufgerissen) und das Dock mit zwei bis vier Kugeltanks. Dazu je Mine eines von drei Bildern: geplatzter Tank als Eisblume, gerissenes Fangnetz, abgetriebene Scheibe auf verbogenem Ring. **Wieder anwerfen:** drei Kabel auf dem Sägering ersetzen; alle zehn Minuten zieht eine Speiche über die Mine, dann lädt der Blitzfänger die Akkus: Licht, Luft, laufende Sägen, alle drei Minuten 8 Ringeis in der Kiste, 50 mB/s Wasserstoff für Schiffe am Dock. In jeder Mine liegt eines von acht Blättern aus dem Logbuch der Kallisto-Mannschaft. Der Blitzfänger lädt jetzt auch eigene Bauten im B-Ring, sobald eine Speiche darüberzieht ([Bilder](docs/bilder/teil13zo-eismine.png)). **13zn Düsenrucksack und Ring-Gefahren erledigt (23.12.2026):** In den Ringen und im Systemraum außerhalb der Schiffe herrscht jetzt **echte Schwerelosigkeit**: Nichts bremst, wer sich abstößt, treibt mit gleicher Geschwindigkeit weiter. An Blöcken in Reichweite hält man sich fest und zieht sich entlang (5 m/s), alles andere braucht den **Düsenrucksack**: fünfter Anzug-Slot „Rücken“, 2.000 mB Wasserstoff (Rechtsklick auf Tank oder Elektrolyseur), Schub in alle Richtungen (WASD, Leertaste hoch, Schleichen runter), bis 10 m/s, bremst von selbst; Taste V schaltet die Bremse ab. Auf Phobos und Deimos hebt er ab, solange die Leertaste gehalten wird, auf den großen Monden macht er Sprünge höher und Stürze weich, auf Planeten wirkt er nicht. **Gefahren:** Ein Schiff, das schneller als 8 m/s in das Ringeis fliegt, bricht hindurch und verliert Außenblöcke (Floß 9×9 mit 28 m/s: 5 bis 54 von 243 Blöcken); **treibende Brocken** kreuzen die Ringebene, stoßen Spieler weg (5 Schaden) und schlagen weiche Blöcke aus Schiffen, ein Schlag zerbricht sie; über dem B-Ring wandern **Speichen**, tausende Blöcke lange dunkle Staubfinger, die nach etwa 10 Minuten vergehen und Schiffe darin mit Blitzen treffen ([Rucksack und Brocken](docs/bilder/teil13zn-duesenrucksack.png), [Speiche](docs/bilder/teil13zn-speiche.png)). **13zm Ring-Dimension des Saturn erledigt (23.12.2026):** die Saturnringe sind erreichbar (`spacers:saturn_rings`): mit dem Schiff in die sichtbare Ringscheibe fliegen, nach oben, unten oder über den Rand wieder hinaus. Die Welt ist eine echte Scheibe um den Planeten (Radius 27.480 bis 50.480 Blöcke, rund zehn Blöcke dick), alles darin ist **schwerelos**. Von innen nach außen: dunkler, dünner C-Ring; heller B-Ring, in dem man von Brocken zu Brocken kommt; an seinem Rand die **Eiszinnen** (bis ≈ 120 Blöcke); die fast leere Cassini-Teilung; der A-Ring mit Propellern, der Encke-Lücke mit dem Mond **Pan** (x 49.300, z 0) und der Keeler-Lücke, deren Ränder **Daphnis** (x 0, z 50.240) zu Wellen aufwirft. Saturn steht je nach Ort 106° bis 52° breit neben der Ringebene, der Ring läuft bis zum Horizont, Titan zieht vorbei, und Nacht ist, wenn die Sonne hinter dem Planeten verschwindet (60-Minuten-Umlauf, −180 °C, im Schatten −195 °C). Drei Blöcke (Ringeis, schmutziges Ringeis, Ringstaub), beide Eissorten geben mit einem Eimer Wasser. Von außen trägt Saturn jetzt dieselben Ringe mit allen Lücken; Navigation und Autopilot halten vor dem Ring ([Sonnenuntergang](docs/bilder/teil13zm-sonnenuntergang.png), [Zinnen](docs/bilder/teil13zm-zinnen.png), [Pan](docs/bilder/teil13zm-pan.png), [aus dem All](docs/bilder/teil13zm-aus-dem-all.png)). **13zf Ganymed-Kreaturen erledigt (23.12.2026):** vier Arten, zwei leben vom Magnetfeld, zwei vom zerbrochenen Boden. Der **Kluftspanner** (friedlich) hängt als lebende Hängematte quer in den Klüften und misst sich dafür die Wände selbst aus; wer hineinstürzt, landet weich und kann auf ihm laufen, ein Schleimball lässt ihn sich spannen und alle auf ihm über den Rand schleudern. Der **Feilspan**, 40 Eisensplitter um einen Magneten, liegt als Häufchen im Staub und wechselt zwischen Igel, Speer und Wand (die Geschosse zurückwirft); wer Eisen trägt, wird doppelt so weit bemerkt, ein hingeworfener Eisenbarren lenkt ihn ab, ein harter Treffer zerstreut ihn 3 s lang (doppelter Schaden). Die **Kippscholle** liegt als kleine Scholle da; wer ihren Rücken hinaufläuft, wird abgeworfen und von ihr erschlagen, danach liegt sie hilflos auf dem Rücken. Der **Lichtdrachen** lässt ein leuchtendes Segel 19 Blöcke hoch im Polarlicht stehen und fesselt, wer zu seinem Stein kommt; losgeschlagen trägt er den Spieler gut 60 Blöcke weit und setzt ihn heil ab. Eigener Spawner je Landschaft, der Feilspan sitzt auch im abgestürzten Modul des Horchpostens ([Kreaturen](docs/bilder/teil13zf-kreaturen.png), [Kluftspanner](docs/bilder/teil13zf-kluftspanner.png)). **13ze Horchposten erledigt (23.12.2026):** die Funkstelle der Expedition hängt in einer 48 Blöcke tiefen Kluft von Arbela Sulcus (x 1.509, z 3.024): oben zwölf Antennenmasten mit Drähten (drei umgerissen, einer hängt in die Tiefe), Landeplatz, Solarfeld und ein Portalkran quer über der Kluft; darunter ein Schacht mit Leiter, drei Plattformen und vier Kupferröhren (Wohnen, Messraum, Funkraum, das Lager schräg an einem gerissenen Seil), am Boden ein abgestürztes Modul im blauen Eis. Wieder anzuwerfen: **Strom** (Kabel oben flicken oder Akkus laden; Licht und Luft in drei Räumen), die **Winde** (Förderkorb für vier, fährt mit den Lauftasten 48 Blöcke in 10 s, hält an den Plattformen, Rufposten auf jeder Ebene) und die **Peilanlage**: Posten wählen, Kompass einlegen, und er zeigt auf dem anderen Mond genau dorthin (Kallisto, Europa, Io, Ganymed). Das Funkprotokoll erzählt, wie ein Posten nach dem anderen verstummt ([Bild](docs/bilder/teil13ze-horchposten.png), [Kluft](docs/bilder/teil13ze-kluft.png), [Funkraum](docs/bilder/teil13ze-funkraum.png)). **13zd2 Ganymed komplett neu (23.12.2026, Nutzerwunsch):** zerbrochene Eiswelt statt gleichmäßiger Wellen: gekippte Bruchschollen mit Steilseite und langem Rücken (Uruk Sulcus), hohes dunkles Kraterland mit geschichteten Stufenwänden (Galileo Regio), glatte Eisbänder mit offenen, bis 48 Blöcke tiefen Klüften aus blauem Eis (Arbela Sulcus), Kraterkette Enki Catena, Ringbecken Gilgamesh, Reif nur auf den kalten Hangseiten. Polarlicht jetzt überall, zum Pol höher und heller, in Rot. Das Schollennetz ist in jeder Welt gleich und liegt genauso auf der Kugel im All. Drei neue Blöcke (Ganymed-Eis, glattes Ganymed-Eis, Ganymed-Gestein) ([Bild](docs/bilder/teil13zd2-gelaende.png)). **13zl Io-Kreaturen erledigt (23.12.2026):** vier Arten, die zuerst wie ein Stück Landschaft aussehen. Das **Krustenfloß** (friedlich), sieben sechseckige Basaltplatten mit glühenden Nähten und Augenschlitzen am Rand, treibt auf den Lavaseen; Schwefel in der Hand lockt es ans Ufer, gefüttert trägt es seinen Reiter mit 6,4 m/s über die Lava, wohin er blickt (1 Schwefel = 1 Minute, höchstens 5). Hungrig blinkt es 15 s lang, dann taucht es langsam ab; Füttern holt es wieder hoch. Der **Nadelgänger**, drei 5,5 Blöcke hohe Steinnadeln mit einem glühenden Kern dazwischen, steht reglos, bis jemand hindurchgeht, und stößt dann eine Nadel nach der anderen genau auf dessen Platz (Flammen am Boden zeigen die Stelle). Ist eine Nadel weggeschlagen, kippt er zu dieser Seite um, und der Kern liegt 5 s frei. Der **Glutstern** fällt bei Ausbrüchen als Magmabrocken vom Himmel (jeder zwanzigste) und sitzt im Spawner der Vulkanwarte; er klappt zum vierarmigen Stern auf, schlägt Räder und klammert sich brennend fest, bis man ihn trifft; ausgekühlt zerbricht er beim ersten Schlag. Der **Rollreif** auf den Lavazungen überrollt sein Ziel in gerader Linie; verfehlt er es oder trifft er eine Wand, kreiselt er aus wie eine Münze und liegt 3 s flach. Eigener Spawner (`IoMob.tick`), vier GameTests ([Kreaturen](docs/bilder/teil13zl-kreaturen.png), [Krustenfloß](docs/bilder/teil13zl-krustenfloss.png)). **Dabei gefundener Fehler behoben:** Brocken aus Ausbrüchen blieben auf der Venus nie liegen (vorgesehen war jeder vierte); auf Io bleibt jetzt jeder dritte zwei bis vier Minuten liegen, dazwischen versteckt sich der Glutstern. **13zk Vulkanwarte und Erdwärme-Generator erledigt (23.12.2026):** `spacers:io_observatory`, einmal je Welt in einer Bucht am Ostrand von Loki (x 3.806, z −920, `/locate`; das Logbuch der Kallisto-Basis nennt den Ort). Ein Turm aus drei runden Geschossen unter einem durchschlagenen **Schirm**, weggesackt in den Lavasee: Messraum mit Rundumfenster, Wohngeschoss auf Höhe der Ebene, ein Schacht und **unter dem Lavaspiegel der Maschinenraum**, zur Hälfte eingestürzt (Spawner mit Glutsternen); auf der Ebene Landeplatz und Rover, dazwischen eine gerissene **Brücke**, die man nur mit Anlauf überspringt. Wieder anwerfen: Dem **Erdwärme-Generator** fehlen drei Gehäuse (liegen in der Werkzeugkiste), dann gehen Licht und Luft an, und der rote **Ausleger** senkt seine Sonde Block für Block in die Lava und legt etwa alle drei Minuten eine Probe in die Kiste (Schwefel, Olivin, Magmacreme, selten Tellur). Der **Seismograf** (mitnehmbar, Io und Venus) nennt die drei nächsten Ausbrüche mit Countdown, Entfernung und Richtung. Der Generator ist eine große Maschine (3 × 3 × 4, eigenes Modell, Bauplan, Rezept): Er zählt die Lavaquellen unter sich, seine Sonde reicht bis 4 Blöcke hinab, bis 60 FE/t auf Io, sonst 30, ohne Lava zu verbrauchen ([Warte](docs/bilder/teil13zk-vulkanwarte.png), [Landeplatz](docs/bilder/teil13zk-landeplatz.png), [Generator](docs/bilder/teil13zk-generator.png)). **Dabei gefundener Fehler behoben:** Ausbrüche auf Io und Venus, Sonar und Schlotfeld-Spawns auf Europa und der Reif auf Kallisto rechneten zur Laufzeit mit falschem Geländesalz (0) und lagen deshalb an falschen Stellen; GameTest `terrain_salts` prüft das jetzt. Geprüft im Testclient und per RCON: Reparatur, dichte Räume, Licht, Ausleger, Vorhersage, Sprung (mit Anlauf 9,7 Blöcke, im Gehen 4,6; die Lücke braucht 7,4). Offen: Überleben ohne Befehle (`docs/TODO.md` 17m); wo Lokis Ostrand schon erkundet ist, fehlt die Warte. **13zj Io-Gelände und Ausbrüche erledigt (23.12.2026):** `spacers:io` ist landbar (`world/IoTerrain`, JUnit): geschichtete Schwefelebenen in Gelb, Orange und Rot mit Abbruchkanten und weißem Reif, rotbraune Pole, **kein einziger Krater**. **Paterae** (eingestürzte Kessel, etwa alle 1.000 Blöcke einer) mit Lavaseen unter treibenden Krustenplatten, schwarzen Lavazungen und roten oder weißen Auswurfringen; an den echten Orten **Loki** (x 3.542, z −903, Ø ≈ 440, Lavasee als Hufeisen um eine Insel), **Pele** (x 7.292, z 1.319, roter Ring Ø 2.600) und **Boösaule** (x 6.250, z 694, bis ≈ 150 über der Ebene), dazu einzelne gekippte Bergblöcke mit einer steilen Abbruchseite. Im Gestein Lava-Adern. **Ausbrüche** (`world/IoVolcanoes`): je Schlot im Schnitt alle 17 Minuten 15 s Grollen, dann 2 Minuten Lavafontäne, brennende Brocken und ein Gasschirm, 140–190 Blöcke hoch, aus 340 Blöcken Entfernung noch zu sehen. Fünf neue Blöcke, Schwefelboden gibt Schwefel, die Kugel im All zeigt Loki und Pele ([Loki](docs/bilder/teil13zj-loki.png), [Boösaule](docs/bilder/teil13zj-boosaule.png), [Ausbruch](docs/bilder/teil13zj-pele-ausbruch.png), [aus dem All](docs/bilder/teil13zj-aus-dem-all.png)). Geprüft am Server: 28.650 Säulen blockgenau wie gerechnet, Schiff wechselt im Anflug nach Io, Tick ≈ 2–4 ms im Ausbruch; im Testclient: Landschaft, ganzer Ausbruch mit Mobs am Kraterrand, Wassereimer → Eis, Beute. Offen: Überleben mit echtem Schiff (`docs/TODO.md` 17m). **13zi1 Europa-Kreaturen und 13zi2 Schlotkrake erledigt (23.12.2026):** fünf Arten mit eigenem Körperbau (`mob/EuropaMob`), jede im Dunkeln zuerst an ihrem Licht zu erkennen. **Laternenqualle** (Lichterkette; mit Leuchttinte oder Glowstone gefüttert legt sie sich 4 Minuten als Ring um den Taucher und leuchtet wirklich), **Schlotkrabbe** (Schornstein auf zwei Scheren, Heißwasserstrahl wirft hoch, Schild schließt den Schlot), **Echojäger** (Klick als Lichtring: wer sich bewegt, wird gefunden, wer stillhält, nicht), **Spaltenaal** (gefaltet unter dünnem Eis, bricht durch und zieht hinab, bis man ihn trifft), **Röhrenwurmfeld** (zieht sich als Welle ein, der Kranz hält Taucher fest) ([Arten](docs/bilder/teil13zi1-kreaturen.png), [Lichtring](docs/bilder/teil13zi1-lichtring.png), [Spaltenaal](docs/bilder/teil13zi1-spaltenaal.png)). **Boss Schlotkrake** (`mob/VentKraken`) in einem festen Schlotfeld unter Conamara (x 5.437, z −625): Die **Köderlaterne** aus der Taucherglocke (nachbaubar) ruft ihn am Schlotaltar, das Sonar nennt den Ort. Nur die acht Arme sind angreifbar; ein gekappter Arm öffnet für 6,5 s das Auge, nur dort nimmt er Schaden. Phase 2: Tinte löscht alle Lichter, Phase 3: er reißt die Taucher mit nach oben, bricht das Eis auf und kämpft zwischen den Schollen weiter. Beute: Trophäe, 24–40 Helium-3, Erfolg „Lasst das Licht aus“ ([Kampf](docs/bilder/teil13zi2-kampf.png), [an der Oberfläche](docs/bilder/teil13zi2-schlotkrake.png)). Geprüft im Testclient: jede Mechanik am Spieler, Arme und Auge mit Schwerthieben, alle Phasen, Beute, natürliche Spawns. Offen: der ganze Kampf im Überleben ohne Befehle (`docs/TODO.md` 17m); in alten Welten fehlt das Schlotfeld, wenn Conamara schon erkundet ist. **13zh Bohrstation und Unterwasserbasis erledigt (22.12.2026):** `spacers:europa_station`, einmal je Welt bei x 5.128, z −1.016 (`/locate`; das Logbuch der Kallisto-Basis nennt den Ort). Oben Bohrturm mit Seilscheibe auf einem Deck, Wohnkapsel, Landeplatz, Solarfeld; ein Schacht durchs Eis, auf halber Höhe zugefroren; darunter **vier Druckkugeln unter dem Eis** (Schleuse mit offenem Tauchbecken, Schlafraum, Labor mit Glaskuppel und Sonar, ein aufgerissenes geflutetes Modul, seit 13zi1 mit Echojäger-Spawner) und eine **Lichterkette zur Taucherglocke** am Grund. Wieder anwerfen: das gerissene Solarkabel mit **zwei Kabeln** flicken, dann gehen Licht, **Schmelzkopf** (`spacers:station_console`), Luft und **Sonar** (`spacers:sonar`, nennt die drei nächsten Schlotfelder) an. Neu für alle: Wasser unter einem Raum hält die Luft (eigene Tauchbecken), Kabel gehen unter Wasser, Kabelnetze verteilen Strom reihum statt den nächsten Abnehmer zuerst voll zu laden. Geprüft: Kabel geflickt → nach Sekunden Licht, Basis und Glocke dicht, Schacht nach ≈ 60 s frei, Leiter durchgehend; Spieler ohne Anzug in der Kuppel: volle Luft, volles Leben; Sonar nannte drei Schlotfelder; offenes Schott macht die Basis undicht ([oben](docs/bilder/teil13zh-station.png), [Basis unter dem Eis](docs/bilder/teil13zh-basis.png), [innen](docs/bilder/teil13zh-innen.png)). Offen: alles im Überleben (`docs/TODO.md` 17m); Bosspeilung am Sonar und Rufgegenstand in der Glocke seit 13zi2. **13zg Europa-Gelände und Ozean erledigt (22.12.2026):** `spacers:europa` mit eigenem Gelände (`world/EuropaTerrain`, JUnit): Eisschale über einem **durchgehenden Ozean** (Wasser bis y 88, Ebene um y 96, Eis 24–40 dick, Meeresgrund um y −20). **Doppelgrate** mit rotbraunem Salzeis, die 70 großen an festen Orten, gleich in jeder Welt und auf der Kugel im All; **Chaosgebiete** (Conamara Ø ≈ 600) aus gekippten Schollen (4–10 dick) mit offenen Spalten, dünnem Eis und salzigem Trümmereis; **Pwyll** mit weißen Strahlen; **Eisklingen** in Ost-West-Reihen am Äquator; am Meeresgrund Schlotfelder mit glühenden, rauchenden Mündungen. Vier Blöcke (Europa-Eis, rotbraunes Salzeis, Meeresschlick, Meeresgrundgestein), Europa-Eis + Eimer → Wassereimer. Regeln: dünnes Eis bricht unter dem Spieler, Gießen gefriert an der Oberfläche und bleibt unter dem Eis flüssig, der Anzug gibt auch unter Wasser Sauerstoff, Wasser hat +2 °C, die Tiefe ist dunkel. Geprüft am Server und im Testclient: 631.442 Blöcke ohne Abweichung von der Rechnung; dünnes Eis brach nach ≈ 1,5 s; 17 s in y 60: 17 Sauerstoff, volle Luft, volles Leben; Schiff ins All und zurück ([Conamara](docs/bilder/teil13zg-conamara.png), [Doppelgrat](docs/bilder/teil13zg-doppelgrat.png), [Eisklingen](docs/bilder/teil13zg-eisklingen.png), [Schlot](docs/bilder/teil13zg-schlot.png), [aus dem All](docs/bilder/teil13zg-aus-dem-all.png)). Offen: Anflug und Tauchen im Überleben (`docs/TODO.md` 17m). **13zd Ganymed-Gelände erledigt (22.12.2026):** `spacers:ganymede` ist landbar: dunkles Kraterland mit geschwungenen Furchen (Galileo Regio), helle Furchenfelder und Bänder mit geraden Kanten (Uruk Sulcus), Strahlenkrater (Osiris) mit weißen Strahlen, Reifkappen ab 50° mit Polarlicht, Jupiter fest am Himmel, Mosaik auf der Kugel im All, Ganymed-Staub hell und dunkel, Wassereimer wird zu Eis. Geprüft: JUnit (42 % dunkel, 57 % Furchenland ohne Kappen) und Testclient, Schwerkraft 1,43 m/s², Temperatur am Tag −120 °C ([Furchenkante](docs/bilder/teil13zd-furchenkante.png), [Polarlicht](docs/bilder/teil13zd-polarlicht.png), [Kugel](docs/bilder/teil13zd-kugel.png)). Offen: Anflug mit echtem Schiff (17m). **13zc Kallisto-Kreaturen erledigt (19.12.2026):** Entwurf `docs/planeten/kallisto-kreaturen.md` freigegeben (Zackenhocker, Spiegelkäfer, Kraterspringer; Reifzecke nur aus dem Spawner der Forschungsbasis; kein Boss). **Zackenhocker** (`spacers:knob_lurker`, Eiszacken-Felder, nachts, am Tag selten): sitzt zusammengeklappt als Eiszacken (Beine am Kegel, Augen dunkel, Rüstung 10 statt 4), wacht bei einem Spieler unter 4 Blöcken, Abbau in 6 Blöcken oder einem Treffer auf, Stich friert ein (+120 Frost-Ticks), geht ohne Ziel heim und klappt wieder zusammen. **Spiegelkäfer** (`spacers:mirror_beetle`, helles Becken-Eis, Gruppen zu 2–4, Reif lockt und vermehrt): Wer einen trifft, hat die ganze Gruppe gegen sich; sie laufen auf 12 Blöcke heran, bündeln am Tag unter freiem Himmel 2 s das Sonnenlicht (Lichtstrahl, 3 Schaden, 3 s Feuer), nachts nur ein Blendblitz (Blindheit 2 s), danach fliehen sie. **Reifzecke** (`spacers:frost_tick`, nur aus dem Spawner im aufgerissenen Laborende): beißt einmal, sitzt dann aufrecht auf dem Anzugrücken und trinkt 4 s Sauerstoff je 2 s; zweimal Schleichen, Wasser oder Lava schütteln sie ab. **Kraterspringer** (`spacers:crater_leaper`, Kraterebene und Pol, Herden zu 2–3): wie ein Pferd zähmen (Reif beruhigt), ohne Sattel reiten, aufgeladener Sprung bis 8 hoch und 25 weit, kein Fallschaden. Geprüft am Server (RCON) und im Testclient: Zackenhocker klappt nach 2 s daheim zusammen, wacht beim Treffer auf, Ziel-Zombie 84 Frost-Ticks, ohne Ziel zurück und zusammengeklappt; drei Käfer gegen einen Zombie: am Tag nacheinander Feuer 3 s und −3 Leben, nachts Blindheit, danach 10–20 Blöcke Flucht; Spawner der Basis (−4.897 67 −1.399) enthält die Reifzecke; Reifzecke am Spieler: Sauerstoff 3/s statt 1/s, Spieler bleibt stehen, zweimal Schleichen wirft sie ab; Kraterspringer geritten, Sprung mit 1,2 s Aufladen ≈ 6 hoch und ≈ 20 weit, Leben von Tier und Reiter unverändert ([Bild](docs/bilder/teil13zc-kreaturen.png), [Reifzecke](docs/bilder/teil13zc-reifzecke.png)). Offen: natürliche Spawns und alles im Überleben (`docs/TODO.md` 17m). **13zb Forschungsbasis Kallisto erledigt (18.12.2026):** Entwurf `docs/planeten/kallisto-forschungsbasis.md` freigegeben (eine Basis und Außenposten; Reaktor gibt Strom, Anschluss und Tankstelle; Helium-3; leerer Spawner für 13zc). Struktur `spacers:callisto_base` einmal am Ostrand der hellen Valhalla-Mitte (Landeplatz bei x −4.856, z −1.400, y 66, per `/locate`), Plan als reine Rechnung `world/CallistoBaseLayout` (JUnit, 4 Tests: Wohnbereich dicht und < 2.000 Luftblöcke, alle Kisten innen, Kabel Reaktor → Akku durchgehend, je ein Licht/Spawner/Reaktor): runder Landeplatz mit gelbem Ring und sieben Landelichtern, Knoten mit Schleuse (zwei Drucktüren) unter einem Staubwall, Wohnröhre (Betten, Spinde, Funkecke mit Logbuch und der einzigen Notleuchte), Laborröhre mit Schott, dahinter das vom Einschlag aufgerissene Ende mit Krater und leerem Spawner, Fusionsreaktor (Titanturm, Kühlflügel), Treibstoffanlage (Eisgraben mit Schiene, Elektrolyseur-Schuppen, drei Tanks, Kupferrohr zum Tankanschluss), Rover ohne Räder, Antennenschüssel auf Jupiter gerichtet, totes Solarfeld. Außenposten `spacers:callisto_outpost` etwa einer je 3.000 × 3.000 (Platte, Seismometer, Mast, Panel, Kiste). Neuer Block `spacers:fusion_reactor`: Helium-3 hinein → je Stück ≈ 4 min, höchstens ≈ 1 h; solange er läuft 100 FE/t an alle Nachbarn (Kabel der Basis, eigener Anschluss vorn), Wasserstoff 50 mB/s in Schiffe im Umkreis 40, Kupferlampen der Basis an. Am Server gemessen: Erzeuger im Knoten lädt mit 1.900 FE/s, Raum „dicht“, Testschiff über dem Landeplatz 500 mB in 10 s, Lampen an; Bilder im Testclient ([Ost](docs/bilder/teil13zb-basis-ost.png), [West mit Krater](docs/bilder/teil13zb-basis-west.png), [innen](docs/bilder/teil13zb-innen.png), [Nacht](docs/bilder/teil13zb-nacht.png), [Außenposten](docs/bilder/teil13zb-aussenposten.png)). Offen: Basis mit echtem Schiff anfliegen und im Überleben anwerfen (`docs/TODO.md` 17m); Spawner füllt 13zc.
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
