# Entwurf: Polare Zyklone und Polarlicht (Teil 13x)

Status: **freigegeben** (Nutzer, 17.12.2026: 1A, 2A, 3A). Grundlage: Steckbrief `jupiter.md`, Abschnitt „Später“.

Die Sonde Juno fand 2017 an Jupiters Polen etwas, das es sonst nirgends gibt: Am Nordpol stehen **acht Wirbelstürme im
Achteck** um einen mittleren, am Südpol **fünf im Fünfeck** (seit 2019 zeitweise sechs). Jeder ist ≈ 4.000–4.600 km
(Norden) bzw. 5.600–7.000 km (Süden) groß, Wind bis ≈ 100 m/s; sie liegen bei ≈ 83–84° Breite und wandern kaum. Es
sind Tiefdruckwirbel: im Norden drehen sie gegen, im Süden mit dem Uhrzeigersinn (jeweils von oben gesehen). Jenseits
von ≈ 65° enden die Bänder; die Polgebiete sind bläulich-grau und unruhig. Darüber leuchtet ständig das stärkste
Polarlicht des Sonnensystems, gespeist vom Vulkanmond Io.

Im Spiel sind sie das Gegenstück zum Großen Roten Fleck: Der Fleck drückt Schiffe hinaus, die Zyklone ziehen sie hinein
und heben sie im Auge nach oben, ein **Aufzug aus der Tiefe**, wo der Aufstieg bei 2,4 g sonst schwer ist.

## Wie das auf der flachen Welt aussieht

Die Welt ist eine Karte der Kugel (x = Länge, z = Breite, Pole bei z ±37.500). Ein Ring um den Pol wird darauf zu einer
**Reihe entlang x**: Die acht Wirbel im Norden liegen alle bei z −34.600 (83° Nord), je 18.750 Blöcke auseinander; die
fünf im Süden bei z +34.600, je 30.000 auseinander. Der mittlere Wirbel sitzt genau auf dem Pol; auf der Karte wird er
zum Streifen am Rand (ab ≈ 700 Blöcke vor dem Pol bis zur Weltgrenze), in dem der Wind entlang x um den Pol kreist. Auf
der Kugel im Systemraum ergibt das wieder Achteck und Fünfeck.

## Vorschlag

- **Polgebiet** ab 65° (|z| ≥ 27.000): keine Bänder mehr; der Bandwind läuft bis dahin aus, danach nur schwacher,
  böiger Wind. Nebel blaugrau statt weiß/ocker, in den braunen Wolken dunkler.
- **Wirbel:** Größe Frage 1, Wind Frage 2. Am Rand gehen sie wie der Fleck nahtlos in die Umgebung über. Nebel im
  Wirbel dunkler (Wolkenspirale), im Auge klar.
- **Kugel:** Polkappen bläulich, darauf Spiralstürme dicht an dicht wie auf den Juno-Bildern, sodass Achteck und
  Fünfeck aus ihrer Anordnung entstehen, ohne gezeichnete Kante (Nutzer 17.12.2026: erst „auf der Kugel auch
  entsprechend eckig“, dafür die Kartenauflösung auf 1024 × 512; dann Spiralstürme statt Scheiben mit Achteck-Kante).
- **Polarlicht:** Frage 3.
- **Prüfen:** Lage und Wind in `JupiterAir` mit JUnit (Drehsinn je Pol, Sog, Aufwind, nahtlose Ränder); am Server ein
  Floß ohne Schub im Auge steigen lassen (RCON); am Client Polgebiet, Wirbel und Polarlicht ansehen.

## Fragen

1. **Größe:** (A, empfohlen) maßstäblich: Norden ≈ 1.500, Süden ≈ 2.200 Blöcke Durchmesser; man muss gezielt
   hinfliegen. (B) doppelt so groß, leichter zu treffen (die Reihe wäre dann nicht mehr maßstäblich).
2. **Wind:** (A, empfohlen) wie echte Tiefdruckwirbel: Kreis so stark wie der Äquatorstrom, dazu Sog nach innen (⅓)
   und im Auge **Aufwind bis 10 m/s²** (knapp die Hälfte der Schwerkraft): ein schwaches Schiff kommt dort aus den
   Wasserwolken herauf. (B) nur Kreis, kein Sog, kein Aufwind.
3. **Polarlicht:** (A, empfohlen) leuchtende, langsam wogende Vorhänge (blau-violett mit rosa Saum) am Himmel über dem
   Polgebiet ab 70°, sichtbar im Dunst über den Wolken, immer an. (B) zusätzlich als leuchtender Ring um die Pole der
   Kugel im Systemraum. (C) kein Polarlicht.

Quellen: [Polare Zyklone (Science News)](https://www.sciencenews.org/article/jupiter-polar-cyclones-planet).
