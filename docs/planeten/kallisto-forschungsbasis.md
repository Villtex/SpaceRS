# Entwurf: Verlassene Forschungsbasis (Kallisto, Teil 13zb)

Status: **gebaut** (Teil 13zb, 18.12.2026), **freigegeben** (Nutzer, 18.12.2026: Frage 1 B – eine Basis und Außenposten, Frage 2 a+b+c – Strom, Tankstelle,
Anschluss, Frage 3 A – Helium-3, Frage 4 B – leerer Spawner, den 13zc füllt). Grundlage: Steckbrief `kallisto.md`, Entscheidung 5A („verlassene
Forschungsbasis: Wohnmodul, Reaktor, Treibstoffanlage, Landeplatz, wieder anwerfbar, nach dem Vorbild der NASA-Studie
HOPE“). Gebaut wird nach „Schön bauen“ (Skill `spacers-structures`).

Vorbild: Die NASA-Studie HOPE (2003) wählte Kallisto als Ziel für Menschen im Jupitersystem: weit genug draußen, ruhig,
mit Eis im Boden. Eine Basis an der Oberfläche sollte aus dem Eis Wasser, Luft und Treibstoff für den Rückflug gewinnen,
ein Reaktor lieferte den Strom, und von dort aus sollten Roboter auf Europa ferngesteuert werden.

Im Spiel ist es die Basis **derselben Expedition**, deren Raffinerie im Roten Fleck hängt: Von hier aus flog sie zum
Jupiter. Als die Raffinerie verloren ging, wurde die Basis eingemottet und verlassen. Sie ist der Ort, an dem man auf
Kallisto **ankommt und bleibt**: Landeplatz, dichtes Wohnmodul, Strom über die lange Nacht, Wasser aus dem Boden.

## Lage

- **Einmal**, am Ostrand der hellen Mitte von **Valhalla** (Mitte x −5.450, z −1.350, Radius 700 → Basis bei etwa
  x −4.760, z −1.350): helles, flaches Becken-Eis zum Landen, dahinter die erste Steilstufe der Ringe. Jupiter steht
  dort fest ≈ 40° hoch im Osten, die große Antennenschüssel zeigt auf ihn.
- Mit `/locate structure spacers:callisto_base` auffindbar (Struktur auf festem Raster wie die Raffinerie, 13y2).

## Gestalt (≈ 80 × 25 × 70 Blöcke, ein Bauteil)

Silhouette von weitem: flache, halb eingegrabene Röhren unter Staubwällen, darüber die große Schüssel und der
Reaktorturm mit Kühlrippen; davor der runde Landeplatz.

1. **Landeplatz** (Ø ≈ 17): runde Fläche aus Beton auf dem Becken-Eis, gelber Ring (die eine Akzentfarbe),
   Landefeuer am Rand (aus, eins glimmt noch), Treibstoffanschluss mit zwei liegenden Tanks am Rand, Fässer, eine
   umgekippte Gangway. Platz für ein Schiff mittlerer Größe.
2. **Wohnmodul:** zwei liegende Röhren (Querschnitt wie die Eisstation des Merkur, achteckig, Rippen alle 5 Blöcke),
   an einem runden Knoten mit Drucktür und Schleuse. Wände zu zwei Dritteln unter einem **Wall aus Kallisto-Staub**
   (gegen die Kälte von −190 °C). Innen: Schlafraum (Betten, Spinde), Messe (Tisch, Vorräte), Labor (Braustand,
   Eisproben in Kisten), **Funkraum** mit Logbuch. Toter Sauerstofferzeuger, Akkus.
   Ein Ende ist von einem kleinen Einschlag aufgerissen (Krater daneben, Trümmer innen, Reif an den Wänden): darum
   ist die Luft weg. Die anderen Räume sind dicht, sobald die Drucktür zu ist.
3. **Reaktor** (≈ 40 Blöcke vom Wohnmodul, hinter einem eigenen Wall): Helium-3-Fusionsreaktor als kurzer Turm aus
   Titanblöcken mit Kühlrippen (Eisengitter-Flächen, zu vier Seiten), Kabel in einem Graben zum Wohnmodul. Im Turm
   die **Reaktorkammer** (Block, der angeworfen wird) und ein Fass für Helium-3.
4. **Treibstoffanlage:** ein Bagger-Graben ins Eisgestein (offen, mit liegengelassenem Förderband aus Schienen und
   Kisten mit Eisgestein), Elektrolyseur im kleinen Haus, Reihe aus drei aufrechten Tanks (Wasserstoff, Sauerstoff,
   Wasser), Rohre zum Landeplatz.
5. **Antennenschüssel** (Ø ≈ 11) auf einem Gittermast neben dem Funkraum, auf Jupiter gerichtet (Relais für die
   Roboter auf Europa). Ein Kabel hängt lose.
- **Das eine Licht:** eine Notleuchte im Funkraum. Wird der Reaktor angeworfen, gehen die Landefeuer und die
  Leuchten im Wohnmodul an.
