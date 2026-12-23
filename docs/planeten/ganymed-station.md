# Entwurf: Horchposten in der Kluft (Ganymed, Teil 13ze)

Status: **Entwurf zur Auswahl** (23.12.2026). Grundlage: Steckbrief [ganymed.md](ganymed.md), Entscheidung 3A (verlassene
**Magnetfeld-Station** mit Antennenfeld), nach dem Neubau des Geländes neu entworfen. Gebaut wird nach „Schön bauen“
(Skill `spacers-structures`).

**Geschichte:** Die Funkstelle der Expedition. Ganymed ist der einzige Mond mit eigenem Magnetfeld; wer hier misst, braucht
Stille. Also hängte man die Station in eine Kluft, tief ins Eis, und hörte zu: dem Magnetfeld, dem Polarlicht und den anderen
Posten auf [Kallisto](kallisto-forschungsbasis.md), [Europa](europa-bohrstation.md) und [Io](io-vulkanwarte.md). Hier liefen alle
Funksprüche zusammen. Das Logbuch ist deshalb kein Tagebuch, sondern das **Funkprotokoll**: Man liest, wie ein Posten nach dem
anderen verstummt.

## Gestalt (Vorschlag A, ≈ 70 lang, 48 tief)

1. **Oben auf dem Eis:** ein Feld aus zwölf schlanken Antennenmasten, in zwei Reihen beiderseits der Kluft, von Drähten
   verbunden. Drei Masten sind umgeknickt, einer hängt am Draht in die Tiefe. Daneben der Landeplatz. Das ist die Silhouette.
2. **Die Winde:** ein Portalkran quer über der Kluft, an dem die Station hängt.
3. **Die Module:** vier Röhren auf verschiedener Höhe, an Seilen zwischen den Eiswänden aufgehängt, mit Stegen verbunden:
   Wohnen, Messraum, Funkraum, Lager. Ein Seil ist gerissen: Das Lager hängt schräg, die Tür zeigt zum Abgrund.
4. **Der Boden:** abgestürzte Kisten und ein halb eingefrorenes Modul im blauen Eis.

Das eine Licht: die Skalen im Funkraum, dahinter schimmert das blaue Eis.

## Wieder anwerfen

- **(a) Strom:** Akkus laden oder Solarpaneele oben flicken. Bringt Licht, dichte Luft und die Winde zurück.
- **(b) Winde:** ein Aufzug vom Eis bis zum Boden der Kluft.
- **(c) Peilanlage:** Man legt einen Kompass ein und wählt einen Posten der Expedition. Der Kompass zeigt danach auf dessen
  Mond genau dorthin. So findet man die anderen Bauwerke ohne Befehl. (Vanillas Leitstein-Kompass, kein neues Item.)

## Beute (nur vorhandene Items)

Funkprotokoll, Kompass, Kupfer, Tellur, Titan, Akku, Kabel, selten Helium-3.

## Fragen

1. **Lage:** (A, empfohlen) **in einer Kluft von Arbela Sulcus** (bei x ≈ 1.500, z ≈ 2.900), Jupiter fast senkrecht darüber.
   (B) **am Rand des dunklen Landes bei 50° Breite**, unter dem hellsten Polarlicht, mit großem Antennenring auf der Hochfläche
   und Modulen an der Steilwand.
2. **Wieder anwerfen:** (a), (b), (c), empfohlen alle drei.
3. **Bewohner:** (A, empfohlen) ein Spawner des **Feilspans** ([ganymed-kreaturen.md](ganymed-kreaturen.md)) im abgestürzten
   Modul. (B) unbewohnt.

## Technik

- Ein Bauteil auf festem Raster (wie die Vulkanwarte), Plan als reine Rechnung mit JUnit: jede Kiste erreichbar, Räume dicht.
- Klüfte liegen in jeder Welt gleich, aber Krater und Höhe (± 9) sind je Welt anders: Rand und Boden aus `GanymedeTerrain`
  lesen und am Bauplatz Krater im Gelände aussparen.
