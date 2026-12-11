# Auftrag: Teil 13n – Tellur und Schwefel nutzbar machen

Für: Sonnet, Aufwand mittel (ein Block nach vorhandener Vorlage mit kleiner Logikänderung, sonst Daten/JSON), neue
Session. Erstellt: 11.12.2026 von Opus.

## Ziel
Tellur und Schwefel von der Venus bekommen einen Zweck: Aus Tellur baut man ein **Hochleistungs-Solarpanel** mit
doppelter Leistung, aus Schwefel **Schießpulver** und **Schwefelsäure** (Steckbrief `docs/planeten/venus.md`, Zeile
„Rohstoffe“ und Entscheidung 5A). Abbau und Drops gibt es schon (Tellur-Erz, Metallreif, Schwefelkruste); nichts davon
ändern.

## Zuerst lesen
- Skills: `data-263` (Rezepte, Modelle, Loot, Tags), `spacers-style` (Texturen mit `tools/textures.py`),
  `server-tests-263` (Prüfen per RCON). Jede unbekannte 26.3-Signatur mit `api-263-lookup` prüfen, nie raten.
- Vorlage im Code: `src/main/java/de/spacers/power/SolarPanelBlock.java`, Registrierung in
  `src/main/java/de/spacers/Content.java` (`SOLAR_PANEL`, `SOLAR_PANEL_BE`, `ITEMS.registerSimpleBlockItem(SOLAR_PANEL)`),
  Daten `solar_panel` in `assets/spacers/{blockstates,models/block,items}`, `data/spacers/{recipe,loot_table/blocks}`,
  Tag `data/minecraft/tags/block/mineable/pickaxe.json`.

## Entscheidungen (schon getroffen, nicht ändern)
- **Hochleistungs-Solarpanel** `spacers:advanced_solar_panel`: genau wie das Solarpanel, aber **doppelte Leistung**
  überall (Erde 40 FE/t statt 20 zur Mittagszeit, Venus 4 statt 2, Merkur und Mars entsprechend). Name en
  „High-Efficiency Solar Panel“, de „Hochleistungs-Solarpanel“. Zellen dunkel grünschwarz (Cadmiumtellurid-Dünnschicht),
  Rest wie das Solarpanel.
- **Rezept Hochleistungs-Solarpanel** (shaped): Solarpanel in der Mitte, Tellur oben, links, rechts und unten
  (`" T "`, `"TST"`, `" T "`, T = `spacers:tellurium`, S = `spacers:solar_panel`).
- **Schießpulver** (shapeless): 1 `spacers:sulfur` + 1 aus Tag `#minecraft:coals` → 2 `minecraft:gunpowder`.
  Rezept-ID `spacers:gunpowder_from_sulfur`.
- **Schwefelsäure** `spacers:sulfuric_acid` (Item, stapelbar bis 16; en „Sulfuric Acid“, de „Schwefelsäure“; Flasche
  mit gelblich-klarer Flüssigkeit). Rezept (shapeless): 2 `spacers:sulfur` + 1 `minecraft:water_bucket` +
  1 `minecraft:glass_bottle` → 1 `spacers:sulfuric_acid`. Der leere Eimer bleibt im Raster (macht Vanilla selbst).
  Die Säure hat **noch keinen Nutzen** (später bessere Akkus, eigener Teil): dafür nichts bauen.

## Schritte
1. `SolarPanelBlock`: Feld `private final int factor` und Konstruktor `SolarPanelBlock(Properties p, int factor)`.
   In `tick` die Leistung mit dem Faktor des Blocks multiplizieren
   (`int left = output(level, pos) * ((SolarPanelBlock) state.getBlock()).factor;`). `output` selbst nicht ändern.
   Javadoc der Klasse um einen Halbsatz zum Faktor ergänzen.
2. `Content.java`: `SOLAR_PANEL` mit `p -> new SolarPanelBlock(p, 1)` registrieren, daneben
   `ADVANCED_SOLAR_PANEL = BLOCKS.registerBlock("advanced_solar_panel", p -> new SolarPanelBlock(p, 2), () -> metal().noOcclusion())`;
   Block-Item wie beim Solarpanel; `SOLAR_PANEL_BE` gilt für beide Blöcke
   (`new BlockEntityType<>(SolarPanelBlock::newTicker, SOLAR_PANEL.get(), ADVANCED_SOLAR_PANEL.get())`).
   `SULFURIC_ACID = ITEMS.registerSimpleItem("sulfuric_acid", () -> new Item.Properties().stacksTo(16))` (Signatur mit
   `api-263-lookup` prüfen, Muster wie die anderen `registerSimpleItem` in `Content.java`). Beide in die Kreativ-Tab
   der Mod eintragen, gleich neben Solarpanel bzw. Schwefel (dort nachsehen, wie die Tab befüllt wird).
