# Steckbrief: Titan

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
23.12.2026** (Entscheidungen unten: 1A, 2C, 3B, 4A). **Fertig gebaut 24.12.2026** (Teile 13zq bis 13zt).

Titan ist die **dunkle Schwester der Erde**: der einzige Mond mit dichter Luft und der einzige Ort neben der Erde mit
**Regen, Flüssen und Meeren**. Nur ist hier alles vertauscht: Es regnet **flüssiges Methan**, die Felsen sind aus
**Wassereis**, der Sand ist **dunkelbraun und organisch**. Alles liegt im orangefarbenen Dämmerlicht.

| | |
|---|---|
| Dimension | `spacers:titan`, Höhe −64…320; Ebenen um y 80, Methanspiegel y 63 |
| Schwerkraft | **1,35 m/s²** für Schiffe (echt, 0,14 g); Lebewesen wie auf dem Mond |
| Atmosphäre | Stickstoff mit 5 % Methan, nicht atembar. Dichte **3,0** wie auf der Venus (echt 4,4-mal Erde; so fliegt ein Schiff nicht zäh). Wiedereintritt: Hitzeschild wie bei der Venus |
| Fallschaden | **keiner**: Die Luft bremst jeden Sturz auf ≈ 8 m/s, so hart wie ein Sprung aus 3–4 m auf der Erde |
| Temperatur | **−179 °C**, Tag wie Nacht; der Anzug reicht (bis −200 °C) |
| Tag und Nacht | 60 Minuten wie bei den Jupitermonden (echt 16 Tage) |
| Himmel | orange, ohne Sterne und Sonne: am Tag ein **tiefes goldenes Dämmerlicht** (echt etwa ein Tausendstel des Tageslichts auf der Erde), nachts fast schwarz. Saturn sieht man vom Boden nicht, erst über dem Dunst, dort riesig mit Ring |
| Dunst | y 1.000–600 dünner, blauvioletter Schleier; 600–160 dichter orangefarbener Dunst (Sicht ≈ 40 Blöcke); darunter klar bis ≈ 180 Blöcke: Der Boden taucht erst spät auf |
| Sonnenstrom | **keiner**; Strom aus Methan im Verbrennungsgenerator |
| Weltraumgrenze / Anflug | y = 1.000; Übergang in der Kugel (Radius 860, die Luft reicht echt 600 km hoch) |
| Umfang | 35.000 Blöcke: x −17.500…17.500, z −8.750…8.750; Weltgrenze 35.000 × 35.000 |
| Im Systemraum | wie freigegeben: Abstand 9.000 zu Saturn, Radius 700, Umlauf 2,6 h, Startwinkel 30°, Farbe `#D29A45` |

## Gelände

Eigenes Höhenfeld in Java (`world/TitanTerrain`, JUnit), Maßstab ≈ 2,2 Blöcke je km, Höhen überhöht. Die großen
Formen liegen wie in echt und sind in jeder Welt gleich. Kaum Krater, dafür **Spuren von Flüssigkeit** überall.

- **Dünenmeere** am Äquator (**Shangri-La** 10° S, 165° W; **Belet** 5° S, 255° W): dunkelbraune Dünen, Tausende Blöcke
  lang und parallel, 15–25 hoch, alle 90–140 Blöcke eine (echt 80–150 m hoch). Um helle Eisberge fließen sie herum.
- **Xanadu** (15° S, 100° W): helles, zerfurchtes Bergland mit trockenen Flusstälern voller runder Eiskiesel.
- **Mithrim-Berge** (2° S, 127° W): drei parallele Kämme, 90–120 Blöcke hoch, die höchsten Gipfel (echt 3.337 m).
- **Doom Mons und Sotra Patera** (15° S, 40° W): ein Berg von 70 Blöcken, direkt daneben ein ebenso tiefes Loch;
  wahrscheinlich ein **Eisvulkan** (umstritten). Erstarrte Ströme aus Eis.
- **Selk** (7° N, 199° W, Ø ≈ 190) mit eingewehtem Sand, Ziel der Sonde Dragonfly; **Menrva** (20° N, 87° W, Ø ≈ 850),
  der größte Krater, flach und halb verwaschen.
- **Meere am Nordpol:** **Kraken Mare** (Ø ≈ 1.500, das größte, mit Inseln und Engstellen), **Ligeia Mare** und **Punga
  Mare**, schwarz und spiegelglatt. Ringsum hunderte kleine Seen mit **steilen, aufgeworfenen Rändern** und je einem flachen Strand (man kann nicht schwimmen).
- **Vid Flumina:** verzweigte **Schluchten** mit senkrechten Wänden (echt bis 570 m tief), 12–25 breit, 30–50 tief,
  am Boden fließt Methan bis ins Ligeia Mare.
- **Südpol:** nur ein großer See, **Ontario Lacus**. Keine Höhlen.
- Neue Blöcke: Titan-Eisgestein, Eiskiesel, organischer Sand (fällt), heller organischer Boden, flüssiges Methan.

## Regeln der Dimension

- **Methan trägt nicht:** Es ist nur halb so dicht wie Wasser. Schwimmen geht nicht, man **sinkt auf den Grund** und muss
  hinauslaufen. Holz und Schiffe schwimmen auch nicht.
