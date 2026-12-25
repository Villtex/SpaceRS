---
name: data-263
description: "JSON-Daten/Assets in src/main/resources für 26.3 schreiben und prüfen (Weltgen, Rezepte, Loot, Item-Modelle, render_type); bei Datenfehlern beim Start."
---

# Daten und Assets in 26.3

## Formate

Tutorials und ältere Mods zeigen noch die alten Formate (mittlere Spalte); in 26.3 gilt die rechte. Format vor dem
Schreiben immer an einer Vanilla-26.3-Datei prüfen (s. u.).

| Bereich | älter (Tutorials) | 26.3 |
|---|---|---|
| Worldgen | `worldgen/configured_feature/x.json` mit `"config": {…}`; BlockState `{"Name","Properties"}` | `worldgen/feature/x.json` flach; `"ns:id"` bzw. `{"id","properties"}` |
| Rezepte | Zutat `{"item"}`/`{"tag"}`/`[…]`, eigene `"type"`; Ergebnis `{"item"}` | `"ns:id"`/`"#tag"`/`["a","b"]` (mit Tags: `neoforge:compound`), `"neoforge:ingredient_type"`; `{"id"}` |
| Beute | `conditions`, `functions`, `"condition": typ`, `"function": typ`, `block_state_property` | `condition` (mehrere: `minecraft:all_of`/`terms`), `modifier`, `"type"`, `match_block` mit `blocks`/`state` |
| Umbenannt | `minecraft:chain` | `minecraft:iron_chain` (Vanilla-IDs prüfen, s. u.) |
| Item-Modelle | `models/item/x.json` mit `overrides` | zusätzlich `items/x.json`; `overrides` → `minecraft:condition`/`range_dispatch` |
| Eigene Block-Modelle | Blockmodell `"loader": "ns:x"` | Blockstate-Variante `{"type": "ns:x", …}` (Skill `render-api-263`, Blockstate-Modelle) |
| Render-Typ | `"render_type"` im Modell | entfällt (Ebene folgt der Textur); durchscheinend → Textur `{"sprite", "force_translucent": true}` |
| Rüstung | `textures/models/armor/<n>_layer_1/2.png` | `textures/entity/equipment/humanoid(_leggings)/<n>.png` + `equipment/<n>.json` |
| Platzierung | `minecraft:random_offset` (`xz_spread`, `y_spread`) | `minecraft:offset` mit IntProvidern `x`, `y`, `z` (z. B. `{"type":"minecraft:uniform","min_inclusive":-3,"max_inclusive":-1}`) |

Sonderfälle von Hand: Brennwert (Data-Map `neoforge:furnace_fuels` gibt es nicht mehr) → Item-Properties
`cookingFuel(ResourceKey<ContextIntProvider>)` + `data/<ns>/context_int_provider/cooking/<name>.json` (Kopie von Vanilla
`time_coal.json` mit anderem `left`).

## Gefahr: still ignorierte Schlüssel

26.3 meldet unbekannte Schlüssel oft **nicht**. Beutetabellen im alten Format laden ohne Fehler, aber `conditions`/`functions`
fehlen (nur eine Warnung „Unreachable entry“). Deshalb nach jeder neuen Datei Verhalten prüfen, nicht nur den Start:
- **Beute 26.3 (geprüft 13q):** Funktionen als `"modifier": [{"type": "minecraft:set_count", "count": …}]` (Pool und
  Eintrag), Bedingungen als **ein** Objekt `"condition": {"type": "minecraft:killed_by_player"}` (mehrere: `minecraft:all_of`
  mit `terms`). Mit `functions`/`function` fällt genau 1 Stück. Prüfen: `loot spawn x y z kill @e[type=…,limit=1]`.
  Alte Dateien umstellen: `python3 tools/loot_263.py <dateien…>`.
- Formate zuerst an Vanilla-26.3-Dateien ablesen: `unzip -q -o /root/.gradle/caches/neoformruntime/artifacts/minecraft_26.3_client.jar 'data/*' 'assets/minecraft/items/*' -d <scratchpad>/vdata`.
- Codec-Feldnamen ohne Quelle: `javap -c -p -cp $J <Klasse> | grep ldc` (so: BlockState-JSON `id`/`properties`).
- Vanilla-IDs prüfen: alle `"minecraft:…"`-Strings der Daten gegen `assets/minecraft/items` + `blockstates` des
  Client-Jars (Treffer ohne Gegenstück: Vanilla hat umbenannt).

