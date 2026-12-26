# Auftrag: 13zz7 Deuterium und Fusionstriebwerk

Für: Sonnet, Aufwand mittel (neue Flüssigkeit, Item, Triebwerk und zwei Slots nach vorhandenen Vorlagen, wenig eigene Logik), neue Session.
Erstellt: 26.12.2026 von Opus.

## Ziel

Schweres Eis aus Neptuns Treibeis wird im Elektrolyseur zu Deuterium. Vier Deuterium und vier Helium-3 ergeben einen Eimer
Fusionstreibstoff. Damit läuft das **Fusionstriebwerk**, das stärkste Triebwerk im Spiel (Steckbrief `docs/planeten/neptun.md`, Entscheidung 3A).

## Zuerst lesen

- Skills: `spacers-machines`, `menu-gui-263`, `data-263`, `spacers-style`, `server-tests-263`; `docs/FABRIC.md` „Regeln für neuen Code“
  (kein Loader-Import im gemeinsamen Code). Jede unbekannte 26.3-Signatur mit `api-263-lookup` prüfen.
- Vorlagen: `HYDROGEN` und `METHANE` in `Content` (Flüssigkeit), `CARBON_ENGINE` (Triebwerk), `power/ElectrolyzerBlockEntity`,
  `power/ElectrolyzerMenu`, `client/ElectrolyzerScreen`, `ship/FuelTankBlockEntity`.

## Schritte

1. **Flüssigkeit `fusion_fuel`** („Fusionstreibstoff“ / „Fusion Fuel“) wie `hydrogen`: Quelle, fließend, Block, Eimer `fusion_fuel_bucket`,
   `FluidSpec(…, 5, 4, 1)` in `Content`; `neoforge/NeoFluids`: `density(200).viscosity(200).temperature(20).isWaterLike(true)`; auf Fabric wie Wasserstoff
   (`fabric/…/FabricFluids`); `client/SpaceRSClient.fluids`. Blockzustand, Modelle, Item-Modell, `lang` (de/en) von `hydrogen` ableiten.
   Texturen: in `tools/textures.py` in die Schleife bei `("hydrogen", "bfe9f5", …)` eine Zeile mit violettem Weiß
   (`d9c8ff`, `f1eaff`, `b79cf0`).
2. **Komponente `stored_fusion_fuel`** wie `STORED_HYDROGEN`; in `SpaceRSClient.tooltip` und als `tooltip.spacers.stored_fusion_fuel` in `lang`;
   in die Beutetabellen `fuel_tank` und `titanium_fuel_tank` (Liste `include`).
3. **Tank:** `FuelTankBlockEntity` nimmt `fusion_fuel` an (Konstruktor, `mass()` 0,2 kg/mB, `collect`/`applyImplicitComponents`). Der Text `hud.spacers.no_fuel`
   und die HUD-Zeile brauchen nichts, `ShipPhysics.fuel` zählt schon nach den Triebwerken.
4. **Item `deuterium`** („Deuterium-Probe“ / „Deuterium Sample“), Textur wie `item/helium3`, aber türkis (`57dbe8`, `b8fbff`, `1f86a0`).
5. **Elektrolyseur:** zwei neue Slots, Eingang nur Schweres Eis (`Content.HEAVY_ICE`), Ausgang nur zum Entnehmen. Liegt Eis im Eingang und ist im Ausgang
   Platz, hat es **Vorrang** vor dem Wasser: je Tick `COST` (40) FE, nach `ICE_TICKS = 400` Ticks ein Deuterium (16.000 FE). Wasser, Wasserstoff und
   Sauerstoff bleiben dabei unberührt, auch ohne Wasser läuft es. Fortschritt und Slots speichern, Inhalt beim Abbauen fallen lassen (wie `bottle`).
   Ohne Strom Zustand `NO_POWER`; neuer Zustand 5 „Gewinnt Deuterium aus Schwerem Eis“.
   - `ElectrolyzerMenu`: `DATA` um den Fortschritt erweitern, `INVENTORY_Y` 146 → 170, Eingang bei x 38, y 134, Ausgang bei x 112, y 134. Shift-Klick: Eis in den
     Eingang, Flaschen wie bisher, Ausgang ins Inventar.
   - `ElectrolyzerScreen`: Zeile über dem Inventar mit beiden Slots (`well`), dazwischen `arrow` mit Fortschrittsbalken (`bar`).
   - `compat/SpaceRSJei`: zweiter `Step` beim Elektrolyseur (Eis hinein, Deuterium heraus, FE gesamt). `Step` kann als Item-Ergebnis nur Graphit
     (`graphite`): zu einer Liste von Ergebnis-Items machen, Raffinerie anpassen.
6. **Rezept Eimer** (`fusion_fuel_bucket`, formlos): leerer Eimer + 4 Deuterium + 4 Helium-3.
7. **Block `fusion_engine`** („Fusionstriebwerk“ / „Fusion Engine“): `new EngineBlock(p, 3_000_000, 0.25, () -> Content.FUSION_FUEL.get())`, alles andere wie `carbon_engine`
   (Blockzustand, Modell, Beute, Tags `mineable/pickaxe`, `needs_iron_tool`, `blocks_motion_in_heightmap`). Masse 2.000 kg in `ShipPhysics.Parts.MASS`.
   Texturen aus den vier Teilen des Titan-Triebwerks wie beim `carbon_engine` ableiten: weiße Keramik, Ringe und Glühen violett (`b478ff`).
   Rezept: `DTD` / `HEH` / `T T` mit D = `heavy_ice`, T = `titanium_block`, H = `helium3`, E = `carbon_engine`.
8. **Erfolg** `advancement/main/fusion.json` nach `titanium.json` (Auslöser: Fusionstriebwerk im Inventar, Elternteil `spacers:main/space`, ohne Belohnung):
   „Sternenfeuer“, „Stelle ein Fusionstriebwerk her“ / „Starfire“, „Build a fusion engine“.
9. **GameTests** in `ServerTests` (laufen auf beiden Loadern): Elektrolyseur ohne Wasser mit Strom und zwei Schwerem Eis → nach 400 Ticks ein Deuterium,
   nach 800 zwei, Tanks leer; Tank mit Fusionstreibstoff behält ihn als Item.

## Nicht anfassen

- `world/Neptune*`, `client/NeptuneSkyFx`, `life/Weightless`, Schiffsphysik außer der Massentabelle.
- Keine Entwurfsentscheidungen: Ist etwas unklar, als Frage in `docs/TODO.md` notieren und den Rest fertig machen. Anmerkungen, Grenzen und
  Messwerte nach `docs/NOTIZEN.md`.

## Fertig, wenn

- `CI=true ./gradlew build :runGameTestServer :fabric:runGametest --parallel --continue` läuft durch.
- Am Testserver per RCON: Schiff mit Fusionstriebwerk und einem Eimer Treibstoff schwebt; Verbrauch 0,25 mB je Tick bei vollem Schub.
- Am Testclient ein Bild vom Bildschirm des Elektrolyseurs (Text läuft nirgends über) und vom Triebwerk neben den drei anderen, unter
  `docs/bilder/teil13zz7-….png`.
- Status in `docs/planeten/neptun.md` (Teile), `docs/PLAN.md`, `README.md`, Festlegungen in `docs/ENTWURF.md` Abschnitt 12, offene Prüfungen in
  `docs/TODO.md` 17m.

## Commit

`Teil 13zz7: Deuterium und Fusionstriebwerk`; auf `main` pushen (CLAUDE.md, „Branches“).
