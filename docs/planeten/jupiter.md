# Steckbrief: Jupiter

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als Tauchziel **freigegeben 16.12.2026**
(Entscheidungen unten: Tauchziel ohne Boden, echte Schwerkraft 2,4 g, Strahlung und Roter Fleck in eigenen Teilen,
Floater später als begehbare Kreatur, erst Jupiter, dann die Monde).

Jupiter hat keinen Boden. Man landet nie, man **taucht** mit dem Schiff in die Wolken und schöpft Wasserstoff. Oben ist
die Luft dünn und eisig, darunter liegen bunte Wolkenschichten mit Blitzen und Hagel, ganz unten zerdrückt der Druck
jede Hülle. Starke Winde in Bändern treiben das Schiff seitlich ab, und die fast zweieinhalbfache Schwerkraft zieht es
nach unten: Wer zu tief taucht oder zu schwach motorisiert ist, kommt nicht mehr heraus. Jupiter ist damit die
**Tankstelle des äußeren Systems** und unterscheidet sich klar von der Venus (Boden, Ballonstation, Wolkenquallen).

## Werte

| | |
|---|---|
| Dimension | `spacers:jupiter`, leer (nur Luft); Höhe und Schichten siehe unten |
| Schwerkraft | **23,1 m/s²** für Schiffe (echt am Äquator; im Mittel 25,9); Lebewesen `gravity` × 2,4, Sprung ≈ 0,5 Blöcke (Entscheidung 2A; nachmessen, ob ein sinnvolles Schiff herauskommt, sonst 1,6 g) |
| Atmosphäre | Wasserstoff und Helium, nicht atembar. Dichte **wächst mit der Tiefe**: an der Wolkenobergrenze nur ≈ 0,15 der Erde (echt 0,16 kg/m³ bei 1 bar), unten über 3 (wie die Venus). Oben fliegt ein Schiff leicht, unten zäh |
| Temperatur | oben **−110 °C** (echt −108 °C bei 1 bar), in den tiefen Wolken um 0 °C, an der Druckgrenze **heiß** (die Galileo-Sonde maß bei 22 bar über 150 °C). Wirkung über das bestehende Temperatur-System |
| Tag und Nacht | kurzer Tag (echt 9 h 55 min, der schnellste im Sonnensystem): halber Overworld-Tag (10 min) |
| Himmel | oben schwarz mit Sternen, Sonne klein, die Monde groß; in den Wolken Nebel in der Farbe der Schicht und des Bandes |
| Sonnenstrom | ein Viertel (echt 1/27; Tellur-Solarpanel gleicht teilweise aus) |
| Weltraumgrenze | y = 1.000 → Systemraum (wie Erde und Venus) |
| Anflug | Übergang beim Einfliegen in die Atmosphärenkugel (Radius 3.400 = Körper + 400); Wiedereintritt nach der dünnen oberen Luft eher schwach |
| Umfang | 150.000 Blöcke (Radius 3.000, Verhältnis wie bei der Venus): x −75.000…75.000 ↔ Länge, z −37.500…37.500 ↔ Breite |
| Im Systemraum | wie freigegeben: Abstand 110.000 zur Sonne, Radius 3.000, Umlauf 39 h, Startwinkel 45°, Farbe `#C9A57B` |

## Schichten (von oben nach unten)

Echt erwartet man drei Wolkendecks: Ammoniakeis, Ammoniumhydrogensulfid, Wasser. Die Galileo-Sonde fand an ihrer
Eintrittsstelle (einem trockenen „Hot Spot“) nur eine dünne mittlere Wolke und keine Wasserwolke; anderswo gibt es sie.
Im Spiel gibt es alle drei, Höhen gestaucht:

- **y 1.000–700, Dunst:** klar, eisig, dünne Luft; hier ist das Schiff leicht und der Gasschöpfer schwach.
- **y 700–500, Ammoniakwolken:** weißer bzw. in den Gürteln ockerfarbener Nebel, Sicht ≈ 32 Blöcke.
- **y 500–250, braune Wolken:** rotbrauner Nebel, Sicht ≈ 24 Blöcke.
- **y 250–80, Wasserwolken:** dunkelgrau, **Blitze** (treffen auch Schiffe) und **Hagel** aus Ammoniak-Wasser-Matsch
  (echt „Mushballs“), der ungeschützte Außenblöcke beschädigt. Hier schöpft der Gasschöpfer am meisten.
- **unter y 80, Druckgrenze:** glühender, dunkelroter Nebel; das Schiff verliert je Tick Außenblöcke, Lebewesen
  sterben. Unter y −64 ist alles verloren.

## Windbänder

Breite (z) teilt Jupiter in abwechselnd **helle Zonen** und **dunkle Gürtel**. Jedes Band hat einen festen Wind nach
Osten oder Westen, der Schiffe, Gegenstände und Kreaturen seitlich schiebt; am Rand zweier Bänder wird es böig. Am
Äquator weht der stärkste Strom (echt um 100 m/s an den Wolken, darüber ein Jet mit ≈ 140 m/s). Der Wind ist im Dunst
schwach und in den Wolken am stärksten. Die Bänder färben den Nebel und sind im Systemraum auf der Kugel zu sehen.

## Rohstoffe

