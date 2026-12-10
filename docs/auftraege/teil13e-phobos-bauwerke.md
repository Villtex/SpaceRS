# Auftrag: Teil 13e – Monolith und Sondenwracks auf Phobos und Deimos

> **Hinweis (10.12.2026):** Das Sondenwrack wurde durch den gestrandeten Frachter ersetzt (Teil 13g, `docs/auftraege/teil13g-wrack-frachter.md`). `ProbeWreckFeature` und `probe_wreck` gibt es nicht mehr.

Für: Sonnet, Aufwand **mittel** (zwei kleine Weltgen-Features nach Vorlage plus Daten, wenig eigene Logik), neue
Session. Erstellt: 09.12.2026 von Opus.

## Ziel
Auf Phobos steht genau ein **Monolith** (heller Felsblock, ≈ 12 Blöcke hoch) nahe dem Krater Stickney. Auf Phobos
und Deimos liegen selten **Sondenwracks**: zerschellte Raumsonden mit einer Kiste voller vorhandener Bauteile.
Kein Kampf, keine neuen Blöcke oder Items.

## Zuerst lesen
- Steckbriefe `docs/planeten/phobos.md` (Entscheidung 4) und `docs/planeten/deimos.md` – freigegeben, nicht ändern.
- Skills: `spacers-structures` (Abschnitt Platzierung, 8-Chunk-Grenze), `planet-datapack` (Abschnitt „Erze und
  Features“: Höhenkarten-Tag), `data-263`, `server-tests-263`. Jede unbekannte 26.3-Signatur mit `api-263-lookup`
  prüfen, nie raten.
- Vorlage Feature an fester Stelle: `src/main/java/de/spacers/world/MagmaChamberFeature.java` mit
  `data/spacers/worldgen/placed_feature/magma_chamber.json` und `neoforge/biome_modifier/mars_magma_chamber.json`;
  Registrierung der Feature-Typen in `src/main/java/de/spacers/Content.java` (dort nach `magma_chamber` suchen).
- Gelände: `src/main/java/de/spacers/world/PhobosTerrain.java` (`STICKNEY_X/Z`), `PhobosDensity.PHOBOS_HEIGHT`
  (Höhe lesen wie `MagmaChamberFeature` mit `sampleBlockValueUncached`, oder einfacher mit
  `level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, x, z)`).
- Kisten-Beutetabelle als Vorlage: `data/spacers/loot_table/chests/lava_tube.json`.

## Schritte
1. **Monolith** – `world/MonolithFeature.java` (Feature, `MapCodec.unit`), registriert als `spacers:phobos_monolith`.
   - Mitte fest bei x = −420, z = 140 (auf der bläulichen Auswurfdecke östlich von Stickney). Wie bei der
     Magmakammer: nur schreiben, wenn der dekorierte Chunk die Form berührt; nur Blöcke im eigenen Chunk setzen.
   - Form: aufrechter, unregelmäßiger Block aus `spacers:moon_stone` (hell gegen den dunklen Staub), Grundfläche
     etwa 5 × 4, nach oben schmaler, Spitze schräg, Gesamthöhe 12 über dem Boden, 3 Blöcke tief in den Boden
     eingelassen; Form fest (kein Zufall), damit sie über Chunkgrenzen nahtlos bleibt. Unten ein Ring aus
     `spacers:phobos_blue_dust` als Schutthaufen (1 Block hoch, Radius ≈ 4).
   - `placed_feature/phobos_monolith.json` ohne Platzierung (`"placement": []`), Biom-Modifier
     `phobos_monolith.json` für `spacers:phobos_plains` und `spacers:phobos_stickney`, Schritt
     `top_layer_modification`.
