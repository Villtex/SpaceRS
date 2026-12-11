# Teil 17d – Server-Tests nachholen (Detailplan, 11.12.2026)

> Ausführung: selbst in dieser Session (superpowers:executing-plans).

**Ziel:** Die in `docs/PLAN.md` 17d genannten ungeprüften Stellen ohne echten Spieler prüfen; was dabei als Fehler
auffällt, im Hauptcode beheben. Nichts Neues bauen.

## Dateien

- `src/main/java/de/spacers/ServerTests.java` (neu, wie `MothTests`): GameTests
  - `electrolyzer_facings`: Elektrolyseur in allen vier Richtungen aufbauen → `FORMED`; Akku am Kabel an den
    Energie-Anschluss, Wasser in den Wasser-Anschluss → Wasserstoff entsteht.
  - `oxygen_glass_box`: Erzeuger mit Energie im Glaskasten → `SEALED`, Position innen `inSealedRoom`; eine Scheibe weg →
    nicht mehr dicht.
  - `graphite_eater_anger` / `frost_eater_anger`: Mock-`ServerPlayer` baut Graphit-Erz bzw. Metallreif ab
    (`gameMode.destroyBlock`) → Fresser in der Nähe hat ihn als Ziel.
  - `slinger_with_lava`: `Slinger.comeWithLava` an Lava → Schlinger erscheint.
- `Content.java`: Beschwörer ohne `.replaceable()` (ein gesetzter Block löschte ihn, der Kern kam nie).
- `mob/Core.java`: überflüssige Overrides (Persistenz doppelt, Fallschaden bei Schwebern) entfernen.
- `SpaceRS.java`: `ServerTests.register`.

## RCON (Server, Mond/Venus/Phobos)

1. Mond nachts: Schwein im dichten Glaskasten mit Erzeuger vs. Schwein draußen (Luft und Temperatur);
   Werfer mit Wassereimer → Wasser verdampft (`water_evaporates`).
2. Licht-„Schatten“ nach `disassemble`+`assemble` (Lichtwert per `location_check`-Prädikat).
3. Item auf Floß nach `ship move` (mehrfach); Wolkenqualle an der Leine auf einem Schiff.
4. Häufigkeit: `locate` auf einem Raster (Skript), eindeutige Fundorte je Fläche: Frachter (Phobos), Eisstation (Mond),
   Kapsel, Schwefelmine (Venus); Schwefelmine mit Strom (Maschinenhaus).
5. Venus-Höhenkarte y ≈ −61: Ursache im Generator suchen.

## Mit Testclient (nur wenn Zeit): Spawns Deimos/Merkur-Höhlen, Statistik „Sprünge“.
