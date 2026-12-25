# Offene Punkte

Nur, was wirklich zu tun ist; Erledigtes sofort löschen. Anmerkungen, bekannte Grenzen, Messwerte, Beobachtungen und
kleine Festlegungen stehen in `docs/NOTIZEN.md`, Entwurfsentscheidungen in `docs/ENTWURF.md` Abschnitt 12. Die Pakete
(„Starte Teil 17i“) beschreibt `docs/PLAN.md`, Teil 17.

## 17m Prüfen am echten Client (Nutzer spielt)

- Alle Sounds anhören: Lautstärken, Triebwerk folgt dem Schiff, Umgebung und Musik auf Mond und Mars.
- Bosskämpfe im Überleben ohne Befehle: Kern (Rückstoß der Trabanten-Geschosse bewerten, ggf. `Shard` abschwächen;
  Dauer, Splitterschaden, Sog; Verfolgung in Phase 3, Fortsetzen nach Neuladen in Phase 2), Koloss (300 Leben,
  Fontänen 8, Stampfen 5), Cleopatra.
- Mondflug im Überleben: Treibstoffbedarf (geschätzt 8–10 Eimer), Schub mit vollem Tank (ein Triebwerk trägt ≈ 20 t
  Rumpf); Anflug auf den Mars mit einem Schiff.
- Zweiter echter Spieler: als Passagier, Mitfahren im Netz (17g); sieht den Abbau-Riss, wenn der andere Schiffsblöcke
  abbaut (17i, Server-Mixin nicht im Spiel geprüft).
- Kollision 17h am eigenen Spieler: landendes Schiff schiebt ihn aufs Deck, Schleichen am Deckrand, Eis an Deck.
- Schwimmen und Strömung in Wasser auf dem Schiff.
- Neues Gelände 17l im Client ansehen: Hellas-Becken (x −20.000, z +7.000), Gullies, Barchane, Mond-Polgebiet mit
  Massiven; diagonale Eisstation auf dem Merkur.
- Leuchtfalter im Client: Größe der Jungtiere, Flackern beim Streifen über den Boden, Ton, Tick-Zeit mit vielen; die
  glimmende Textur nach dem Glowstone-Staub (seit 17l über `LivelyRenderer`-Variante, nicht im Client geprüft).
- Pfeile und Bisse echter Spieler: Pfeil am geschlossenen Roller (Prall, halber Nahkampfschaden), Pfeil gegen den
  Reiffresser, Ätzbiss gegen die Rüstung eines Spielers.
- 17n: Rissbrut-Abklingzeit, HUD-Hinweis „NAVIGATIONSCOMPUTER VERLOREN“.
- Volle Tanks/Akkus setzen (Inhalt bleibt erhalten).
- Wiedereintritt auf Mars und Venus; Teilschutz des Hitzeschilds bei zu wenig gespeichertem Strom.
- Jupiter (13u) mit echtem Schiff: Anflug, Tauchen durch die Schichten, Wind und Blitz vom Cockpit aus, Aufstieg aus den
  Wasserwolken bei 2,4 g mit Hochleistungstriebwerken (Steckbrief: sonst 1,6 g).
- Großer Roter Fleck (13w) mit echtem Schiff: Ring durchqueren (Gegensteuern gegen den Druck nach außen), Auge, Helium-3.
- Kallisto (13za) mit echtem Schiff: Anflug und Landung (Kugel 760), Abflug bei 0,13 g; Valhalla aus der Luft.
- Forschungsbasis (13zb) im Überleben: mit Schiff auf dem Landeplatz landen, Reaktor mit Helium-3 per Hand anwerfen, Luft im Wohnbereich mit geschlossenen Drucktüren, Wasserstoff im Schiff; Logbuch lesen.
- Kallisto-Kreaturen (13zc) im Überleben: natürliche Spawns (Zackenhocker nachts in den Eiszacken-Feldern, Spiegelkäfer auf
  Valhalla, Kraterspringer in der Kraterebene), Kraterspringer zähmen und über Kraterränder springen, Reifzecken aus dem Spawner der Basis.
