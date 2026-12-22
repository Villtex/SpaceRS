# Steckbrief: Europa

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
22.12.2026** (Entscheidungen unten: überall A).

Europa ist der **Eismond mit dem verborgenen Ozean**. Oben eine blendend helle, fast kraterlose Eisfläche, überzogen
von **rotbraunen Doppelgraten**, dazwischen **Chaosgebiete** aus verkippten Eisschollen, und darunter **dunkles,
tiefes Wasser**, in das man tauchen kann.

| | |
|---|---|
| Dimension | `spacers:europa`, Höhe −64…320; Eisoberfläche um y 96 |
| Schwerkraft | **1,31 m/s²** für Schiffe; Lebewesen wie auf dem Mond |
| Atmosphäre | keine (echt nur eine Spur Sauerstoff; nicht atembar), kein Wiedereintritt |
| Temperatur | Tag **−150 °C**, Nacht **−195 °C**; der Anzug reicht. Unter dem Eis mild |
| Tag und Nacht | 60 Minuten |
| Himmel | schwarz, Sterne auch am Tag. Jupiter steht fest, ≈ 41° breit; die anderen Monde als Scheiben; Sonne 0,45× |
| Weltraumgrenze / Anflug | y = 600; Übergang in der Kugel (Radius 510) |
| Umfang | 22.500 Blöcke: x −11.250…11.250, z −5.625…5.625; Weltgrenze 22.500 × 22.500 |
| Im Systemraum | wie freigegeben: Abstand 8.000 zu Jupiter, Radius 450, Umlauf 2,3 h, Startwinkel 90°, Farbe `#D8CBB0` |

## Gelände

Höhenfeld in Java (`world/EuropaTerrain`, JUnit). Maßstab ≈ 2,3 Blöcke je km, kleine Formen überhöht.

- **Eisebene:** hell, flach, sehr wenige Krater.
- **Doppelgrate** (Lineae): zwei Wälle mit Rinne dazwischen, 10–30 Blöcke breit, 6–15 hoch, Tausende Blöcke lang, sich
  kreuzend, mit rotbraunem Salzeis. Das Wahrzeichen, auch aus dem All.
- **Chaosgebiete:** zerbrochene, verkippte Schollen wieder festgefroren; das größte **Conamara Chaos** (10° N, 273° W,
  Ø ≈ 600). Hier ist das Eis dünn, mit offenen Spalten zum Wasser.
- **Pwyll** (25° S, 271° W): junger Krater mit langen weißen Strahlen.
- **Eiszacken** am Äquator, 5–15 Blöcke (echt umstritten: nur in Modellen berechnet, nie fotografiert).
- **Unter dem Eis:** → Entscheidung 1.
- Neue Blöcke: Europa-Eis, rotbraunes Salzeis, zwei Meeresgrund-Blöcke.

## Regeln der Dimension

- Wasser gefriert beim Ausgießen an der Oberfläche sofort zu Eis, Lava fließt. Betten wie auf dem Mond. Kein Wetter.
- Keine Strahlung (Nutzer 18.12.2026).
- Unter dem Eis bleibt Wasser flüssig.

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | Wasser ohne Ende (Ozean, Eis + Eimer); neuer Rohstoff → Entscheidung 2 |
| Gefahren | Kälte, Einbrechen über dünnem Eis, Dunkelheit und Sauerstoff beim Tauchen |
| Kreaturen | Entscheidung 3 |
| Bauwerke | Entscheidung 4 |
| Rolle im Fortschritt | **neuntes Ziel**, nach Ganymed: der große Erkundungsmond |

## Entscheidungen (Nutzer, 22.12.2026: alle A)

Gewählt: **Ozean überall** unter dem Eis (1A), **kein neuer Rohstoff** (2A), **vier Meeresarten und ein Boss** (3A), **Bohrstation mit Unterwasserbasis** (4A).

1. **Ozean:** (A, empfohlen) **überall unter dem Eis**, Eis 24–40 Blöcke dick (unter Chaos 4–10), Meeresgrund um y −20
   mit Schloten. (B) nur einzelne Wasserlinsen im Eis. (C) kein Wasser, durchgehend Eis.
2. **Neuer Rohstoff:** (A, empfohlen) keiner. (B) **Meersalz** von den Schloten, Verwendung wird später festgelegt.
3. **Kreaturen** (eigener Entwurf zur Auswahl): (A, empfohlen) vier Meeresarten **und ein Boss** in der Tiefe. (B) vier
   Arten ohne Boss. (C) keine.
4. **Bauwerk:** (A, empfohlen) **Bohrstation** auf dem Eis mit Schacht zu einer **Unterwasserbasis**, eigener Entwurf.
   (B) nur die Bohrstation. (C) keins.

## Teile

- **13zg** Gelände, Ozean, Dimension (**erledigt 22.12.2026**). **13zh** Bohrstation und Unterwasserbasis (Entwurf
  [europa-bohrstation.md](europa-bohrstation.md), wartet auf Auswahl). **13zi** Kreaturen mit Boss (Entwurf
  [europa-kreaturen.md](europa-kreaturen.md), wartet auf Auswahl).

Quellen: [Europa Facts (NASA)](https://science.nasa.gov/jupiter/jupiter-moons/europa/europa-facts),
[Europas Chaosgebiete (NASA SVS)](https://svs.gsfc.nasa.gov/11176),
[Eiszacken auf Europa (Scientific American)](https://www.scientificamerican.com/article/jupiters-moon-europa-may-have-spikes-of-ice/).
