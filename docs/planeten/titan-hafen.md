# Entwurf: Hafenstation am Ligeia Mare und Huygens-Sonde (Titan, Teil 13zs)

Status: **zur Auswahl**. Grundlage: Steckbrief [titan.md](titan.md), Entscheidung 4A (verlassene **Hafenstation am Ligeia Mare** mit
Tauchglocke am Grund, dazu die kleine **Huygens-Sonde** an der echten Landestelle). Gebaut wird nach „Schön bauen“ (Skill
`spacers-structures`).

**Geschichte:** Der letzte Hafen der Expedition, und ein Irrtum. Man brachte vier Boote mit, und **alle vier gingen unter**: Methan trägt
nur halb so gut wie Wasser. Drei zog man wieder heraus, drehte sie um und **wohnte darin**. Hierher flogen die sechs von
[Kallisto](kallisto-forschungsbasis.md), nachdem sie in den [Ringen](saturn-eismine.md) getankt hatten („Wir leben. Wir sind sechs. Wir
fliegen nach Titan, zum Hafen.“). Das Logbuch erzählt zu Ende, was auf Kallisto begann: Sie kamen an, alle sechs, warteten auf Antwort
und flogen schließlich weiter hinaus. **Das Leuchtfeuer ließen sie an**, falls ihnen jemand folgt. Es ist fast leer.

## Lage

Am Südostufer des **Ligeia Mare**, auf der Landzunge an der Mündung der großen Schlucht Vid Flumina (x ≈ 11.200, z ≈ −7.500, in jeder Welt
gleich). Das Meer fällt dort auf 60 Blöcken bis 30 Blöcke tief ab. Das letzte Ringblatt nennt den Ort.

## Gestalt (≈ 100 lang, Turm 36 hoch)

1. **Der Leuchtturm** auf der Landzunge: hell, nach oben schmaler, mit dunklem Band und Umgang. Das ist die Silhouette, und es gibt im
   ganzen Mod noch keinen Turm, der leuchten soll.
2. **Die drei Boote kieloben:** gewölbte Rümpfe auf Steinsockeln, der Kiel als First, Bullaugen in den Planken, mit Gängen verbunden:
   **Wohnen** (sechs Kojen, sechs Becher), **Werkstatt** und **Lager**. Der Lagerrumpf ist aufgerissen.
3. **Der Steg:** 45 Blöcke auf schlanken Stelzen hinaus über das schwarze Meer, am Ende ein Ladebaum mit Kette.
4. **Die Tauchglocke** hängt an der Kette. Unten am Grund (≈ 28 tief) steht ihr Gestell, und daneben liegt **das vierte Boot**, aufrecht,
   als wäre es nie gesunken.
5. **Landeplatz** mit einer kleinen Raffinerie und Kugeltank.

Das eine Licht: das Leuchtfeuer, das alle paar Sekunden schwach aufglimmt. Im Dämmerlicht sieht man es von weit her.

## Wieder anwerfen (zur Auswahl)

- **(a) Methanstrom:** Der Verbrennungsgenerator in der Werkstatt ist trocken. Ein paar Eimer aus dem Meer, und Licht, Luft und Winde gehen an.
- **(b) Leuchtfeuer:** Mit Strom läuft der Turm wieder voll: ein drehender Lichtstrahl, der **durch den Dunst dringt**. Schiffe sehen ihn
  schon aus der Umlaufhöhe und finden so durch die 450 Blöcke Dunst zum Hafen.
- **(c) Tankstelle:** Die Raffinerie zieht ihr Methan selbst aus dem Meer und füllt Schiffe auf dem Landeplatz mit Wasserstoff, der Graphit
  landet im Fass daneben.
- **(d) Tauchglocke:** fährt mit dir hinunter, innen bleibt Luft und Licht. Der sichere Weg auf den Grund und wieder herauf.

## Beute (nur vorhandene Items)

Logbuch, Methaneimer, Graphit, Titan, Akku, Kabel, Sauerstoffflaschen; im vierten Boot Helium-3 und Kohlefaser.

## Die Huygens-Sonde

Auf der Kieselebene bei x ≈ 16.300, z ≈ 1.000, ihrer echten Landestelle (10° S, 192° W): eine **flache Scheibe** (Ø 5) mit Messröhren,
halb in den Kieseln, daneben der lange Fallschirm und eine Schleifspur. Die Expedition war hier: ein Steinkreis, eine Tafel mit den echten
Daten (gelandet am 14. Januar 2005, 72 Minuten gesendet, die fernste Landung der Menschheit) und eine Kiste mit einem **Kompass zum Hafen**.

## Entscheidungen

1. **Gestalt:** (A, empfohlen) Leuchtturm und Boote kieloben wie oben. (B) alles auf dem Wasser: eine Plattform auf Stelzen mitten im Meer,
   ohne Turm und Boote. (C) unter Methan: die Station steht am Grund, oben ragt nur der Turm heraus.
2. **Wieder anwerfen:** (a) Methanstrom, (b) Leuchtfeuer, (c) Tankstelle, (d) Tauchglocke. Empfohlen: alle vier.
3. **Bewohner:** (A, empfohlen) Spawner mit **Drehlingen** ([titan-kreaturen.md](titan-kreaturen.md)) im aufgerissenen Lagerrumpf; sie hängen
   dort wie Fledermäuse am Kiel. (B) keine Gegner.

## Technik

- Ein Bauteil an festem Ort (wie die Vulkanwarte), Plan als reine Rechnung mit JUnit: Räume dicht, jede Kiste erreichbar, Ketten gerade.
  `TitanTerrain` hält den Bauplatz frei; Stelzen und Kette wachsen bis zum Meeresgrund.
- Tauchglocke = Winde von Ganymed (`WinchCage`) mit eigenem Modell. Leuchtstrahl nur beim Client.
