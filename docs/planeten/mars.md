# Steckbrief: Mars

Status: **Entwurf für Teil 13a, wartet auf Freigabe** (vorgeschlagen 04.12.2026). Als sichtbarer Körper freigegeben
(Nutzer, 04.12.2026, Teil 9) – Lage, Umlauf und Farbe unten unverändert. Offene Wahlen: Abschnitt „Zu entscheiden“.

Der Mars ist der zweite landbare Körper und das Ziel von M6: eine rote, kalte Wüste mit dünner Luft, Schluchten, einem
Riesenvulkan und Eiskappen. Anders als der Mond hat er eine (dünne) Atmosphäre, Wetter (Staubstürme) und eigene
Rohstoffe für die nächste Stufe.

| | |
|---|---|
| Dimension | `spacers:mars`, Höhe −64…320 wie Overworld und Mond |
| Schwerkraft | 3,71 m/s² für Schiffe (0,38 g); Lebewesen siehe unten |
| Atmosphäre | Dichte 0,02 (echt ≈ 0,006, angehoben, damit Bremsen in der Luft spürbar ist): Luftwiderstand ×(1 − 0,02 · 0,02) je Tick, nicht atembar; Aufstieg: oberhalb y 320 linear dünner bis zur Weltraumgrenze (wie die Erde) |
| Temperatur | Tag −10 °C, Nacht −80 °C, Polkappen −120 °C (nur Wert; Wirkung mit Teil 11b) |
| Tag und Nacht | wie die Overworld (20 Minuten; echter Sol 24,6 h – Unterschied lohnt nicht) |
| Himmel | am Tag blassbraun-orange (`#C9A27A`), Nebel in gleicher Farbe; Sonnenuntergang bläulich; Sonne 0,7× so groß wie auf der Erde (Abstand 70.000 : 50.000); nachts Sterne; Phobos und Deimos als kleine Scheiben am Himmel (zwei Elternkörper-Scheiben, bewegt nach ihrem Umlauf) |
| Weltraumgrenze | y = 800 → Systemraum (zwischen Mond 600 und Erde 1.000) |
| Anflug | Übergang beim Einfliegen in die Atmosphärenkugel (Radius 1.500 = Körper + 100); schwacher Wiedereintritt (Plasma und Hitze mit 11b, ein Drittel der Erde); Ankunft 30 Blöcke unter der Weltraumgrenze über der angeflogenen Stelle |
| Umfang | 70.000 Blöcke (Verhältnis der Kugeln 1.400 : 2.000 zur Erde): x −35.000…35.000 ↔ Länge, z −17.500…17.500 ↔ Breite; Weltgrenze 70.000 × 70.000; über ±15.000 in z Polkappe |
| Im Systemraum | kreist um die Sonne im Abstand 70.000, Kugel mit Radius 1.400, Atmosphäre bis 1.500; Umlauf 20 h Echtzeit, Startwinkel 300° (freigegeben in Teil 9); Farbe `#B4532F` |

## Gelände

Vanillas Rauschgenerator wie beim Mond, Krater mit `spacers:craters` (weniger und flacher als auf dem Mond, verwittert).

- **Rote Ebenen** (Hauptbiom): sanft wellig um y 70, rötlicher Marssand über Marsgestein, verstreute Felsbrocken,
  wenige mittlere Krater.
- **Hochland** (Süden, z > 0): y 80–140, rauer, dichter verkratert, dunkleres Gestein.
- **Schluchten**: wenige sehr lange, bis 80 Blöcke tiefe Canyons mit Stufenwänden (eigene Dichtefunktion, wie
  Krater ein Raster mit höchstens einer Schlucht je großer Zelle).
- **Vulkan**: ein Schildvulkan je 10.000 × 10.000 Blöcke, flach ansteigend bis an die Bauhöhe (y ≈ 300) mit
  Gipfelkrater; der erste nahe am Nullpunkt, damit man ihn findet.