3. Texturen in `tools/textures.py`: in `solar_panel()` zusätzlich `block/advanced_solar_panel_top` mit gleichem Aufbau,
   Zellen in `"1d2b24"` / Kante `"2f4a3c"` / Glanzpunkt `"5e8a6e"`; neue Funktion oder Zeilen für
   `item/sulfuric_acid` (Flasche wie Vanilla-Trank, Inhalt `"d9d23a"` halbhell). Skript **aus dem Repo-Wurzelordner**
   laufen lassen (`python3 tools/textures.py`), sonst landen die Bilder in `tools/src/...`.
4. Daten (Muster jeweils `solar_panel` bzw. vorhandene Items):
   - `assets/spacers/blockstates/advanced_solar_panel.json` (Kopie, Modell `spacers:block/advanced_solar_panel`).
   - `assets/spacers/models/block/advanced_solar_panel.json`: nur `"parent": "spacers:block/solar_panel"` und
     `textures` mit `cells` und `particle` = `spacers:block/advanced_solar_panel_top`.
   - `assets/spacers/items/advanced_solar_panel.json`, `assets/spacers/items/sulfuric_acid.json` (+ Item-Modell, wie bei
     `sulfur`).
   - `data/spacers/loot_table/blocks/advanced_solar_panel.json` (Kopie), Eintrag in `mineable/pickaxe.json`.
   - Rezepte `data/spacers/recipe/advanced_solar_panel.json`, `gunpowder_from_sulfur.json`, `sulfuric_acid.json`.
   - Sprachdateien `en_us.json` und `de_de.json`: `block.spacers.advanced_solar_panel`, `item.spacers.sulfuric_acid`.
5. Doku: `docs/PLAN.md` Teil 13n als erledigt markieren (Liste bei der Venus und Statuszeile „13 Weitere Himmelskörper“
   in der Tabelle, kurz wie bei 13l/13m), `README.md` eine Zeile „Teil 13n, …“ unter Teil 13m, `docs/ENTWURF.md`
   Abschnitt 12 ein Eintrag mit Datum (Faktor statt eigener Klasse; Säure noch ohne Nutzen). In `docs/TODO.md`
   notieren: „Schwefelsäure verbessert Akkus (Steckbrief Venus, Entscheidung 5A) – eigener Teil, Entwurf mit Nutzer“.

## Nicht anfassen
- `SolarPanelBlock.output` und die Venus-/Mars-/Merkur-Rechnung, Erz- und Loot-Dateien von Tellur-Erz, Metallreif,
  Schwefelkruste, alles in `world/` und `client/`.
- Keine Verwendung für die Schwefelsäure, keine Flüssigkeit, keine neue Maschine.
- Keine Entwurfsentscheidungen: Ist etwas unklar, in `docs/TODO.md` notieren und den Rest fertig machen.

## Fertig, wenn
- `CI=true ./gradlew build` läuft durch.
- Testserver (Skill `server-tests-263`) startet ohne Datenfehler (`grep -E "ERROR|Exception" run/server/logs/latest.log`).
- Rezepte per Crafter (Skill `server-tests-263`, „Rezepte über einen Crafter“) geprüft: Hochleistungs-Solarpanel,
  2 Schießpulver aus Schwefel + Kohle und aus Schwefel + Holzkohle, Schwefelsäure (Eimer bleibt übrig).
- Leistung gemessen wie beim Solarpanel in Teil 13l: Panel neben einen Akku (`spacers:battery`) in der Oberwelt bei
  `time set noon`, nach 100 Ticks (`tick step 100`) Energie mit `data get block` lesen: Hochleistungs-Panel ≈ doppelt so
  viel wie ein normales Panel im selben Aufbau (beide nacheinander messen).
- Im Testclient (Skill `headless-client`) einmal ansehen: Panel steht richtig, Zellen dunkel grünschwarz, Säure-Item
  hat Textur (kein Lila-Schwarz).

## Commit
`Teil 13n: Hochleistungs-Solarpanel aus Tellur, Schießpulver und Schwefelsäure aus Schwefel`; auf `main` pushen
(Regeln in CLAUDE.md, Abschnitt „Branches“). Vorher `build.gradle` zurücksetzen, falls für den Testclient geändert.
