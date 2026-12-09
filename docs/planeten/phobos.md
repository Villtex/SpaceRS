# Steckbrief: Phobos

Status: **Entwurf zur Freigabe** (09.12.2026, Teil 13d). Bisher freigegeben nur als sichtbarer Körper (Nutzer,
04.12.2026, Teil 9). Offene Entscheidungen unten.

Phobos ist der innere Marsmond und der dritte landbare Körper: ein dunkler, zerfurchter Felsbrocken fast ohne
Schwerkraft, über dem der Mars riesig am Himmel hängt. Er ist klein genug, um ihn in einer Viertelstunde zu Fuß zu
umrunden. Er liefert Kohlenstoff, und hier werden Olivin und Magmakern vom Mars zur nächsten Stufe verarbeitet
(Triebwerk für die äußeren Planeten). Deimos ([`deimos.md`](deimos.md)) teilt Blöcke, Regeln und Code mit Phobos.

Echte Werte zum Vergleich: 27 × 22 × 18 km, Schwerkraft 0,0057 m/s² (1/1.700 g), Fluchtgeschwindigkeit 11 m/s,
Umlauf 7,7 h, gebunden (zeigt dem Mars immer dieselbe Seite), Krater Stickney 9 km (ein Drittel des Mondes), lange
parallele Rillen, sehr dunkle Oberfläche (Rückstrahlung 7 %), Mars am Himmel ≈ 42° breit, Temperatur −4 bis −112 °C.

| | |
|---|---|
| Dimension | `spacers:phobos`, Höhe −64…320 wie die anderen Körper (jede Werft-Höhe passt) |
| Schwerkraft | 0,05 m/s² für Schiffe (≈ 10× echt, damit ein abgestelltes Schiff in einigen Sekunden aufsetzt statt minutenlang zu schweben); Lebewesen siehe Entscheidung 1 |
| Atmosphäre | keine: kein Luftwiderstand, nicht atembar, kein Wetter, keine Wolken |
| Temperatur | Tag −4 °C, Nacht −112 °C (Anzug wegen Vakuum ohnehin nötig) |
| Tag und Nacht | wie die Overworld (20 Minuten; echter Tag 7,7 h lohnt nicht) |
| Himmel | schwarz, Sterne auch am Tag, Sonne 0,7× (wie auf dem Mars). **Mars steht fest** (gebunden) als große Scheibe ≈ 40° breit, mit Tag- und Nachtseite: im Zenit bei x = 0, z = 0, zum Rand der Marsseite hin tiefer, auf der Rückseite (|x| > 1.000) unter dem Horizont. Deimos als kleiner Punkt, bewegt nach seinem Umlauf |
| Weltraumgrenze | y = 400 → Systemraum (kleiner Körper, kurzer Start; Mond 600) |
| Anflug | Übergang beim Einfliegen in eine Kugel 30 Blöcke über der Oberfläche (Radius 110); kein Plasma, Abblende in Schwarz wie beim Mond; Ankunft 30 Blöcke unter der Weltraumgrenze über der angeflogenen Stelle |
| Umfang | 4.000 Blöcke (Verhältnis der Kugeln 80 : 2.000 zur Erde): x −2.000…2.000 ↔ Länge, z −1.000…1.000 ↔ Breite; Weltgrenze 4.000 × 4.000, über ±1.000 in z Polgebiet (wie beim Mond) |
| Im Systemraum | unverändert: kreist um Mars im Abstand 3.000, Kugel mit Radius 80, Umlauf 0,9 h, Farbe `#7A6E64` |

## Gelände

Maßstab ≈ 17 m je Block. Höhenfeld in Java wie beim Mars (`world/MarsTerrain` als Vorbild, JUnit), Krater mit der
vorhandenen Kraterfunktion (`spacers:craters`).

- **Kartoffelform:** große, weiche Wellen über den ganzen Körper, Oberfläche y 30–110 (der echte Phobos ist
  unregelmäßig; auf einer flachen Welt wird daraus ein hügeliges Auf und Ab mit Hängen bis 30°).
- **Stickney:** ein Riesenkrater ≈ 400 Blöcke breit, 40 Blöcke tief, hoher Wall, an der Marsseite (um x = −700,
  z = 0); im Krater ein kleinerer Krater (Limtoc, 60 Blöcke). Erdrutsche an den Innenwänden: hellere Streifen.
- **Rillen:** Scharen langer, paralleler Furchen, 4–12 Blöcke breit, 1–4 tief, 200–1.000 lang, in mehreren
  Richtungen, die sich kreuzen; teils als Kette kleiner Gruben. Das Kennzeichen von Phobos.