- Europa (13zg) im Überleben: Anflug und Landung (Kugel 510), über dünnes Eis laufen und einbrechen, durch eine Spalte tauchen und zurückfinden (Dunkelheit bewerten), Schlote besuchen.
- Bohrstation (13zh) im Überleben: auf dem Landeplatz landen, Kabel flicken, im Schacht absteigen, durch das Tauchbecken zur Glocke tauchen und zurück; Logbuch lesen.
- Europa-Kreaturen (13zi1) im Überleben: Häufigkeit in Ozean, Schlotfeldern und auf dünnem Eis, Echojäger durch Stillhalten entkommen,
  Lichtring der Laternenqualle in der Ich-Ansicht (stört er?), Echojäger aus dem Spawner im gefluteten Modul.
- Schlotkrake (13zi2) im Überleben ohne Befehle: Dauer und Schaden, ob man das Auge in 6,5 s erreicht, Tinte (zu dunkel?), Auftauchen mit
  dem Sog, Kampf zwischen den Schollen; Töne anhören; mit zweitem Spieler.
- Polare Zyklone (13x) mit echtem Schiff: Aufstieg im Auge mit dem Aufwind, Sog am Ring.
- Ganymed (13zd2) im Überleben: Anflug und Landung mit echtem Schiff (Kugel 810), Abflug; in eine Kluft steigen und wieder heraus, über Steilwände ins dunkle Land; Polarlicht bewerten (hell genug?).
- Horchposten (13ze) im Überleben: auf dem Landeplatz landen, Kabel flicken, warten bis Luft da ist, mit der Winde fahren (auch zu zweit), ins Lager springen und zu Fuß aus der Kluft; Funkprotokoll lesen; mit dem Kompass einen anderen Posten finden.
- Ganymed-Kreaturen (13zf) im Überleben: in eine Kluft springen und auf dem Kluftspanner landen (sind sie häufig genug?), mit Schleimball hinaus; Feilspan mit und ohne Eisen, Barren werfen; auf eine Kippscholle hereinfallen und sie auf dem Rücken erwischen; am Lichtdrachen fliegen; Töne anhören; mit zweitem Spieler auf dem Band und auf der Scholle.
- Io (13zj) im Überleben: Anflug und Landung (Kugel 560), Ausbruch am Kraterrand (Schaden, Häufigkeit alle ≈ 17 min je Schlot bewerten), Töne anhören, über die Krustenplatten von Loki laufen.
- Vulkanwarte (13zk) im Überleben: auf dem Landeplatz landen, über die Brückenlücke springen, Gehäuse über der Lavagrube einsetzen, Proben abholen, Seismograf mitnehmen und auf der Venus benutzen (nur auf Io geprüft); Logbuch lesen.
- Io-Kreaturen (13zl) im Überleben: mit dem Krustenfloß über Loki zur Vulkanwarte fahren (reicht 1 Minute je Schwefel?), Nadelgänger mit normalem Schwert (Dauer, ob 5 s für den
  Kern reichen, Schrittempo), Glutsterne nach einem Ausbruch und im Maschinenraum der Warte, Rollreif ausweichen; Töne anhören; zweiter Spieler sieht den Reiter richtig stehen.
