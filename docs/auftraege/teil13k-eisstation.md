# Auftrag: Teil 13k – Verlassene Eisstation in den Polkratern des Merkurs

Für: Sonnet, Aufwand **hoch** (Structure mit Plan, Writer und JUnit, Form als Rechnung, Lage am Kraterrand; Vorlage
`FreighterWreck` vorhanden), neue Session. Erstellt: 11.12.2026 von Opus.

## Ziel
In den Polgebieten des Merkurs (|z| > 11.000) steht etwa eine **verlassene Eisstation** je 3.000 × 3.000 Blöcke: ein
dichtes Wohnmodul mit Luftschleuse in der Kraterwand, ein schief geknickter Bohrturm am Rand, ein Förderarm hinunter
zum freigelegten Eis, zwei Kisten, ein **Glutgräber-Spawner** im Förderschacht, ein einziges glimmendes Licht.

## Zuerst lesen
- **Entwurf (freigegeben, nicht ändern):** `docs/planeten/merkur-station.md` – Gestalt, Beute, Entscheidungen
  (Frage 1 A: mehrere; Frage 2 B: Glutgräber-Spawner).
- Skills: `spacers-structures` (Plan als reine Rechnung, Writer je Chunk, Registrierung, Spawner, JUnit), `data-263`,
  `server-tests-263`, `headless-client`, `life-support` (dichter Raum, Sauerstofferzeuger). Jede unbekannte
  26.3-Signatur mit `api-263-lookup` prüfen, nie raten.
- Vorlage: `world/FreighterWreck.java` + `world/FreighterWreckLayout.java` + `FreighterWreckLayoutTest` (genauso
  aufbauen: ein Bauteil, Form als Funktion `(dx, dy, dz) → Art`, gedreht/gespiegelt).
- Gelände: `world/MercuryTerrain.java` (`POLE = 11_000`, Biom `mercury_polar` = Boden der Polkrater mit Eis unter Kruste).

## Schritte
1. **Plan** `world/IceStationLayout.java` (ohne Minecraft-Klassen): aus Seed Drehung (8 Richtungen für den
   Förderarm), Spiegelung (Modul links/rechts vom Bohrturm). Liefert `kind(dx, dy, dz)` als Enum (NONE, AIR, HULL,
   EDGE, GLASS, DOOR_LOWER/UPPER, BUTTON, BED, GENERATOR, BARS, CHAIN, RAIL, PANEL, LANTERN, SPAWNER,
   CHEST_SUPPLIES, CHEST_TOOLS, ICE …). Teile wie im Entwurf: Wohnmodul (Röhre ≈ 9 × 5 × 5 innen, Luftschleuse aus
   zwei Eisentüren mit Knopf innen und außen, 2 Betten, Kiste Vorräte, toter `spacers:oxygen_generator`, Fenster,
   **eine** `soul_lantern` über einem Pult), Bohrturm 10–14 hoch, ab halber Höhe 20–35° geknickt (Gitter + Ketten),
   Solarflügel (einer abgebrochen am Boden), Förderarm schräg 12–20 Blöcke hinab (Gitter/Schienen) bis zu einem
   offenen Schacht 3 × 3 im Eis mit **Spawner** am Grund und Kiste Werkzeug daneben. Zackige Bruchkanten über eine
   feste Pseudo-Zufallsfunktion. **Alles ≤ 40 Blöcke waagerecht vom Ursprung**, genau **2 Kisten**, genau **1 Spawner**.
