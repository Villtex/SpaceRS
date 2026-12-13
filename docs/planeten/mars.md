# Steckbrief: Mars

Status: **freigegeben** (Nutzer, 05.12.2026, Teil 13; Entscheidungen unten). Gelände auf Wunsch des Nutzers nach
Recherche zum echten Mars ausgearbeitet (05.12.2026). Kreaturen: Entwurf [`mars-kreaturen.md`](mars-kreaturen.md), freigegeben 05.12.2026 (Teil 13c).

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

Nachgebaut nach der Recherche vom 05.12.2026 (Quellen unten). Höhen sind gestaucht: echte Kilometer werden zu
Blöcken so, dass der höchste Vulkan die Bauhöhe erreicht. Gelände als Höhenfeld in Java (`world/MarsTerrain`, rein
rechnerisch, mit JUnit), dazu Vanilla-Höhlen. Nord = −z, wie auf der Erde.

- **Zweiteilung (Dichotomie):** Der Norden ist glattes Tiefland (echt 3–6 km tiefer), der Süden altes, dicht
  verkratertes Hochland. Im Spiel: **Tiefland** (z < 0, um y 62, sehr flach, wenige verwitterte Krater, kleine
  Windrippen) und **Hochland** (z > 0, y 90–130, rau, viele Krater). Die Grenze schlängelt sich um z ≈ 0.
- **Tafelberge an der Grenze** (echt: „fretted terrain“, Chaos-Gelände): In einem Streifen von ≈ 600 Blöcken bricht
  das Hochland in flache Tafelberge mit Steilwänden auf, dazwischen Tiefland-Täler.
- **Krater:** Hochland dicht, Tiefland spärlich. Verwittert (flacher als auf dem Mond: Tiefe ≈ 1/10 des Durchmessers,
  Böden aufgefüllt), große Krater mit Zentralberg, viele mit **Wallauswurf** (echt: „rampart craters“, fließender
  Auswurf mit flachem Lappenrand außerhalb des Walls).
- **Schluchten** (echt: Valles Marineris, Grabenbruch, bis 7–8 km tief): wenige sehr lange Gräben in Ost-West-Richtung
  (je Zelle 9.000 × 9.000 höchstens einer), 2.000–5.000 Blöcke lang, 150–400 breit, bis 80 Blöcke tief.
  **Stufenwände** aus wechselnden Gesteinsschichten (Marsgestein, Marston), Rutschungsfächer am Wandfuß, am Boden
  Schichtberge (echt: Mt. Sharp, geschichtete Ablagerungen), Dünen aus dunklem Sand.
- **Schildvulkane** (echt: Olympus Mons, 22 km hoch, 600 km breit, Flanken nur ≈ 5 % steil, außen bis 8 km hohe
  Steilwand, Gipfel aus mehreren ineinandergreifenden Calderen, bis 3 km tief): je Zelle 10.000 × 10.000 einer, der
  erste nahe am Nullpunkt und der größte (Gipfel ≈ y 300, Radius ≈ 2.800). Flach ansteigende Flanken mit
  Lavarinnen, **Steilwand am Fuß** (≈ 40 Blöcke), **Gipfel mit 2–4 Calderen** (bis 30 Blöcke tief, steile Wände).
  Auf den Flanken **Grubenketten** (echt: Arsia Mons, eingestürzte Lavaröhren, „Skylights“): Reihen runder,
  tiefer Schächte. Die Röhren darunter und ihre Bewohner kommen mit den Kreaturen (Teil 13c).
- **Dünenfelder** (echt: dunkler Basaltsand, Barchane und Querdünen, oft in Kraterböden und als Gürtel um die
  Nordkappe, „Olympia Undae“): Felder aus **dunklem Basaltsand** mit Querdünen bis ≈ 8 Blöcke hoch; ein breiter
  Dünengürtel vor der Nordkappe.
- **Mittlere Breiten** (|z| 10.000–15.000; echt: Eis unter dem Boden, „scalloped terrain“): flache, muschelförmige
  Senken durch verdampftes Bodeneis; darunter Wassereis (y 40–65).
- **Nordkappe** (z < −15.000; echt: Wassereis-Kuppel ≈ 1.000 km, Schichten aus Eis und Staub, spiralförmige Tröge):
  Kuppel aus **Polareis** bis ≈ 40 Blöcke über dem Tiefland, durchzogen von gebogenen, einseitig steilen Trögen, in
  deren Wänden helle Eis- und dunkle Staubschichten wechseln.
- **Südkappe** (z > 15.000; echt: dünne Trockeneis-Decke mit „Schweizer-Käse“-Gruben über Wassereis): auf dem
  Hochland eine Decke aus **Trockeneis** (≈ 4 Blöcke) mit runden, flachen Gruben, darunter Polareis.
- **Farben und Schichten:** Oben 1–3 Blöcke **Marssand** (rostroter Staub, fällt wie Sand), darunter
  **Marsgestein** (Basalt, rotbraun); in Schluchtwänden und Kraterböden Lagen aus **Marston** (heller, geschichtet).
  Höhlen: wenige, flache Vanilla-Höhlen. Kein flüssiges Wasser, keine Pflanzen.
- Neue Blöcke: Marssand, Basaltsand (dunkel, fällt), Marsgestein (mit Bruchstein und Ziegeln), Marston,
  Polareis, Trockeneis, Hämatit-Erz, Olivin-Erz, Perchlorat-Sand (Texturen `spacers-style`).