- Saturnringe (13zm) im Überleben: mit echtem Schiff in den Ring fliegen (von oben und vom Rand her), zwischen Brocken und Zinnen fliegen, Pan und Daphnis besuchen, Nacht im Schatten bewerten (hell genug?).
- Düsenrucksack (13zn) im Überleben: herstellen und betanken, im B-Ring abbauen (reichen 2 Eimer?), Bremse an/aus bewerten, vom Schiff aussteigen und zurück, auf Phobos fliegen; Zischen anhören; zweiter Spieler sieht Rucksack und Wölkchen.
- Ring-Gefahren (13zn) im Überleben: mit echtem Schiff durch den B-Ring (Verlust zu hart?), treibende Brocken (Häufigkeit), durch eine Speiche fliegen (zu dunkel?).
- Ring-Kreaturen (13zp) im Überleben: Häufigkeit an Zinnen und in Speichen; sich vom Schleuderpaar fesseln lassen und losschlagen; dem Speichenfächer hinter einem Brocken ausweichen; abtreiben und auf den Hirtenmond warten, ihn füttern und mitnehmen; Helmlinge in der aufgerissenen Röhre; Töne anhören.
- Eisminen (13zo) im Überleben: am Zinnenrand entlangfliegen und eine finden (Häufigkeit), am Dock anlegen, Kabel flicken und auf die Speiche warten (reichen zehn Minuten Abstand?), innen ohne Oben und Unten bewegen, Schiff betanken; Sägegeräusch anhören.
- Titan (13zq) im Überleben: mit echtem Schiff durch den Dunst anfliegen (Kugel 860, 40 Blöcke Sicht: zu schwierig?), Hitzeschild beim Eintritt, Abflug bei 0,14 g; in einen See fallen und hinauslaufen, einen Methanregen abwarten (Häufigkeit), Nacht bewerten (zu dunkel?), Regenton anhören.
- Methan (13zr) im Überleben: mit Schiff und Gasschöpfer in einem See tanken (kommt man aus dem See wieder heraus?), Raffinerie und Generator an Bord oder am Ufer betreiben.
- Titan-Kreaturen (13zt) im Überleben: Häufigkeit je Gebiet, Jolle mit Zucker zähmen und weit fahren, Drehlingen ausweichen (reichen 5 Blöcke?), aus einem tiefen See mit der Zauberinsel ans Ufer, vom Pfeifer aus der Schlucht tragen lassen, Funkenzug zerlegen; Töne anhören; zweiter Spieler als Zuschauer beim Reiten.
- Hafenstation (13zs) im Überleben: mit echtem Schiff nach dem Leuchtfeuer durch den Dunst fliegen und auf dem Pad landen, Eimer aus dem Meer in den Generator, tanken, mit der Glocke hinunter (auch zu zweit) und zum vierten Boot laufen, Drehlinge im Lager, Turm besteigen, über die Slipanlage aus dem Meer; Huygens-Sonde finden und dem Kompass folgen; Logbuch lesen.
- Saturn (13zu) im Überleben: mit echtem Schiff über der Mitte und über dem Pol eintauchen, gegen den Äquatorwind steuern (9 m/s²: zu stark?), im Sechseck an den Wänden entlang und ins Auge, im Heliumregen schöpfen und wieder aufsteigen; Windgeräusch anhören.
- Gerippe und Cassini-Boje (13zv) im Überleben: mit echtem Schiff ins Auge hinunter und in der offenen Hand landen (reicht der Platz?), über den Unterarm hinein, Kabine aufbrechen, Logbuch lesen, das Lied spielen; Orgeltöne anhören; mit dem Kompass von Huygens zu Cassini und weiter zum Gerippe.
- Organist (13zw) im Überleben ohne Befehle: Dauer, Schaden und Tempo der Arme, ob man die Hände rechtzeitig erwischt, ob es im letzten Akt zu dunkel ist; Töne anhören; mit zweitem Spieler.
- Uranus (13zx, 13zy) im Überleben: mit echtem Schiff anfliegen (Kugel 2.500, Ringe hochkant), durch alle Schichten tauchen (Wind, Blitze, Diamantbrocken), auf dem Kern landen und wieder aufsteigen (Schub bei Luftdichte 3); mit einem zu wenig verstärkten Schiff rechtzeitig umkehren (4 % je Sekunde zu schnell?); Druckschutz schmieden; auf Schwarzeis laufen, Kristallhöhle finden, Dunkelheit bewerten; Töne anhören; Ertrag an Diamanten bewerten (zu viel?).
- Uranus-Bauwerke (13zz2) im Überleben: mit echtem Schiff zwischen den Schienen landen (reicht der Platz neben den Dünen?), Hülle am Portal nachverstärken, Hebel umlegen und beim Öffnen zusehen, Anzug in der Druckkammer ausziehen, Ertrag bewerten (1 Splitter je 10 s); durch das fehlende Fenster ins Tauchschiff und geduckt ins Heck; Logbücher lesen, Rieseln anhören.
- Uranus-Kreaturen (13zz3) im Überleben: in den Wolken auf Nietlinge warten und ohne Werft tauchen (wie lange dauert es bei einem großen Schiff?); im Diamantregen das stehende Funkeln erkennen; auf dem Eis merken, dass das Spiegelbild zurückbleibt, es an den Rand locken oder die Scholle wegschlagen; Schaden und Häufigkeit bewerten, Töne anhören; zweiter Spieler sieht das Spiegelbild des anderen.
- Umwerfer (13zz4) im Überleben ohne Befehle: Dauer und Schaden, ob man auf dem Eis rechtzeitig aus der Bahn kommt, ob 4 s bis zur Flanke reichen, ob man beim Kippen merkt, wohin es geht, ohne Nachtsicht hell genug?; Töne anhören; mit zweitem Spieler.
- Jupiter-Bauwerke (13y1) im Spiel: Sonde, Kraftwerk, Observatorium beim Erkunden finden (Häufigkeit im Nebel), Kisten per Hand, Schleuse des Observatoriums mit Strom im Sauerstofferzeuger.
- Spawns: Merkur-Höhlen (`MercuryMob.spawn`), Lavaschlinger beim Vulkanausbruch (`Slinger.comeWithLava`), Glutgräber
  aus dem Spawner im Eisschacht im Kampf, Phobos-Gegner mit mehreren Spielern.

