# Entwurf: Bohrstation und Unterwasserbasis (Europa, Teil 13zh)

Status: **gebaut** (Teil 13zh, 22.12.2026), **freigegeben** (Nutzer, 22.12.2026): Frage 1 C (Hauptbasis unter dem Eis **und** kleine Grundstation), Frage 2
a+b+c (Schmelzbohrer, Luft, Sonar), Frage 3 A (Tauchbecken sind dicht, auf allen Körpern). Grundlage: Steckbrief [europa.md](europa.md), Entscheidung 4A
(„Bohrstation auf dem Eis mit Schacht zu einer Unterwasserbasis“). Gebaut wird nach „Schön bauen“ (Skill
`spacers-structures`).

**Geschichte:** Dieselbe Expedition wie auf Kallisto und im Roten Fleck. Von der [Forschungsbasis](kallisto-forschungsbasis.md)
aus steuerte sie Roboter auf Europa. Deren Bohrung traf auf Leben. Also kamen Menschen, bauten die Station aus, tauchten
ab und stiegen nicht wieder auf. Das Logbuch erzählt, was sie unten gerufen hat (Brücke zum Boss, 13zi).

## Lage

**Einmal**, auf der glatten Eisebene am Westrand von **Conamara Chaos**, bei etwa x 5.150, z −1.000. Diese Stelle ist in
acht geprüften Welten eben und ohne Grat. Eis dort ≈ 35 Blöcke dick (Unterseite y ≈ 60), Meeresgrund y ≈ −10 bis −27.
Auffindbar mit `/locate structure spacers:europa_station`; das Logbuch der Kallisto-Basis nennt die Koordinaten.

## Gestalt

1. **Oben auf dem Eis** (≈ 60 × 35): **Bohrturm** aus Gitterträgern (≈ 30 hoch, die Silhouette von weitem) über der
   Bohrhalle, Wohnkapsel auf Stelzen, runder Landeplatz mit gelbem Ring, Kabelrollen, ein halb eingefrorener Rover.
2. **Der Schacht** (Ø 5, ≈ 36 Blöcke durchs Eis): Titanringe alle 5 Blöcke, Leiter, Versorgungskabel, Lampen. Durch das
   Eis sieht man die Salzadern. Auf halber Höhe **zugefroren** (Frage 2).
3. **Die Unterwasserbasis hängt unter dem Eis** wie ein umgedrehtes Haus (y ≈ 35–58), an vier Streben: Schleusenraum
   mit **offenem Tauchbecken** im Boden, Labor mit Aquarien, Schlafraum, **Glaskuppel nach unten** mit Blick in die
   Tiefe. Ein Modul ist aufgerissen und geflutet (Kampfspuren, Spawner einer Meeresart).
4. **Der Weg in die Tiefe:** eine Kette mit Lampen vom Tauchbecken bis zum Meeresgrund, Orientierung in der Dunkelheit.
   Am Ende ein Tauchglockengerüst mit der letzten Kiste.

Das eine Licht oben: eine rote Warnlampe an der Turmspitze. Unten glimmt nur die Kuppel.

## Beute (nur vorhandene Items)

Logbuch, Sauerstoffflaschen und -kerzen, Titan, Kohlefaser, Akku, Kabel, Seelaternen (als Tiefenlicht), selten
Helium-3; im Tauchglockengerüst der Gegenstand, mit dem man den Boss ruft (13zi).

## Fragen

**Frage 1 – Form der Unterwasserbasis:** (A, empfohlen) **hängt unter dem Eis** mit Lichterkette zum Grund: kurzer Weg,
starkes Bild. (B) steht **am Meeresgrund**, der Schacht mündet ins offene Wasser: mehr Tauchen, schwerer zu finden.
(C) beides, die Grundstation klein.

**Frage 2 – Wieder anwerfen** (Mehrfachauswahl, empfohlen: alle):
(a) **Schmelzbohrer:** mit Strom schmilzt er den Eispfropfen im Schacht frei; ohne Strom muss man selbst graben.
(b) **Luft in der Basis:** Sauerstofferzeuger und Akku, die Räume werden atembar.
(c) **Sonar:** zeigt mit Strom Schlotfelder und den Ort des Bosses als Karte oder Peilung.

**Frage 3 – Tauchbecken für alle:** (A, empfohlen) Wasser **unter** einem Raum hält die Luft, dann kann man auch eigene
Tauchstationen mit offenem Becken bauen (kleine Änderung am Sauerstofferzeuger, gilt auf allen Körpern). (B) nur eine
Schleuse mit Drucktüren, keine Änderung.

## Technik

- Heute gilt Wasser als undicht (`OxygenGeneratorBlockEntity.seals`): Für 3A zählt Wasser als dicht, wenn die Suche nach
  **unten** hineinläuft.
- Ein Bauteil auf festem Raster wie die Kallisto-Basis, Plan als reine Rechnung (`EuropaStationLayout`, JUnit: Räume dicht,
  jede Kiste erreichbar), Eisdicke und Grundhöhe direkt aus `EuropaTerrain.at`.
