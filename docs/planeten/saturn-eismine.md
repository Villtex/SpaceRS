# Entwurf: Eisminen am Zinnenrand (Saturnringe, Teil 13zo)

Status: **freigegeben** (Nutzer, 23.12.2026: 1B, 2 a und b, 3A), **gebaut 23.12.2026** (Umsetzung: `docs/ENTWURF.md` Abschnitt 12). Grundlage: Steckbrief [saturn.md](saturn.md),
Entscheidung 5A (verlassene **Eismine in den Ringen**). Gebaut wird nach „Schön bauen“ (Skill `spacers-structures`).

**Geschichte:** Die Tankstellen für den Weg nach Titan. Die Expedition schickte eine Kette kleiner Sägewerke voraus; sie sägten Eis und
machten daraus Wasserstoff, ganz ohne Menschen. An Tag 140 verließ die Mannschaft von [Kallisto](kallisto-forschungsbasis.md) ihre Basis,
und auf [Ganymed](ganymed-station.md) hörte niemand je wieder von ihrem Schiff. **Hier waren sie.** Eine Speiche hatte ihren Sender
verbrannt: Sie hörten jeden Ruf und konnten nicht antworten. Sie flogen von Mine zu Mine, bis die Tanks voll waren, und dann weiter nach
Titan. In jeder Mine liegt **ein Blatt ihres Logbuchs**, welches, ist Zufall: Wer mehrere Minen besucht, setzt die Geschichte zusammen.

## Lage

Etwa **alle 4.000 Blöcke eine** am Zinnenrand des B-Rings (Radius ≈ 43.200), rund 68 insgesamt. Man findet sie, indem man die Kante
entlangfliegt: im Schnitt nach gut einer Minute. Kein Blinkfeuer im All, `/locate structure spacers:ice_mine` geht.

## Gestalt (≈ 60 lang, 60–90 hoch)

1. **Die gesägte Zinne:** eine Eiszinne, unten rau wie alle anderen, oben in glatte Scheiben zersägt, die **mit Abstand übereinander
   schweben**, denn hier fällt nichts herunter. Das ist die Silhouette, und es gibt sie nur in den Ringen.
2. **Der Sägering:** ein Stahlring (Ø ≈ 24) um die Zinne mit Sägeköpfen, mitten im Schnitt stehen geblieben. Darüber der Blitzmast.
3. **Die Station:** zwei bis drei Röhren an einem Knoten, **ohne Oben und Unten**: Schlafsäcke an der Wand, der Tisch an der Decke,
   Lampen auf allen Seiten. Eine Röhre hat ein Brocken aufgerissen, er steckt noch darin.
4. **Das Tankdock:** ein Gitterausleger in die leere Cassini-Teilung mit Kugeltanks und einem Liegeplatz für dein Schiff.

Das eine Licht: eine rote Lampe am Dock.

**Jede ist anders:** Höhe der Zinne, Zahl der Scheiben (3–6) und Höhe des Sägerings, Richtung und Reihenfolge der Röhren, Zahl der Tanks
(2–4). Dazu je Mine eines von drei Bildern: ein geplatzter Tank, zu einer **Eisblume** gefroren; ein **Fangnetz** voller Brocken mit einem
Loch; eine Scheibe, die auf den Sägering getrieben ist und ihn verbogen hat.

## Wieder anwerfen

- **(a) Blitzmast:** Der Blitzfänger vom Jupiter sitzt auf dem Mast, sein Kabel ist gerissen. Geflickt, lädt ihn die nächste Speiche auf:
  Licht und Luft gehen an.
- **(b) Säge und Tankstelle:** Mit Strom laufen die Sägeköpfe, alle paar Minuten liegt Ringeis in der Kiste, und Schiffe am Dock bekommen
  Wasserstoff (wie am Reaktor auf Kallisto).

## Beute (nur vorhandene Items)

Ein Logbuchblatt, Sauerstoffflaschen, Titan, Kabel, Akku, Wasserstoff in den Tanks, selten Helium-3, selten ein Düsenrucksack. Weil es viele
Minen gibt, je Mine weniger als in den einmaligen Stationen.

## Entscheidungen (Nutzer, 23.12.2026)

1. **Lage und Anzahl:** viele kleinere am Zinnenrand, jede etwas anders, ohne Blinkfeuer (1B).
2. **Wieder anwerfen:** Blitzmast und Säge mit Tankstelle (2a, 2b). Kein Funk nach Titan.
3. **Bewohner:** ein Spawner mit **Helmlingen** ([saturn-kreaturen.md](saturn-kreaturen.md)) in der aufgerissenen Röhre (3A). Er bleibt leer, bis 13zp gebaut ist; Minen, die eine Welt
   schon vorher erzeugt hat, bleiben leer.

## Technik

- **Bauplätze** liegen in jeder Welt an denselben Stellen, denn der Client kennt den Weltseed nicht und muss die Speichen dort zeichnen.
  Das Aussehen folgt dem Weltseed. `RingTerrain` hält die Plätze frei (wie `EuropaTerrain.CLEAR`), die Zinne setzt das Bauwerk selbst.
  Zur Cassini-Teilung hin sind nur 2–3 % bedeckt: freier Anflug.
- **Speichen** reichen heute nie bis an den Rand (gerechnet über 1,2 Millionen Ticks). Über jede Mine zieht deshalb regelmäßig eine eigene.
  Der Blitzfänger lernt Speichen kennen und wirkt dann auch auf eigenen Bauten im B-Ring.
- Ein Bauteil je Mine, Plan als reine Rechnung mit JUnit über viele Seeds: Räume dicht, jede Kiste erreichbar, Scheiben berühren sich
  nicht, alle Varianten kommen vor. Drucktüren stehen nur in waagrechten Röhren, senkrechte gehören zum selben Luftraum.
