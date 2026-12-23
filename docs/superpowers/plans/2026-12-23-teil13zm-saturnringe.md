# Teil 13zm: Ring-Dimension des Saturn (Detailplan, 23.12.2026)

Steckbrief: `docs/planeten/saturn.md`, Ziel 1 (freigegeben). Nicht in diesem Teil: Düsenrucksack, Rammen, Speichen (13zn), Eismine
(13zo), Kreaturen (13zp).

**Grundidee:** `spacers:saturn_rings` ist eine echte Scheibe: Saturns Mitte liegt bei x/z 0, die Ringebene bei y 128, der Ring reicht
von Radius 27.480 bis 50.480 (Systemraum 3.375 bis 6.200, Maßstab 8,142). Damit stimmen Saturns Breite am Himmel (106° bis 52°) und
die Nacht (Schatten des Planeten) von selbst mit dem Ort überein.

1. **Gelände** `world/RingTerrain` (rein, JUnit): Dichte je Radius (C-, B-, A-Ring, Cassini, Encke, Keeler, feste Ringelchen),
   Brocken in drei Größen, Zinnen am Rand des B-Rings, Pan, Daphnis mit Wellen, Propeller. Prototyp im Scratchpad ansehen.
2. **Dichte und Blöcke** `world/RingDensity` (+ Materialregel), drei Blöcke (Ringeis, schmutziges Ringeis, Ringstaub), Datapack.
3. **Körper** `saturn_rings.json`: Kind von Saturn im Abstand 0 = dessen Ring. `Space`: Übergang an der Scheibe und zurück (oben, unten,
   innen, außen). Navigation zählt Saturn samt Ring (Autopilot hält vor dem Ring), der Ring steht nicht als eigenes Ziel in der Liste.
4. **Schwerelosigkeit:** `Entity.getGravity` 0 in dieser Dimension (Lebewesen, Gegenstände, Pfeile), kein Tod unter der Welt.
5. **Himmel** `SystemRenderer`: Sterne, Sonne (15° über der Ebene, läuft in 60 min um), Saturn, Titan, der Ring bis zum Horizont.
   Licht, Temperatur und Solarstrom nach dem Schatten am Ort.
6. Prüfen: JUnit, GameTests, RCON (Übergang hin und zurück), Testclient-Bilder. Doku, Skills, Review, Push.
