# Steckbrief: Triton

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
27.12.2026** (Entscheidungen unten: 1A, 2B, 3A, 4A, 5A). Gelände (13zz11), Geysire (13zz12) und Sprungkristalle (13zz13) sind gebaut (27.12.2026).

Triton ist der **Mond, der keine Wärme verträgt**, und das letzte Ziel. Sein Boden ist gefrorene Luft: rosa-weißes
**Stickstoffeis**, an vielen Stellen klar wie Glas. Schon vier Grad mehr lassen es mit Wucht verdampfen. Darum stehen über der
Südkappe **schwarze Geysire**, kerzengerade Säulen, die alle in derselben Höhe im rechten Winkel abknicken. Dahinter
hängt groß und blau der Neptun.

Damit er keine zweite Europa wird: Den Ozean unter dem Eis gibt es vermutlich, aber er liegt unerreichbar tief. Hier
geht es nicht hinunter, sondern **hinauf**. Und auf allen anderen Welten schützt man sich vor der Umgebung; auf Triton
muss man die Umgebung vor sich schützen.

## Was die Forschung dazu sagt

- Triton kreist **rückwärts** um Neptun, als einziger großer Mond des Sonnensystems. Er ist wahrscheinlich ein
  eingefangener Zwergplanet, ein Verwandter des Pluto.
- Voyager 2 sah 1989 **vier aktive Geysire**, 8 km hoch, mit Fahnen von 100 bis 150 km. Ein Ausbruch dauert vermutlich bis
  zu einem Jahr.
- Wahrscheinlichste Ursache: Sonnenlicht dringt durch **klares Eis**, wärmt den dunklen Grund darunter, und das Gas
  sprengt die Decke. Sicher ist das nicht; es könnte auch Wärme von unten sein.
- Die Oberfläche ist jung und sehr flach, kaum ein Hügel ist höher als 1 km. Gesehen hat Voyager nur **40 % des
  Mondes**. Wie der Rest aussieht, weiß niemand.

## Werte

| | |
|---|---|
| Dimension | `spacers:triton`, Höhe −64…320; Ebenen um y 80 |
| Schwerkraft | **0,78 m/s²** für Schiffe (echt, 0,08 g), die kleinste aller großen Monde im Spiel; Sprung 2,5 Blöcke wie auf Phobos |
| Atmosphäre | ein Hauch Stickstoff (echt 1/70.000 der Erde), nicht atembar; kein Wiedereintritt, kein Luftwiderstand |
| Temperatur | **−235 °C**, Tag wie Nacht. Der Raumanzug hält dafür **bis −250 °C** (vorher −200 °C); ohne Anzug erfriert man |
| Tag und Nacht | 60 Minuten wie bei den anderen großen Monden (echt 5,9 Tage). Die Sonne geht **im Westen auf**, weil Triton rückwärts läuft |
| Himmel | schwarz, Sterne auch am Tag, am Horizont ein dünner bläulicher Dunststreif. **Neptun** steht fest, ≈ 27° breit (echt 8°), mit Ringen und Dunklem Fleck. Die Sonne ist nur ein sehr heller Stern (0,2×) |
| Sonnenstrom | ein Zweiunddreißigstel wie auf Neptun |
| Weltraumgrenze / Anflug | y = 600; Übergang in der Kugel (Radius 460) |
| Umfang | 18.500 Blöcke: x −9.250…9.250, z −4.625…4.625; Weltgrenze 18.500 × 18.500 |
| Im Systemraum | wie freigegeben: Abstand 9.000 zu Neptun (bis 25.12.2026: 5.000, dort liegt jetzt der Ring), Radius 400, Umlauf 5,9 h **rückwärts** (Nutzer, 25.12.2026), Startwinkel 0°, Farbe `#C9BFB8`. Neu: eine richtige Karte auf der Kugel statt des Platzhalters |

## Gelände

Eigenes Höhenfeld in Java (`world/TritonTerrain`, JUnit), Maßstab ≈ 2,2 Blöcke je km, Höhen überhöht. Die großen Formen
liegen wie in echt und sind in jeder Welt gleich. Nur eine Handvoll Krater
(Mazomba, Ø 60, und neun kleinere an ihren echten Orten), keine Höhlen. Aus jeder Mulde kommt man mit Sprüngen wieder heraus.

