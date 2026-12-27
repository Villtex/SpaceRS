# Notizen

Anmerkungen, bekannte Grenzen, Beobachtungen, Messwerte und kleine Festlegungen, nach Thema. Hier steht nichts, was zu
tun ist (das kommt nach `docs/TODO.md`); Entwurfsentscheidungen mit Datum stehen in `docs/ENTWURF.md` Abschnitt 12.
Eine Grenze wird erst angefasst, wenn sie im Spiel stört; dann kommt sie als Aufgabe ins TODO.

## Werft und Schiffe (Teil 1)

- Geplante Ticks (Repeater, Beobachter, Wasser) ziehen beim Zusammensetzen/Zerlegen/Dimensionswechsel mit, aber mit
  1 Tick statt der Restzeit; in der Werft selbst gibt es beim Umsetzen keine Nachbar-Updates (Sand fiele sonst).
- Werft-Chunks werden seit 17b leer erzeugt; in Welten von vorher behalten schon erzeugte Werft-Chunks (Plätze, die
  einmal belegt waren) ihr Gelände.
- Schiffe wachsen nur (Bauen außerhalb von `min..max`, bis 120 Blöcke waagerecht vom Anker); abgebaute Randblöcke
  verkleinern den Kasten nicht.
- Schiffs-ID = Platznummer je Dimension; frei gewordene Nummern werden wiederverwendet, beim Dimensionswechsel
  bekommt das Schiff die Nummer seines neuen Platzes.
- Zerlegen rundet die Lage auf die nächste 90°-Lage um alle Achsen; ein Block, der nicht in die neue Richtung zeigen
  kann (Treppe nach oben), behält seinen Wert.

## Darstellung und Übertragung (Teil 2)

- Wasser/Lava auf dem Schiff werden gezeichnet (seit 11.12.2026, Feld auf dem Schiff), aber ohne Hitbox-Effekte in der
  Welt: Schwimmen und Strömung wirken nur, wo die Mitnahme den Spieler in die Werft rechnet. Wasser, das über den
  Deckrand läuft, fällt in der Werft unsichtbar in die Tiefe.
- Licht (17i, 12.12.2026): Blocklicht = heller Wert aus Werft und Welt, Himmelslicht = dunklerer Wert. Weltlicht je Block
  an der Blockmitte, einmal je Tick: auf dem Schiff in Stufen je Block, nicht weich übergeblendet. Ungeladene Chunks
  und über der Bauhöhe zählt nur das Werftlicht.
- Partikel (17i): `ClientLevel.addParticle` aus der Werft dreht die Geschwindigkeit mit dem Schiff. Notenpartikel tragen
  in `xd` die Farbe: auf gedrehten Schiffen falsche Notenfarbe. Die Schiffsgeschwindigkeit erben Partikel nicht.

## Klicks und Bauen (Teil 3)

- Blickrichtung beim Setzen: Client nimmt die Lage des letzten Ticks, Server die aktuelle; bei schneller Drehung nahe
  45° kann die Vorhersage kurz anders ausgerichtet sein, der Server korrigiert.

## Mitfahren und Kollision (Teil 4)

- Mitfahren gilt für alles im Kasten des Schiffs plus 3 Blöcke darüber (`Ship.carries`), nicht für den Rumpf: wer in
  einem U-förmigen Schiff auf dem Boden steht, fährt mit.
- Ersticken in Schiffsblöcken und Effekte von Blöcken, in denen man steht (Spinnweben, Seelensand-Tempo von innen,
  `applyEffectsFromBlocks`), kommen aus der Welt; wer in Schiffsblöcken steckt, wird ohnehin hinausgeschoben (17h).
- Zielblock auf dem Schiff: die Signalstärke rechnet Vanilla aus dem Weltpunkt des Treffers, passt also nicht zur
  getroffenen Stelle (17h). Geschosse prüfen Schiffe immer mit Kollisionsform, nie mit Umriss.
- Mobs an Bord: Kollision und Mitfahren gehen, Wegfindung kennt das Schiff nicht.

## Physik (Teil 5)

- Schiff gegen Schiff (17h) ohne Drehimpuls: ein streifender Stoß dreht keins der beiden; ein Schiff auf einem anderen
  dreht nicht mit, wenn das untere giert (nur Reibung). Kontakt über die achsenparallelen Hüllen (bei 45° bis 0,2 Blöcke
  zu breit, wie gegen Gelände).
- Masse je Block = volle Blockmasse (Halbstufe, Fackel wiegen wie ein Block); Dichte über `SoundType` grob.
- Kein Drehmoment aus Bodenkontakt: ein Schiff, das halb über einer Kante liegt, kippt nicht, es liegt auf dem
  höchsten Punkt; ein gekippt aufgesetztes Schiff bleibt gekippt liegen.
- Schiffe über ungeladenen Chunks stehen still; ein Schiff hält die Welt-Chunks unter sich nicht selbst geladen.
- Freie Schiffe bewegen sich nur in Chunks, deren Entities ticken (Simulationsweite): ein Schiff, das ein Spieler nur
  von weit weg sieht, steht dort still in der Luft (wie Vanilla-Mobs).

## Steuerung (Teil 6)

- Ohne Triebwerke nach unten heißt „runter“ freier Fall (mit Luftwiderstand); seitlich ohne Seitentriebwerke bremst
  nur der Luftwiderstand.
- Sitzposition und Haltung des Piloten sind Vanilla (Platzhalter); Pilot sitzt über der Sitzfläche.

## Sechs Freiheitsgrade (Teil 7)

- Kein Kreiselterm (ω × Iω) in der Drehung: lange Schiffe, die schnell um eine schräge Achse drehen, taumeln nicht
  echt. Achsen sind über die Deviationsmomente gekoppelt (Gieren nickt ein Schiff mit schiefem Schwerpunkt etwas).
- Kreisel je Achse über das Diagonal-Trägheitsmoment der Achse (Deviationsmomente nicht ausgeglichen); der Assistent
  richtet nur zur Weltwaagerechten auf, auch im Systemraum (dort bleiben Spieler so aufrecht auf dem Deck).
- Pilot: drei Bilder Versatz (bis 22 cm) beim harten Aufsetzen mit Neigung, danach wieder exakt; sonst ±0,3 mm.
  Ursache nicht gesucht (vermutlich Server-Position des Sitzes gegen Client-Mitnahme beim abrupten Stopp).
- Entities auf gekipptem Deck: Hitbox steht in der Werft auf den Füßen (aufrecht zum Deck), in der Welt aufrecht
  zur Welt – an Wänden eines stark gekippten Schiffs ragt die Hitbox etwas hinein bzw. bleibt etwas weg.
- Steiler als 60° rutschen Entities ab; Vanilla meldet dabei waagerechte Kollision (Sprinten bricht ab).
- Spielerposition beim Ausloggen: nur der Gieranteil des Blicks wird relativ zum Schiff gemerkt.

## Weltraumgrenze und Systemraum (Teil 8)

- Im All ohne Schwerkraft bremst nur Schub gegen die Flugrichtung: ein Schiff nur mit Hubtriebwerken steigt nach dem
  Loslassen weiter (der Assistent kann nicht bremsen). Testschiffe nur mit Hubtriebwerken können im All nicht vor- oder
  zurückfliegen; im Test die Geschwindigkeit per `/spacers ship drift` setzen. Ein außermittiges Heck-Triebwerk bringt
  ein kleines Schiff ins Rollen.
- Ohne Reiseantrieb höchstens 1,5 Blöcke/Tick, auch im All.
- Schiffe ohne Spieler im Systemraum halten ihre Chunks nicht geladen; nach dem Wechsel hält ein Portal-Ticket die
  Ankunft ≈ 15 s.
- Leere Chunks des Systemraums außerhalb der Werft werden nie gespeichert: ein von Hand geleerter Chunk behält seine
  zuletzt gespeicherten Blöcke.
- Lage und Geschwindigkeit bleiben beim Wechsel unverändert (Welt-oben bleibt oben): wer am Äquator aufsteigt, fliegt
  im Systemraum tangential zur Kugel weiter.
- Lebewesen im Systemraum haben Vanilla-Schwerkraft.

## Sonnensystem und Reisen (Teil 9)

- Reiseantrieb verzehnfacht Schub der vorhandenen Triebwerke und des Kreisels bei gleichem Verbrauch (kein eigener
  Block); am Rand eines Mitnahme-Bereichs wird die Geschwindigkeit sofort auf 1,5 Blöcke/Tick gekappt. Über
  10 Blöcke/Tick bleibt der Pilot zurück (daher die Grenze 10).

## Mond (Teil 10)

- Himmel (17j2): Erde und Mars am Mondhimmel zeigen die Phase aus dem Systemraum, die Vanilla-Sonne läuft nach der
  Overworld-Uhr; die helle Seite zeigt zur Sonne, der Winkel passt aber nicht zum Abstand am Himmel. Steht die Sonne genau
  hinter dem Planeten, gilt er als voll. Die Finsternis-Scheibe deckt Vanillas Sonne, ein schwacher Ring ihres Rands bleibt
  sichtbar (wirkt wie eine Korona). Bei Finsternis bleiben Spawns und Solarstrom wie am Tag.

- Krater sind reine Höhenform (keine Auswurfstrahlen, keine Blöcke anderer Art); ein großer Krater kann im Mare liegen.
- Weltgrenze: wer sie mit `/worldborder` im Mond ändert, behält seine Grenze; der Mod setzt sie nur, solange sie
  Vanillas Standard ist. Die Werft-Ausnahme gilt für den ganzen Werftstreifen jeder Dimension.