- **Verlassen:** Staub an den Wänden, ein Solarfeld mit abgerissenen Paneelen (Strom für die Notleuchte), ein Rover
  ohne Räder neben dem Graben, Fässer und Kisten als Maßstab.

## Wieder anwerfen (Frage 2)

Die Reaktorkammer arbeitet wie der Brenner der Raffinerie (`RefineryBurnerBlock`): **Helium-3** hinein (Jupiter),
dann läuft der Reaktor einige Minuten je Stück, höchstens etwa eine Stunde (eine Kallisto-Nacht). Solange er läuft:
- **(a) Strom für die Basis:** Er speist die Kabel der Basis: Leuchten an, Sauerstofferzeuger im Wohnmodul macht die
  dichten Räume atembar, Akkus laden für die Nacht.
- **(b) Tankstelle am Landeplatz:** Der Elektrolyseur macht aus dem Eisgestein des Grabens Wasserstoff und Sauerstoff
  und füllt die Tanks eines Schiffs auf dem Landeplatz langsam (wie die Raffinerie, nur hier am Boden).
- **(c) Stromanschluss für eigene Bauten:** ein Energieanschluss außen am Reaktor, an den man eigene Kabel legen kann.

Umsetzung (18.12.2026): Die Tankstelle ist Teil des Reaktors (Wasserstoff in Schiffe im Umkreis 40); Elektrolyseur,
Tanks und Rohr sind Kulisse. Strom kommt über einen Akku im Boden des Knotens in den Sauerstofferzeuger daneben (ein
Kabel durch die Wand ließe die Luft entweichen). Leuchten sind Kupferlampen, die mit dem Reaktor an- und ausgehen.

## Beute (nur vorhandene Items)

- Funkraum: **Logbuch** (übersetzbares Buch: Ankunft, Bau der Basis, Flug zur Raffinerie, Verlust, Abflug), Karte zur
  Raffinerie im Roten Fleck (`exploration_map`, falls über die Entfernung möglich, sonst Koordinaten im Logbuch).
- Vorräte: Sauerstoffkerzen und -flaschen, Brot, Wassereimer.
- Werkstatt/Lager: Titan, Kohlefaser, Kabel, Akku (leer), Solarpanel, selten ein Titan-Triebwerk.
- Reaktor: zwei Helium-3 im Fass (genug für den ersten Lauf).

## Fragen

**Frage 1 – Anzahl:** (A, empfohlen) **eine** Basis an Valhalla wie oben. (B) dazu **kleine Außenposten** verstreut
(Messstation: Seismometer, Antenne, Kiste; etwa eine je 3.000 × 3.000). (C) mehrere gleichartige Basen.

**Frage 2 – Was der Reaktor kann** (Mehrfachauswahl): (a) Strom für die Basis, (b) Tankstelle am Landeplatz,
(c) Stromanschluss für eigene Bauten. Empfohlen: (a) und (c) – Kallisto ist der Stützpunkt zum Bauen; Tanken gibt es
schon in der Raffinerie.

**Frage 3 – Treibstoff des Reaktors:** (A, empfohlen) **Helium-3** vom Jupiter (eine weitere Verwendung dafür,
ohne neues Rezept). (B) Treibstoffeimer wie der Brenner der Raffinerie. (C) läuft nach dem Anwerfen mit einem
Schalter für immer (keine Kosten).

**Frage 4 – Bewohner:** (A, empfohlen) keine; ob sich Kallisto-Kreaturen (13zc) in der Basis eingenistet haben,
entscheidet deren Entwurf. (B) jetzt schon ein Spawner einer Kallisto-Kreatur im aufgerissenen Modul (wartet dann auf 13zc).

## Technik

- Struktur mit einem Bauteil auf festem Raster (`random_spread`, `separation` = `spacing` − 1, Zielchunk wie
  `JupiterArt.fixedChunk`), Bodenhöhe je Gebäude in `findGenerationPoint` (Landeplatz, Wohnmodul, Reaktor stehen
  getrennt). Alles ≤ 116 Blöcke vom Anker.
- Plan als reine Rechnung `CallistoBaseLayout` (JUnit: Wohnräume dicht bis auf Drucktür und den aufgerissenen Teil,
  Flutfüllung erreicht jede Kiste, Kabel Reaktor → Wohnmodul durchgehend, genau eine Notleuchte), Writer wie
  `IceStation`; Röhrenquerschnitt aus `IceStationLayout.module` wiederverwenden.
- Reaktorkammer als Block mit Stufen und geplantem Tick wie `RefineryBurnerBlock`; Strom an angrenzende Kabel über die
  vorhandene Transfer-API. Leuchten an/aus über `LIT` (Kupferlampen) im Umkreis.
- Beutetabellen `chests/callisto_base_*`, Logbuch nach dem Muster der Raffinerie (13y2).
- Prüfen: JUnit, Server (`locate`, Kisten, Reaktor mit Helium-3, Luft im Wohnmodul mit einem Schwein), Testclient von
  drei Seiten und am Eingang.

Quellen: [HOPE-Studie (NASA NTRS)](https://ntrs.nasa.gov/citations/20040005901).