- **Südkappe** (Uhlanga Regio, südlich von ≈ 25° S): rosa-weißes Stickstoffeis in sanften Wellen, dazwischen **Fenster aus
  klarem Eis**, unter denen man den dunklen Grund sieht. Darauf über hundert **schwarze Fächer** alter Ausbrüche, bis 220
  lang. Alle zeigen nach Nordosten; an ihrer Spitze liegt immer ein Schlot.
- **Die Geysire Mahilani** (50,5° S, 0,5° W; x −26, z 2.595) und **Hili** (57° S, 35° O; x 1.799, z 2.929), dazu zwei
  namenlose (x −1.580, z 2.240 und x 3.420, z 2.620) und acht Felder mit je fünf kleinen Geysiren.
- **Melonenland** (Bubembe Regio, Westhälfte): graues, schmutziges Wassereis, geformt wie die Schale einer Netzmelone:
  ovale **Kessel**, 65–85 breit und ≈ 20 tief, dicht an dicht in Reihen. Das gibt es auf keinem anderen Mond.
  Quer darüber laufen lange Doppelgrate; **Slidr und Tano Sulci** kreuzen sich zu einem großen X (x ≈ −510, z ≈ −1.210).
- **Cipango Planum** (Nordosten): glatte, helle Ebene aus erstarrter **Eislava**. In der Mitte der Eisvulkan
  **Leviathan Patera** (17° N, 28,5° O; Ø ≈ 175, 25 tief), von dem Ketten runder Gruben ausgehen, eine alle 45 Blöcke.
- **Ruach und Tuonela Planitia** (x ≈ 1.230, z ≈ −1.440, Ø ≈ 380; x ≈ 745, z ≈ −1.750, 870 × 330): zugefrorene
  Lavaseen mit Stufen am Ufer, die flachsten Orte des Mondes und die besten Landeplätze.
- **Yenisey Fossa** (x ≈ 2.890, z ≈ −150): ein schnurgerader Graben, 1.740 lang, 10 breit, 15 tief.
- **Zin** (24,5° S, 68° O; x ≈ 3.490, z ≈ 1.260) und **Akupara** (27,5° S, 63° O) am Ostrand der Kappe, dazu Viviane, Doro, Namazu,
  Kikimora und Rem: dunkle Flecken, ≈ 220 groß, jeder mit einem leuchtend weißen Hof.
- **Die ungesehene Seite:** Kein Bild der Welt zeigt sie. Hier ist alles erfunden, nach dem Vorbild des Pluto, Tritons Verwandtem:
  auf der Rückseite **Eisklingen**, bis 46 Blöcke hohe, schmale Grate Seite an Seite mit Lücken zum Durchschlüpfen, auf der
  **Nordkappe** Vielecke aus Stickstoffeis mit dunklen Nähten.
- Neue Blöcke: Stickstoffeis, klares Stickstoffeis (durchsichtig, glatt), Triton-Wassereis, erstarrte Eislava, Tholinstaub
  (schwarzbraun).

## Wärme und Geysire

- **Wärme frisst den Boden:** Fackeln, Lampen, laufende Öfen und Generatoren, Lava und **Triebwerksflammen** lassen
  Stickstoffeis neben sich verdampfen (wie Minecrafts Eis bei Licht). Wassereis und Eislava halten. Wer auf der Kappe
  baut, braucht ein Fundament; wer dort mit Flamme landet, sinkt ein.
- **Naturgeysire** laufen nur, solange die Sonne scheint. Die Säule steigt bis y ≈ 290, knickt ab und zieht als Fahne 330
  Blöcke nach **Westen** (oben weht es anders als unten, das ist echt). Man sieht sie auch weit jenseits der Sichtweite (bis
  3.200 Blöcke). Die kleinen Geysire blasen abwechselnd 45 Sekunden lang, 55 Blöcke hoch.