## Sauerstoff und Anzug (Teil 11a)

- Dicht = volle Kollisionsblöcke, Treppen (`#minecraft:stairs`), Glasscheiben (`#c:glass_panes`) und die geschlossene
  Drucktür, je ganze Blockposition. Andere Türen, Falltüren, Halbstufen und Gitter lassen Luft durch.
- Vor 17p erzeugte Eis-/Wolkenstationen und Schwefelminen haben Eisentüren und sind damit undicht; von Hand gegen
  Drucktüren tauschen. Eigene Luftschleusen mit Vanilla-Türen ebenso.
- Der Raum wird jede Sekunde neu gesucht (≤ 2.000 Blöcke je Erzeuger).
- Ein Raum, der nach einem Leck noch Luft „hat“, verliert sie sofort (kein langsames Entweichen, kein Sog).
- Die Anzeige zeigt den Sauerstoff, sobald der Anzug getragen wird, auch auf der Erde.
- Anzug hat keine Animation (keine Datei; GeckoLib lehnt leere Animationsdateien ab) und kein Equipment-Asset.
- Overworld über y ≈ 660 ist nicht atembar (halbe Luftdichte); Mobs auf hohen Schiffen ersticken dort.

## Temperatur und Wiedereintritt (Teil 11b)

- Wiedereintritt wirkt nur auf Blöcke, nicht auf Mitfahrer an der Front (Nutzer 17a).
- Verbrannte Blöcke geben nichts zurück; Block-Entities (Tanks) verlieren ihren Inhalt.
- Hitzeschild: Venus (Luftdichte 3) kostet dreimal so viel wie die Erde; eine 5×5-Front braucht dort 150.000 FE,
  mehr als ein Schild speichert (zwei Schilde oder Teilschaden).
- Wetter ändert die Temperatur nicht (Nutzer: bleibt so); kein Heizen/Kühlen außer dichten Räumen.

## Grundkette (Teil 12a)

- Das Fenster der Maschinen (17e) zeigt nur an; Pausieren oder Umschalten gibt es nicht.
- Fortschritt „Heimkehr“ zählt jeden Flug aus dem Systemraum zur Erde, nicht nur den vom Mond.
- Zwei Steuerungen verschiedener Maschinen auf gemeinsamen Blöcken (z. B. Elektrolyseur und Hitzeschild an einem
  Energieanschluss) laufen beide; der Anschluss gibt die erste gefundene (gleiche Maschinen: seit 17e nur eine).

## Mondrohstoffe, Titan, Strom (Teil 12c)

- Jade zeigt Akku-Ladung (über die Capability) nur, wenn Jade auch auf dem Server läuft; keine eigene Jade-Anbindung.
- JEI zeigt Rezepte nur, wenn JEI auch auf dem Server liegt (26.3 schickt Rezepte nicht an den Client).
- JEI 31.25 braucht die Mod `mezz_config` (Modrinth, 0.7.3 für 26.3). Testclient (13.12.2026): Maschinenseite
  „Electrolyzer Controller“ erscheint mit Wasser → Wasserstoff + Sauerstoff, „Uses 800 FE/s“.

## Monddungeon (Teil 12b)

- Räume sind achsparallel; läuft eine Röhre schräg hinein, ist die Öffnung etwas unregelmäßig.
- Die drei Versuche nahe am Nullpunkt (`lava_tube_first`) können auf einem Seed ohne Mare in 1.350 Blöcken leer
  ausgehen; dann ist der nächste Dungeon der aus `random_spread`.
- Siegelwand: wer sie mit Befehlen nachbaut, bekommt keine wachende Wand (nur die generierte hat den geplanten Tick).
- Gegner lebendig (17l, 13.12.2026): neue Modelle für Milbe (Rückenplatten, Knickbeine, Selenit-Splitter), Staubgeist
  (Saum und Ärmel schwingen nach, Krallen, leuchtende Augen), Irrlicht (Rautenkristall, durchscheinend, Herz leuchtet
  durch), Schattensplitter (Splitter zittern einzeln); Wächter mit gleichem Modell, neuer Bemalung und Animation; Kern mit
  schlagendem Herz (Bone `pulse`) und violetten Funken. Das Irrlicht weicht unter 6 Blöcken zurück (RCON: 3,4 → 5,5
  Blöcke in 120 Ticks). Der Staubgeist nimmt je Treffer 30 s aus dem Anzug und 30 s aus *einer* Flasche (erst die
  Flaschenplätze, dann das Inventar); RCON: 4 Treffer, erste Flasche 600 → 480, zweite voll. Herzschlag und Treffer-Zucken
  des Kerns nicht als Bildserie geprüft.

## Mars (Teil 13a, 13c)

- Die Grubenketten auf den Vulkanflanken sind nur Schächte (Höhenfeld).
- Dünen nur als Querdünen.
- Mars-Gelände liegt als Höhenfeld in Java (`world/MarsTerrain`), keine Überhänge außer den Vanilla-Höhlen.
- Phobos/Deimos bringen keine neue Stufe (Nutzer, 09.12.2026).
- Koloss-Risse je Phase (17l): `colossus_cool` (Risse abgedunkelt, nur jedes zweite Pixel leuchtet), `colossus`,
  `colossus_hot` (heller, Risse breiter), [Bild](bilder/koloss-phasen-17l.png).
- Kopf-Folgen, Zuschnappen und Treffer-Zucken kommen aus dem Renderer, nicht aus der Animationsdatei; Mobs ohne
  `swingForAttack` beim Angriff schnappen nicht.

## Navigationscomputer (Teil 14a)

- Die Ankunftszeit lässt die Bahnbewegung des Ziels weg (`shortcut:` in `ShipHud.course`).
- Der Navigationscomputer verbrennt beim Wiedereintritt ohne Hitzeschild wie jeder andere Block; dann ist das Ziel weg.
  Nutzer (17a): bleibt so; das HUD meldet den Verlust (17n).
- Kein Weg für Trichter oder Computer (CC:Tweaked ist abgewählt), das Ziel nur über den Bildschirm.

## Autopilot (Teil 14b)

- Ein Schiff ohne Seitentriebwerke taucht beim Abflug aus 30 Blöcken über der Atmosphäre kurz ein paar Blöcke ab (es
  muss erst gieren, um auswärts zu schieben); gemessen 5 Blöcke. Wird es bei schweren Schiffen zu knapp: den
  Ankunftsabstand `Space.MARGIN` vergrößern.
- Nach der Ankunft hält der Flugassistent nur mit Gegenschub; ein Schiff nur mit Heck-Triebwerken treibt mit dem Rest
  (< 0,05 Blöcke/Tick) weiter, bei 100 Blöcken Abstand frühestens nach ~100 s in die Atmosphäre.
- Ohne Spieler auf dem Schiff laden keine Chunks: Der Autopilot fliegt dann nicht (wie jedes freie Schiff).
- Gemessen (63-t-Testschiff, 2 Heck-, je 1 Hoch-/Runter-Triebwerk): Erde → Mond vom ungünstigsten Startpunkt
  (Erdseite gegenüber dem Mond) ~7.300 Ticks (6 min), 14.300 mB; Halt 763–765 vom Mondmittelpunkt (Soll 760).

## Sprungantrieb (Teil 14c)

- Keine Partikel am Antrieb; nur Abblende, Ton und (seit 17e) Leuchten bei voller Ladung.
- Ladestand am Block nur in der HUD-Zeile (als Pilot) oder per `data get`; abgebaut zeigt der Tooltip ihn (17e).
- Unter 50 Blöcken vor dem Haltepunkt wird nicht gesprungen („schon am Ziel“); darüber kostet jeder Sprung
  mindestens einen Kristall.
- Der Haltepunkt liegt auf der Linie Ziel → Schiff; liegt dort ausnahmsweise ein anderer Körper, landet das Schiff
  trotzdem dort (bei den heutigen Bahnen nicht möglich: Monde sind weit genug von ihren Planeten).

## Ölkette (06.12.2026)

- Versteckte Gehäuse kollidieren je Zelle nur bis zur mittleren Modellhöhe (17e): an dünnen Teilen (Pumpenturm) geht
  man hindurch, kleine Aufbauten im Sockel sind begehbar; die Steuerung selbst bleibt ein voller Block.
- Teertümpel nur an Land; an steilen Hängen fällt er weg (über Wasser liegt stattdessen ein Ölteppich).
- Pleuel und Kurbel sind gerechnet; das Pleuel in der Animation hat eine feste Länge, kleine Abweichung zwischen den
  24 Stützstellen.
- Seismik-Station: vermisst nur geladene Chunks; zählt nur Rohöl-Quellblöcke, kein Ölsand.

## Kompatibilität (Teil 15a)

- Iris: in Mond und Systemraum sind Shader aus (`IrisMixin`, Entwurf 12, 07.12.2026). Mars zeigt den Overworld-Teil
  des Packs (Wolken, Dämmerung in Orange statt Blau). Oberhalb der Bauhöhe der Erde bleibt der Pack-Himmel hell (unser
  Abdunkeln bis zur Weltraumgrenze wirkt nur ohne Shader). Hängt an Iris-Interna (`Iris.getCurrentDimension`,
  `createPipeline`): nach Iris-Updates prüfen.
