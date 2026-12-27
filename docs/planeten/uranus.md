# Steckbrief: Uranus

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9). Als landbarer Körper **freigegeben
25.12.2026** (Entscheidungen unten). Vorgabe des Nutzers: landbar, mit festem Kern. Gebaut wird er seit
25.12.2026, gleichzeitig mit dem Planeten Saturn (Nutzer).

Uranus ist der **gekippte Planet mit dem Diamantregen**. Er liegt auf der Seite: Die eine Hälfte hat jahrzehntelang
Tag, die andere Nacht. Man taucht durch die kälteste Luft des Sonnensystems, durch Wolken, die nach faulen Eiern
stinken, und durch einen Regen aus Diamanten, bis man ganz unten auf dem **Kern** landet: schwarzes, heißes Eis,
Diamantberge und glühende Risse in völliger Dunkelheit. Es ist der einzige Gasplanet, auf dem man **stehen** kann.

Damit er kein blauer Jupiter wird: Beim Jupiter und Saturn ist unten Schluss, beim Uranus fängt es dort erst an.

## Was die Forschung zum Kern sagt

Ein Gesteinskern gehört zu den meisten Modellen, gemessen hat ihn niemand. Die neuesten Arbeiten widersprechen sich:

- Kern aus Gestein, etwa **so groß wie Merkur**, darüber Schichten aus Kohlenwasserstoffen und Wasser (Militzer 2024).
- Kern ganz aus Gestein mit rund **0,55 Erdmassen** (Ramirez u. a. 2026).
- Uranus könnte insgesamt **mehr Gestein als Eis** enthalten (Morf und Helled 2025).
- Gegenmodell: gar kein fester Kern, sondern ein **Ozean aus Magma** (Young u. a. 2026, noch nicht begutachtet).

Ob der Kern **fest** ist, sagt keine dieser Arbeiten; das ist unsere Annahme. Im Spiel verbinden wir beides: fester
Boden, unter dem in Rissen Magma glüht. Echt wären es dort rund 5.000 °C und Millionen bar, das ist stark abgemildert.

## Werte

| | |
|---|---|
| Dimension | `spacers:uranus`, Höhe −64…1.023 wie Jupiter, aber mit Boden (Kernland um y 40–60, Berge bis y ≈ 200) |
| Schwerkraft | **8,69 m/s²** für Schiffe (echt am Äquator bei 1 bar, 0,89 g), überall gleich; Sprung ≈ 1,3 Blöcke |
| Atmosphäre | Wasserstoff, Helium, 2 % Methan (macht ihn blaugrün), nicht atembar; Dichte oben 0,35, wächst bis 3 am Kern (wie Venus) |
| Temperatur | im Dunst **−224 °C**; der Anzug hält das seit 27.12.2026 aus (bis −250 °C, Entscheidung zu [Triton](triton.md); vorher −200 °C). In den Methanwolken −197 °C, nach unten wärmer, am Kern **+480 °C** (Hitzeschutz nötig) |
| Tag und Nacht | **Nordhälfte immer Tag, Südhälfte immer Nacht**, am Äquator ein breiter Streifen Dämmerung (echt je 42 Jahre). Am Kern immer dunkel |
| Himmel | oben blaugrün mit kleiner Sonne (0,25×), nachts Sterne; die dunklen, schmalen **Ringe** stehen als dünne Linien am Himmel |
| Sonnenstrom | ein Sechzehntel (echt 1/370), auf der Nachtseite und am Kern keiner |
| Weltraumgrenze / Anflug | y = 1.000; Übergang in der Kugel (Radius 2.500) |
| Umfang | 110.000 Blöcke: x −55.000…55.000, z −27.500…27.500 |
| Im Systemraum | wie freigegeben: Abstand 170.000 zur Sonne, Radius 2.200, Umlauf 75 h, Startwinkel 250°, Farbe `#9FD8DE`. Neu: **Achse um 98° gekippt**, schmale dunkle Ringe bis Radius 4.400, die dadurch fast senkrecht stehen |

## Schichten (von oben nach unten)

Eine Oberfläche dazwischen gibt es nicht: Das Gas geht stufenlos in heiße, dichte Flüssigkeit über. Darum fliegt man
bis zum Kern durch immer dickeren Nebel.

