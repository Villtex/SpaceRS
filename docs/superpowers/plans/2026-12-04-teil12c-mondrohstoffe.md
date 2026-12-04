# Teil 12c – Mondrohstoffe, Titan, Akku/Kabel – Detailplan

> Ausführung: nativ in dieser Session (superpowers:executing-plans), Prüfung am Testserver per RCON.

**Ziel:** Auf dem Mond gibt es Eisen, Ilmenit, Mondeis und Helium-3; aus Ilmenit wird Titan, daraus ein besseres
Triebwerk, ein größerer Tank und Sauerstoffflaschen; Mondeis gibt Wasser; Akku und Kabel verbinden Panels und Maschinen.

**Spec:** `docs/planeten/mond.md` (Rohstoffe), `docs/PLAN.md` Teil 12, `docs/TODO.md` (Grundkette).

## Festlegungen (in `docs/ENTWURF.md` 12 eintragen)

| Ding | Wert |
|---|---|
| Mond-Eisenerz `moon_iron_ore` | ersetzt Mondgestein, 10 Adern × 9 je Chunk, y 0–100; gibt Roheisen (Glück wie Vanilla) |
| Ilmenit `ilmenite_ore` | ersetzt Mare-Basalt (nur Mare), 12 Adern × 8, y 0–80; gibt Roh-Ilmenit |
| Helium-3-Regolith `helium3_regolith` | ersetzt Regolith, 40 Adern × 8, y 55–130 (nur die obersten 3 Blöcke sind Regolith); Schaufel; gibt 1–2 Helium-3 (Item, Verwendung ab 12b/später) |
| Mondeis `moon_ice` | nur Polgebiet (|z| > 7.500, Platzierungsfilter `spacers:polar`), ersetzt Regolith/Gestein/Basalt, 12 Adern × 16, y 30–80 (Kraterböden und darunter); Spitzhacke |
| Titan | Roh-Ilmenit schmelzen (Ofen 200 Ticks, Hochofen 100) → Titanbarren |
| Mondeis → Wasser | Formloses Rezept Mondeis + Eimer → Wassereimer |
| Titan-Triebwerk | 500 kN, 4 mB/Tick bei vollem Schub (25 % sparsamer je kN als das Raketentriebwerk) |
| Titan-Tank | 64.000 mB |
| Sauerstoffflasche | Item mit 600 s Sauerstoff (Komponente `spacers:oxygen`); leert sich, wenn der Anzug leer ist (Flaschen im Inventar der Reihe nach), füllt sich in Luft wie der Anzug, wenn der Anzug voll ist |
| Akku | 200.000 FE, nimmt an allen Seiten außer vorn (max. 200 FE/Tick), gibt vorn ab (max. 200 FE/Tick); Klick zeigt Ladung |
| Kabel | ohne Speicher und Block-Entity; Strom, der in ein Kabel geht, sucht im Netz (≤ 512 Kabel) Abnehmer und verteilt der Reihe nach |

## Aufgaben

1. **Erze und Weltgenerierung:** Blöcke, Items (Roh-Ilmenit, Titanbarren, Helium-3), Beutetabellen, Werkzeug-Tags,
   `configured_feature`/`placed_feature` (Typ `minecraft:ore`), Biome-Features Schritt 6, `PolarFilter`
   (`PlacementFilter`, Codec `MapCodec.unit`), Rezepte (Schmelzen, Eis → Wasser). Texturen in `tools/textures.py`.
   Prüfen: Testserver, `/locate`-los per `fill`-Zählung: im Mond-Chunk Erz vorhanden (`execute if blocks`/Zählskript),
   Mondeis nur bei |z| > 7.500.
2. **Titan-Stufe:** `EngineBlock(thrust, fuelPerTick)` statt Konstanten, `Engine`-Record trägt den Schub;
   `FuelTankBlock(capacity)`, Block-Entity liest die Kapazität vom Block; HUD-Kapazität summiert je Tank. JUnit nur,
   wenn `Thrust` sich ändert (tut es nicht). Prüfen per RCON: Schiff mit Titan-Triebwerk schwebt, Tank fasst 64.000.
3. **Sauerstoffflasche:** Item, Rezept (Titan + Glas), `Air.onBreathe` nimmt bei leerem Anzug aus Flaschen und füllt
   sie in Luft nach. Prüfen per RCON (Schwein kann keine Flaschen tragen → Spieler im Client oder FakePlayer: Spieler
   im Client).
4. **Akku und Kabel:** `BatteryBlock`/`BatteryBlockEntity`, `CableBlock` (6 Verbindungs-Eigenschaften, Multipart-Modell),
   Capabilities, Rezepte. Prüfen per RCON: Panel → Kabel (10 Blöcke) → Akku → Kabel → Sauerstofferzeuger; Ladung
   steigt bei Tag, Erzeuger dicht in der Nacht.
5. **Fortschritte und Freischaltung:** „Titan“ (Titanbarren) unter „Ein kleiner Schritt“, Rezepte über Eisen bzw.
   Titanbarren freischalten. Sprachdateien en_us/de_de.
6. **JEI/Jade prüfen:** Jars in `run/client/mods`, Client starten, Rezept und Jade-Anzeige ansehen (wenn die
   Rechteprüfung es erlaubt; sonst in `docs/TODO.md`).
7. **Abschluss:** Status in PLAN/README, TODO, Entwurf 12, Skill `spacers-machines` (Akku/Kabel, Erz-Features),
   `/ponytail-review`, `graphify update .`, Commit, Push.

## Review Focus

- Kabel-Netz, das einen Akku mit sich selbst verbindet: darf keine Energie erzeugen oder endlos rekursieren.
- Kabel ohne Abnehmer: Panel verliert den Strom ohne Fehler.
- Alte Welten: bestehende Tanks behalten ihren Inhalt (gleiches NBT), Raketentriebwerk unverändert 200 kN.
- Flaschen im Inventar, Anzug nicht vollständig: Flaschen dürfen nicht verbraucht werden.
- Mondeis darf nicht in den Ankunftsbreiten (|z| ≤ 7.500) erscheinen.
