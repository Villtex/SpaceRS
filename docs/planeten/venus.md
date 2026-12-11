# Steckbrief: Venus

Status: **freigegeben 11.12.2026** (Entscheidungen unten: Dichte 3, Dauer-Dämmerlicht, Säurewolken nur Sicht/Blitze/Ton,
Lava im Gipfelkrater **und** gelegentliche Ausbrüche an allen Schildvulkanen, Schwefel für Schießpulver und Säure).

Die Venus ist der Ort, an dem alles gleichzeitig gegen einen arbeitet: fast Erdschwerkraft, eine Luft so dicht, dass
ein Schiff darin wie an einem Fallschirm sinkt, **460 °C** Tag und Nacht und eine geschlossene Wolkendecke aus
Schwefelsäure mit Blitzen. Unten liegt eine orange beleuchtete Welt aus Lavaebenen, Riesenvulkanen,
„Pfannkuchen“-Kuppeln und dem höchsten Gebirge, dessen Gipfel von **Metallreif** bedeckt sind. Sie ist das schwerste
Ziel im inneren Sonnensystem und kommt deshalb **nach dem Merkur** (Hochleistungstriebwerk und Hitzeschutz).

| | |
|---|---|
| Dimension | `spacers:venus`, Höhe −64…320 |
| Schwerkraft | 8,87 m/s² für Schiffe (0,9 g); Lebewesen `gravity` × 0,9, Sprung ≈ 1,3 Blöcke |
| Atmosphäre | Dichte **3** (Erde 1; echt ≈ 55, Entscheidung 1): Luftwiderstand ×(1 − 0,02 · 3) je Tick. Ein antriebsloses Schiff fällt damit nur noch mit ≈ 7 m/s (echte Venera-Landesonden landeten mit 7–8 m/s); nicht atembar. Aufstieg: oberhalb y 320 dünner bis zur Weltraumgrenze |
| Temperatur | **+460 °C**, Tag wie Nacht (echt; Wirkung nach Teil 11b). Nur mit Hitzeschutz, im Schiff oder im dichten Raum überlebbar |
| Tag und Nacht | **dauerhaftes Dämmerlicht**, feste Zeit ohne Wechsel (Entscheidung 2A; echt dauert ein Sonnentag 117 Erdtage, die Sonne geht im Westen auf) |
| Himmel | geschlossene Wolkendecke, **keine Sonne, keine Sterne**; Licht und Nebel gelb-orange (`#C8963C`), Sicht ≈ 96 Blöcke; ferne Blitze in der Wolkendecke (Leuchten und Donnergrollen, kein Einschlag) |
| Wolkenschicht | beim Auf- und Abstieg **y 400–750** dichter gelber Nebel (Sicht ≈ 16 Blöcke), Blitze ringsum; Entscheidung 3 |
| Weltraumgrenze | y = 1.000 → Systemraum (wie die Erde) |
| Anflug | Übergang beim Einfliegen in die Atmosphärenkugel (Radius 2.150 = Körper + 250); **starker Wiedereintritt**: ohne Hitzeschild verbrennen ≈ 3 Blöcke je Spalte (Dichte 3), Plasma dreimal so stark wie bei der Erde |
| Umfang | 95.000 Blöcke (Radius 1.900 : 2.000 zur Erde): x −47.500…47.500 ↔ Länge, z −23.750…23.750 ↔ Breite; Weltgrenze 95.000 × 95.000 |
| Im Systemraum | wie freigegeben: Abstand 35.000 zur Sonne, Radius 1.900, Umlauf 7 h, Startwinkel 120°, Farbe `#E6C88A`; dazu Atmosphäre bis 2.150 |
| Sonnenstrom | unter den Wolken fast keiner: Solarpanels liefern ein Zehntel (echt: dämmrig, und das Licht kommt nur gestreut an) |

## Gelände

Nach Recherche zur echten Venus (Radarkarten von Magellan, Fotos der Venera-Sonden; Quellen unten), Höhen gestaucht:
Das höchste Gebirge erreicht die Bauhöhe. Fast keine Erosion (kein Wasser), deshalb sind alle Formen scharf und
frisch. Höhenfeld in Java (`world/VenusTerrain`, JUnit).

- **Lavaebenen** (echt: Planitiae, etwa zwei Drittel der Oberfläche): weite, flache Ebenen um y 60–75 aus
  **Venusbasalt**, der wie auf den Venera-Fotos in **flachen Platten** bricht. Darauf Scharen niedriger, paralleler
  **Faltenrücken** (2–4 Blöcke) und dunkle, gelappte **Lavaströme** älterer Ausbrüche.
- **Lavakanäle** (echt: Canali, z. B. Baltis Vallis mit 6.800 km der längste Kanal im Sonnensystem, über die ganze
  Länge fast gleich breit): je Zelle 12.000 × 12.000 höchstens ein **sehr langer, schmaler, mäandernder Kanal**,
  3.000–10.000 Blöcke lang, 8–20 breit, 3–6 tief, überall gleich breit. Trocken, am Ursprung manchmal noch Lava.