- **Chaos-Gelände und Abflusskanäle** (echt: Chaos östlich der Valles Marineris, Ares/Simud/Kasei Valles): Die meisten
  Gräben enden im Osten in einem abgesenkten Oval aus zerbrochenen Blöcken; von dort läuft ein flacher, breiter Kanal
  5.000–8.000 Blöcke nach Norden ins Tiefland, mit tropfenförmigen **Stromlinien-Inseln** (stumpf flussauf).
- **Windrücken** (echt: Yardangs der Medusae Fossae): in Feldern nahe dem Äquator eine weiche, helle, geschichtete
  Ablagerung (Marston mit Gesteinsbändern), vom Ostwind in lange Rücken geschliffen – stumpf im Osten, spitz im Westen.
- **Schuttfächer** (echt: „lobate debris aprons“ mit „brain terrain“): in mittleren Breiten einzelne Tafelberge, um die
  ein gelappter Fächer aus Bruchstein über Polareis liegt, mit welligen Rippen.
- **Chasma Boreale** (echt: 500 km lang, 2 km tief): eine gebogene Schlucht vom Rand der Nordkappe fast bis zum Pol,
  durch die geschichtete Eiskuppel bis auf den Grund, mit Dünen am Boden.
- **Hellas-Becken** (echt: 2.300 km breit, 7 km tief, tiefster Ort des Mars; Nachtrag 17l, Nutzer 13.12.2026): ein
  einziges Einschlagbecken im Hochland, Mitte ≈ (x −20.000, z +7.000), Radius ≈ 2.500. Flacher Boden auf y ≈ 35 mit
  Dünen aus Basaltsand und wenigen Kratern, innen sanft abfallende Hänge, Rand aus zerklüfteten Bergen bis y ≈ 140.
- **Gullies** (echt: Rinnen an polwärtigen Kraterwänden in mittleren Breiten; Nachtrag 17l): ab |z| > 6.000 an der
  polwärtigen Innenwand großer Krater (Radius ≥ 30) schmale Rinnen, 2–3 Blöcke breit, 1–2 tief, vom Wall bis zum
  Boden, unten ein kleiner Schuttfächer.
- **Barchane** (echt: Sicheldünen, wo wenig Sand liegt; Nachtrag 17l): einzelne Sicheldünen aus Basaltsand, 15–40
  Blöcke breit, bis 6 hoch, Hörner mit dem Ostwind nach Westen; in den Böden großer Krater und am Rand der Dünenfelder.
Quellen: [Valles Marineris (THEMIS/ASU)](https://themis.asu.edu/vallesspecial),
[Ius/Tithonium Chasma (JPL)](https://www.jpl.nasa.gov/images/pia22280-investigating-mars-ius-chasma/),
[Olympus Mons](https://en.wikipedia.org/wiki/Olympus_Mons), [Olympus Rupes (THEMIS)](https://themis.asu.edu/zoom-20260409a),
[Dichotomie](https://en.wikipedia.org/wiki/Martian_dichotomy),
[Nordkappe (ESA)](https://esa.int/Science_Exploration/Space_Science/Mars_Express/Swirling_spirals_at_the_north_pole_of_Mars),
[Pole, Schweizer Käse (JPL)](https://www.jpl.nasa.gov/news/the-difference-between-the-martian-poles-its-the-cheese/),
[Rampart-Krater](https://en.wikipedia.org/wiki/Rampart_crater), [Dünen (ASU)](https://marsed.asu.edu/mep/dunes),
[Chaos-Gelände (ESA)](https://www.esa.int/Science_Exploration/Space_Science/A_chaos_found_only_on_Mars),
[Scalloped terrain](https://en.wikipedia.org/wiki/Scalloped_topography),
[Grubenketten Arsia Mons (JPL)](https://www.jpl.nasa.gov/images/pia24149-pit-craters-and-giant-volcanoes/),
[Gale-Krater (JPL)](https://www.jpl.nasa.gov/images/pia19674-gale-craters-surface-materials).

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
| Kreaturen | mehrere Höhlenarten (Entscheidung C), eigener Entwurf in Teil 13c |
| Bauwerke | Idee für später, eigener Entwurf wie das Monddungeon: z. B. verschütteter Außenposten in einer Schlucht |
| Rolle im Fortschritt | zweites Ziel nach dem Mond (M6); braucht Titan-Stufe (Mondflug + Rückflug ohne Tanken ist knapp – Wasser zum Tanken gibt es an den Polen und unter dem Sand); Perchlorat macht längere Ausflüge ohne Strom möglich; Olivin + Titan → nächste Stufe (stärkeres Triebwerk für die äußeren Planeten), Rezepte erst mit dem nächsten Planeten |

## Entschieden (Nutzer, 05.12.2026)

1. **Atmosphäre:** Dichte 0,02.
2. **Kreaturen:** (C) eigenes Höhlenleben mit mehreren Arten – eigener Entwurf `mars-kreaturen.md` (Teil 13c), vorher
   freigeben.
3. **Staubsturm:** Sicht, Strom und Seitenwind für Schiffe.
4. **Vulkan:** bis an die Bauhöhe.
5. **Olivin:** jetzt nur abbaubar, Rezepte mit dem nächsten Planeten.
