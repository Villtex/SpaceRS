# Auftrag: Teil 13g – Gestrandeter Frachter ersetzt das Sondenwrack

Für: Sonnet, Aufwand **hoch** (eine Structure mit Plan, Writer und JUnit, Form als Rechnung; Vorlage LavaTube vorhanden),
neue Session. Erstellt: 10.12.2026.

## Ziel
Auf Phobos und Deimos liegt selten ein **gestrandeter Frachter** (≈ 28 × 11 × 10 Blöcke, drei Teile, 20–30° geneigt,
zwei Kisten). Er ersetzt das einfache Sondenwrack (`probe_wreck`), das entfernt wird. Kein Kampf, keine neuen Blöcke
oder Items.

## Zuerst lesen
- **Entwurf (freigegeben, nicht ändern):** `docs/planeten/phobos-wrack.md` – Gestalt, Regeln, Beute, Technik.
- Skills: `spacers-structures` (Plan als reine Rechnung, Writer je Chunk, 8-Chunk-Grenze, Registrierung, JUnit),
  `data-263`, `server-tests-263`, `headless-client` (Bilder). Jede unbekannte 26.3-Signatur mit `api-263-lookup` prüfen.
- Vorlage Structure: `src/main/java/de/spacers/world/LavaTube.java` (Struktur + Bauteil + Writer) und `LavaTubeLayout.java`
  (Plan), Test `LavaTubeLayoutTest`. Form als Funktion von Offsets: `world/MonolithFeature.inside`.
- Zu ersetzen: `world/ProbeWreckFeature.java`, `worldgen/feature|placed_feature/probe_wreck.json`,
  `neoforge/biome_modifier/probe_wreck.json`, Eintrag `probe_wreck` in `Content.java`, `loot_table/chests/probe_wreck.json`.
- Namen 26.3: `Blocks.STAINED_GLASS.blue()`, `Blocks.LIGHTNING_ROD.weathering().unaffected()`.

## Schritte
1. **Plan** `world/FreighterWreckLayout.java` (ohne Minecraft-Klassen): aus Seed die Lage (aufrecht / auf der Seite /
   auf dem Kopf), Spiegelung, Drehung (8 Richtungen), Neigung 20–30°. Liefert `block(dx, dy, dz)` als Art-Enum
   (NONE, HULL, EDGE, GLASS, BARS, CHAIN, BARREL, TRAPDOOR, NOZZLE, GLOW, WING, CRATER, DEBRIS, CHEST_CAPTAIN,
   CHEST_CARGO …) über drei Teile: Bug mit Kanzel im Krater, Mittelteil aufgerissen (nur ≈ halber Rumpf, Spanten aus
   Gitter/Kette, Fracht), Heck 8–12 Blöcke abgesetzt mit zwei Triebwerksglocken (eine glimmt: `shroomlight`), Leitwerk,
   ein Solarflügel flach daneben. Zackige Ränder durch feste Pseudo-Zufallsfunktion (wie `notch` im Monolithen).
   Krater 14 breit, Rand `blackstone`/`basalt`, Schleifspur 20–30 Blöcke mit Einzelteilen.
   **Alles ≤ 40 Blöcke (REACH) vom Ursprung**, genau **2 Kisten**.
2. **Struktur** `world/FreighterWreck.java` nach `LavaTube`: `simpleCodec`, `findGenerationPoint` mit
   `getBaseHeight(... WORLD_SURFACE_WG ...)`, ein Bauteil, das nur Seed/Ursprung/Höhe speichert (NBT), Writer in
   `postProcess` schreibt je Chunk nur, was in `box` liegt, mit `touches`-Vorprüfung. Beute über
   `RandomizableContainer.setBlockEntityLootTable`. Hüllen: `spacers:machine_casing`, Kanten `gray_concrete`, Staub
   `spacers:phobos_blue_dust`/`phobos_red_dust` am Krater. Registrieren (`STRUCTURE_TYPE`, `STRUCTURE_PIECE`) in `Content.java`.