- **y 1.000–800, Dunst:** klar, hellblau, eisig.
- **y 800–620, Methanwolken:** weiß-türkis, Sicht ≈ 40 Blöcke. Hier schöpft der Gasschöpfer Wasserstoff.
- **y 620–440, Schwefelwasserstoff-Wolken:** trüb gelbgrün, Sicht ≈ 24 Blöcke.
- **y 440–280, Wassertiefe:** dunkelblau, Blitze. **Ab hier zerdrückt der Druck** unverstärkte Schiffe (siehe Druckschutz).
- **y 280–120, Diamantregen:** fast schwarz, ringsum fallen glitzernde Diamanten; große Brocken prasseln auf den Rumpf.
- **unter y 120, Kernland:** die Sicht reißt auf (≈ 100 Blöcke), unten glühen die Risse.

**Wind:** am Äquator nach Westen, bei 20° Breite still, am stärksten bei 50° nach Osten (echt 240 m/s). Am Kern
windstill. **Polarlicht:** nicht an den Polen, sondern mitten auf der Kugel, weil das Magnetfeld um 59° schief steht.

## Druckschutz

- **Schiff:** Das **Werftportal** verstärkt die ganze Hülle mit Titan (Idee des Nutzers). Das gelandete Schiff liegt
  zwischen den Schienen, „Hülle verstärken“ kostet Strom und etwa 1 Titanbarren je 8 Außenblöcke. Danach hält es dem
  Druck stand, **egal aus welchen Blöcken es gebaut ist**, auch Glas. Wer später anbaut, muss nachverstärken; sonst
  gehen Außenblöcke verloren, je größer der ungeschützte Anteil, desto schneller.
- **Anzug:** Aufrüstung **Druckschutz** am Schmiedetisch (wie der Hitzeschutz). Am Kern braucht man beide.

## Gelände am Kern

Höhenfeld in Java (`world/UranusTerrain`, JUnit). Niemand kennt die Landschaft, sie ist aus den Theorien abgeleitet.

- **Schwarzeis-Ebenen:** superionisches Eis, schwarz und heiß, spiegelglatt; es leitet Strom, darum kriechen Funken darüber.
- **Diamantdünen und Diamantberge:** verwehter Diamantsplitt, daraus ragen kantige Kristallberge, 40–140 Blöcke hoch.
- **Glutrisse:** lange, verzweigte Spalten mit Lava am Grund, das einzige Licht hier unten.
- **Gesteinsrücken:** gefalteter, dunkler Kernfels, von Höhlen mit Kristallwänden durchzogen.
- **Die Einschlagsnarbe** (einmalig, Ø ≈ 3.000): Becken des Zusammenstoßes, der Uranus vermutlich umgeworfen hat, mit
  zerborstenen Ringwällen und den Eisentrümmern des anderen Planeten. Das Wahrzeichen.
- Neue Blöcke: Schwarzeis, Kernfels, Diamantsplitt (fällt), Rohdiamant-Kristall.

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | Diamanten in Mengen (Splitter, 9 ergeben einen), **Schwarzeis** → Festkörperakku mit vierfacher Kapazität, Wasserstoff aus den Wolken, Eisen in der Narbe |
| Gefahren | Druck, Kälte oben und Hitze unten, Blitze, große Diamantbrocken, Dunkelheit, Glutrisse |
| Kreaturen | vier Arten (Wolken, Diamantregen, Schwarzeis, Glutrisse) und ein **Boss in der Einschlagsnarbe** (eigener Entwurf zur Auswahl) |
| Bauwerke | verlassener **Diamantfänger** am Kern und ein **zerdrücktes Tauchschiff** (eigener Entwurf zur Auswahl) |
| Rolle im Fortschritt | **vierzehntes Ziel**, nach dem Planeten Saturn: die tiefste Landung im Spiel. Voraussetzung: Hitzeschutz und Druckschutz |

Keine Strahlung (Nutzer 18.12.2026). Wasser verdampft beim Ausgießen, Betten wie auf dem Mond.

## Entscheidungen (Nutzer, 25.12.2026)

Gewählt: Druck **eigene Idee** (kein einzelner Hüllenblock, das Schiff wird im Werftportal mit Titan verstärkt),
**Diamanten und Schwarzeis** (2A), **vier Arten und Boss** (3A), **Diamantfänger und Tauchschiff** (4A), Monde **nur
sichtbar** (5B, keiner wird landbar).

1. **Druck:** (A) **Titanhülle hält stand**: Außenblöcke aus Titan bleiben heil, alles andere wird
   zerdrückt; dazu neues Panzerglas für Fenster und **Druckschutz** als Aufrüstung für den Anzug (Schmiedetisch, wie der
   Hitzeschutz). (B) neues **Druckfeld**-Gerät, das Strom frisst; fällt es aus, wird das Schiff zerdrückt. (C) kein
   Druck, nur die Hitze schützt den Kern.