- **Gasschöpfer** (neuer Schiffsblock): sammelt nur, solange das Schiff durch die Atmosphäre fliegt, und füllt die Tanks
  mit **Wasserstoff** (Treibstoff der Titan- und Hochleistungstriebwerke). Je tiefer, desto mehr.
- **Helium-3:** der Gasschöpfer fängt nebenbei kleine Mengen, in den Wasserwolken mehr. Erste ergiebige Quelle (auf dem
  Mond gibt es nur Proben); Verwendung in Maschinen wie in `docs/TODO.md` (17a) vorgesehen.
- **Ammoniak** aus den oberen Wolken (Hagelkörner auffangen): Vorschlag Dünger wie Knochenmehl.

## Gefahren

Schwerkraft (zu tief = kein Rückweg), Druckgrenze, Blitze, Hagel, Kälte oben und Hitze unten, Wind, keine Landestelle:
wer aus dem Schiff fällt, stirbt.

## Später (eigene Teile, nicht im ersten Ausbau)

- **Großer Roter Fleck** (echt ≈ 16.000 km breit und schrumpfend, Wind am Rand ≈ 100 m/s, innen fast still): einmal,
  ein Wirbel, der Schiffe im Kreis trägt und nach außen drückt; in der ruhigen Mitte etwas Besonderes (Entscheidung 4).
- **Polare Zyklone:** am Nordpol acht Wirbel im Achteck um einen mittleren, am Südpol fünf im Fünfeck (Juno), dazu
  Polarlicht.
- **Strahlungsgürtel** (echt 20.000-mal stärker als die irdischen Van-Allen-Gürtel; auf Europa wäre ein Mensch in
  Stunden tödlich verstrahlt): neue Gefahr beim Anflug und auf Io und Europa (Entscheidung 3).
- **Kreaturen** nach der Gedankenspielerei von Sagan und Salpeter (1976): Sinker (winzig, sinken langsam), Floater
  (riesige Gasblasen), Hunter (jagen die Floater), Scavenger (unten, wo es heiß ist). Entwurf über `spacers-creatures`.
- **Bauwerke:** versunkene Sonde an der Druckgrenze, verlassene Gasraffinerie im Roten Fleck, treibende Kometenbrocken.

| | |
|---|---|
| Rolle im Fortschritt | **sechstes Ziel**, nach der Venus. Der Anflug und vor allem der Aufstieg brauchen das Hochleistungstriebwerk. Bringt Wasserstoff ohne Strom (Tankstelle für die Monde und die äußeren Planeten) und Helium-3 |

## Entscheidungen (getroffen 16.12.2026)

Gewählt: 1B, 2A, 3A, 4A, 5A, 6A (Nutzer: Empfehlungen übernommen).

2. **Schwerkraft:** (A, empfohlen) **echt, 2,4 g**: nur leichte Schiffe mit Hochleistungstriebwerken kommen aus den
   Wolken wieder heraus; im Spiel nachmessen, ob das mit einem sinnvollen Schiff klappt, sonst B. (B) abgeschwächt
   1,6 g.
3. **Strahlung** (Nutzer 18.12.2026: **komplett gestrichen**, kein Strahlungsgürtel, auch nicht auf den Monden): (A, empfohlen) später, als eigener Teil zusammen mit den Monden (Io, Europa). (B) gleich beim
   Jupiter. (C) gar nicht.
4. **Großer Roter Fleck:** (A, empfohlen) eigener zweiter Teil nach dem Kern (Schichten, Wind, Gasschöpfer). (B) gleich
   mit. (C) nur als Farbe auf der Kugel.
5. **Floater:** (A, empfohlen) später als friedliche Riesen-Kreatur, auf der man stehen kann (einziger „Boden“).
   (B) nur Kulisse. (C) weglassen.
6. **Reihenfolge:** (A, empfohlen) erst Jupiter (Kern), dann Kallisto (wenig Strahlung, ruhiger Stützpunkt), Ganymed,
   Europa, Io. (B) erst die Monde, Jupiter danach.

Quellen: [Jupiter Fact Sheet (NASA)](https://nssdc.gsfc.nasa.gov/planetary/factsheet/jupiterfact.html),
[Facts about Jupiter (ESA)](https://www.esa.int/Science_Exploration/Space_Science/Juice/Facts_about_Jupiter),
[Galileo-Sonde (JPL)](https://www.jpl.nasa.gov/news/galileo-probe-suggests-planetary-science-reappraisal/),
[Galileo-Sonde, Kurzfassung](https://astro.sci.muni.cz/pub/galileo/first_science_summary.html),
[Polare Zyklone (Science News)](https://www.sciencenews.org/article/jupiter-polar-cyclones-planet),
[Mushballs und Blitze (Live Science)](https://www.livescience.com/agu-jupiter-cyclones.html),
[Großer Roter Fleck (NASA)](https://science.nasa.gov/missions/juno/jupiters-great-red-spot-getting-taller-as-it-shrinks/),
[Äquator-Jet (ESA/Webb)](https://esa.int/Science_Exploration/Space_Science/Webb/Webb_pinpoints_a_high-speed_jet_stream_on_Jupiter),
[Strahlungsgürtel (ESA)](https://www.esa.int/articles/jupiter-s-radiation-belts-and-how-to-survive-them),
[Sagan und Salpeter 1976 (NASA NTRS)](https://ntrs.nasa.gov/citations/19770038871).