- **Mitfahren:** Wer in die Säule springt, fliegt mit hinauf, treibt in der Fahne nach Westen und sinkt an ihrem Ende im
  Staubvorhang sanft zu Boden, zusammen knapp anderthalb Minuten. Auch Schiffe werden mitgenommen. Wer oben herausfällt, stürzt über 200 Blöcke: bei dieser Schwerkraft knapp zu überleben (≈ 13 von 20
  Lebenspunkten).
- **Selbst gemacht:** Wärme unter einer geschlossenen Decke aus klarem Eis staut Gas. Nach ein paar Sekunden bricht die
  Decke, und ein kleiner Geysir trägt einen 60 Blöcke hoch. Er bläst eine Minute lang. Das passiert auch unter einem Schiff:
  Seine Flamme kann ein Fenster aus klarem Eis sprengen.

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | **Sprungkristalle** aus erloschenen Geysirschloten → Rezepte für Sprungkristall und **Sprungantrieb** (mit Mondkern); Wasser aus Wassereis |
| Gefahren | Kälte ohne Anzug, Boden, der unter Wärme verdampft, Geysire, Stürze, glattes Eis |
| Kreaturen | vier Arten nach echten **Wassergeistern** und als Boss **Triton**, Neptuns Sohn (eigener Entwurf zur Auswahl) |
| Bauwerke | **Winterlager** mit Blick auf Mahilani, in dem die Sechs im Kälteschlaf liegen (eigener Entwurf zur Auswahl) |
| Rolle im Fortschritt | **sechzehntes und letztes Ziel**, nach dem Neptun (Nutzer, 25.12.2026): Hier endet die Geschichte der Sechs |

Keine Strahlung (Nutzer 18.12.2026). Feuer erlischt, Wasser wird beim Ausgießen sofort zu Eis, Betten wie auf dem Mond.

## Entscheidungen (Nutzer, 27.12.2026)

Gewählt: **Wärme verdampft den Boden, Geysire zum Mitfahren und Selbermachen** (1A), **der normale Anzug hält bis −250 °C**, kein
Kälteschutz (2B), **Sprungkristalle** (3A), **die Sechs leben** (4A), **vier Arten und ein Boss** (5A).

1. **Wärme und Geysire:** (A, empfohlen) **alles wie oben**: Wärme verdampft den Boden, man fährt mit den Geysiren und
   macht eigene. (B) nur Naturgeysire zum Mitfahren, der Boden hält alles aus. (C) Geysire nur als Gefahr und Kulisse.
2. **Kälte:** (A, empfohlen) **Kälteschutz**, die dritte Aufrüstung am Schmiedetisch nach Hitze- und Druckschutz, bis
   −250 °C. Zutat ist Deuterium als kleine Heizung, dafür muss man vorher auf dem Neptun gewesen sein. Damit kann man auch
   im eisigen Dunst von Uranus und Neptun aussteigen. (B) kein neuer Gegenstand: Der normale Anzug hält ab sofort bis
   −250 °C. (C) kein Schutz: Man friert langsam und muss sich immer wieder im Schiff aufwärmen.
3. **Rohstoff:** (A, empfohlen) **Sprungkristalle**, die in den Schloten erloschener Geysire wachsen. Damit bekommen
   Sprungkristall und Sprungantrieb endlich Rezepte (du hattest sie zurückgestellt; der Antrieb braucht wie von dir
   festgelegt einen Mondkern). Wer das letzte Ziel erreicht, springt nach Hause. Die Kethra verkaufen Kristalle später
   trotzdem. (B) **flüssiger Stickstoff** als Kühlmittel, das Reaktor und Fusionstriebwerk sparsamer macht. (C) nichts
   Neues.
4. **Bauwerk, das Ende der Geschichte:** Die Sechs flogen vom Titan-Hafen hierher; ihr letzter Satz dort: „Du bist nicht
   zu spät.“ (A, empfohlen) **Sie leben.** In einem Winterlager mit Blick auf Mahilani schlafen sechs Menschen in
   Kälteschlafkammern, weil der Strom nicht mehr für alle reichte. Man wirft das Lager wieder an und **weckt sie**. Überall
   sonst im Spiel kam man zu spät, nur hier nicht. Danach wohnen sie dort, haben Namen und erzählen, was in keinem Logbuch
   steht. Es wären die ersten Menschen im Spiel. (B) Das Lager ist leer: Sie sind weiter hinausgeflogen, man findet nur
   ihre letzte Nachricht. (C) sechs Gräber unter klarem Eis.