- **Methanregen:** selten, dann heftig; zentimetergroße Tropfen, die langsam wie Schneeflocken fallen. Am Pol häufiger.
- Feuer erlischt (kein Sauerstoff in der Luft). Wasser wird beim Ausgießen sofort zu Eis. Betten wie auf dem Mond.
- Keine Strahlung (Nutzer 18.12.2026).

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | **Methan** (Eimer oder Tank am See): Strom im Verbrennungsgenerator, in der Raffinerie zu Wasserstoff und Graphit; Wasser aus Eisgestein (+ Eimer) |
| Gefahren | Dunkelheit, kein Sonnenstrom, Kälte, Methanseen (man sinkt), schlechte Sicht beim Anflug |
| Kreaturen | vier Arten: Dünen, Luft, Seen, Schluchten; kein Boss (eigener Entwurf zur Auswahl) |
| Bauwerke | verlassene **Hafenstation am Ligeia Mare** mit Tauchglocke (eigener Entwurf zur Auswahl); **Huygens-Sonde** an der echten Landestelle |
| Rolle im Fortschritt | **zwölftes Ziel**, nach den Saturnringen: die größte Erkundungswelt außerhalb der Erde und Tankstelle für Uranus und Neptun |

## Entscheidungen (Nutzer, 23.12.2026)

Gewählt: **Methan für Strom, Wasserstoff und Graphit** (1A), **kein Fliegen aus eigener Kraft** (2C), **vier Arten ohne
Boss** (3B), **Hafenstation und Huygens-Sonde** (4A).

1. **Methan:** (A, empfohlen) **Treibstoff und Strom aus vorhandenen Maschinen**: Eimer oder Tank am See füllen, im
   Verbrennungsgenerator verbrennen (Strom auf dem dunklen Mond) oder in der Raffinerie zu **Wasserstoff und Graphit**
   spalten (echte Methanpyrolyse, beides gibt es schon). (B) nur im Generator. (C) nur Kulisse.
2. **Fliegen mit eigenen Flügeln:** (A, empfohlen) neues Gerät **Titanschwingen** aus Kohlefaser und Titan: mit der
   Sprungtaste schlagen und steigen, dann gleiten; kostet Hunger, geht nur in dichter Luft bei kleiner Schwerkraft, also
   nur hier. (B) kein neues Gerät, aber Vanillas Elytren steigen auf Titan von selbst. (C) weglassen.
3. **Kreaturen** (eigener Entwurf zur Auswahl): (A, empfohlen) vier Arten (Dünen, Luft, Seen, Schluchten) und ein
   **Boss** im Kraken Mare, kein zweiter Krake. (B) vier Arten ohne Boss. (C) keine.
4. **Bauwerke** (eigener Entwurf): (A, empfohlen) verlassene **Hafenstation am Ligeia Mare** mit Tauchglocke am Grund,
   dazu die kleine **Huygens-Sonde** an ihrer echten Landestelle. (B) nur die Station. (C) keins.

## Teile

- **13zq** Gelände, Himmel, Dunst, Methan als Flüssigkeit, Regen (gebaut). **13zr** Methan in Generator und Raffinerie (gebaut). **13zs**
  Hafenstation und Huygens-Sonde ([titan-hafen.md](titan-hafen.md), gebaut). **13zt** Kreaturen ([titan-kreaturen.md](titan-kreaturen.md), gebaut).

## Quellen

[Titan Facts (NASA)](https://science.nasa.gov/saturn/moons/titan/facts/) (−179 °C, Druck +60 %, 600 km Luft, 15 Tage 22 h),
[Titan (Wikipedia)](https://en.wikipedia.org/wiki/Titan_(moon)) (1,352 m/s², Dünen 80–130 m),
[Belet (JPL)](https://www.jpl.nasa.gov/images/pia11829-titans-sand-sea-belet/) und
[Dünenfelder (ESA)](https://sci.esa.int/web/cassini-huygens/-/49878-cassini-s-radar-observes-titan-s-tropical-dune-fields) (Dünen 100–150 m, in den Senken),
[Geflutete Schluchten (JPL)](https://www.jpl.nasa.gov/news/cassini-finds-flooded-canyons-on-titan/),
[Höchste Gipfel (JPL)](https://www.jpl.nasa.gov/news/cassini-spies-titans-tallest-peaks/),
[Sotra (JPL)](https://www.jpl.nasa.gov/images/pia13695-flyover-of-sotra-facula-titan/),
[Selk](https://en.wikipedia.org/wiki/Selk_(crater)), [Menrva](https://en.wikipedia.org/wiki/Menrva_(crater)),
[Methantropfen (Astronomy)](https://www.astronomy.com/science/how-big-would-methane-raindrops-be-on-titan/),
[Auf Titan stehen (Planetary Society)](https://www.planetary.org/articles/what-would-it-be-like-to-stand-on-the-surface-of-titan),
[Fliegen auf Titan (Universität Leicester)](https://journals.le.ac.uk/index.php/pst/article/view/997) (1,4 m² Flügel bei 11 m/s
Anlauf), [Dragonfly (NASA)](https://science.nasa.gov/solar-system/nasas-dragonfly-mission-sets-sights-on-titans-mysteries). Aus allgemeinem Wissen, nicht
nachgeschlagen: Lage von Shangri-La, Belet, Xanadu, Doom Mons und den Meeren, aufgeworfene Seeränder, Abstand der Dünen, blauvioletter Schleier.
Die Helligkeit am Boden schwankt je nach Quelle zwischen „hunderte“ und „tausendmal“ dunkler. Selbst gerechnet: Fallgeschwindigkeit, Größen in Blöcken.