- Distant Horizons: Werft-Chunks gehen auf dem Client durch unsere eigene Ablage; ob DH sie als LOD bei x 27 Mio.
  speichert, nicht geprüft (unsichtbar, nur Speicher). Schiffe selbst haben keine LODs (verschwinden jenseits der
  normalen Sichtweite).
- Beim Zusammensetzen fragt jeder Block `mayInteract` (Spawnschutz); Claim-Mods, die nur über Abbau-Events schützen,
  werden nicht gefragt.
- Kein Hinweis im Spiel (Tooltip), dass Shift + Rechtsklick den Steuerstand aktiviert (nur Kreativmodus); steht im
  README.

## Werftportal (Teil 15c, 17r)

- Der Teleskoparm sucht nur die Spalte genau unter dem Brenner ab (Client); zwischen zwei Blöcken fährt er kurz durch
  bis zum nächsten tieferen Block.
- Licht der ganzen Brücke aus einem Punkt unter der Brückenmitte; Brücke und Fahrwerke haben keine Kollision.
- Geräusche: Motor und Schweißen eigen (15b), Amboss am Ende aus Vanilla.
- Ein Schiff, das während der Fahrt umgebaut wird, wird am Ende neu gesammelt; der Strom wurde für den alten Stand
  bezahlt.
- Zerlegen (17r): ein Schiff zählt als „im Portal“, wenn der Mittelpunkt seiner Lage zwischen den Schienen liegt. Wird
  die Steuerung mit `/setblock` ohne `destroy` entfernt, bleibt ein halb zerlegtes Schiff festgehalten (Vanilla
  überspringt dabei die Abbau-Folgen); `/spacers ship release <id>` löst es.

## Phobos und Deimos (Teil 13d–13g)

- Frachter-Häufigkeit: `random_spread` Abstand 40, Trennung 20 Chunks (≈ ein Frachter je 640 × 640 Blöcke, in allen vier
  Biomen); 17d gezählt: 36 auf ganz Phobos (2,3 je km²); bei Bedarf in `worldgen/structure_set/freighter_wreck.json`
  ändern. Schleifspur und Solarflügel folgen nur der Drehung, nicht der Neigung (Boden), die Kette hängt immer senkrecht.
- Leuchtfalter: sucht Licht nur nachts und höchstens alle 5–15 s je Falter (nach einem leeren Scan erst nach 15–20 s
  wieder).
- Spawn-Licht: Die Dimensionen setzen das Monster-Spawnlicht auf 0, aber die Nacht lässt ≈ 4 Himmelslicht übrig
  (Zeitleiste `sky_light_level` × 0,2667), im Freien spawnte so nie etwas. `PhobosMob.surfaceSpawn` prüft deshalb
  selbst: Licht ≤ 7 und kein Blocklicht (Dämmerung bis Morgen und Höhlen, nie Mittag); siehe `docs/ENTWURF.md` 12.
  Mond und Mars haben dieselbe Zeitleiste und dasselbe Licht 0; kommen dort Oberflächen-Monster hinzu, gilt dasselbe.
- Dichte (17n): Gruppen 1–2 und höchstens 2 Springer/Roller in 48 Blöcken (Nutzer 12.12.2026: Grenze 2 statt 3).
  Gemessen (Testclient, Phobos, 3000 Ticks Nacht, 128 Blöcke um den Spieler): vorher 71 (61 + 10), Grenze 8 weiter 71,
  Grenze 3 42 (29 + 13), Grenze 2 an zwei Stellen je 28 (19 + 9 bei 300/300, 20 + 8 bei −1000/−800), also ≈ 40 %.
- Weltgrenze von Phobos ist 4.000 Blöcke breit (±2.000): außerhalb spawnt nichts, an ihrem Rand nur auf der Innenseite.
  Spawn-Messungen deshalb nahe der Mitte machen.
- Testhinweis: Spieler im Vakuum ohne Anzug stirbt schnell; für Kampftests `effect give <Spieler> minecraft:resistance
  infinite 4 true` und `regeneration infinite 5 true`.

## Merkur (Teil 13h–13k)

- Strahlen nur bei mittleren Kratern (r ≤ 40).
- Eisstation: Modul bleibt ein Quader (muss dicht sein), gebrochen sind Turm und Flügel. Diagonaler Förderarm (17l):
  geschert, nicht gedreht (jede Reihe um einen Block versetzt); das Modul liegt dann 15 Blöcke seitlich. Polkrater sind oft kleiner als
  die Station: sie steht dann eher neben als in einem Krater. Häufigkeit (17d, `locate`-Raster): 84 in beiden
  Polstreifen |z| 11.000–14.250 (≈ 0,26 je km²).
- Hochleistungstriebwerk ist ein JSON-Blockmodell (erbt die Form vom Titan-Modell, nur dunkle Texturen).
- Der geschützte Anzug sieht aus wie der normale, nur der Tooltip zeigt „Heat protected“; der Hitzeschutz gilt nur am
  Brustteil (`space_suit`), Helm, Hose und Stiefel brauchen nichts.
- Glutgräber kühlt außerhalb des Bodens in 18.000 Ticks (halbe Merkur-Nacht) ab: Fugen glimmen nur (`glow_burrower_dim`),
  kein Feuer mehr beim Hervorbrechen, kaum Rauch; eingegraben am Tag wieder heiß (RCON: Heat 40 → 0, eingegraben mittags 18.000).
- Klippenschreiter lauert ohne Beute an Kanten mit ≥ 4 Blöcken Fall im Umkreis von 10 (20–60 s, Blick nach unten); RCON an
  einer 8 Blöcke hohen Stufe: bei drei Stichproben über 3.600 Ticks jedes Mal an der Kante.
- Glutgräber: Hitzeflimmern nur als Rauch. Ton der Merkur-Kreaturen nur aus Vanilla (Gürteltier, Magmawürfel,
  Amethyst, Schleim).

## Venus (Teil 13n–13s)

- Reiffresser: Panzer wächst wie beim Graphitfresser bis Stufe 3 (+6 Rüstung), daher höchstens 1 + 3 Tellur. Seit 17l sichtbar: je
  Stufe ein abgespreiztes dunkles Plattenpaar mit Frostkristall (Rumpf, erstes, zweites Segment; [Bild](bilder/reiffresser-panzer-17l.png)).
- Cleopatra: die Splitter verlangsamen nach Neuladen der Welt nicht mehr, sondern blenden (Merkmal nicht gespeichert,
  Splitter leben nur 5 s).
- Kapsel: Anker ist der tiefste Boden in 4 Blöcken um die Mittelsäule (seit 17l; bergauf eingegraben, an Hängen mit mehr
  als 4 Blöcken Unterschied keine Kapsel); der Hitzeschild folgt dem Boden; Häufigkeit 17d gezählt: 160 auf 8 × 8 km
  (2,5 je km²).
- Schwefelmine: die Vulkane der Venus sind flach; die Mine sucht nur den steilsten Anstieg im Umkreis von 24 Blöcken.
  Ausmauerung über dem alten Boden entfällt (17l); geprüft an vier Minen mit Anstieg 1–2, an einem steilen Hang nicht.
  Maschinenhaus mit Strom dicht (17d, `sealed=true`); Häufigkeit 59 auf 24 × 24 km, nur in drei großen
  Vulkan-/Schwefelgebieten (dort dicht, um den Ursprung keine).

## Balance (Teil 15b)

- Eisenhüllen sind absichtlich schwer (320 t heben mit 4 Triebwerken nicht ab), leicht baut man mit der
  Titan-Hüllenplatte (2 t, seit 17p). Treibstoff wiegt seit 17c mit (Kerosin 0,8 kg/mB, Wasserstoff 0,07).
- Bosskämpfe nur gerechnet: mit Diamantschwert und Raumanzug je 2–3 min.

## Leistung (Teil 17k)

Gemessen auf dem Testserver (Flachwelt, `tick query`, JFR-Profil des Server-Threads) und im Testclient (llvmpipe):
- Ruhende Schiffe: 10 Flöße à 5.000 Blöcke kosteten 25 ms je Tick (Median; ohne Schiffe 1,4 ms), fast alles Physik
  (Geländeboxen sammeln, Rumpf-Listen). Seit 17k schlafen sie nach 20 unveränderten Ticks: 3,3 ms (Rest = viele
  dauerhaft geladene Chunks). Nur ein Schiff, das unten aufliegt (Probe 5 cm nach unten), schläft: ein schwebendes
  verbrennt weiter Treibstoff, eines im leeren Systemraum wird weiter von Körpern mitgenommen. GameTest `ship_sleeps`.
  Ein Schiff, das in einen nicht tickenden Chunk ragt, wartet in der Luft, bis er tickt (gewollt, `ShipPhysics.loaded`); es schläft dabei nicht
  ein und fällt danach weiter. Daran wackelte der Test bis 23.12.2026 (Lage zufällig an einer Chunk-Grenze).
  Wecken: Blockänderung in der Welt in ihrem Kasten (+1 Block) oder in der Werft, Pilot,
  `put` (Befehle, Portal, Stöße), ein bewegtes oder umgebautes Schiff, das ihren Kasten berührt. Ein Kontakt allein
  weckt nicht: zwei gestapelte Schiffe stoßen sich jeden Tick an, das obere schläft zuerst ein.