5. **Kreaturen:** Alle Orte auf Triton heißen nach **Wassergeistern** aus aller Welt, das ist eine echte Regel der
   Astronomen. (A, empfohlen) **vier Arten, jede ein solcher Geist, und ein Boss.** Zum Beispiel Namazu, der japanische
   Riesenwels, der die Erde beben lässt (hier: die Geysire), oder Akupara, die indische Schildkröte, die eine Welt auf dem
   Rücken trägt. Boss ist **Triton selbst**, Neptuns Sohn mit dem Muschelhorn, auf der ungesehenen Seite. (B) vier Arten
   ohne Boss, das Ende bleibt still. (C) keine.

## Teile

**13zz11** (erledigt 27.12.2026) Gelände, Himmel, Karte auf der Kugel, Anzug bis −250 °C, überall, also auch im Dunst von Uranus
(−224 °C) und Neptun (−218 °C). **13zz12** (erledigt 27.12.2026) Wärme und Geysire. **13zz13**
(erledigt 27.12.2026) Sprungkristalle und Rezepte. **13zz14** (erledigt 27.12.2026) Winterlager ([Entwurf](triton-winterlager.md)). **13zz15** (erledigt 27.12.2026) Kreaturen
([Entwurf](triton-kreaturen.md)). **13zz16** Boss ([Entwurf](triton-boss.md)).

## Quellen

[Triton (Wikipedia)](https://en.wikipedia.org/wiki/Triton_(moon)) (Radius 1.353 km, 0,779 m/s², 38 K, 5,877 Tage rückläufig,
354.759 km Abstand, 40 % fotografiert, 179 Krater), [Geologie (Wikipedia)](https://en.wikipedia.org/wiki/Geology_of_Triton)
(vier Geysire, 4 K Erwärmung, Ausbruch bis ein Jahr, Kessel 30–40 km, dunkle Flecken 100 km mit Hof 20–30 km, Yenisey 800 km,
Ozean 20–30 km tief), [Atmosphäre (Wikipedia)](https://en.wikipedia.org/wiki/Atmosphere_of_Triton) (14 µbar, Dunst bis 30 km,
Wind am Boden nach Nordosten, in 8 km Höhe nach Westen),
[Topografie (Schenk u. a. 2021)](https://www.mdpi.com/2072-4292/13/17/3476/htm) (Kessel 300–500 m tief, kaum etwas über 1 km
hoch, Geysire 8 km), [Ursachen der Geysire (arXiv)](https://arxiv.org/pdf/2112.04627) (über 120
Fächer von 4 bis über 100 km), [Entdeckung der Geysire (USGS)](https://pubs.usgs.gov/publication/70015940),
[Leviathan Patera](https://en.wikipedia.org/wiki/Leviathan_Patera), [Ruach](https://en.wikipedia.org/wiki/Ruach_Planitia),
[Tuonela](https://en.wikipedia.org/wiki/Tuonela_Planitia) und [Slidr Sulci](https://en.wikipedia.org/wiki/Slidr_Sulci) (Lage,
Größe), [Namensregel](https://webarchive.library.unt.edu/web/20130215173613/http://planetarynames.wr.usgs.gov/nomenclature/Page/Categories)
(Wassergeister und Gewässer, keine griechischen oder römischen Namen). Alle benannten Orte liegen nach dem amtlichen
Verzeichnis ([USGS-Datendatei](https://asc-planetarynames-data.s3.us-west-2.amazonaws.com/TRITON_nomenclature_center_pts.zip), geladen
27.12.2026); es nennt nur Mittelpunkte, Größe und Richtung der Grate und Gräben sind gewählt, ebenso der Rand der Kappe.
Selbst gerechnet: Größen in Blöcken, Neptuns Breite am Himmel, Sonnenaufgang im Westen, Sturzschaden. Selbst gewählt: alle
Höhen, Spielregeln zu Wärme und Geysiren und die ungesehene Seite.
