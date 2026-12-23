# Steckbrief: Io

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
22.12.2026** (Entscheidungen unten: überall A).

Io ist der **Vulkanmond**, der aktivste Körper des Sonnensystems: eine **gelb-orange-weiße Schwefellandschaft ohne
einen einzigen Einschlagkrater**, mit **glühenden Lavaseen**, **Ausbruchsfontänen**, die weit in den schwarzen Himmel
steigen, und einzeln stehenden **Riesenbergen**. Darüber füllt Jupiter den halben Himmel.

| | |
|---|---|
| Dimension | `spacers:io`, Höhe −64…320 |
| Schwerkraft | **1,80 m/s²** für Schiffe; Lebewesen wie auf dem Mond |
| Atmosphäre | keine (echt nur eine Spur Schwefeldioxid; nicht atembar), kein Wiedereintritt |
| Temperatur | Tag **−130 °C**, Nacht **−180 °C**; der Anzug reicht. Gefährlich heiß ist nur die Lava |
| Tag und Nacht | 60 Minuten |
| Himmel | schwarz, Sterne auch am Tag. Jupiter steht fest, ≈ 53° breit; die anderen Monde als Scheiben; Sonne 0,45× |
| Weltraumgrenze / Anflug | y = 600; Übergang in der Kugel (Radius 560) |
| Umfang | 25.000 Blöcke: x −12.500…12.500, z −6.250…6.250; Weltgrenze 25.000 × 25.000 |
| Im Systemraum | wie freigegeben: Abstand 6.000 zu Jupiter, Radius 500, Umlauf 1,8 h, Startwinkel 0°, Farbe `#E3D35A` |

## Gelände

Höhenfeld in Java (`world/IoTerrain`, JUnit). Maßstab ≈ 2,2 Blöcke je km, Berge überhöht.

- **Schwefelebenen** in Gelb, Orange und Rot, mit weißen Feldern aus Schwefeldioxid-Reif. Keine Einschlagkrater.
- **Paterae** (eingestürzte Vulkankessel) mit Lavaseen und schwarzen Lavafeldern; der größte **Loki** (13° N, 309° W,
  Ø ≈ 440 Blöcke).
- **Pele** (19° S, 255° W): Vulkan mit rotem Auswurfring (Ø ≈ 2.600), auch aus dem All sichtbar.
- **Riesenberge**, einzeln und steil, bis ≈ 150 Blöcke über der Ebene; der höchste **Boösaule** (10° S, 270° W).
- **Ausbrüche:** Fontänen an festen Schloten, werfen Gestein (vorhandene Ausbruchs-Logik der Venus).
- Unter der Oberfläche Silikatgestein mit Lava-Adern, unten Grundgestein.
- Neue Blöcke: Schwefelboden (gelb, orange, rot), SO₂-Reif, Io-Basalt; dazu die vorhandene Schwefelkruste.

## Regeln der Dimension

- Wasser gefriert beim Ausgießen an der Oberfläche sofort zu Eis, Lava fließt. Betten wie auf dem Mond. Kein Wetter.
- Keine Strahlung (Nutzer 18.12.2026).

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | **Schwefel** in Massen (vorhandenes Item); Strom aus Lava → Entscheidung 1 |
| Gefahren | Lava, Ausbrüche, Stürze an den Bergen; Wasser nur mitgebracht |
| Kreaturen | Entscheidung 2 |
| Bauwerke | Entscheidung 3 |
| Rolle im Fortschritt | **zehntes Ziel**, der gefährlichste Mond und Abschluss des Jupitersystems |

## Entscheidungen (Nutzer, 22.12.2026: alle A)

Gewählt: **Erdwärme-Generator** (1A), **drei Arten** ohne Boss (2A; 23.12.2026 um eine vierte ergänzt), **Vulkanwarte** an Loki (3A).

1. **Neue Maschine:** (A, empfohlen) **Erdwärme-Generator**: Strom aus angrenzender Lava, stark auf Io, wo die Sonne
   schwach ist. Rezept und Leistung werden beim Bauen abgestimmt. (B) keine, nur Schwefel.
2. **Kreaturen** (eigener Entwurf zur Auswahl): (A, empfohlen) drei Lava- und Schwefelarten. (B) drei Arten **und ein
   Boss** in Loki. (C) keine.
3. **Bauwerk:** (A, empfohlen) **Vulkanwarte** am Rand von Loki, halb in der Lava versunken, eigener Entwurf. (B) keins.

## Teile

- **13zj** Gelände, Dimension, Ausbrüche (**erledigt 23.12.2026**). **13zk** Vulkanwarte (und Generator, **erledigt 23.12.2026**),
  Entwurf [io-vulkanwarte.md](io-vulkanwarte.md). **13zl** Kreaturen (**erledigt 23.12.2026**),
  Entwurf [io-kreaturen.md](io-kreaturen.md).

Quellen: [Io Facts (NASA)](https://science.nasa.gov/jupiter/jupiter-moons/io/facts),
[Io (Planetary Society)](https://www.planetary.org/worlds/io),
[Io (Sky at Night)](https://www.skyatnightmagazine.com/space-science/io-jupiter-volcanic-moon).