- Kabelnetz: 40 Solarpaneele an 500 Kabeln (voller Akku, schlimmster Fall) 8,7 → 4,2 ms je Tick; die Seiten eines Netzes
  werden zwischengespeichert, die Maschinen weiter jedes Mal gefragt (Ports ohne fertige Maschine geben keinen Strom).
- Culling: Schiffe außerhalb des Sichtfelds (Würfel `rideArea`) werden weder gebaut noch beleuchtet noch gezeichnet;
  Extract je Bild mit 7 sichtbaren Flößen ≈ 1,1 ms, abgewandt 6 µs.
- Nicht geändert, weil es nicht stört:
  - Mesh-Neubau eines Floßes mit 5.000 Blöcken dauert 9–24 ms (ein Ruckler je gesetztem Block). Neubau je Abschnitt
    erst, wenn das beim Bauen auf großen Schiffen auffällt.
  - Lage-Payload: 10 Schiffe 1,4 KB, komprimiert ≈ 380 Bytes je Tick, solange sich eines bewegt (≈ 7,6 KB/s je Spieler).
  - Leuchtfalter: 100 Falter nachts zeigen den Lichtscan in 3 von 115 Proben, Tick-Zeit unverändert.
  - Sauerstoff-Raumsuche: höchstens 2.000 Blöcke je Sekunde und Erzeuger (≈ 0,01 ms je Tick).
  - Bodenprobe beim Schweben, `rideArea`, `SteerPayload`: nur bei geflogenen Schiffen, in keinem Profil sichtbar.

## Gelände 17l (13.12.2026)

- Mars: Barchane setzen die Region auf Dünen (Basaltsand), Biome sind aber nur auf 4 Blöcke genau: Hornspitzen bleiben
  Marssand. Die Rinnen sind flach (1,5 Blöcke) und von oben nur als feine Linien zu sehen. Unter Hellas entfallen
  Vulkane und Schluchten, die Lavaröhren eines Vulkans in der Zelle folgen dem Boden des Beckens (ohne Schächte).
- Mond: Mondeis liegt 1–3 Blöcke unter dem Boden der Polkrater (Boden unter y 76), auch angeschnitten an der Oberfläche;
  in einem großen Polkrater ≈ 9 % der Bodenspalten. Die Erzflecken unter y 30–80 im ganzen Polgebiet entfallen.
- Salze der Dichtefunktionen offline nachrechnen: `XoroshiroRandomSource(seed).forkPositional().fromHashOf("spacers:mars")
  .nextLong()` (Mond: `spacers:craters`); so lassen sich Stellen für Stichproben ohne Server finden.


## Jupiter (Teil 13u)

- Ein Schiff ohne Schub fällt in den Wolken mit etwa 25 Blöcken/s (bei y 600 gemessen: 50 Blöcke in 2 s); der Wind
  treibt es dabei am Äquator etwa 3 Blöcke/s nach Osten.
- Ein gehaltenes Schiff (`spacers ship hold`) behält seine Drift: zum Prüfen auch `drift <id> 0 0 0` setzen.
- Unter der Bauhöhe (y 320) gibt es keine Sterne aus der Weltraum-Aufhellung; Sterne und Monde verschwinden ab y 730
  in den Wolken (`JupiterAir.clouds`), der Nebel deckt den Himmel ganz ab (`skyEnd` 0).
- Blitze sind echte Vanilla-Blitze an der Weltlage des Schiffs: Lichtblitz, Donner, Schaden an Mitfahrern im Umkreis;
  Feuer entsteht nicht (dort ist kein Block).
- Gasschöpfer (Teil 13v), gemessen mit einem Schöpfer, gehaltenes Schiff, 0,5 Blöcke/Tick über 300 Blöcke: Dunst
  (y 850) +136 mB, Ammoniakwolken (y 650) +340, braune Wolken (y 400) +1.156, Wasserwolken (y 150) +3.955 Wasserstoff;
  in den Wasserwolken also ≈ 6,6 mB/Tick, ein Titantriebwerk verbraucht unter Volllast 4. Helium-3 und Ammoniak kamen
  in der Kiste neben dem Schöpfer an.
- Ein Schiff, das an einem ungeladenen Chunk stehen bleibt (nur ohne Spieler), behält seine Drift und schöpft weiter.
- Eine Kiste oben auf dem Schiff kann der Hagel zerschlagen (Holz): Behälter unter Deck setzen.
- Bauwerke (13y1): In den Wasserwolken sieht man nur ≈ 10–20 Blöcke weit; die Sonde zeigt sich zuerst als Lampe und Schirm. Formen im Testclient prüfen: Nebel vorübergehend abschalten (nicht committen), danach Bilder mit Nebel. Blitzkraftwerk am Server: 8 Blitze in 31 s, je 20.000 FE.
- Bauwerke (13y2): Raffineriebrenner am Server: 1.150 mB Wasserstoff in 23 s in ein angedocktes Schiff, ein Eimer brannte ≈ 80 s (Zufall, Mittel 120 s), dabei 2 Helium-3. Geplante Ticks des Brenners laufen nur mit Spieler in der Nähe (Server-Grenze), `/setblock …[fuel=4]` zündet ihn auch. Die Ketten zwischen Ballon und Deck sind aus der Ferne kaum zu sehen; im Nebel erkennt man zuerst den Ballon. Lage eines Wracks: `World(region).start(x, z, "spacers:jupiter_wreck")` mit x/z aus `locate` (gibt den Startchunk, nicht das Auge).
- Kreaturen (13z1): Ohne Spieler spawnt auf dem Jupiter nichts (eigener Spawner um die Spieler). Wolkenjäger greifen Kreative nicht an; Treffer am Server mit NoAI-Zombie messen (Skill `spacers-creatures`). Der Floater zählt jedes stehende Lebewesen auf dem Rücken als Reiter (`onGround`), Schwebendes nicht.
- Kreaturen (13z2): Die Spawnsperre „keiner der Art in der Nähe“ zählt auch beschworene Wesen (ein liegengebliebener Test-Schwärmer verhinderte jeden Schwarm). Der Jupiter-Tag läuft auf der Oberwelt-Uhr mit 12.000 Ticks: Nacht mit `time set 9000`. Die Augen des Polarlichtgeists leuchten im Spiel schwächer als erwartet (durchscheinend gerendert). Ein Schiff ohne `hold` sinkt in den Wasserwolken in Sekunden unter die Druckgrenze.
- Kreaturen (13z3): Das durchscheinende Gasegel zeigt innen liegende leuchtende Würfel nicht (die Glanzmaske besteht den Tiefentest gegen die Haut nicht): die Gasblase ist deshalb als leuchtende Flecken auf die Haut gemalt. Auf dem Raffineriedeck stehen Tanks und Haus im Weg: Testwesen auf freie Plätze (x 0–15, z 9199–9206) setzen, sonst findet das Gasegel keinen Weg. Ein NoAI-Zombie mit 20 Leben wurde im ersten Versuch nicht als Ziel genommen, einer mit 1000 Leben schon. Rückschlag der Gasegel ist 0,2.
- Kreaturen (13z4): Der Sturmleviathan ist auf Ring 48 im ziegelroten Nebel nur schwach zu sehen; deutlich wird er beim Herabstoßen. Ein Spieler innerhalb der Deckreling wird von den Böen nicht über Bord geweht (die Reling hält ihn auf). Ein Schiff ohne Triebwerk treibt in Phase 2 aus der Arena. Welten, deren Raffinerie vor 13z4 entstand, haben keinen Altar (nur neu erzeugte Chunks). Testen: ein toter Spieler zählt als „nicht in der Arena“ (Boss heilt und zieht ab) – vor jeder Messung auf Respawn prüfen. Stoß-Bilder fängt ein Skript, das die Bossposition per RCON abfragt und den Spieler darauf ausrichtet, sobald der Boss tiefer als Deck + 8 in 28 Blöcken ist; im Überlebensmodus (Kreative greift er nicht an) mit Resistenz und F1 (sonst verdeckt der Frostrand der Jupiterkälte das Bild).

## Kallisto (Teil 13za)

- Kallisto gerät regelmäßig in den Jupiterschatten (vorhandene Finsternis-Rechnung): Dann ist es mittags dunkel und die Anzeige zeigt ≈ −132 °C statt −110 °C. Für Bilder mit `tick sprint 30000` aus dem Schatten spulen.
- Gemessen (Server, RCON): Valhalla-Mitte y 66 aus Becken-Eis; Kraterebene y 68–78; auf einer Strecke von 1.200 Blöcken drei äußere Ringstufen, 14–20 Blöcke hoch mit 4–6 Blöcke tiefem Graben davor; in einem Zackenfeld tragen ≈ 6 % der Säulen Reif.
- Die Eiszacken stehen schräg und gestuft statt als gerechnete Kegel. Die damals vermutete Ursache (Dichteraster in 4-Block-Zellen) stimmt laut 13zg nicht (26.3 füllt je Block); auf Kallisto nicht nachgemessen.

## Kallisto-Forschungsbasis (Teil 13zb)

- Gemessen (Server, RCON, mit Spieler in der Nähe): Reaktor an → Erzeuger im Knoten lädt mit 1.900 FE/s (2.000 rein, 100 Verbrauch), Raum „dicht“; Kupferlampen an; Testschiff über dem Landeplatz 500 mB Wasserstoff in 10 s. Der Akku im Boden bleibt leer, bis der Erzeuger voll ist (er gibt alles sofort weiter).
- `setblock` eines Reaktors über einen Reaktor löst keinen Tick aus (`onPlace` nur bei neuem Block, wie beim Brenner): zum Testen erst Luft setzen.

