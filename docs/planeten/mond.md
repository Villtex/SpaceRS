# Steckbrief: Mond

Status: **freigegeben** (Nutzer, 04.12.2026, Teil 10; Lebewesen-Schwerkraft: Variante B)

Der Mond ist der erste landbare Körper (M4): eine graue, stille Kraterwelt ohne Luft. Er ist der erste Ausflug und
liefert die Rohstoffe für die nächste Stufe. Teil 10 baut Dimension, Gelände, Schwerkraft, Himmel, Anflug und Landung;
Rohstoffe kommen mit Teil 12, Sauerstoff und Temperatur mit Teil 11.

| | |
|---|---|
| Dimension | `spacers:moon`, Höhe wie die Overworld (−64…320), damit jede Werft-Höhe passt |
| Schwerkraft | 1,62 m/s² für Schiffe (ein Sechstel der Erde); Lebewesen siehe unten |
| Atmosphäre | keine: kein Luftwiderstand für Schiffe, nicht atembar (Wirkung erst Teil 11), kein Wetter, keine Wolken |
| Temperatur | Tag +120 °C, Nacht −170 °C (Wirkung seit Teil 11b: Anzug nötig) |
| Tag und Nacht | wie die Overworld (20 Minuten); Sonne am schwarzen Himmel, Sterne auch am Tag |
| Himmel | schwarz, kein Nebel; die Erde steht fest am Himmel als Scheibe in Erdfarbe `#3C6FB4` (etwa 4× so groß wie der Vanilla-Mond), Mondphasen von Vanilla entfallen |
| Weltraumgrenze | y = 600 → Systemraum (ohne Luft gibt es nichts, was dünner wird; niedriger als bei der Erde, damit Start und Landung kurz bleiben) |
| Anflug | Übergang beim Einfliegen in eine Kugel 60 Blöcke über der Oberfläche (Radius 660); kein Plasma (keine Luft), nur die Abblende aus Teil 8 in Schwarz; Ankunft 30 Blöcke unter der Weltraumgrenze genau über der angeflogenen Stelle |
| Umfang | 30.000 Blöcke (Verhältnis zur Erde wie die Kugeln, 600 : 2.000): x −15.000…15.000 ↔ Länge, z −7.500…7.500 ↔ Breite; Weltgrenze 30.000 × 30.000 (Vanilla ist quadratisch), Gebiete über ±7.500 in z sind Polgebiet und zählen beim Start als Pol |
| Im Systemraum | kreist um die Erde im Abstand 8.000 Blöcke, Kugel mit Radius 600; Umlauf 2,3 h Echtzeit, Startwinkel 90° (freigegeben in Teil 9); Platzhalterfarbe `#A8A8A8` |

## Gelände

- **Mare** (dunkle Ebenen, etwa 30 % der Fläche): flach um y 64, aus dunklem Mare-Basalt unter Regolith, wenige Krater.
- **Hochland** (helle, hügelige Gebiete, Rest): y 70–130, aus hellem Mondgestein unter Regolith, dicht mit Kratern.
- **Krater** überall: viele kleine (5–30 Blöcke), einige große (bis 300 Blöcke) mit erhöhtem Rand und flachem Boden.
- **Polgebiet** (|z| > 7.500; echt: zerklüftetes Südpol-Hochland, Shackleton, Malapert; Nachtrag 17l, Nutzer
  13.12.2026): immer Hochland, keine Maria; Krater dichter und tiefer (Rand bis Boden ≈ ein Fünftel des Durchmessers);
  einzelne hohe Massive auf dem Rand großer Krater; Mondeis in den Böden der Polkrater.
- Oberste 2–4 Blöcke **Regolith** (heller grauer Staub-Block, abbaubar mit Schaufel), in den Maria **dunkler
  Mare-Regolith** (damit die Maria von oben und aus dem All dunkel wirken; Nutzer, 11.12.2026), darunter **Mondgestein**
  bzw. **Mare-Basalt**, unten Grundgestein. Keine Höhlen, kein Wasser, keine Pflanzen.
- Neue Blöcke: Regolith, Mondgestein, Mare-Basalt (Texturen im Stil des Mods, `spacers-style`). Weitere Bauvarianten
  (Ziegel, Stufen) erst in Teil 12 oder 15.

## Lebewesen-Schwerkraft (gewählt: B)

Vanilla-Attribut `gravity`, gesetzt beim Betreten der Dimension, entfernt beim Verlassen; Fallschaden im gleichen
Verhältnis kleiner.

- **A – echt (1/6):** Sprung ≈ 5 Blöcke hoch, ≈ 2,5 s in der Luft. Sehr „Mond“, aber Bauen und Laufen werden hüpfig.
- **B – echt, Sprung gedämpft (Vorschlag):** Schwerkraft 1/6, Sprungkraft so verringert, dass ein Sprung ≈ 2 Blöcke
  hoch geht und ≈ 1,8 s dauert. Fühlt sich langsam und leicht an, bleibt aber spielbar.
- **C – halbe Erde:** Schwerkraft 1/2, Sprung ≈ 2,5 Blöcke. Wenig Unterschied zur Erde.

Items, Pfeile und fallende Blöcke behalten Vanilla-Schwerkraft (sie haben kein Attribut).

## Regeln der Dimension

- Wasser verdampft beim Ausgießen (wie im Nether), Lava fließt wie in der Overworld.
- Betten setzen den Wiedereinstiegspunkt, Schlafen geht (wie Overworld); Wirkung von Vakuum und Kälte erst Teil 11.
- Keine natürlichen Kreaturen (kein Spawnen).

| | |
|---|---|
| Rohstoffe (Teil 12) | Eisen im Mondgestein; **Ilmenit** (Titanerz) im Mare-Basalt → Titan für bessere Triebwerke, Tanks und Hitzeschild; **Mondeis** in Kratern der Polgebiete → Wasser für Sauerstoff und Treibstoff; **Helium-3** im Regolith (später, Fusion) |
| Gefahren | Vakuum und Temperatur (Teil 11), steile Kraterwände, lange Nacht ohne Licht |
| Kreaturen | keine |
| Bauwerke | Monddungeon „Lavaröhre“ mit Boss „Der Kern“ im Mare ([`mond-dungeon.md`](mond-dungeon.md), freigegeben, Teil 12b); Idee für später: verlassene Landestelle |
| Rolle im Fortschritt | erstes Ziel nach dem ersten Flug ins All; braucht Raumanzug (Teil 11); liefert Titan und Eis für die Reise zum Mars |