- **Polkappen** (|z| > 15.000): Wassereis-Schichten unter Trockeneis-Reif (Trockeneis = neuer Block, verdampft bei
  Abbau, nicht schmelzbar).
- Schichten: oben 1–3 Blöcke **Marssand** (fällt wie Sand), darunter **Marsgestein**, in Ebenen gelegentlich alte,
  trockene Flussrinnen aus **Marston**-Lagen. Höhlen: wenige, flache Vanilla-artige Höhlen (der Mond hat keine). Kein
  flüssiges Wasser, keine Pflanzen.
- Neue Blöcke: Marssand, Marsgestein (mit Bruchstein und Ziegeln), Marston, Trockeneis (Texturen `spacers-style`).

## Lebewesen-Schwerkraft

Wie Mond Variante B: `gravity` × 0,38, Sprung gedämpft auf ≈ 1,6 Blöcke Höhe (Mond 2, Erde 1,25), Fallschaden im
gleichen Verhältnis kleiner.

## Regeln der Dimension

- Wasser gefriert beim Ausgießen zu Eis (statt zu verdampfen wie auf dem Mond: kalt, aber Luftdruck vorhanden).
- Betten gehen, kein Spawnen von Vanilla-Kreaturen.
- **Staubsturm** statt Regen (Vanilla-Wetterzyklus, eigener Himmel): Sicht 32 Blöcke, Solarpanels liefern ein Viertel,
  Schiffe spüren Seitenwind (kleine zufällige Kraft).

| | |
|---|---|
| Rohstoffe | **Hämatit** im Marsgestein (gibt viel Eisen: 2 Roheisen je Erz); **Wassereis** in den Polkappen und unter dem Sand in mittleren Breiten (|z| > 10.000, y 40–65) → Wasser wie Mondeis; **Perchlorat** im Marssand (Schaufel, kleine Kristalle) → Sauerstoff ohne Strom: Sauerstoffkerze für Flaschen; **Olivin** in den Vulkanen → neue Stufe (siehe Rolle) |
| Gefahren | Kälte und dünne Luft (11b/11a), Staubstürme (Sicht, wenig Strom), Schluchtwände, Fallen in Vulkan-Lavaschächte |
| Kreaturen | zu entscheiden (siehe unten) |
| Bauwerke | Idee für später, eigener Entwurf wie das Monddungeon: z. B. verschütteter Außenposten in einer Schlucht |
| Rolle im Fortschritt | zweites Ziel nach dem Mond (M6); braucht Titan-Stufe (Mondflug + Rückflug ohne Tanken ist knapp – Wasser zum Tanken gibt es an den Polen und unter dem Sand); Perchlorat macht längere Ausflüge ohne Strom möglich; Olivin + Titan → nächste Stufe (stärkeres Triebwerk für die äußeren Planeten), Rezepte erst mit dem nächsten Planeten |

## Zu entscheiden

1. **Atmosphäre:** Dichte 0,02 (Vorschlag, Luft bremst ein wenig) oder echt 0,006 (praktisch Vakuum für Schiffe)?
2. **Kreaturen:** (A) keine, wie der Mond; (B) **Vorschlag:** eine Höhlenkreatur in den Lavaschächten des Vulkans
   (z. B. „Staubkriecher“, nur im Dunkeln, droppt Perchlorat), sonst leer; (C) eigenes Höhlenleben mit mehreren Arten.
3. **Staubsturm:** mit Seitenwind für Schiffe (Vorschlag) oder nur Sicht und Strom?
4. **Vulkan an der Bauhöhe:** ja (Vorschlag, eindrucksvoll aus dem Anflug) oder kleiner (bis y 200)?
5. **Neue Stufe „Olivin“:** jetzt nur abbaubar, Rezepte mit dem nächsten Planeten (Vorschlag) – oder Mars schon mit
   eigener Stufe?