## Kallisto-Kreaturen (Teil 13zc)

- Nichts kann in 26.3 auf einem Spieler reiten: `Entity#startRiding` lehnt Fahrzeuge ab, deren Typ nicht gespeichert wird
  (`EntityType#canSerialize`, beim Spieler falsch). Die Reifzecke hält sich darum selbst am Rücken (Wirt als
  synchronisierte Entity-ID, Server und Client setzen die Position jeden Tick).
- Kraterspringer: ein Sprung mit 1,2 s Aufladen (W gedrückt) ging ≈ 6 Blöcke hoch und ≈ 20 weit, Flug ≈ 3,5 s.
- Spiegelkäfer ohne Sonne (Nacht, Jupiterschatten, unter einem Dach): nur der Blendblitz.

## Ganymed-Gelände (Teil 13zd2)

- Orte (x/z): Kluft in Arbela Sulcus 1.498/2.904, Steilwand 34 Blöcke −324/2.748, Enki Catena −1.444/−4.046, Uruk Sulcus −16.700/−80,
  Gilgamesh −13.000/6.545, Osiris −17.300/3.950 (Rückseite, Jupiter dort unter dem Horizont).
- In jeder Welt gleich (`GanymedeTerrain.LAYOUT`): Schollen, Bänder, Klüfte, Strahlenkrater, Palimpseste. Je Welt anders: Krater,
  Wellen, Furchen im dunklen Land. `tools/textures.py` `ganymede_globe` rechnet das Netz nach: Änderungen immer an beiden Stellen.
- Rechenzeit ≈ 2 µs je Säule (Höhe), ≈ 5,5 µs mit Boden (drei Höhen für die Hangrichtung). 121 Chunks in 1,3 s (Io 1,6, Europa 0,9).
- Welten, in denen Ganymed schon besucht wurde, haben an der Grenze zu neuen Chunks eine Kante (altes Gelände bleibt stehen).
- Ganymed gerät wie Kallisto in den Jupiterschatten (dann mittags dunkel, ≈ −139 °C); für Bilder `tick sprint 30000`.

## Europa (Teil 13zg)

- Orte (x/z): Conamara Chaos 5.437/−625, Pwyll 5.562/1.562 (Norden = −z, Westen = −x). Eisklingen nur bei |z| < ≈ 1.100.
- Rechenzeit ≈ 2 µs je Säule (Gelände, Grund und Material zusammen unter 2 ms je Chunk).
- Im Wasser sinkt man bei 1,31 m/s² kaum (≈ 1 Block in 17 s): zum Tauchen schwimmen oder schleichen.
- Nahe der Oberfläche kreuzt ein Doppelgrat Conamara: die Schollen tragen Stücke seiner Salzstreifen (gewollt, wie auf den Galileo-Bildern).
- Ein Schiff, das über Europa ins All wechselt und dort stehen bleibt, wird vom umlaufenden Mond nach einigen Sekunden wieder eingeholt.

## Europa-Bohrstation (Teil 13zh)

- 12 Panele geben mittags zusammen ≈ 48 FE/t (Sonne 0,2×), ein Sauerstofferzeuger braucht 5, das Pult 5 für das Licht und 1.000 FE je Eisschicht.
- Öffnet man das Schott zum gefluteten Modul, ist die Basis undicht (Erzeuger rot) und Wasser läuft hinein; Tür zu, dann ist sie nach einer Sekunde wieder dicht.
- Nachtsicht hilft im Ozean kaum (der dunkle Wassernebel bleibt); Seelaternen und die Kette sieht man etwa 60 Blöcke weit.

## Europa-Kreaturen und Schlotkrake (Teil 13zi)

- **Alte Welten:** Schlotfeld, Arena und Altar des Kraken entstehen nur in neu erzeugten Chunks. War Conamara (Umkreis 90 um 5.437/−625) schon
  erkundet, fehlen sie; Kreaturen spawnen trotzdem (eigener Spawner, kein Gelände nötig).
- Das Eis über der Arena bleibt nach Phase 3 offen (Umkreis 17, ab 6 Blöcken bleibt jede dritte Scholle). Von Spielern gesetzte Blöcke bleiben stehen.
- Dünnes Eis bricht oft schon unter dem Gewicht des Spielers, bevor der Aal zuschlägt; dann holt er ihn sich schwimmend.
- Gemessen (voller Raumanzug): Echojäger −6 Leben, Aalbiss −3,2, Krabbenstrahl −4 und ≈ 3,5 Blöcke hoch, Keule −7; Arm kappen drei Hiebe
  mit dem Netheritschwert, Auge 8 je Hieb. Kraken: 360 Leben, Aufstieg vom Grund ≈ 10 s, allein heilt er 4 je Sekunde und geht nach 60 s.
- Der Aal spawnt nur, wo es im Umkreis von 12–32 Blöcken dünnes Eis gibt: In fünf Stichproben auf Conamara kam er an einer.

## Io (Teil 13zj)

- Orte (x/z): Loki 3.542/−903, Pele 7.292/1.319, Boösaule 6.250/694. Jupiter steht nur bei |x| < 6.250 über dem Horizont.
- Rechenzeit ≈ 2 µs je Säule. Tick-Zeit während eines Ausbruchs im Mittel 2–4 ms, Spitzen ≈ 20 ms.
- Schaden: Am Rand von Pele (50 Blöcke vom Schlot) starb in einem ganzen Ausbruch einer von drei Testmobs, einer verlor 6 Leben, einer keins.
- Io gerät wie die anderen Monde in den Jupiterschatten (dann mittags dunkel).
- Lava-Adern sind ein Erz-Feature (`io_lava_veins`), ≈ 3 % des Gesteins; sie liegen nie an der Luft und fließen erst, wenn man sie anbohrt.
- Brocken, die beim Verlassen der Gegend mitten im Flug gespeichert werden, fallen beim Wiederkommen zu Ende und verschwinden ohne Knall.
- Wolken aus großen, durchscheinenden Partikeln vor schwarzem Himmel: die Asche-Pipeline der Venus schreibt Tiefe und mischt Nebel, das gab schwarze Löcher.

## Vulkanwarte und Erdwärme-Generator (Teil 13zk)

- Sprungweite auf Io (gemessen im Testclient): mit Anlauf 9,1–10,0 Blöcke, im Gehen 4,6–5,8, Höhe 2,0. Eine nachgerechnete Vanilla-Bewegung ergab 2 bis 3 Blöcke zu viel.
- Der Ausleger braucht für einen Tauchgang ≈ 35 s hinab, 10 s in der Lava, 35 s hinauf und wartet dann 90 s. Er läuft nur, solange das Pult geladen ist.
- Der Generator der Warte füllt zuerst den Sauerstofferzeuger (100.000 FE); das Pult bekommt in dieser Zeit gerade genug für Licht und Kran.
- **Alte Welten:** Die Warte entsteht nur in neuen Chunks. Auf Io, Venus, Europa und Kallisto liegen Ausbrüche, Schlotfeld-Spawns, Sonar-Ziele und Reif seit der Salz-Korrektur richtig; in schon erzeugten Chunks bleibt der Reif auf Kallisto, wie er war.

## Io-Kreaturen (Teil 13zl)

- Gemessen: Krustenfloß 0,32 Blöcke je Tick; Nadelgänger mit Tempo 0,2 → 1,5 m/s, mit 0,25 → 2,7 m/s (gebaut: 0,23, nicht nachgemessen), die Schrittanimation passt zu 2,25 m/s.
- Lebensraum (drei Weltseeds, Gebiet um Loki): Ebene 94 %, offene Lava 0,6 %, Lavazungen 0,7 %. Eine große Zunge liegt in jeder Welt bei x 3.100, z −540 (Loki).
- Ein Ausbruch an Pele brachte je Lauf 5 bis 8 Glutsterne an Land, der Rest fällt in den See. Sechs Minuten später lag außerhalb des Kraters kein Brocken mehr.
- Liegende Brocken stehen nur im Speicher: Wird der Server in diesen Minuten beendet, bleiben sie als Magmablöcke liegen (`IoVolcanoes.LUMPS`).
- **Alte Welten:** Der Spawner der Vulkanwarte ist leer, wenn die Warte vor 13zl erzeugt wurde. Auf der Venus sammeln sich seit der Korrektur wieder Magmablöcke um aktive Vulkane (jeder vierte Brocken, wie im Entwurf).
- In der Ich-Ansicht verdeckt ein angeklammerter Glutstern die untere Bildhälfte; nach unten schauen und zuschlagen löst ihn.

## Horchposten (Teil 13ze)

- Zwölf Panele geben mittags 48 FE/t; drei Sauerstofferzeuger und das Licht brauchen 20, die Winde 10 während der Fahrt. Unter jedem Raum liegt ein Akku (200.000 FE), der sich mit füllt.
- Ein ganzer Tag (72.000 Ticks, geflicktes Kabel, alles leer): abends knapp 1 Mio. FE gespeichert, die Nacht kostet rund 400.000. In der ersten Nacht geht das Licht aus (die Akkus am Rand sind noch leer), die Luft reicht.
- Ohne Strom kommt man über die Leiter bis zum Funkraum (31 Blöcke), an den Boden nur mit einem Sprung; hinaus führt der Boden der Kluft zu Fuß (nach Süden ≈ 250 Blöcke). Ins Lager springt man von der Plattform 6 Blöcke hinab auf den losen Steg.
- `/locate` nennt die Ecke des Raster-Chunks, hier 55 Blöcke daneben. Ein eingestellter Kompass dreht sich in jeder anderen Dimension im Kreis (Vanilla).
- **Alte Welten:** Der Posten entsteht nur in neuen Chunks; im Umkreis von 100 Blöcken ist das Gelände jetzt etwas ebener.

