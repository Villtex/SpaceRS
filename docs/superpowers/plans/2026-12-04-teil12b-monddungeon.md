# Teil 12b – Monddungeon und Kern: Detailplan

Entwurf: `docs/planeten/mond-dungeon.md` (freigegeben). Drei Schritte, je mit Prüfung.

## Schritt 1 – Struktur `spacers:lava_tube` (ohne Boss)

- Eigener Strukturtyp `spacers:lava_tube` mit **einem** Bauteil (wie HeroMC `OldStructure`): Der Plan (Pfad der Röhre,
  Kammern, Spalten, Kuppel) wird aus Seed + Startchunk + Bodenhöhe berechnet und in `postProcess` je Chunk geschrieben.
  NBT speichert nur Loch, Bodenhöhe der Röhre und Seed.
- Alles bleibt innerhalb von ≈ 120 Blöcken um den Startchunk (Vanilla verweist Bauteile nur 8 Chunks weit): Röhre als
  Bogen mit 200–260° Gesamtdrehung, Ende achsparallel, dahinter Kuppel.
- Reihenfolge der Schreibdurchgänge: Röhrenmantel, Kuppelmantel (Kammerbasalt), Kammermäntel, Röhrenluft, Kammerluft,
  Kuppelluft, Loch + Schutthügel, Rippen, Spalten, Selenit, Siegelwand, Inhalt der Kammern, Ringe.
- Neue Blöcke: Selenit (Licht 7), Siegelbasalt (unzerstörbar, geplanter Tick: Spieler ≤ 4 Blöcke → Wand verschwindet),
  Kammerbasalt (unzerstörbar).
- Platzierung: `random_spread` (Abstand so, dass mit ≈ 30 % Mare etwa einer je 2.500² entsteht) + `concentric_rings`
  (3 Versuche 700–1.350 Blöcke vom Nullpunkt, Biomsuche nach Mare) für den ersten nahe am Nullpunkt; nur Mare,
  |z| ≤ 6.000.
- Beutetabelle `spacers:chests/lava_tube`; Texturen in `tools/textures.py`.
- Prüfen: Server (RCON) `/locate structure spacers:lava_tube`, Blöcke an Loch/Röhre/Kuppel lesen; Client-Bilder.

## Schritt 2 – Kern mit Phase 1

GeckoLib-Ikosaeder `spacers:core` (300 Leben, Bossleiste), Beschwörer-Block in der Kuppelmitte, Heimbereich, Trabanten
mit Regolith-Geschossen.

## Schritt 3 – Phasen 2 und 3, Belohnung

Gezeitensog, Schwerkraft-Umkehr, Finsternis mit Schattensplittern; Mondkern, Trophäe, Erfolg „Finsternis“; Kammerbasalt
wird nach dem Sieg zu Mare-Basalt.