- **Krater** überall, meist klein (5–40 Blöcke), mit weichem Rand (Staub).
- **Felsbrocken:** verstreute Blöcke aus Phobosgestein auf dem Staub, häufiger um Stickney (Auswurf).
- **Zwei Staubfarben** (wie die echten „roten“ und „blauen“ Gebiete): dunkler, rötlich-grauer Phobos-Staub überall,
  bläulich-grauer frischer Staub um Stickney.
- Schichten: oben 3–6 Blöcke Phobos-Staub, darunter **Phobosgestein** (dunkel, porös), darin Adern aus
  **Kohlechondrit**, unten Grundgestein. Keine Höhlen, kein Wasser, kein Eis.
- Neue Blöcke: Phobos-Staub (zwei Farben), Phobosgestein, Kohlechondrit-Erz (Texturen `spacers-style`).

## Regeln der Dimension

- Wasser verdampft beim Ausgießen (wie auf dem Mond), Lava fließt.
- Betten gehen, kein Spawnen von Vanilla-Kreaturen.
- Items, Pfeile und fallende Blöcke behalten Vanilla-Schwerkraft (kein Attribut), wie auf dem Mond.

| | |
|---|---|
| Rohstoffe | **Kohlechondrit** im Phobosgestein (Spitzhacke) → Kohlenstoff; sonst nur Bausteine. Wasser gibt es keins: wer tanken will, bringt Wasser vom Mars mit |
| Gefahren | Vakuum, Kälte bei Nacht, langes Fallen in Stickney (bei wenig Schwerkraft harmlos, aber man kommt schwer wieder heraus), Rückseite ohne Marslicht in der Nacht stockdunkel |
| Kreaturen | Entscheidung 3 |
| Bauwerke | Entscheidung 4 |
| Rolle im Fortschritt | drittes Ziel, nach dem Mars; mit der Titan-Stufe gut erreichbar (fast keine Schwerkraft: Start kostet kaum Treibstoff). Liefert Kohlenstoff und ist der Ort, an dem die Mars-Rohstoffe zur nächsten Stufe werden (Entscheidung 2) |

## Zu entscheiden

1. **Schwerkraft für Lebewesen** (Sprung jeweils gedämpft wie auf dem Mond, Fallschaden im gleichen Verhältnis kleiner;
   gerechnet mit Vanillas Luftwiderstand):
   - **A – fast schwerelos (1/50 g):** Sprung 3 Blöcke, 6,5 s in der Luft; Fallen höchstens 1,6 Blöcke/s (30 Blöcke
     tief: 22 s). Sehr „Phobos“, aber Gruben und Hänge werden zäh.
   - **B – sehr leicht (1/20 g, Vorschlag):** Sprung 2,5 Blöcke, 3,7 s in der Luft; Fallen höchstens 3,9 Blöcke/s
     (30 Blöcke: 10 s). Deutlich leichter als der Mond, bleibt spielbar.
   - **C – wie der Mond (1/6 g):** Sprung 2 Blöcke, 1,8 s; Fallen bis 13 Blöcke/s. Kaum Unterschied zum Mond.
2. **Neue Stufe** (Vorschlag; Werte zur Balance in 15b):
   - Kohlechondrit → **Kohlenstoff** (Ofen); Kohlenstoff + Titan → **Kohlefaser**.
   - **Kohlefaser-Rumpfplatte** (Baublock mit einem Viertel der Masse von Metall) und **Kohlefaser-Tank** (wie der
     Titan-Tank, halbe Masse): leichtere Schiffe brauchen weniger Treibstoff.
   - Olivin → **Forsterit-Keramik** (Ofen; Forsterit ist echt feuerfest).
   - Keramik + Titan + Kohlefaser + **Magmakern** → **Hochleistungstriebwerk** (etwa 1.200 kN, Wasserstoff, weniger
     Verbrauch je Schub als das Titan-Triebwerk): das Triebwerk für die äußeren Planeten. Ein Magmakern je
     Triebwerk, also ein Sieg über den Koloss je Triebwerk.
   - Alternative: nur Kohlenstoff/Kohlefaser jetzt, Hochleistungstriebwerk erst mit dem ersten äußeren Körper.
3. **Kreaturen:** keine (Vorschlag: Phobos ist eine stille Steinwelt wie die Mondoberfläche, die Mars-Höhlen haben
   gerade fünf Arten bekommen) oder eine Art mit eigenem Entwurf (`spacers-creatures`).
4. **Bauwerke:** Vorschlag **Monolith** (einzelner heller Felsblock, ≈ 12 Blöcke hoch, einmal in der Welt, nahe
   Stickney – den gibt es echt) und **Sondenwrack** (selten, zerschellte Raumsonde aus Metallblöcken mit
   Solarflügeln, eine Kiste mit Bauteilen und Kohlefaser). Oder nur den Monolithen, oder keine.