## Ganymed-Kreaturen (Teil 13zf)

- Gemessen (voller Raumanzug): Speer des Feilspans −4 Leben, etwa alle 3,5 s; Kippscholle −8; Schnur des Lichtdrachens −5, hält 3,5 s. Flug am Drachen: 14 Blöcke hoch, 63 weit, 15 s.
- Lebensraum (Stichproben 96 × 96): helles Land 13–25 % Talboden (Feilspan) und 37–62 % Rücken (Kippscholle), dunkles Land 72–95 % für den Lichtdrachen. Nach 3.000 Ticks nachts je zwei, am Tag höchstens einer.
- Der Kluftspanner merkt nicht, wenn man ihm die Wand wegbaut: Er bleibt hängen. Ohne Wände in der Nähe (Spawn-Ei auf der Ebene) liegt er am Boden und sucht alle 2 s weiter.
- Geworfen werden vom Kluftspanner auch Kühe und Gegenstände, die auf ihm liegen.
- Der Wurf der Kippscholle und das Fesseln des Lichtdrachens brauchen einen echten Spieler: nur im Testclient geprüft, kein GameTest.
- **Alte Welten:** Der Spawner im Modul des Horchpostens ist leer, wenn der Posten vor 13zf erzeugt wurde.

## Saturnringe (Teil 13zm)

- Orte (x/z): Pan 49.300/0, Daphnis 0/50.240 (Wellen am Innenrand der Lücke Richtung −x, am Außenrand Richtung +x), Zinnen überall bei Radius 43.050–43.360, Encke-Lücke bei Radius 49.300, B-Ring 33.960–43.400.
- Gemessen: 100 Chunks erzeugen 1,2 s im B-Ring, 2,8 s an den Zinnen, 0,3 s im C-Ring. Bedeckung von oben ≈ 40 % im B-Ring, 7 % im C-Ring. Solarpanel am Tag 3 FE/t, im Schatten 0.
- Nacht hängt an `gameTime` und am Ort, nicht an `time set`: für Nachtbilder auf die Seite gegenüber der Sonne gehen (Richtung der Sonne: `CelestialBody.sunBearing`).
- Fallende Blöcke (Sand, Kies, fremder Staub) schweben als Entity und werden nach 30 s zum Gegenstand (Vanilla-Grenze).
- Wer ohne Schiff nach oben oder unten hinaustreibt (auch mit dem Rucksack), bleibt in der Dimension; nur Schiffe wechseln in den Systemraum und in Planeten.
- Die Unterseiten der Brocken sind dunkel (Himmelslicht kommt in Minecraft nur von oben).
- Ein Autopilot-Flug mit einem schweren Floß (vier Titantriebwerke, 280 t) schwingt am Ziel um ≈ 130 Blöcke über und kommt dann bei 6.300 zur Ruhe.

## Düsenrucksack und Ring-Gefahren (Teil 13zn)

- Gemessen am Testclient: Spitze 10,0 m/s, eine Strecke mit Anfahren und Bremsen 100 mB; Mond mit gehaltener Leertaste 5,2 Blöcke hoch (ohne 2,0), Phobos 5 m/s Aufstieg; neben der Erde bleibt ein Treibender auf den Hundertstelblock beim Schiff, obwohl beide mit 8,4 m/s um die Sonne ziehen.
- Rammen, Floß 9×3×9 aus Holz: 6 m/s 0 Blöcke, 14–20 m/s 0–3, 28 m/s 5–54. Sechs Schiffe in einer Speiche: 7 Blitze in 28 s.
- Wer ohne Rucksack im Freien hängt, kommt nicht mehr weg (Absicht: „abtreiben ohne Rückweg“); in Kammern bis 3 Blöcke Abstand zur Wand hat man immer Halt, in größeren Hallen an Bord treibt man bis zur nächsten Wand.
- Gegenstände und Mobs behalten im Schwerelosen den Luftwiderstand von Vanilla und kommen zur Ruhe; neben einem Planeten bleiben sie darum hinter dem Schiff zurück.
- Das Drehen eines Schiffs gibt dem, der es verlässt, keinen Schwung mit (nur die Fahrt).
- Eine Speiche zieht in 2–3 Minuten über einen festen Ort. Orte zu einer Spielzeit: `Spokes.at(x, z, gameTime)`.
- Treibende Brocken gehen durch Kreativspieler hindurch, Schiffe treffen sie trotzdem.

## Eisminen (Teil 13zo)

- Orte: `RingTerrain.mine`, 1.965 bis 6.069 Blöcke auseinander; die erste bei x 43.350, z 1.128 (Dock nach Osten). `/locate structure spacers:ice_mine` nennt die Ecke des Raster-Chunks (bis 35 Blöcke daneben) und findet vom Rand aus immer eine.
- Strom über zwei Speichen gemessen: beide Akkus nach ≈ 2.800 Ticks voll (400.000 FE), bis zur nächsten Speiche sinken sie auf 124.000 und 162.000. Alle Minen haben ihre Speiche zu einer anderen Zeit.
- Das Sägepult ist unzerstörbar, die Sägeblätter geben nichts, wenn man sie abbaut; das Pult läuft auch ohne sie weiter. Ist die Kiste neben dem Pult voll, verfällt das Eis.
- **Alte Welten:** Minen entstehen nur in neuen Chunks; an den 68 Plätzen passt dort das Gelände (freie Bucht) nicht zu alten Nachbar-Chunks.

## Ring-Kreaturen (Teil 13zp)

- Gemessen am Testclient: Abschleppen 22 Blöcke in ≈ 5 s; das Schleuderpaar trifft einen stehenden Spieler ≈ 1,5 s nach dem Wirbeln, im vollen Anzug −2 Leben; Helmling saugt 100 mB in 1,5 s und fliegt im Freien ≈ 17 Blöcke weit, in Räumen prallt er ab.
- Der Hirtenmond sucht den Brocken mit 60 zufälligen Strahlen: Er nimmt einen nahen, nicht immer den nächsten.
- Ein gefütterter Hirtenmond folgt nicht in andere Dimensionen; danach wird er wieder ein wilder.

## Titan (Teil 13zq)

- Orte (x/z): Shangri-La −16.042/972, Belet 10.208/486, Xanadu −9.722/1.458, Mithrim −12.347/194, Doom Mons −3.889/1.458, Sotra Patera −3.727/1.425, Selk 15.653/−681, Menrva −8.458/−1.944, Kraken Mare 4.900/−6.500 (Insel 4.750/−5.870), Ligeia 10.889/−7.680, Punga 2.042/−8.270, Vid Flumina (Hauptschlucht) 11.700/−7.090, Ontario Lacus 17.190/7.000.
- Gemessen: 36 Chunks erzeugen 0,8–1,8 s (Io 1,5 s). Spieler im Methan: sinkt bis 2,3 m/s, läuft am Grund 2 m/s, hüpft 2,2 Blöcke hoch.
- Nächsten Regen finden: `TitanAir.rain(x, z, gameTime)` braucht kein Minecraft; kleine Klasse im Scratchpad über das Polgebiet laufen lassen, dann `tp`.
- Methan steht als Quellblöcke, auch in den Schluchten: Es sieht ruhig aus und treibt niemanden.
- Hafen (13zs): x 11.232, z −7.520, Terrasse y 67, Pult 11.257/67/−7.523, Generator eins östlich, Glocke 11.182/67/−7.520, Seegrund y 31, Huygens 16.301/996. `/locate` nennt die Ecke des Raster-Chunks (≈ 50 Blöcke daneben). Glocke 36 Blöcke in 8 s. Am 24.–26.12. tragen Vanillas Truhen Geschenkpapier.
- Titans Uhr: `time set 18000` ist Mittag, 54000 Mitternacht (nicht `noon`/`midnight`).
- Mitten im Dunst sieht man genau unter sich einen schwachen hellen Fleck (Himmelskörper hinter dem Dunst); am Boden und an Bord nicht zu sehen.
- Kreaturen (13zt), gemessen am Testclient: Jolle längs 16,8, quer 6 Blöcke/s; Zauberinsel zieht mit 2,2 Blöcken/s hoch; ein stehender Spieler im vollen Anzug verlor gegen einen Drehling 5 Leben je Treffer; der Pfeifer bringt einen in ≈ 7 s aus der Schlucht.
- Bei Regen endet ein Tropfen an der Höhenkarte oder an Schiffsblöcken.
- Mit Iris-Shaderpaketen nicht geprüft (wie die Venus: dichte Luft, SpaceRS schaltet das Pack dort nicht ab).
- Titan auf der Himmelskugel bleibt die glatte orange Kugel: Von außen sieht man durch den Dunst keinen Boden.

## Saturn, der Planet (Teil 13zu)

