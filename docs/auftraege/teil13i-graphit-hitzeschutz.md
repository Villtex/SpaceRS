# Auftrag: Teil 13i – Graphit-Stufe (Kohlefaser, Hochleistungstriebwerk) und Hitzeschutz für den Anzug

Für: Sonnet, Aufwand **mittel** (zwei Items, ein Triebwerk nach Vorlage, eine Datenkomponente und eine kleine
Änderung an der Temperaturregel; wenig eigene Logik), neue Session. Erstellt: 11.12.2026 von Opus.

## Ziel
Aus dem Merkur-Graphit wird **Kohlefaser**, daraus mit Olivin und Titan das **Hochleistungstriebwerk** (doppelter
Schub des Titan-Triebwerks bei gleichem Verbrauch). Aus dem **Magmakern** (Drop des Mars-Bosses) entsteht ein
**Hitzeschutz**, der den Raumanzug am Schmiedetisch so aufrüstet, dass er bis **500 °C** statt 150 °C hält: Damit
übersteht man den Merkur-Tag (430 °C).

## Zuerst lesen
- Steckbrief `docs/planeten/merkur.md` (freigegeben 11.12.2026; Entscheidungen 1A und 3A) – nicht ändern.
- Skills: `data-263` (Rezepte, Item-Modelle), `life-support` (Anzug, Temperatur), `spacers-style` (Texturen mit
  `tools/textures.py`), `server-tests-263` (RCON, Crafter, Schmiedetisch per FakePlayer nur falls nötig). Jede
  unbekannte 26.3-Signatur mit `api-263-lookup` prüfen, nie raten.
- Vorlagen im Code:
  - Triebwerk: `src/main/java/de/spacers/Content.java`, `TITANIUM_ENGINE` (Konstruktor `EngineBlock(p, schub,
    mB je Tick, Treibstoff)`), Daten: `recipe/titanium_engine.json`, `loot_table/blocks/titanium_engine.json`,
    `assets/spacers/{blockstates,models/block,items}/titanium_engine.json`, Tags `mineable/pickaxe`,
    `needs_stone_tool`, `blocks_motion_in_heightmap`, Fortschritt `advancement/main/titanium.json` (nur lesen).
  - Datenkomponente: `Content.OXYGEN` (`COMPONENTS.registerComponentType`).
  - Temperatur: `src/main/java/de/spacers/life/Heat.java` (`SUIT_MAX`, `bearable`, `onBreathe`),
    `src/main/java/de/spacers/client/ShipHud.java` (Zeile mit `Heat.bearable`), `life/SpaceSuitItem.isWornFully`.
  - Texturen: `tools/textures.py`, Funktion `mercury()` (dort steht schon `item/graphite`).

