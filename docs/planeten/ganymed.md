# Steckbrief: Ganymed

Status: **freigegeben** als sichtbarer Körper (Nutzer, 04.12.2026, Teil 9), als landbarer Körper am 22.12.2026.
**Komplett neu** auf Wunsch des Nutzers (23.12.2026: „Mach ganymed komplett neu“): Gelände, Blöcke, Himmel und Kugel
nach dem Prototyp freigegeben (Entscheidungen unten). Die erste Fassung (13zd) ist ersetzt.

Ganymed ist die **zerbrochene Eiswelt**, der größte Mond im Sonnensystem. Seine Kruste ist in Schollen zersprungen:
**hohes, dunkles, altes Kraterland**, dazwischen **helles Furchenland aus gekippten Bruchschollen** und **glatte
Eisbänder mit offenen Klüften**. Über allem steht sein eigenes **Polarlicht** (er ist der einzige Mond mit Magnetfeld).

| | |
|---|---|
| Dimension | `spacers:ganymede`, Höhe −64…320 |
| Schwerkraft | **1,43 m/s²** für Schiffe; Lebewesen wie auf dem Mond (echt, Sprung gedämpft) |
| Atmosphäre | keine (echt nur eine Spur Sauerstoff; nicht atembar), kein Wiedereintritt |
| Temperatur | Tag **−120 °C**, Nacht **−190 °C**; der Anzug reicht |
| Tag und Nacht | 60 Minuten wie auf Kallisto |
| Himmel | schwarz, Sterne auch am Tag. Jupiter steht fest, ≈ 30° breit; die anderen Monde als Scheiben; Sonne 0,45×. **Polarlicht überall**, auch am Tag: am Äquator ein schwacher Schein tief am Nord- und Südhorizont, zum Pol hin höher und heller, ab 50° als Vorhang bis über den Kopf; rot (dünner Sauerstoff) bis violett |
| Weltraumgrenze / Anflug | y = 600; Übergang in der Kugel 60 Blöcke über der Oberfläche (Radius 810) |
| Umfang | 37.500 Blöcke: x −18.750…18.750, z −9.375…9.375; Weltgrenze 37.500 × 37.500 |
| Im Systemraum | wie freigegeben: Abstand 11.000 zu Jupiter, Radius 750, Umlauf 3,2 h, Startwinkel 180°, Farbe `#8F857A` |

## Gelände

Höhenfeld in Java (`world/GanymedeTerrain`, JUnit), Blöcke über die Materialregel `spacers:ganymede`. Maßstab ≈ 2,3
Blöcke je km, Höhen überhöht. Die **Großstruktur ist in jeder Welt gleich** und liegt genauso auf der Kugel im All;
Krater und Kleinformen sind je Welt anders.

- **Dunkles Land** (alte Schollen): liegt 12–34 Blöcke über den Bändern, mit **Stufenwänden**, an manchen Stellen flach
  genug zum Hinaufgehen. Dicht verkratert, mit gebogenen Furchen (15 tief, aufgeworfene Ränder). Echt nur eine dünne
  dunkle Decke auf sauberem Eis: die Wände zeigen oben dunkles Gestein, darunter blaugraues Eis. Größte Fläche
  **Galileo Regio** (36° N, 138° W); darin der helle Geisterkrater **Memphis Facula** (14° N, 132° W).
- **Furchenland:** Bänder (220–1.200 breit) und Mosaikflächen aus **gekippten Bruchschollen**: eine Steilseite, ein
  langer Rücken mit kleinen Stufen, 20–45 Blöcke hoch, 95–170 breit; dazwischen flache Talböden mit dunklem Staub zum
  Laufen, Landen und Bauen. Daneben Felder mit flachen Rücken und mit feinen Furchen. **Uruk Sulcus** (1° N, 160° W).