2. **Rohstoff:** (A, empfohlen) Diamanten und **Schwarzeis**, daraus ein **Festkörperakku** mit vierfacher Kapazität
   (superionisches Eis leitet wirklich Ionen wie ein Akku; im Spiel bleibt es auch ohne Druck stabil). (B) nur Diamanten.
   (C) nichts Besonderes.
3. **Kreaturen:** (A, empfohlen) vier Arten (Wolken, Diamantregen, Schwarzeis, Glutrisse) und ein **Boss in der
   Einschlagsnarbe**. (B) vier Arten ohne Boss. (C) keine.
4. **Bauwerke:** (A, empfohlen) verlassener **Diamantfänger** am Kern (riesige Trichter, die den Diamantregen auffangen)
   und ein **zerdrücktes Tauchschiff**. (B) nur der Diamantfänger. (C) keins.
5. **Monde:** (A, empfohlen) die fünf großen Monde (Miranda, Ariel, Umbriel, Titania, Oberon) gleich **sichtbar**
   machen, **Miranda** mit der höchsten bekannten Klippe des Sonnensystems später mit eigenem Steckbrief landbar.
   (B) alle fünf nur sichtbar. (C) vorerst keine.

## Teile

**13zx** (erledigt 25.12.2026) Dimension, Schichten, Wind, Himmel, gekippte Achse und Ringe, die fünf großen Monde
sichtbar. **13zy** (erledigt 25.12.2026) Kern-Gelände, Druck und Druckschutz (Werftportal, Anzug). **13zz1** (erledigt 25.12.2026) Schwarzeis und Festkörperakku.
**13zz2** (erledigt 25.12.2026) Bauwerke ([Entwurf](uranus-bauwerke.md)). **13zz3** (erledigt 25.12.2026) Kreaturen ([Entwurf](uranus-kreaturen.md)): Nietling, Faltkranich, Gegenbild; an den Glutrissen lebt nichts (Nutzer). **13zz4** (erledigt 25.12.2026) Boss ([Entwurf](uranus-boss.md)): der Umwerfer, ein Eisenwidder. Damit ist Uranus fertig.

## Quellen

[Uranus Fact Sheet (NASA)](https://nssdc.gsfc.nasa.gov/planetary/factsheet/uranusfact.html) (8,69 m/s², 76 K bei 1 bar,
17,24 h, 97,77°, Sonnenlicht 0,27 %, Methan 2,3 %), [Uranus (Wikipedia)](https://en.wikipedia.org/wiki/Uranus) (49 K, Winde,
Jahreszeiten, Magnetfeld 59°, Kern ≈ 5.000 K, Diamantregen),
[Schichten und Kern (Berkeley, Militzer 2024)](https://news.berkeley.edu/2024/11/25/a-clue-to-what-lies-beneath-the-bland-surfaces-of-uranus-and-neptune/),
[Mehr Gestein als gedacht (Universität Zürich 2025)](https://news.uzh.ch/en/articles/media/2025/Uranus-Neptune.html) und
[die Arbeit dazu (arXiv)](https://arxiv.org/html/2510.00175v3), [Gesteinskern (arXiv 2026)](https://arxiv.org/abs/2604.13020),
[Magma-Ozean (Phys.org 2026)](https://phys.org/news/2026-06-uranus-neptune-magma-worlds-ice.html),
[Wolkenschichten (Wikipedia)](https://en.wikipedia.org/wiki/Atmosphere_of_Uranus),
[Superionisches Eis (Wikipedia)](https://en.wikipedia.org/wiki/Superionic_water) (schwarz),
[Ringe](https://en.wikipedia.org/wiki/Rings_of_Uranus) (13 Stück, äußerer heller Ring bei 51.149 km, sehr dunkel),
[Verona Rupes auf Miranda](https://en.wikipedia.org/wiki/Verona_Rupes) (5 bis 20 km, je nach Quelle). Aus allgemeinem
Wissen, nicht nachgeschlagen: Geruch, Einschlag als Ursache der Kippung, welche Hälfte zurzeit Tag hat, fehlende
Oberfläche zwischen Gas und Flüssigkeit, superionisches Eis als Ionenleiter. Selbst gewählt: alle Höhen, Größen in
Blöcken, +480 °C und das Gelände.