- Orte (x/z): Sechseck Mitte 0/−31.500, Wände 1.500 davon entfernt (zwei zeigen nach Norden und Süden, Ecken im Osten und Westen bei x ±1.732), Auge Radius 350; Ringschatten z 1.500 bis 8.200, der helle Streifen darin (Cassini-Teilung) bei z ≈ 6.500; der Ring steht am schönsten bei z ±17.000.
- Uhr wie auf dem Jupiter: Mittag `time set 3000`, Mitternacht 9000.
- Gemessen: Floß ohne Schub am Äquator nach 3,5 s 18 Blöcke/s nach Osten, dabei 50 Blöcke tiefer. Ein Gasschöpfer, 0,5 Blöcke/Tick, je 30 s: Ammoniakwolken 480 mB Wasserstoff und 5 Ammoniak, braune Wolken 1.070, Wasserwolken 2.100 und 1 Helium-3, Heliumregen 3.900 und 7 Helium-3.
- Der gezeichnete Himmel kostet am Testclient ≈ 2 ms je Bild (Rechnen und Ecken schreiben, ohne Grafikkarte).
- Aus dem Systemraum liegt der Pol immer an der Tag-Nacht-Grenze (die Sonne steht in der Bahnebene): Vom Sechseck ist die sonnennahe Hälfte hell.
- In der Karte gibt es nördlich von z −26.250 abseits des Sechsecks noch Himmel; wer dort hinausfliegt und wieder eintaucht, landet im Sechseck.
- `/locate structure spacers:saturn_skeleton` führt ins Sechseck, `spacers:saturn_cassini` zur Boje (beide von überall auf dem Saturn).

## Das Gerippe und der Organist (Teile 13zv, 13zw)

- Orte: Mitte der Haut 0/440/−31.500, offene Hand 0/440/−31.447, Orgel bei x −17 bis −20, Kabinentür 19/440/−31.500, Schädel bei x −45. Cassini-Boje −19.832/885/−3.512.
- Lied: Kerben 3, 6, 1, 5, 2, 4 (`SkeletonLayout.SONG`). Direkt rufen: `summon spacers:organist 0.5 440 -31499.5`, letzter Akt mit `{lost:63,Health:120f}`.
- Gemessen am Testclient: ein Arm kommt alle 2,1 s vorbei (Phase 1), Sprung 1,3 Blöcke hoch und 13 Ticks lang; im vollen Anzug kostet ein Treffer 3,2 Leben.
- Sauerstoff gibt es dort nicht: Ein voller Anzug reicht für Weg und Kampf, Flaschen liegen in der Kabine.
- Er lässt sich nur aus dem Brustkorb heraus verletzen (Umkreis 34); Kreative greift er nicht an.
- **Alte Welten:** Beide Bauwerke entstehen nur in neuen Chunks.

## Uranus (Teil 13zx, 13zy)

- Orte: Einschlagsnarbe x 12.000, z 6.100 (Ringwälle bei 560, 930 und 1.370 Blöcken, Boden y 38); magnetischer Südpol x 27.500, z 9.470 (bestes Polarlicht bei z ≈ 9.000, x ≈ 26.000, y 880). Alles andere hängt am Weltseed (`UranusTerrain.at` mit Salz `spacers:uranus`).
- Gemessen: 100 Chunks 2,9 s (Titan 3,2 s, Io 4,3 s), 0,6 µs je Säule; Floß 5 × 3 × 5 ungeschützt nach ≈ 45 s noch 8 Blöcke; Portal: 82 Außenblöcke in ≈ 12 s, 11 Barren.
- Der Himmelsatlas `celestial/bodies.png` hat 26 Zeilen (13.312 Pixel hoch); mehr als 32 verträgt manche Grafikkarte nicht.
- `plated` zählt nur: Wer verstärkte Blöcke abbaut und andere anbaut, behält den Schutz.
- Im Kreativmodus kostet das Verstärken nichts, ein Abbruch wirft trotzdem Titan aus.
- Das Druckwarnen läuft über die Meldung über der Schnellleiste an alle in der Nähe des Schiffs, nicht im Piloten-HUD.
- Druckprüfung an einem Schiff mit ≈ 17.600 Blöcken (40 × 24 × 40): Spitze 29 ms je Tick (einmal je Sekunde), im Schnitt 6 ms.
- Solarpanele auf Schiffen rechneten mit der Werftposition: in den Saturnringen falscher Schatten, auf dem Uranus ewige Nacht. Behoben (`SolarPanelBlock.output` fragt `Shipyard.toWorld`); wer etwas nach Ort rechnet, muss das bei Blöcken auf Schiffen auch tun.
- Diamantfänger und Tauchschiff (13zz2) finden: `execute in spacers:uranus run locate structure spacers:uranus_catcher` (oder `uranus_diver`), im Mittel alle 3.000 bis 4.000 und alle 1.500 Blöcke; sie entstehen nur in neuen Chunks. `/place structure` in fertigen Chunks lässt den Diamantsplitt fallen (nur beim Befehl).
- Umwerfer direkt rufen: `execute in spacers:uranus run summon spacers:toppler 11990.5 38 6096.5 {home:[I;12000,38,6100]}`; bestimmten Angriff testen: `attacks:1,Health:190f` (Kippen), `attacks:2,Health:90f` (Einschlag). Altar und Felsen entstehen nur in neuen Chunks.
- Nietlinge: höchstens 64 um einen Spieler, das reicht für 512 ungeschützte Außenblöcke; größere Schiffe brauchen dazu das Werftportal.
- Plan des Fängers 100 ms; alle Kelche auf einmal zu öffnen kostet 60 ms, im Spiel verteilt auf 12 s. Licht im Mahlhaus 11 an den Wänden.
- Mit Iris-Shaderpaketen, Sodium und Distant Horizons nicht geprüft.

## Neptun (Teile 13zz5 bis 13zz10)

- **Fleck in einer Testwelt:** In einer neuen Welt ist er erst nach zwei Stunden Serverzeit ausgewachsen. Schneller: Server aus, in `run/server/world/level.dat` (gzip-NBT) das Long `Time` auf 1.728.000 setzen; dann steht er bei x ≈ −29.800, z ≈ 6.400. `NeptuneAir.spot(gametime)` rechnet die Lage auch ohne Server.
- Gemessen (Server, RCON): Eisenfloß mit Steuerstand quer zur Front in knapp 2 s um 76° herumgeworfen, mit dem Bug zur Front 0°. Holzfloß in 5 s: y 520 nichts, y 380 7 von 55 Blöcken, unter der Druckgrenze fast alles. Gasschöpfer bei y 700 67 mB Wasserstoff in 2 s, bei y 200 nichts. Anflug über dem Fleck im All endet auf den Block genau in seiner Mitte, zurück 0,01° daneben.
- Vier Stunden vor und zwei nach dem Wechsel zum nächsten Fleck ist er klein und schwach; genau beim Wechsel springt sein stiller Kern von einem Ort zum anderen.
- Meer gemessen (Testclient): Holzfloß fällt von y 300 hinein, nach 5 s bei y 251, nach 13 s bei y 213, später 203. Schwimmen geradeaus 2,4 m/s, hoch 2,6 m/s. Aus y 420 gefallen, bei y 279 stehen geblieben, volle Leben.
- Treibeis: etwa 6 % des Meers liegen unter Eis; ein Berg mit 80 Blöcken Durchmesser hat rund 350.000 Blöcke, davon 5.000 Schweres Eis. 256 Chunks entstehen in 5 s. Ein Feld liegt in der Testwelt (Seed 4711) gleich am Nullpunkt, höchstes Dach y 229.
- In Chunks, die vor 13zz6 erzeugt wurden (nur Teststände vom selben Tag), fehlt das Eis: `dimensions/spacers/neptune` in der Welt löschen.
- Fusionstriebwerk gemessen: Ein Schiff mit 200 t schwebt auf einem Triebwerk mit 0,164 mB je Tick (gerechnet 0,164); ein Eimer hält es gut fünf Minuten oben.
- An Bord durch y 300 (Fabric-Client): Der Spieler bleibt auf dem Deck, hinunter und hinauf. Vor der Korrektur warf es ihn beim Eintauchen 2,2 Blöcke hoch, weil er dort als „gerade an Bord gekommen“ galt; ein GameTest geht nicht, der Testserver hat keine eigenen Dimensionen.
- **Ungeklärt:** Springt ein Schiff per `drift` aus dem Stand auf 28 m/s nach oben, fiel der Spieler auf Neptun in 2 von 10 Läufen durchs Deck (einmal gleich beim Start, einmal am höchsten Punkt über dem Meer), auf dem Saturn in 0 von 6. Mit normalem Schub nicht aufgetreten; der Software-Renderer im Container ist langsam. Im echten Spiel darauf achten.
- Auf Fabric angesehen: Wolkendecke, Fleck, Nebel und Treibeis gleich wie auf NeoForge.
- **Orte:** Station x 4.808, z 2.408 (Landeplatz etwa y 240, `/locate structure spacers:drift_station`), Voyager-Boje x 3.208, y 880, z −24.952. Geisterschiff: zu `NeptuneAir.spot` teleportieren, y 310, **nicht als Zuschauer** (die zählen nicht); es entsteht in der nächsten Sekunde.
- Station gemessen: alle elf Räume dicht, sieben Lichtstufen in 16 s, Aufzug 154 Blöcke in 31 s (5 m/s).
- Geisterschiff gemessen: hängt 100 Ticks frei ohne Neigung, steigt in rund 1.000 Ticks von y 302 auf 970 und verbraucht dabei etwa 35 % von 384.000 mB Wasserstoff, wechselt normal ins All.
- **Grenzen:** Was ein Spieler auf dem Geisterschiff ablegt, verschwindet mit dem Sturm, wenn niemand das Steuer genommen hat. Heißes Eis, das man genau dort setzt, wo vorher natürliches war, hält der Bohrling für natürlich. Schon erzeugte Chunks um x 4.808, z 2.408 bekommen weder Berg noch Station.
- Kreaturen gemessen: Hippokamp 7,7 m/s im Mittel samt Anlauf, höchstens 9; Wellenreiter (acht) etwa 10 s vor der Front da, mit ihr weg. Bohrling, Hippokamp und Sirene erscheinen von selbst (Tick-Sprint).
- Nicht geprüft in 13zz8/9: Töne, zwei echte Spieler, Laken vor einem Piloten, Wellenreiter auf einem echten Schiff am Client (nur GameTest), Sodium/Iris/Distant Horizons.
- **Boss (13zz10):** Phase am Testserver setzen: `execute in spacers:neptune run data merge entity @e[type=spacers:sea_god,limit=1] {Health:190f,awake:1b}` (über 200 Phase 1, bis 200 Phase 2, bis 100 Phase 3; `attacks:0` wirft als Nächstes). `awake:1b` überspringt das Aufwachen, die Hallenlichter bleiben dann dunkel. Der Taucher braucht den Druckschutz (`spacers:space_suit[spacers:oxygen=100000,spacers:pressure_protected={}]`), sonst verliert er 4 Leben je Sekunde an den Druck.
- Lautsprecher per Befehl laden: `data merge block 4808 68 2403 {energy:100000}` in `spacers:neptune`, dann Rechtsklick.
- **Grenzen (13zz10):** Der Ruf des Lautsprechers geht mit einem Serverneustart verloren (noch einmal abspielen). Stürzt der Server in den zwei Sekunden zwischen Sieg und Beute ab, fehlt die Beute. Ein Neptun aus dem Spawn-Ei wacht für jeden auf, hat aber keine Halle, und die Ringe sieht man nur auf dem Neptun. In Chunks, die vor 13zz10 erzeugt wurden, fehlen Berg und Halle.
- Nicht geprüft in 13zz10: Töne, zwei echte Spieler, ein ganzer Kampf ohne Befehle, Sodium/Iris/Distant Horizons.
- Töne (Wind, Knall der Front) sind nicht angehört, der Container hat kein Audiogerät. Mit Sodium, Iris und Distant Horizons nicht geprüft.