Neue feste Blöcke ins Tag `minecraft:blocks_motion_in_heightmap` eintragen (sonst falsche Höhenkarten
`OCEAN_FLOOR`, Erze/Bauwerke fehlen still; Skill `planet-datapack`, „Erze und Features“).

## Prüfen

1. Server: `./gradlew :runServer` – Registry-Fehler stehen gesammelt nach `Registry loading errors` (ein Fehler bricht
   alles ab), Rezept-/Beute-Probleme als `WARN`. Nur filtern:
   `awk '/Registry loading errors/,/Failed to load datapacks/' run/server/logs/latest.log | grep -E "^>>|Caused by" | cut -c1-300`.
   Nach einem Datenfehler beendet sich der Prozess nicht immer (`Closing FML Loader`): `pkill -f net.neoforged`.
2. Verhalten per RCON (Skill `server-tests-263`): `place feature spacers:<feature> x y z`,
   `loot spawn x y z mine bx by bz minecraft:diamond_pickaxe[minecraft:enchantments={"minecraft:silk_touch":1}]`,
   Ofen mit Brennstoff und `data get block` (`lit_total_time`).
3. Client (Skill `headless-client`): `grep -iE "Missing|Unable to|Failed to load" run/client/logs/latest.log`;
   fehlende Item-Definitionen erscheinen erst beim Anzeigen (lila-schwarz) → Items per `/give` in die Hotbar,
   Screenshot.

## Laufzeitfehler beim ersten Start (gelöst)

- `Ingredients can't be empty` in einem statischen Feld → leere Zutat als eigene `ICustomIngredient` ohne Items
  (Typ unregistriert, nie serialisiert).
- `Block id not set` / `Item id not set`, wenn Properties außerhalb des Register-Lieferanten gebaut werden → im Lieferanten bauen
  (`BLOCKS.registerBlock(name, Block::new, props)` setzt die ID) bzw. `props.setId(ResourceKey.create(..))`. Folgefehler
  „Trying to access unbound value“ verschwinden mit.
- `logoFile` ist veraltet und bricht das Laden ab → `iconFile` (quadratisch) bzw. `bannerFile`.
- Client: `new RecipeManager(registryAccess)` scheitert (Client hat keine Rezept-Registry) → leere eingefrorene
  `MappedRegistry` übergeben.

## Tags, Händler, Karten (geprüft 06.12.2026, Ölfelder finden)

- `#minecraft:dirt` hat in 26.3 nur `dirt`, `coarse_dirt`, `rooted_dirt`. Gras, Podsol, Myzel: `#minecraft:grass_blocks`;
  „Boden der Oberwelt“ samt Schlamm und Moos: `BlockTags.SUBSTRATE_OVERWORLD`. Vanilla-Tags im Jar nachsehen:
  `unzip -p /root/.gradle/caches/neoformruntime/artifacts/minecraft_26.3_client.jar data/minecraft/tags/block/<tag>.json`.
- Tote Büsche bleiben nur auf `#minecraft:supports_dry_vegetation` stehen (eigene Blöcke dort eintragen).
- Händler-Angebote sind Daten: `data/<ns>/villager_trade/<pfad>.json` (`wants`, `additional_wants`, `gives`,
  `given_item_modifier`, `max_uses`, `reputation_discount`, `xp`, optional `merchant_predicate`), ins Angebot über
  den Tag `data/minecraft/tags/villager_trade/<beruf>/level_<n>.json`; das `trade_set` zieht `amount` zufällige davon.
  Vorlage: `data/minecraft/villager_trade/cartographer/3/emerald_and_compass_ocean_monument_map.json` im Jar.
- Eigene Erkundungskarte: eigenes `MapItem` mit `DataComponents.MAP_DECORATIONS = MapDecorations.EMPTY`, eigener
  `MapDecorationType(assetId, true, false)` (Registry `MAP_DECORATION_TYPE`), Bild `textures/map/decorations/<id>.png`
  (8×8), Struktur-Tag als `destination`. Modifier wie bei Monumentkarten (`exploration_map` + `filtered` auf
  `map_id`). Sucht nur in **noch nicht erzeugten** Chunks. Test ohne Händler: Karte in eine Kiste,
  `item modify block x y z container.0 {type:"minecraft:exploration_map",decoration:…,destination:…,search_radius:100}`
  (inline heißt der Schlüssel `type`, nicht `function`), dann `data get block … Items`.
- Kleinkram: `PushReaction` hat kein `DESTROY` mehr → `POPPED`; `Block.codec()` muss nicht überschrieben werden.
