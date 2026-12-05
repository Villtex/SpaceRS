# Teil 13c – Mars-Kreaturen (Detailplan, 05.12.2026)

Entwurf `docs/planeten/mars-kreaturen.md` (freigegeben 05.12.2026): vier Feinde, Luftmolch, Magmakammer-Koloss im
großen Vulkan, Spawnen im Dunkeln.

## Schritte

1. **Hohlräume im Gelände (`world/MarsCaves`, reine Rechnung + JUnit):** je Säule Luft-Intervalle für Lavaröhren
   (unter `pitChains`, gleiche Achse und Tiefe), Eishöhlen (Polkappen und Bodeneis), Schlot mit Wendelrampe und
   Magmakammer unter der tiefsten Caldera des Vulkans bei (3.500, 3.500). Ausgabe als 3D-Dichtefunktion
   `spacers:mars_caves`, im Router `min(Gelände, Höhlen)`. Olivin an Röhrenwänden, Lava/Basalt/Säulen in der Kammer
   über ein Feature. Prüfen: Karten/Schnitte aus der Rechnung, RCON-Stichproben.
2. **Feinde (`mob/MarsMob`, Muster `DungeonMob`):** Rostkriecher, Röhrenwurm (abtauchen/auftauchen, packen),
   Staubweber (Staubnetz-Block), Reifschweber (Frieren). Modelle/Texturen/Animationen über `tools/textures.py`.
   Spawn-Regeln: Biom-Attribut `natural_mob_spawns` + Platzierung „kein Himmel, dunkel“.
3. **Luftmolch:** `Animal`, Futter Perchlorat, Leine, Sauerstoff-Abgabe mit Pause.
4. **Koloss:** Muster `Core`/`CoreSummonerBlock`; Phasen, Lava steigt/sinkt, Fontänen, Altar zum Neu-Rufen,
   Kammergestein, Magmakern, Trophäe, Beute, Erfolg.
5. **Prüfen, Doku, Skills, Review, Push** je Schritt als Zwischenstand.