3. **Daten:** `worldgen/structure/freighter_wreck.json` (alle vier Biome über Tag `has_structure/freighter_wreck`,
   `step` `surface_structures`), `worldgen/structure_set/freighter_wreck.json` mit `random_spread` (Abstand grob 40,
   Trennung 20 Chunks; so wählen, dass es selten ist, Wert in `docs/TODO.md` notieren).
4. **Beute** `loot_table/chests/freighter_captain.json` (3–5 Ziehungen: `spacers:titanium_ingot` 1–3,
   `spacers:oxygen_tank`, `spacers:helium3` 1–2, `spacers:fuel_bucket` selten, `minecraft:redstone`) und
   `freighter_cargo.json` (3–6: `minecraft:iron_ingot` 2–6, `minecraft:copper_ingot` 2–6, `spacers:oxygen_candle` 1–2,
   `minecraft:redstone` 2–8). Nur vorhandene Items.
5. **Alt entfernen:** `ProbeWreckFeature`, die drei `probe_wreck`-JSONs, `chests/probe_wreck.json` und den Eintrag in `Content`.
   `docs/PLAN.md`, `docs/TODO.md`, `README.md` und `docs/auftraege/teil13e-…` (Hinweis „ersetzt durch 13g“) anpassen.
6. **JUnit** `FreighterWreckLayoutTest`: genau 2 Kisten, alles ≤ 40 vom Ursprung, über 200 Seeds alle drei Lagen
   und alle 8 Richtungen kommen vor, Blockzahl in sinnvoller Spanne (z. B. 250–900), Neigung gemessen 20–30°.

## Nicht anfassen
- `PhobosTerrain`, Dimensions- und Biom-JSONs, Himmel (`client/SystemRenderer`), Monolith (`MonolithFeature`).
- Keine Kreaturen, keine neuen Blöcke oder Items.
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch (inkl. JUnit).
- Serverstart ohne Datenfehler (`awk '/Registry loading errors/,/Failed to load datapacks/' run/server/logs/latest.log` leer).
- Per RCON in neuer Welt: `execute in spacers:phobos run place structure spacers:freighter_wreck 300 100 300` nach
  `forceload add 260 260 340 340`; `data get block` auf beide Kisten zeigt `LootTable`.
- Bilder im Testclient (Skill `headless-client`): `docs/bilder/teil13g-frachter-*.png` (mindestens zwei Lagen, ein Blick
  von der Seite, ein Blick auf Heck mit glimmendem Triebwerk). Sieht es nach Entwurf aus (geneigt, unsymmetrisch, nicht
  rechteckig)? Sonst Form nachbessern.
- Status in `docs/PLAN.md` und `README.md`; `graphify update .`.

## Commit
`Teil 13g: Gestrandeter Frachter ersetzt das Sondenwrack auf Phobos und Deimos`; auf `main` pushen (CLAUDE.md, „Branches“).

## Ergebnis (10.12.2026, Sonnet)
Gebaut: `world/FreighterWreckLayout` (Plan), `world/FreighterWreck` (Structure), Daten, zwei Beutetabellen; `ProbeWreckFeature` und alle `probe_wreck`-Dateien entfernt. Build und JUnit grün, Server ohne Datenfehler, beide Kisten mit `LootTable`, Bilder `docs/bilder/teil13g-frachter-*.png` (zwei Lagen, Seite, Heck mit glimmendem Triebwerk).
Abweichungen: Das Heck hat eine eigene flachere Neigung (10–18°) und liegt auf dem Boden (mit der Hauptneigung schwebte es 14 Blöcke hoch); der Mittelteil ist deshalb 9 statt 11 Blöcke lang; „alles ≤ 40 Blöcke“ gilt waagerecht (die 8-Chunk-Grenze), nicht in der Höhe.
Offen (in `docs/TODO.md`): Häufigkeit im Spiel nicht gezählt; Schleifspur/Flügel folgen nicht der Neigung; Lage „auf dem Kopf“ nur im Plan getestet; Review mit `/ponytail-review` durch Opus.
