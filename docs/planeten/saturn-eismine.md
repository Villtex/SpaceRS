# Entwurf: Eismine am Zinnenrand (Saturnringe, Teil 13zo)

Status: **Entwurf zur Auswahl** (23.12.2026). Grundlage: Steckbrief [saturn.md](saturn.md), Entscheidung 5A (verlassene **Eismine in
den Ringen**). Gebaut wird nach „Schön bauen“ (Skill `spacers-structures`).

**Geschichte:** Die Tankstelle für den Weg nach Titan. Die Expedition schickte sie voraus; sie sägte Eis und machte daraus Wasserstoff,
ganz ohne Menschen. An Tag 140 verließ die Mannschaft von [Kallisto](kallisto-forschungsbasis.md) ihre Basis, und auf
[Ganymed](ganymed-station.md) hörte niemand je wieder von ihrem Schiff. **Hier waren sie.** Eine Speiche hatte ihren Sender verbrannt:
Sie hörten jeden Ruf und konnten nicht antworten. Als die Tanks voll waren, flogen sie weiter. Es ist das erste Logbuch, das nicht mit
einem Verschwinden endet, sondern mit einem Ziel: Titan (Hafenstation, 13zs).

## Gestalt (Vorschlag A, ≈ 110 lang, 150 hoch)

1. **Die gesägte Zinne:** eine Eiszinne, ≈ 110 Blöcke hoch. Unten ist sie rau wie alle anderen, oben in glatte Scheiben zersägt, die
   **mit Abstand übereinander schweben**, denn hier fällt nichts herunter. Das ist die Silhouette, und es gibt sie nur in den Ringen.
2. **Der Sägering:** ein Stahlring (Ø ≈ 34) um die Zinne, mit vier Sägeköpfen, mitten im Schnitt stehen geblieben.
3. **Die Station:** drei Röhren in drei Richtungen an einem Knoten, **ohne Oben und Unten**: Schlafsäcke an der Wand, der Tisch an der
   Decke, Lampen auf allen Seiten. Wohnen, Steuerstand, Schmelze. Eine Röhre hat ein Brocken aufgerissen, er steckt noch darin.
4. **Das Tankdock:** ein Gitterausleger in die leere Cassini-Teilung, mit sechs Kugeltanks und einem Liegeplatz für dein Schiff. Ein Tank
   ist geplatzt, das Wasser im Herausschießen zu einer **Eisblume** gefroren.
5. **Das Fangnetz:** auf der Ringseite zwischen zwei Masten gespannt, voller Brocken, mit einem Loch.

Das eine Licht: ein rotes Blinkfeuer an der Mastspitze.

## Finden

Einmal um den Zinnenrand sind 270.000 Blöcke, mit dem Schiff 2,5 Stunden. Darum sieht man das **Blinkfeuer schon vom All aus** als Punkt
auf der Ringscheibe: hinfliegen, eintauchen, und man kommt wenige hundert Blöcke neben der Mine heraus. In den Ringen leuchtet es
ebenfalls weit. Dazu `/locate structure spacers:ice_mine`.

## Beute (nur vorhandene Items)

Logbuch, Sauerstoffflaschen, Titan, Kabel, Akku, Wasserstoff in den Tanks, selten Helium-3, selten ein Düsenrucksack.

## Fragen

**Frage 1 – Lage und Anzahl:**
(A, empfohlen) **einmal am Zinnenrand** des B-Rings, gegenüber von Pan (x ≈ −43.215, z ≈ 0), mit Blinkfeuer.
(B) **viele kleinere am Zinnenrand**, etwa alle 4.000 Blöcke eine, jede etwas anders, ohne Blinkfeuer: Man fliegt die Kante entlang, bis
eine kommt. Weniger einmalig, die Geschichte passt schlechter.
(C) **einmal auf Pan:** Stollen in den kleinen Mond, Anflug durch die Encke-Lücke. Ruhiger, aber ohne schwebende Scheiben.

**Frage 2 – Wieder anwerfen** (Mehrfachauswahl, empfohlen: alle):
(a) **Blitzmast:** Der Blitzfänger vom Jupiter sitzt auf dem Mast, sein Kabel ist gerissen. Geflickt, lädt ihn die nächste Speiche auf:
Licht und Luft gehen an.
(b) **Säge und Tankstelle:** Mit Strom laufen die Sägeköpfe, alle paar Minuten liegt Ringeis in der Kiste, und Schiffe am Dock
bekommen Wasserstoff (wie am Reaktor auf Kallisto).
(c) **Funk:** Mit Strom antwortest du an ihrer Stelle, und Titan meldet sich. Ein eingelegter Kompass zeigt danach auf Titan zur
Hafenstation. Bis 13zs gebaut ist, kommt nur der Funkspruch.

**Frage 3 – Bewohner:** (A, empfohlen) ein Spawner einer Ringart (13zp) in der aufgerissenen Röhre. Er bleibt leer, bis 13zp gebaut ist,
und in Welten, in denen die Mine schon steht, auch danach. (B) unbewohnt, nur Brocken und Speichen sind gefährlich.

## Technik

- **Bauplatz:** Die Brocken liegen in jeder Welt anders (acht geprüft: am Rand 20–36 % Eis, bis y 190). `RingTerrain` hält den Platz
  frei wie `EuropaTerrain.CLEAR` und setzt dort in jeder Welt dieselbe Zinne. Zur Cassini-Teilung hin sind nur 2–3 % bedeckt: freier Anflug.
- **Speichen** reichen heute nie bis an den Rand (gerechnet über 1,2 Millionen Ticks). Für 2a bekommt der Platz eine eigene, die
  regelmäßig vorbeizieht. Der Blitzfänger lernt Speichen kennen und wirkt dann auch auf eigenen Bauten im B-Ring.
- Ein Bauteil auf festem Raster, Plan als reine Rechnung mit JUnit: Räume dicht, jede Kiste erreichbar, Scheiben berühren sich nicht.
  Drucktüren stehen nur in waagrechten Röhren, die senkrechte gehört zum selben Luftraum.
- Das Blinkfeuer ist ein Punkt in `SystemRenderer`, er wandert mit dem Ring (9 Blöcke/s).