- **Tesserae** (echt: das älteste und rauste Gelände, Hochland in sich kreuzenden Graten und Gräben zerhackt):
  Hochplateaus y 90–130 mit einem **Parkettmuster** aus Graten und Gräben in zwei Richtungen; schwer zu begehen,
  gut zu verstecken.
- **Coronae** (echt: runde Aufwölbungen, 100–2.500 km, mit Ringwall und konzentrischen Brüchen, über aufsteigender
  heißer Masse): Ringe 300–1.200 Blöcke Durchmesser, erhöhter Ringwall mit **konzentrischen Spalten**, Mitte
  abgesenkt oder gewölbt, oft mit Lavaströmen. Kleinere Verwandte: **Arachnoiden**, Ringe mit strahlenförmigen
  Gräben wie ein Spinnennetz.
- **Pfannkuchenkuppeln** (echt: flache, runde Lavadome aus zähem, kieselreichem Gestein, 10–100× größer als auf
  der Erde): flache Kuppeln **60–150 Blöcke** breit und 10–15 hoch, steiler Rand, flaches Dach mit radialen Rissen,
  oft in Gruppen oder Ketten; aus hellerem **Kieselgestein**.
- **Schildvulkane** (echt: Maat Mons, 8 km, Lavaströme Hunderte km lang, Hinweise auf heutige Ausbrüche): je Zelle
  15.000 × 15.000 einer, Gipfel bis y ≈ 220, Radius ≈ 1.500, flache Flanken mit **langen, dunklen Lavazungen**, die
  weit in die Ebene laufen. Im Gipfelkrater des größten **brodelt Lava**; dazu gelegentliche Ausbrüche mit fließender Lava an allen Schildvulkanen (Entscheidung 4B).
- **Ishtar Terra und Maxwell Montes** (echt: Hochkontinent im Norden, Hochebene Lakshmi Planum ≈ 4 km, ringsum
  Faltengebirge; Maxwell Montes 11 km, der höchste Punkt; oberhalb einer scharfen „Schneegrenze“ glänzen die Gipfel
  im Radar, vermutlich Metallreif aus Tellur oder Bleiglanz): **einmal**, um (0, −15.000). Hochebene y ≈ 150, umgeben
  von Faltengebirgen; im Osten **Maxwell Montes** bis y ≈ 310. **Oberhalb y ≈ 240 liegt Metallreif** wie Schnee
  (dünne Schicht, glänzt silbrig-grau). Auf der Flanke der Krater **Cleopatra** (doppelter Ring, aus dem ein Lavakanal
  ausläuft).
- **Krater:** **wenige**, und **keine kleinen** (echt: rund 1.000 auf der ganzen Venus, keiner unter ≈ 3 km, weil
  kleine Brocken in der dichten Luft verglühen). Im Spiel nur Krater ab ≈ 40 Blöcken, frisch, mit gelappter
  Auswurfdecke und flachem, lavagefülltem Boden; manche mit einer **Parabel aus dunklem Staub**, die der Wind nach
  Westen getragen hat.
- **Dünen:** wenige kleine Dünenfelder aus Venusstaub.
- **Farben und Schichten:** oben 0–2 Blöcke **Venusstaub** (dunkelbraun, fällt), darunter **Venusbasalt** (dunkel
  graubraun, mit Platten-, Bruchstein- und Ziegelform); im orangefarbenen Licht wirkt alles rötlich-braun. Wenige
  Höhlen, dafür Lavaröhren an den Vulkanen (für einen späteren Dungeon).
- Neue Blöcke: Venusstaub, Venusbasalt (Platten), Kieselgestein, Metallreif (Schicht wie Schnee), Tellur-Erz,
  Schwefelkruste.