2. **Sondenwrack** – `world/ProbeWreckFeature.java`, registriert als `spacers:probe_wreck`, setzt um den
   Ursprung (Oberfläche aus der Höhenkarte):
   - Rumpf: liegender Quader ≈ 3 × 3 × 4 aus `spacers:machine_casing`, etwa ein Viertel der Blöcke fehlt
     (zufällig), leicht schräg in den Boden gesunken (eine Seite 1 Block tiefer).
   - Zwei Solarflügel: je 1 Block dicke Platten ≈ 2 × 5 aus `minecraft:blue_stained_glass`, eine abgebrochen
     (liegt 2–4 Blöcke daneben flach im Staub), Lücken darin.
   - Antennenmast: 3 × `minecraft:iron_bars` senkrecht oder umgeknickt, eine `minecraft:lightning_rod` an der Spitze.
   - Eine Schleifspur: 6–10 Blöcke lange, 2 breite Rinne (1 Block tief, Staub entfernt) hinter dem Rumpf.
   - Eine Kiste im Rumpf (`minecraft:chest`) mit Beutetabelle `spacers:chests/probe_wreck`
     (`RandomizableContainer.setBlockEntityLootTable` nachschlagen).
   - Alles innerhalb von 8 Blöcken um den Ursprung bleiben lassen; der Ursprung kommt aus `in_square`, also kann das
     Wrack über die Chunkgrenze reichen – das ist bei Features erlaubt (3×3-Chunks beschreibbar), aber nicht weiter.
   - `placed_feature/probe_wreck.json`: `rarity_filter` mit `chance` 400, `in_square`, `heightmap` `WORLD_SURFACE_WG`,
     `biome`. Biom-Modifier `probe_wreck.json` für alle vier Biome `spacers:phobos_plains`, `phobos_stickney`,
     `deimos_plains`, `deimos_streaks`, Schritt `surface_structures`.
3. **Beutetabelle** `data/spacers/loot_table/chests/probe_wreck.json` (3–5 Ziehungen), nur vorhandene Items:
   `spacers:titanium_ingot` (1–3), `minecraft:iron_ingot` (2–6), `minecraft:copper_ingot` (2–6), `minecraft:redstone`
   (2–8), `spacers:oxygen_tank` (1), `spacers:oxygen_candle` (1–2), `spacers:fuel_bucket` (1, selten),
   `spacers:helium3` (1–2, selten). Keine neuen Items (Nutzer: keine neue Stufe).
4. `docs/TODO.md` Abschnitt „Phobos und Deimos (Teil 13d)“: die Zeile „Monolith und Sondenwracks: Teil 13e“ durch das
   Ergebnis bzw. Offenes ersetzen.

## Nicht anfassen
- `PhobosTerrain`, die Dimensions- und Biom-JSONs, den Himmel (`client/SystemRenderer`).
- Keine Kreaturen (das ist Teil 13f, eigener Auftrag `teil13f-phobos-kreaturen.md`).
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch.
- Serverstart ohne Datenfehler (`awk '/Registry loading errors/,/Failed to load datapacks/' run/server/logs/latest.log`
  leer) und per RCON in einer **neuen Welt** (`rm -rf run/server/world` bei gestopptem Server):
  - `execute in spacers:phobos run forceload add -440 120 -400 160`, kurz warten, dann
    `execute in spacers:phobos run fill -426 60 134 -414 110 146 minecraft:glass replace spacers:moon_stone` meldet
    rund 100–200 Blöcke (der Monolith).
  - Ein Wrack finden: `execute in spacers:phobos run place feature spacers:probe_wreck 300 100 300` nach
    `forceload add 280 280 320 320` setzt eins; danach `data get block` auf die Kiste zeigt `LootTable`.
- Optional, wenn Zeit ist: Bild im Testclient (Skill `headless-client`) von Monolith und Wrack nach
  `docs/bilder/teil13e-monolith.png` und `teil13e-wrack.png`.
- Status in `docs/PLAN.md` (Statuszeile „13 Weitere Himmelskörper“, Abschnitt 13d–f) und `README.md` (Absatz zu
  Teil 13d um einen Satz ergänzen) eingetragen; `graphify update .`.

## Commit
`Teil 13e: Monolith und Sondenwracks auf Phobos und Deimos`; auf `main` pushen (Regeln in CLAUDE.md, „Branches“).

## Ergebnis
Gebaut: `MonolithFeature` (202 Blöcke, fest), `ProbeWreckFeature`, Feature-/Placed-Feature-/Biom-Modifier-JSONs, Beutetabelle
`chests/probe_wreck`. Am Server geprüft (Registry ohne Fehler, Monolith, Wrack mit `LootTable`). Bilder im Testclient: `docs/bilder/teil13e-monolith.png`, `teil13e-wrack.png`. Hinweis 26.3: `Blocks.STAINED_GLASS.blue()`, `Blocks.LIGHTNING_ROD.weathering().unaffected()`.
