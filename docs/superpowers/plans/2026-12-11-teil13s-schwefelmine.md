# Teil 13s – Schwefelmine am Vulkan (Detailplan, 11.12.2026)

> Ausführung: selbst in dieser Session (superpowers:executing-plans).

**Ziel:** Struktur `spacers:sulfur_mine` am Hang von Schildvulkanen und Schwefelfeldern: Förderturm über Schacht,
dichtes Maschinenhaus, Schienenbrücke zur Halde, Stolleneingang; darunter ein Stollennetz mit 3–5 Kammern
(2 Säureläufer-Spawner, Erz, Geysir am Ende).

**Entwurf:** `docs/planeten/venus-bauwerke.md` Abschnitt 2, Fragen 2 A und 3 A.

**Aufbau:** wie Eisstation (Hang, lokale Achsen u bergauf / v quer, ein Bauteil, `kind(u, y, v)`) + Netz auf einem
Raster (Knoten alle 12 Blöcke, 6 × 7), zufälliger Baum + 1–2 Schleifen + Sackgassen-Stummel. Mine-Luft ist je Säule ein
Intervall, die Ausmauerung = Nachbarzelle von Luft (Stollen: Venusziegel, Kammern: Basalt mit Schwefel/Tellur).

## Dateien

- `world/SulfurMineLayout.java` – Plan (rein): `kind(u,y,v)`, `ground(u,v)`, `heap(u,v)`, `footing(u,y,v)`,
  Listen `carts`, `runners`; `valid`.
- `world/SulfurMine.java` – Struktur + Bauteil (Hangsuche aus `IceStation`, Biome VOLCANO/SULFUR über `VENUS_REGION`).
- Daten: `worldgen/structure`, `structure_set` (random_spread 32/12), Biom-Tag, `loot_table/chests/venus_mine.json`.
- `Content.java`: Registrierung.
- Test `SulfurMineLayoutTest`: über 300 Seeds gültig, 3–5 Kammern, genau 1 Geysir-Kammer an einem Stollenende,
  2 Spawner, alles innerhalb `REACH`, Netz zusammenhängend (Flutfüllung vom Eingang erreicht Spawner, Kisten, Geysir,
  Schacht), Maschinenhaus dicht, Geysir in mehreren Richtungen.

## Schritte

1. Layout + Test, `./gradlew test --tests '*SulfurMine*'`.
2. Struktur, Daten, Registrierung; `compileJava`; commit „work in progress“.
3. Server: `locate`, `place structure`, Kisten/Spawner/Loren per RCON.
4. Client: Bilder von drei Seiten + Stollen, nachbessern.
5. Doku (PLAN, README, TODO, ENTWURF 12), Review, Skill, graphify, push.