Quellen: [Geologie der Venus](https://Www.Wikipedia.org/wiki/Venusian_Geology),
[Oberflächenformen und Kanäle](https://en.wikipedia.com/wiki/Venusian_channels),
[Pfannkuchenkuppeln](https://en.wikipedia.org/wiki/Pancake_dome),
[Magellans Venus (NAP)](https://books.nap.edu/read/2110/chapter/7),
[Gebirgsgürtel (Britannica)](https://britannica.com/place/Venus-planet/Mountain-belts),
[Maxwell Montes](https://en.wikipedia.org/wiki/Maxwell_Montes),
[Maxwell und Cleopatra (JPL)](https://www.jpl.nasa.gov/images/venus-maxwell-montes-and-cleopatra-crater),
[Geografie der Venus (ESA)](https://www.esa.int/Science_Exploration/Space_Science/Venus_Express/Venusian_geography),
[Säurewolken und Blitze (ESA)](https://www.esa.int/Science_Exploration/Space_Science/Venus_Express/Acid_clouds_and_lightning),
[Metallreif (Astronomy)](https://www.astronomy.com/science/weird-object-venus/),
[Aktiver Vulkanismus (NASA)](https://ntrs.nasa.gov/api/citations/20250006679/downloads/ActiveVolcanismSummary_Revision2_Final.pdf).

## Vulkanausbrüche und Säuregeysire (Wunsch des Nutzers, freigegeben 11.12.2026)

- **Ausbrüche nur auf der Venus:** alle Schildvulkane und dazu **kleine Vulkankegel** in den Ebenen (je Zelle
  2.500 × 2.500 vielleicht einer, Radius 50–90, 18–35 hoch, kleiner Gipfelkrater mit Schwefelrand) können ausbrechen,
  jeder etwa alle zwei Stunden Spielzeit. Ablauf: 30 s Rauch und Grollen als Warnung, dann 90 s quillt Lava an Stellen
  des Kraterrands und läuft die Flanken hinunter, glühende Lavabrocken fliegen aus dem Krater und verletzen, wen sie
  treffen; danach erstarrt die neue Lava zu Venusbasalt (der Lavasee im Maat Mons bleibt).
- **Säuregeysire:** kleine Felder (4–8 Schlote in 35 Blöcken, je Zelle 1.200 × 1.200 mit 35 % Chance) überall auf der
  Venus. Ein Schlot zischt 1,5 s, dann steigt 2 s eine gelbe Säurefontäne 8 Blöcke hoch, alle 20–60 s; wer drinsteht,
  nimmt zweimal 4 Schaden, seine Rüstung nutzt sich ab. Schlot und Ring aus Schwefelkruste liefern Schwefel.

## Regeln der Dimension

- **Wie im Nether:** Wasser verdampft beim Ausgießen, Lava fließt schnell und weit (Vanilla `ultrawarm`).
- Betten gehen nicht (kein Schlaf, keine Explosion). Kein Spawnen von Vanilla-Kreaturen.
- Kein Regen (echt verdampft der Säureregen, bevor er den Boden erreicht); Blitze nur in den Wolken.

| | |
|---|---|
| Rohstoffe | **Tellur** aus dem Metallreif und aus Tellur-Erz auf den Gipfeln von Maxwell Montes (gibt es echt vermutlich dort) → **Hochleistungs-Solarpanel** (echte Dünnschicht-Solarzellen nutzen Tellur; doppelte Leistung). **Schwefel** als gelbe Kruste an Vulkanschloten und Kanalanfängen → Schießpulver und Schwefelsäure (Entscheidung 5). Sonst Bausteine |
| Gefahren | Hitze (tödlich ohne Hitzeschutz), starker Wiedereintritt, schwerer Rückstart (0,9 g, dichte Luft), Lava an den Vulkanen, fast kein Sonnenstrom, schlechte Sicht |
| Kreaturen | eigener Entwurf später. Ideen: friedliche **Wolkenquallen**, die leuchtend in der Wolkenschicht treiben (echt wird über Leben in den Venuswolken gerätselt); hitzeliebende Wesen an den Lavaströmen; etwas, das in den Tesserae lauert |
| Bauwerke | eigener Entwurf später. Ideen: alte, halb geschmolzene Landekapsel; Dungeon in einer Lavaröhre am großen Vulkan |
| Rolle im Fortschritt | **fünftes Ziel**, nach dem Merkur: braucht den Hitzeschutz (Magmakern) und praktisch das Hochleistungstriebwerk (Rückstart). Bringt Tellur → doppelte Solarleistung für die sonnenfernen Ziele im Jupitersystem |

## Entscheidungen (getroffen 11.12.2026)

Gewählt: 1B, 2A, 3A, 4B, 5A.

1. **Luftdichte:** (A) 2, (B, empfohlen) **3**: Ein Schiff ohne Schub sinkt mit ≈ 7 m/s wie eine echte
   Venus-Landesonde; Fliegen geht, ist aber zäh. (C) 5: fast wie Wasser, Fliegen wird sehr langsam.
2. **Tag und Nacht:** (A, empfohlen) **dauerhaftes Dämmerlicht** (feste Zeit, kein Wechsel; unter den Wolken sieht
   man die Sonne ohnehin nie). (B) sehr langer Tag mit echter, dunkler Nacht (z. B. 2 Stunden). (C) wie die
   Overworld.
3. **Säurewolken:** (A, empfohlen) nur Sicht, Blitze und Ton. (B) zusätzlich frisst die Säure in der Wolkenschicht
   ungeschützte Außenblöcke von Schiffen an (wie ein schwacher Wiedereintritt). (C) zusätzlich ein Sammler am Schiff,
   der in den Wolken Schwefelsäure gewinnt.
4. **Aktive Vulkane:** (A, empfohlen) nur im Gipfelkrater des größten Vulkans Lava mit Rauch. (B) dazu gelegentliche
   Ausbrüche mit fließender Lava an allen Schildvulkanen.
5. **Schwefel:** (A, empfohlen) nur Schießpulver (Schwefel + Kohle) und als Zutat für Schwefelsäure, die später
   Akkus verbessert. (B) weglassen, nur Tellur.