## Fabric F2a (25.12.2026)

- GameTests wackeln selten auch ohne den Umbau: `helmling` („its chunks tick“) und `catcher_console` („power for the air“). Mit F2a einmal `helmling` „full“, nicht wieder aufgetreten (11 Einzelläufe, 5 volle).

## Fabric-Port

- F3 (25.12.2026): Der GameTest `helmling` fiel in einem von fünf vollen Läufen aus („its chunks tick“): Er wartet auf Chunks, die im
  Hintergrund laden, während der Testserver schneller als Echtzeit tickt. Allein und in den vier folgenden Läufen grün, am alten Stand 3 von 3.
- F2b (25.12.2026): `Reg` hat nur `get()` und `getId()`; `getKey()` und `holder()` aus dem Auftrag ruft niemand. `StoreTests` und
  `NeoStores` melden weiter über `DeferredRegister` an (liegen in `neoforge/`). Das Methan bleibt als `FluidType` nur auf NeoForge.
- F4 (25.12.2026): `helmling` hat jetzt 6.000 statt 1.500 Ticks: Der Test wartet fast nur auf das Laden der Chunks; danach auf beiden Loadern in allen Läufen grün.
- F4: Boote schwimmen auf Fabric auf Wasserstoff, Sauerstoff und Kerosin (`FluidBehavior.WATER_LIKE`), auf NeoForge nicht.
- F4: Werft-Chunks bekommen auf Fabric Zufallsticks (Eis schmilzt); ob dort auch Mobs spawnen, ist nicht geprüft.
- F4: In der Overworld unterscheiden sich die Loader bei gleichem Seed in Vanillas Dekoration (Moos, Tropfstein, Laub), nicht in unseren Blöcken.
- F5 (25.12.2026): GameTest `tipping_slab` fiel auf Fabric in einem von drei vollen Läufen aus („rears up“ kam nicht in 300 Ticks), allein und danach grün; der Mob wandert zufällig.
- F5: `spacers ship hold` hält auch den Drift: Ein fallendes Schiff sinkt weiter. Für Bilder erst `spacers ship drift <id> 0 0 0`.
- F5: Mit F1 zeigt NeoForge unser HUD weiter, Fabric blendet es aus; dort fehlt dafür mit F1 auch die Blende beim Dimensionswechsel (`docs/TODO.md`).
- F6 (25.12.2026): Jade zeigt Tanks auf NeoForge in mB, auf Fabric in B („9B“); das macht Jade so. Den Bauplan kennt JEI auf beiden nicht als Maschine, die Seite
  hängt am Steuerblock.
- F6: Nach einem Absturz des Servers (kein Ausloggen gemeldet) steht der Pilot auf dem Steuerstand, statt zu sitzen.
- F6: Distant Horizons 3.5.0 meldet beim Verlassen der Oberwelt manchmal `stmt pointer is closed` (seine eigene Datenbank, nicht unser Code).

## Sicht durch Wände (25.12.2026)

- Flächenangriffe (Aschewolke der Aschespucker, Platzen des Gassaugers, Blitz des Aals) prüfen keine Wand, weder an Land noch am Schiff; nur Zielen, Bisse und Schüsse tun das.

## Triton (13zz11 bis 13zz16, 27.12.2026)

- **Boss (13zz16):** Zum Testen: `execute in spacers:triton run data merge entity @e[type=spacers:triton,limit=1] {Health:200f}` setzt die Phase (über 240 / über 120 / darunter); ein Wert **bis 1** lässt ihn sofort aufgeben, `{answered:0b}` weckt ihn wieder; unveränderte Werte werden nicht neu geladen. Zuschauer und Kreativspieler greift er nicht an.
  In Chunks, die vor 13zz16 erzeugt wurden, fehlt das Horn, er steht dann auf altem Gelände. Nicht geprüft: Töne (auch Neptuns Antwort), zwei echte Spieler, der ganze Kampf ohne Befehle, Sodium/Iris/Distant Horizons.
- Erzeugung 12–16 ms je Chunk (Titan 10–13, Io 23), gemessen mit `forceload add` von 10×10 Chunks.
- Fahrt mit einem großen Geysir: 14 s hinauf auf y 288, 8 Blöcke/s nach Westen, 30 s hinunter, zusammen 84 s. Ein Floß schießt über die Fahne hinaus (y 321) und fällt in sie zurück.
- Eine Fackel zwei Blöcke unter einer Decke, die schon vorher zu war, wirkt erst mit dem nächsten Zufallstick (bis über eine Minute): Nur Eis direkt neben der Fackel und frisch gesetztes Eis prüft nach 3 s.
- Wer weniger als eine Minute nach dem Ausbruch in die Dimension kommt, sieht einen eigenen Geysir erst nach höchstens 2 s (Paket alle 40 Ticks).
- **Wassergeister (13zz15):** Akupara ist je Welt nur einmal da (`data/akupara`); eine zweite gibt es aus dem Spawn-Ei. Sie wandert nur, solange jemand in der Nähe ist. Nicht geprüft: Töne, zwei Spieler (Ilomba mit fremdem Gesicht), Akupara über sehr steiles Gelände, Bauen auf ihrem Rücken über längere Zeit, Sterben und Zurückholen beim Vodyanoy am Stück.
- **Winterlager (13zz14):** Zum Testen: Pult bei 325 96 2394 (`data merge block … {energy:20000}`, `stage` = Bit je Wachem, 64 = Rad lief schon). Welche Geschichten jemand schon gehört hat, merken sich die Sechs nur bis zum Entladen. In Chunks, die vor 13zz14 erzeugt wurden, fehlt das Lager. Taut man das Schiff frei, lösen die Fackeln meist noch ein, zwei echte Geysire aus.
- Ein Lagerschiff, das vor dem 27.12.2026 (Triebwerk 1,75 t) entstand, trägt den alten Ballast: Schwerpunkt 0,18 m zu weit vorn, 0,8 m über den Schubdüsen. Auf Triton halten das die Kreisel, auf der Erde nicht mehr (2,4 gegen 0,8 MN·m, gerechnet): Triebwerke oder Ballast im Heck nachrüsten.
- Nicht geprüft in 13zz14: Töne, zwei echte Spieler, die Hilfen von Aurel und Pavel mit echten Klicks, Schiff vom Triton bis zur Erde.
- Sprungkristalle (13zz13): alle Schlote zusammen geben rund 1.250 Kristalle, danach ist Schluss (Drusen wachsen nicht nach; später verkaufen die Kethra welche). In Chunks, die vor 13zz13 erzeugt wurden, fehlen sie. Der nächste Schlot bei Mahilani: x 260, z 2.371.
- `tools/triton_map.png` ist die Kugelkarte; nach Änderungen am Gelände `tools/TritonMap.java` laufen lassen, dann `planets()`.
- GameTests `oil_sinks` und `shroud` fielen in einem von vier vollen NeoForge-Läufen aus, einzeln und danach grün.