## Schritte
1. **Kohlefaser** `spacers:carbon_fiber` (einfaches Item, `ITEMS.registerSimpleItem` bei `GRAPHITE` in `Content`).
   Rezept `recipe/carbon_fiber.json`, formlos: 4 × `spacers:graphite` + 1 × `minecraft:string` → 2 Kohlefaser.
   Textur `item/carbon_fiber` in `mercury()`: dunkles Gewebe (Karomuster aus #2a2b2f/#3a3b40 mit hellen
   Glanzpunkten #6e7078), 32 × 32 wie die anderen.
2. **Hochleistungstriebwerk** `spacers:carbon_engine` direkt unter `TITANIUM_FUEL_TANK`:
   `new EngineBlock(p, 1_000_000, 4, () -> Content.HYDROGEN.get())`, Eigenschaften wie das Titan-Triebwerk,
   Block-Item registrieren. Kommentar: `// carbon tier (Teil 13i, docs/planeten/merkur.md): 2× the titanium thrust
   for the same fuel`. Rezept (geformt):
   ```
   K O K
   T E T
   K   K
   ```
   `K` = `spacers:carbon_fiber`, `O` = `spacers:olivine`, `T` = `spacers:titanium_ingot`,
   `E` = `spacers:titanium_engine`. Blockstate, Blockmodell und Item-Modell als Kopie des Titan-Triebwerks, nur mit
   eigenen Texturen (Titan-Texturen in `textures.py` suchen und in `mercury()` dunkel/kohlefaserfarben nachbauen).
   **Kein GeckoLib-Modell**: Schiffsblöcke bekommen den Maschinenstil gemeinsam in Teil 15b. Beutetabelle und die
   drei Tags wie beim Titan-Triebwerk. Namen: en „High-Performance Engine“, de „Hochleistungstriebwerk“.
3. **Hitzeschutz** `spacers:heat_protection` (Item, Seltenheit `RARE`, `fireResistant`). Rezept (geformt):
   ```
   K G K
   G M G
   K G K
   ```
   `M` = `spacers:magma_core`, `G` = `spacers:graphite`, `K` = `spacers:carbon_fiber` → 1 Hitzeschutz.
   Textur: orangeglühende Platte mit Graphitrand. Namen: en „Heat Protection Upgrade“, de „Hitzeschutz“.
4. **Datenkomponente** `spacers:heat_protected` vom Typ `Unit` (persistent mit `Unit.CODEC`, Netzwerk mit
   `StreamCodec.unit(Unit.INSTANCE)` – mit `api-263-lookup` prüfen), registriert wie `OXYGEN`.
5. **Schmiedetisch-Rezept** `recipe/space_suit_heat_protection.json`, Typ `minecraft:smithing_transform`:
   `template` = `spacers:heat_protection`, `base` = `spacers:space_suit`, `addition` = `spacers:carbon_fiber`,
   `result` = `{"id": "spacers:space_suit", "components": {"spacers:heat_protected": {}}}`. Vanilla übernimmt die
   Komponenten des Anzugs (Sauerstoff) – prüfen. Das Item `heat_protection` muss als Vorlage in den
   Schmiedetisch passen; falls 26.3 dafür ein Tag oder eine eigene Item-Klasse verlangt, im dekompilierten Code von
   `SmithingMenu`/`SmithingTransformRecipe` nachsehen. Tooltip am Anzug: wenn die Komponente da ist, eine Zeile
   „Heat protected (up to 500 °C)“ / „Hitzegeschützt (bis 500 °C)“ (Übersetzungsschlüssel in beiden lang-Dateien).
6. **Temperaturgrenze** in `Heat`: `SUIT_MAX` bleibt 150, neu `PROTECTED_MAX = 500`. Die Grenze gilt nur, wenn der
   volle Anzug getragen wird **und** das Anzugsteil `space_suit` (Brust) die Komponente hat. `bearable(t, suit)` so
   ändern, dass es die Obergrenze bekommt (z. B. `bearable(double t, LivingEntity e)` oder eine Hilfsmethode
   `Heat.maxFor(LivingEntity)`), und **beide** Aufrufer anpassen: `Heat.onBreathe` und `ShipHud`. Javadoc von
   `SUIT_MAX` („not Mercury's side of space“) entsprechend ergänzen.
7. Texturen mit `python3 -c "import sys; sys.path.insert(0,'tools'); import textures; textures.mercury()"` aus dem
   Projektordner erzeugen (nicht aus `tools/` heraus, sonst landen sie unter `tools/src`).

## Nicht anfassen
- Gelände, Dimension und Blöcke des Merkurs (`world/Mercury*`, `data/spacers/**/mercury*`).
- Werte der vorhandenen Triebwerke und Tanks, Kreaturen, Schiffsphysik.
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` beim Thema notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch.
- Serverstart ohne Datenfehler (`grep -E "ERROR|Exception" run/server/logs/latest.log`; der Fehler
  „No key layers“ kommt von `level-type=flat` in `server.properties` und ist harmlos).
- Am Server (RCON, Crafter wie im Skill `server-tests-263`): Kohlefaser-, Triebwerks- und Hitzeschutz-Rezept liefern
  das Ergebnis.
- Am Server, Merkur mittags (`time set 18000`, Uhr läuft mit 72.000 Ticks je Tag): ein Rüstungsständer oder Zombie
  mit vollem Anzug **ohne** Komponente brennt; derselbe mit `space_suit[spacers:heat_protected={}]` brennt nicht
  (`data get entity … Fire`, Kreatur direkt nach dem Spawnen lesen; ein Schwein erstickt im Vakuum nach wenigen
  Sekunden). Den Anzug per `item replace entity … armor.chest with spacers:space_suit[spacers:heat_protected={}]`
  anziehen.
- Schmiedetisch-Rezept: wenigstens per `/recipe give` + Rezeptliste geladen (im Log kein Fehler); wenn möglich mit
  einem FakePlayer-Testbefehl (nicht committen) Komponente und Sauerstoff am Ergebnis prüfen.
- Status in `docs/PLAN.md` (Zeile „13 Weitere Himmelskörper“ und der Punkt **13i** im Abschnitt Teil 13) und in
  `README.md` eingetragen; offene Punkte in `docs/TODO.md` unter „Merkur-Gelände (Teil 13h)“ bzw. einem neuen
  Abschnitt „Graphit-Stufe (Teil 13i)“.
- Festlegungen (z. B. Kohlefaser-Rezept, JSON-Modell statt GeckoLib) mit Datum in `docs/ENTWURF.md`, Abschnitt 12.

## Commit
`Teil 13i: Kohlefaser, Hochleistungstriebwerk und Hitzeschutz für den Anzug (bis 500 °C)`; danach
`graphify update .`, auf `main` pushen (Regeln in CLAUDE.md, Abschnitt „Branches“).

## Ergebnis (11.12.2026)
Alle sieben Schritte gebaut: `carbon_fiber`, `carbon_engine` (JSON-Modell, dunkle Texturen aus den Titan-Texturen in `mercury()`), `heat_protection`,
Komponente `spacers:heat_protected`, Schmiedetisch-Rezept, Tooltip am Anzug, `Heat.bearable(t, LivingEntity)` mit `PROTECTED_MAX = 500`
(Aufrufer `Heat.onBreathe` und `ShipHud` angepasst). Geprüft am Server: die drei Crafter-Rezepte liefern; Merkur-Mittag: Kuh ohne Anzug und mit Anzug
ohne Komponente brennt, mit Komponente nicht (Husk taugt nicht: Untote atmen laut Tag `can_breathe_under_water` und sind von der Regel ausgenommen);
Schmiedetisch-Rezept per temporärem Befehl: Ergebnis hat `heat_protected` und behält den Sauerstoff. Offen: siehe `docs/TODO.md`, „Graphit-Stufe (Teil 13i)“.
