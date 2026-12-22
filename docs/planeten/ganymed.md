# Steckbrief: Ganymed

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
22.12.2026** (Entscheidungen unten: überall A).

Ganymed ist der **Mond mit zwei Gesichtern**, der größte im Sonnensystem. Drei Dinge soll man sehen, die Kallisto nicht
hat: **dunkles altes Kraterland**, das von **hellen Furchenbündeln** scharf durchschnitten wird, **junge Strahlenkrater**
und **Polarlicht über den Polen** (er ist der einzige Mond mit eigenem Magnetfeld).

| | |
|---|---|
| Dimension | `spacers:ganymede`, Höhe −64…320 |
| Schwerkraft | **1,43 m/s²** für Schiffe; Lebewesen wie auf dem Mond (echt, Sprung gedämpft) |
| Atmosphäre | keine (echt nur eine Spur Sauerstoff; nicht atembar), kein Wiedereintritt |
| Temperatur | Tag **−120 °C**, Nacht **−190 °C**; der Anzug reicht |
| Tag und Nacht | 60 Minuten wie auf Kallisto |
| Himmel | schwarz, Sterne auch am Tag. Jupiter steht fest, ≈ 30° breit; die anderen Monde als Scheiben; Sonne 0,45×. Polarlicht ab etwa 50° Breite, auch am Tag |
| Weltraumgrenze / Anflug | y = 600; Übergang in der Kugel 60 Blöcke über der Oberfläche (Radius 810) |
| Umfang | 37.500 Blöcke: x −18.750…18.750, z −9.375…9.375; Weltgrenze 37.500 × 37.500 |
| Im Systemraum | wie freigegeben: Abstand 11.000 zu Jupiter, Radius 750, Umlauf 3,2 h, Startwinkel 180°, Farbe `#8F857A` |

## Gelände

Höhenfeld in Java (`world/GanymedeTerrain`, JUnit), Krater mit dem vorhandenen Krater-Code. Maßstab ≈ 2,3 Blöcke je km.

- **Dunkles Land** (echt ≈ 40 %): flach, dicht verkratert, mit alten geschwungenen Furchen. Größte Fläche ist **Galileo
  Regio** (36° N, 138° W, Ø ≈ 7.000 Blöcke).
- **Furchenland** (echt ≈ 60 %): helle Bänder von 300–1.500 Blöcken Breite aus parallelen Graten und Gräben (8–20
  Blöcke hoch, Abstand 20–40), die sich kreuzen und das dunkle Land mit geraden Kanten durchschneiden. Das Wahrzeichen;
  auch aus dem All sichtbar. **Uruk Sulcus** an seiner echten Stelle am Äquator.
- **Strahlenkrater:** junge Krater mit weißen Strahlen über Hunderte Blöcke, der größte **Osiris** (38° S, 166° W).
- **Polkappen:** ab etwa 50° Breite Reif über allem (der vorhandene Reif-Block).
- Oberfläche 1–3 Blöcke Staub (dunkel im alten Land, hell im Furchenland), darunter Eisgestein, unten Grundgestein.
  Der Ozean liegt echt zu tief: keiner. Keine Höhlen.
- Neue Blöcke: heller Ganymed-Staub, dunkler Ganymed-Staub. Sonst Eisgestein, Reif und Becken-Eis von Kallisto.

## Regeln der Dimension

- Wasser gefriert beim Ausgießen an der Oberfläche sofort zu Eis, Lava fließt. Betten wie auf dem Mond. Kein Wetter.
- Keine Strahlung (Nutzer 18.12.2026).

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | Eisgestein + Eimer → Wassereimer; neuer Rohstoff → Entscheidung 1 |
| Gefahren | Kälte, Nachtstrom aus Akkus, steile Grabenwände |
| Kreaturen | Entscheidung 2 |
| Bauwerke | Entscheidung 3 |
| Rolle im Fortschritt | **achtes Ziel**, nach Kallisto: der große, gut bebaubare Mond auf dem Weg nach innen |

## Entscheidungen (Nutzer, 22.12.2026: alle A)

Gewählt: **Keine** neuen Rohstoffe (1A), **zwei bis drei Kreaturen** (2A), **Magnetfeld-Station** (3A).

1. **Neuer Rohstoff:** (A, empfohlen) keiner, nur Wasser. (B) **Magneteisen** als Erz im dunklen Land, Verwendung wird
   später festgelegt.
2. **Kreaturen:** (A, empfohlen) zwei bis drei Arten um das Magnetfeld (leuchten im Polarlicht, ruhig bis wehrhaft),
   eigener Entwurf zur Auswahl. (B) keine.
3. **Bauwerk:** (A, empfohlen) verlassene **Magnetfeld-Station** mit Antennenfeld am Pol, eigener Entwurf. (B) keins.

## Teile

- **13zd** Gelände, Dimension, Himmel mit Polarlicht. **13ze** Magnetfeld-Station. **13zf** Kreaturen.

Quellen: [Ganymede Facts (NASA)](https://science.nasa.gov/jupiter/jupiter-moons/ganymede/facts/); Lagen und Maße der
Gebiete aus allgemeinem Wissen, beim Bauen nachprüfen.