2. **Struktur** `world/IceStation.java` nach `FreighterWreck`. `findGenerationPoint`: |z| < 11.000 → leer; im Umkreis
   von 32 Blöcken die Stelle mit dem größten Höhenunterschied auf 12 Blöcke suchen (`getBaseHeight(…
   WORLD_SURFACE_WG …)`, Raster 4) = Kraterrand; das Modul liegt im Hang (oben), der Förderarm zeigt bergab zum
   Kraterboden. Der Ursprung (für die Biomprüfung) muss im Biom `mercury_polar` liegen. Blöcke: Hülle
   `spacers:machine_casing`, Kanten `gray_concrete`, Boden innen `spacers:mercury_bricks`, Eis `spacers:polar_ice`.
   Luft im Modul wirklich als Luft schreiben (Gelände ausschneiden). Spawner: `Blocks.SPAWNER`, dann
   `SpawnerBlockEntity#setEntityId(Content.GLOW_BURROWER.get(), random)`. Registrieren in `Content.java`.
3. **Daten:** `worldgen/structure/ice_station.json` (Biom-Tag `has_structure/ice_station` = `spacers:mercury_polar`,
   `step` `surface_structures`), `worldgen/structure_set/ice_station.json` mit `random_spread`. Abstand so wählen,
   dass im Polgebiet etwa eine je 3.000 × 3.000 Blöcke steht (nur Startpunkte im Polkrater-Biom zählen; Startwert
   spacing 48, separation 20 Chunks, am Server mit `locate` nachmessen) und den Wert in `docs/TODO.md` notieren.
4. **Beute** `loot_table/chests/ice_station_supplies.json` (3–5 Ziehungen: `spacers:oxygen_candle` 1–3,
   `spacers:oxygen_tank`, `minecraft:bread` 2–5, `minecraft:cooked_beef` 1–3, `spacers:fuel_bucket` selten) und
   `ice_station_tools.json` (3–5: `minecraft:iron_pickaxe` beschädigt, `minecraft:diamond_pickaxe` selten und
   beschädigt, `spacers:graphite` 2–6, `spacers:carbon_fiber` selten 1–2, `minecraft:copper_ingot` 2–6,
   `minecraft:redstone` 2–8). Nur vorhandene Items.
5. **JUnit** `IceStationLayoutTest`: genau 2 Kisten, genau 1 Spawner, alles ≤ 40 waagerecht, über 200 Seeds alle 8
   Richtungen und beide Spiegelungen; Wohnmodul dicht: jede AIR-Zelle im Modul hat als Nachbarn nur AIR, Wand, Tür,
   Glas, Bett, Pult o. Ä., nie NONE (also kein Loch nach außen außer über die Schleusentüren).

## Nicht anfassen
- `MercuryTerrain`, Biome, Himmel (`client/SystemRenderer`), Merkur-Kreaturen (`mob/MercuryMob`).
- Keine neuen Blöcke, Items oder Kreaturen. Keine Entwurfsentscheidungen: Unklares in `docs/TODO.md` notieren.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch (inkl. JUnit).
- Serverstart ohne Datenfehler (`awk '/Registry loading errors/,/Failed to load datapacks/' run/server/logs/latest.log` leer).
- RCON: `execute in spacers:mercury run locate structure spacers:ice_station` findet eine (in neuer Welt);
  dort `forceload`, `data get block` auf beide Kisten zeigt `LootTable`, der Spawner `spacers:glow_burrower`.
- Prüfung dicht: Sauerstofferzeuger im Modul mit Strom (`data merge`) → Schwein im Modul ohne Anzug erstickt nicht.
- Bilder im Testclient: `docs/bilder/teil13k-eisstation-*.png` (Übersicht vom Kraterrand, Wohnmodul innen mit dem
  Licht, Förderarm zum Eis). Sieht es nach Entwurf aus (schief, gebrochen, nicht rechteckig)? Sonst nachbessern.
- Status in `docs/PLAN.md` (unter Merkur als 13k) und `README.md`; `graphify update .`.

## Commit
`Teil 13k: Verlassene Eisstation in den Polkratern des Merkurs`; auf `main` pushen (CLAUDE.md, „Branches“).

## Ergebnis (11.12.2026, von Opus selbst gebaut)
Siehe `docs/PLAN.md`, Merkur, 13k. Abweichungen: 4 statt 8 Richtungen; Häufigkeit `random_spread` 56/28.