## Fehler

- Im **Rohöl** stehen Lebewesen starr (24.12.2026 mit einem Zombie am Server geprüft: kein Sinken, keine Bewegung): 26.3 bewegt in Flüssigkeiten nur, wenn `isWaterLike` gesetzt ist oder `FluidType.move` etwas tut. Lösung wie beim Methan (`NeoFluids.Methane.move`), zäher eingestellt. Auf Fabric sinken sie schon zäh (`FabricFluids`, Werte wie Lava); dort dann dieselbe Rechnung nehmen.

- Wer in einem **dichten Raum** steht, brennt beim Laden des Chunks kurz (Mond am Tag: 2 Schaden je Laden, 25.12.2026 auf beiden Loadern gemessen): vermutlich ticken Lebewesen vor dem Sauerstofferzeuger, der Raum ist dann noch leer. Lösung: `OxygenGeneratorBlockEntity.inSealedRoom` füllt einen frischen Raum selbst.

- Regnet es in der Overworld, wird es auch auf Mond, Merkur, Phobos, Deimos, Kallisto, Ganymed, Europa und Io dunkler und bläulich, Solarpanele liefern weniger (ein Wetter für den ganzen Server, 26.3). Lösung wie in den Ringen: `LevelMixin` (`canHaveWeather`) auf alle Körper ohne Luft ausweiten.

- Die Mobs der anderen Himmelskörper sehen durch Schiffswände (Vanillas `hasLineOfSight` kennt die Blöcke in der Werft nicht), Fernangriffe treffen den Piloten womöglich durch die Hülle. Lösung wie bei den Ringarten: `RingMob.sees`.

## Später (vom Nutzer zurückgestellt)

- Rezept für Sprungantrieb und Sprungkristall; der Antrieb braucht dann einen Mondkern (Nutzer 17a, erneut 11.12.2026).
- Helium-3 als Zutat für Maschinen (17a).
- Schwefelsäure verbessert Akkus (Steckbrief Venus, Entscheidung 5A): eigener Teil, Entwurf mit dem Nutzer (17a).
- Raumanzug schützt wenig: Basaltwächter (8 Schaden) tötet im vollen Anzug in drei Schlägen, Koloss-Schlag in zwei
  (Nutzer 04.12. und 11.12.2026).
- Wegfindung von Mobs auf Schiffen (Entwurf 12).
