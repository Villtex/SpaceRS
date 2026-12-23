# Teil 13zf: Ganymed-Kreaturen (Detailplan, 23.12.2026)

Entwurf: `docs/planeten/ganymed-kreaturen.md` (freigegeben: alle vier Arten, Feilspan im Spawner des Horchpostens). Code in `mob/GanymedeMob` nach dem
Muster von `mob/IoMob` (eigener Spawner, `strike` statt Vanillas Rückstoß), Modelle in `tools/textures.py` (`GANYMEDE_MOBS`).

1. **Modelle** (Vorschau mit `model_preview.py`, auch in den Posen):
   - `rift_spanner` Kluftspanner: Band aus acht Streifen zwischen zwei Ankerfüßen, leuchtender Knoten; der Renderer streckt es auf die Breite der Kluft.
   - `filing_swarm` Feilspan: 40 Splitter als eigene Bones um einen Kern; Posen Igel, Speer, Wand, zerstreut.
   - `tipping_slab` Kippscholle: schräge Eisplatte, flacher Leib mit breitem Maul darunter; kippt über ihre Ecken.
   - `light_kite` Lichtdrachen: Rautensegel am 20 Blöcke langen Faden, Ankerstein mit Maul.
2. **Kluftspanner:** misst beim Spawnen die Kluft (10–20), hängt quer darin; fängt Fallendes weich auf; Schleimball → Schleuder über den Rand.
3. **Feilspan:** Eisen am Körper verdoppelt die Sichtweite, ein geworfener Eisenbarren lenkt ab; harter Treffer zerstreut ihn 3 s (doppelter Schaden).
4. **Kippscholle:** liegt als Scholle, wer hinaufläuft, wird abgeworfen und von der Platte getroffen; Rüstung nur von oben und hinten.
5. **Lichtdrachen:** lockt, peitscht die Schnur um den, der zum Stein kommt; Stein losgeschlagen → trägt den Spieler davon.
6. **Spawner** `GanymedeMob.tick`, Spawner des Horchpostens füllen, Beute, Sprache, Eier, Tag; GameTests, Testserver, Testclient; Doku, Skills, Review, Push.