- **Glatte Eisbänder:** fast eben, hell, mit **offenen Klüften** (8–20 breit, bis 48 tief, 180–520 lang, Wände aus
  Packeis und blauem Eis). Das größte ist **Arbela Sulcus** (21° S, 350° W), nahe dem Punkt unter Jupiter.
- **Krater:** ab Radius 60 mit einer **Eiskuppel** in der Mitte (echt: Kuppelkrater). **Enki Catena** (39° N, 14° W):
  13 Krater in einer Reihe. **Gilgamesh** (63° S, 125° W): Ringbecken mit glatter Mitte zwischen Bergringen.
  **Strahlenkrater** mit weißen Strahlen, der größte **Osiris** (38° S, 166° W).
- **Reif** liegt auf den Hängen, die zum Pol zeigen (am Äquator nach Osten), und auf frischen Kratern; Talböden und
  Sonnenhänge bleiben dunkel. Zum Pol hin wird er dichter, ohne harte Grenze.
- Der Ozean liegt echt zu tief: keiner. Keine Höhlen (nur die Klüfte).
- Neue Blöcke: Ganymed-Eis (Hauptgestein), glattes Ganymed-Eis, Ganymed-Gestein; heller und dunkler Ganymed-Staub neu
  gezeichnet. Dazu Reif, Packeis und blaues Eis.

## Regeln der Dimension

- Wasser gefriert beim Ausgießen an der Oberfläche sofort zu Eis, Lava fließt. Betten wie auf dem Mond. Kein Wetter.
- Keine Strahlung (Nutzer 18.12.2026).

## Werte für den Fortschritt

| | |
|---|---|
| Rohstoffe | Ganymed-Eis + Eimer → Wassereimer; blaues Eis in den Klüften; kein neuer Rohstoff (Entscheidung 1) |
| Gefahren | Kälte, Nachtstrom aus Akkus, Steilwände, Sturz in eine Kluft |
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

## Entscheidungen zum Neubau (Nutzer, 23.12.2026)

1. **Gelände:** wie im Prototyp (Grate 20–45 Blöcke), nicht stärker überhöht.
2. **Untergrund:** offene Klüfte, keine Höhlen.
3. **Polarlicht:** überall, zum Pol stärker.
4. **Umfang:** erst Gelände, Himmel und Blöcke; danach **neue Entwürfe** für Station und Kreaturen, passend zum Gelände.

## Teile

- **13zd2** Gelände, Blöcke, Himmel und Kugel neu (**erledigt 23.12.2026**). **13ze** Horchposten (Magnetfeld-Station),
  Entwurf [ganymed-station.md](ganymed-station.md) (**erledigt 23.12.2026**). **13zf** Kreaturen, Entwurf [ganymed-kreaturen.md](ganymed-kreaturen.md).
  Freigegeben (Nutzer, 23.12.2026), noch nicht gebaut.

Quellen: [Grooved Terrain on Ganymede (USGS)](https://pubs.usgs.gov/publication/70020114) (gekippte Bruchschollen,
Dreiecksprofil), [Bright and Dark Slopes on Ganymede (JPL)](https://www.jpl.nasa.gov/images/pia01058-bright-and-dark-slopes-on-ganymede/)
(helle und dunkle Hangseiten), [Liste der Formationen (Wikipedia, nach USGS)](https://en.wikipedia.org/wiki/List_of_geological_features_on_Ganymede)
(Uruk, Enki, Arbela), [Gilgamesh (USGS Gazetteer)](https://planetarynames.wr.usgs.gov/Feature/2161),
[Memphis Facula (Wikipedia)](https://en.wikipedia.org/wiki/Memphis_Facula),
[Ganymede Facts (NASA)](https://science.nasa.gov/jupiter/jupiter-moons/ganymede/facts/). Aus allgemeinem Wissen: Lage von
Galileo Regio und Osiris, Kuppelkrater, Lage der Polarlichtovale und ihre rote Farbe. Größe von Gilgamesh nach
Wikipedia (590 km; der Gazetteer nennt 153 km, das entspricht etwa der glatten Mitte).
