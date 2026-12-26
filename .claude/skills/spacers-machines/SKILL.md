---
name: spacers-machines
description: "Maschinen und Multiblöcke bauen: Layout, Gehäuse, Anschlüsse über Capabilities, Strom, Tanks, Eimer; Prüfen per RCON."
---

# Maschinen und Multiblöcke (SpaceRS)

**Aussehen:** jede Maschine mit eigenem Modell im Maschinenstil (Nutzerwunsch 06.12.2026), Regeln im Skill
`spacers-style`, Abschnitt „Große Maschinen“; Vorbild `MOBS["pumpjack"]`/`MOBS["refinery"]` in `tools/textures.py`.

Vorbild: Elektrolyseur aus Teil 12a, `src/main/java/de/spacers/power/`. Vorlage im Großen: SQ-Nuclear
(`villtex/sq-nuclear-263`, `machine/big/BigMachineBlockEntity.java`, Layouts in `data/nuclearsq/multiblocks/*.json`
mit Legende und Schichten, Bausätze in `kit/`, GeckoLib-Modell für die geformte Maschine).

## Multiblock (einfache Form)

- **Steuerung** = Block mit `FACING` (zum Spieler beim Setzen: `ctx.getHorizontalDirection().getOpposite()`) und
  `FORMED`; die Maschine liegt **hinter** ihr. Block-Entity hält Speicher und prüft alle 20 Ticks
  (`(gameTime + pos.hashCode()) % 20`) das Layout nur in ihrer Blickrichtung.
- **Layout** als `String[][]`: Schichten unten→oben, Zeilen vorn→hinten, Spalten links→rechts von vorn gesehen,
  Leerzeichen = beliebig. Zelle → Welt:
  `pos.relative(facing.getCounterClockWise(), x - 1).above(y).relative(facing.getOpposite(), z)`
  (von vorn gesehen ist rechts die Gegen-Uhrzeigerseite der Blickrichtung).
- **Gemeinsame Hilfe `power/Multiblock`** (Record aus Layout + Buchstabe→Block): `missing`, `controller(level, pos,
  buchstabe)` (formierte Steuerung zu einem Anschluss), `update(level, pos, state, "EWF")` (Prüfung alle 20 Ticks,
  setzt `FORMED`, invalidiert die Anschlüsse), `Multiblock.cell(...)`. Steuerungen nutzen
  `ElectrolyzerBlock.FACING/FORMED`. Nutzer: Elektrolyseur (`power/`), Hitzeschild (`ship/HeatShieldBlockEntity`).
- **Große Maschine mit Modell:** `oil/RigBlock` + Unterklasse von `RigBlockEntity` (Energie, Tanks, `work()`, `open()`,
  `registerPorts`); Pumpe, Raffinerie, Seismik, Elektrolyseur. Fenster mit Slot = Menü mit `ContainerData`
  (nur Shorts, Werte ≤ 32767), Beispiel `ElectrolyzerMenu`; ohne Slot reicht `MachinePayload`. Aufstellen:
  `Multiblock.blocksAt/place` (Tests, `BlueprintItem` je Maschine in `Content.blueprint(...)`).
- **Anschlüsse anmelden (beide Loader):** `platform/Ports.register`; je Maschine `p.energyPort(block, (level, pos) -> …)`,
  `p.fluidPort(…)`, für Block-Entities `p.energy(TYPE, (be, side) -> …)`, `p.fluid(TYPE, be -> …)`. Mehrere Maschinen am
  selben Anschlussblock (`energy_port`) werden der Reihe nach gefragt, der erste Nicht-null-Wert gilt.
- **Anschlüsse ohne Block-Entity:** Die Funktion rechnet für jede der 4 Richtungen die Steuerung zurück (Zelle des Anschlussbuchstabens:
  `cell(pos, facing, 2 - x, -y, -z)`), prüft Block, `FACING`, `FORMED` und gibt deren Speicher – sonst `null`.
- Bei Wechsel von `FORMED`: `Stores.get().invalidate(level, anschluss)` für jeden Anschluss, sonst halten Nachbarn
  (Rohre, Panels mit Cache) den alten Handler; dazu `state.updateNeighbourShapes(level, anschluss, UPDATE_ALL)`, damit
  Kabel ihren Arm neu ausrichten (`Multiblock.update` macht beides). Eine zweite Steuerung derselben Form auf schon
  belegten Zellen wird nicht fertig (`Multiblock.taken`).
- Klick mit leerer Hand auf die Steuerung: Anzeige-Fenster ohne Menü über `power/MachinePayload` (Balken + Zustand
  als Übersetzungsschlüssel mit einer Zahl), Bildschirm `client/MachineScreen`; die Block-Entity schickt jede Sekunde
  `payload(false).send(level)` an Spieler im Umkreis von 8 Blöcken (Vorbild Seismik/`SurveyPayload`).
- Items von Trichtern annehmen (nur je Loader, `RefineryItems` in `neoforge/` und `fabric/`): `Capabilities.Item.BLOCK` mit eigenem `ResourceHandler<ItemResource>`; NeoForges
  Trichter fragt zuerst `ResourceHandlerUtil.isFull` mit **leerer** Ressource – `getCapacityAsLong` muss dafür > 0
  liefern, sonst gilt der Handler als voll und es kommt nie etwas an (presst in den Tank
  innerhalb derselben Transaktion).
- Eimer am Anschluss: `Stores.get().useContainer(player, hand, level, pos, hit.getDirection())` in `useItemOn`.

## Speicher in der Block-Entity

- Energie: `platform/EnergyStore(capacity, maxIn, maxOut, this::setChanged)`, intern `set(n)`, `amount()`. Tank:
  `platform/FluidStore(capacity, this::setChanged, fluids…)`, intern `set(fluid, mb)`, `insert`, `extract`; immer mB. Transaktionen
  kennen nur die Sichten der Loader (`NeoStores`, `FabricStores`), je Speicher genau eine (`view`).
- Mehrere Speicher speichern: `x.save(out.child("name"))`, `x.load(in.childOrEmpty("name"))`.
  NBT dann z. B. `{water:{stacks:[{id:"minecraft:water",amount:8000}]}, energy:{energy:0}}` – ein Speicher direkt
  auf `out` landet als Feld `energy`.

## Strom abgeben (Solarpanel)

- Erzeuger ohne Speicher: je Tick `Stores.get().insertEnergy(level, pos.relative(d), d.getOpposite(), fe)` für alle 6
  Seiten; mit Speicher `energy.push(level, pos.relative(d), d.getOpposite())`.
- Tageslicht wie der Tageslichtsensor: `level.getEffectiveSkyBrightness(pos.above())` (15 bei Tag, 4 nachts).
- Block-Entity nur zum Ticken: `new BlockEntity(TYPE, pos, state) {}`; Ticker als Methodenreferenz auf
  `(Level, BlockPos, BlockState, BlockEntity)`.

## Akku und Kabel (Teil 12c, `power/BatteryBlock*`, `power/CableBlock`)

- Akku: `EnergyStore(200_000, 200, 200)`, Anschluss `store(side)` = null an `FACING` (vorn nur Ausgang); Tick schiebt vorn
  hinaus (`energy.push`).
  **Schleife:** führt ein Kabel vom Ausgang zurück an einen Eingang, nimmt der Akku seinen eigenen Strom wieder auf und
  Verbraucher hungern – deshalb gibt `takes` 0 zurück, solange `pushing` gesetzt ist.
- Kabel = `PipeBlock` (6 Bool-Eigenschaften, Form gratis; in 26.3 kein `codec()` überschreiben), ohne Block-Entity.
  Die Sicht der Loader (`Cable`) ruft `CableBlock.spread` in ihrer Transaktion auf: sucht per Breitensuche die Kabel
  (≤ 512) und bietet allen angrenzenden Nicht-Kabel-Energieblöcken der Reihe nach an; statisches `busy` gegen fremde
  Kabel, die zurückspeisen. Arme nur optisch (`updateShape`: Kabel, Solarpanel oder `Stores.hasEnergy`).
- Blockmodell: Multipart `cable_core` + `cable_arm` (Norden, gedreht per `x`/`y`).
- RCON-Test: Kette Panel → Kabel → Akku → Kabel → Verbraucher, `data get block … energy`; Akku füllt erst, wenn der
  Verbraucher voll ist (`data merge … {energy:100000}`), Nacht → Akku entlädt sich.

## JEI und Jade prüfen

- Jars von Modrinth (`api.modrinth.com/v2/project/<slug>/version?loaders=["neoforge"]&game_versions=["26.3"]`, SHA-512
  vergleichen): `jei` braucht zusätzlich `mezzconfig` (Projekt `7tEfOcA7`); Jade `jade`. In `run/client/mods` **und**
  `run/server/mods` legen: 26.3 schickt Rezepte nicht an den Client (JEI ohne Server-JEI zeigt keine Mod-Rezepte),
  Jade braucht den Server für Energie/Tankinhalt. Neue feste Blöcke ins Tag `minecraft:blocks_motion_in_heightmap`.

## Stehende Modelle aus Elementen (Solarpanel)

- Blockmodell mit `elements`, geneigtes Teil per `"rotation": {"angle": -22.5, "axis": "x", "origin": […]}`;
  22,5°-Schritte sind sicher. Vorzeichen: bei `-22.5` um x zeigt die Oberseite nach Norden (Modell bei y = 0 =
  `facing=north`); Blockstate dreht mit `y` 90/180/270 für east/south/west. Ergebnis immer im Client ansehen
  (von vorn und hinten), das Vorzeichen war beim ersten Versuch falsch.
- Modell im laufenden Client neu laden: `./gradlew processResources`, dann `F3+T` (≈ 30 s mit Software-Renderer).
- Form (`getShape`) grob aus wenigen `Block.column`-Kästen, nicht genau dem geneigten Teil nach.

## Prüfen per RCON (Skill `server-tests-263`)

- Energie einer Steuerung mit Speicher in Feld `energy`: `data merge block … {energy:{energy:100000}}`.

- Aufbau mit einem kleinen Python-Skript erzeugen (Layout → `setblock`-Zeilen), in Bash `mapfile -t C < cmds;
  python3 tools/rcon.py "${C[@]}"` (Befehle mit Blockzuständen sonst falsch zerlegt).
- `execute if block <steuerung> spacers:electrolyzer[formed=true]`; Tank füllen per
  `data merge block … {water:{stacks:[{id:"minecraft:water",amount:8000}]}}`, Verlauf per `data get block … fuel`.
- Nacht: `time set midnight`; Unterbrechung: einen Gehäuseblock auf `air` und wieder setzen.
- Rechtsklick mit Eimern nur im Client (Skill `headless-client`): **Spawnschutz** (16 Blöcke um den Weltspawn) lehnt
  Klicks ab – Aufbau mit `clone` weiter weg legen; `difficulty peaceful` gegen Zombies im Überleben.

- **Tankformat für `data merge`:** `{oil:{stacks:[{id:"spacers:crude_oil",amount:8000}]}}`. Eine Liste, die nicht
  passt (`stacks:[]`, falsche Schlüssel), wird als **leere** Liste gelesen: Der Tank hat danach 0 Plätze, der nächste
  Tick stürzt mit `IndexOutOfBoundsException` ab – und weil das gespeichert wird, bei jedem Start wieder (Testwelt
  löschen, erst nach dem Stoppen des Servers). Ein fehlender Schlüssel ist harmlos.

## Geformte Maschine mit GeckoLib-Modell (Ölkette 06.12.2026, `oil/RigBlock*`)

- Steuerung `RigBlock` (FACING, FORMED, LIT): geformt `RenderShape.INVISIBLE`, das Modell zeichnet `GeoBlockRenderer`
  der Steuerung über alle Zellen (`getRenderBoundingBox` vergrößern). Gehäuse sind `power/CasingBlock` mit `HIDDEN`;
  `Multiblock.update(…, true)` versteckt sie beim Formen, beim Abbau der Steuerung werden sie wieder sichtbar.
- Versteckt: unsichtbar **und** `getOcclusionShape` leer (sonst Löcher in Nachbarflächen, kein Licht).
- Kollision versteckter Gehäuse: `CasingBlock.HEIGHT` (2 px) je Zelle, Tabelle als dritter `Multiblock`-Parameter aus
  `python3 tools/casing_heights.py <modell> <schichten>` (nach jeder Modelländerung neu erzeugen). Ausrichtung:
  GeckoLib spiegelt x, und für eine nach Norden blickende Steuerung ist Layout-Spalte 0 Welt-+x = Modell-−x; das
  Modell reicht nach +z (hinter die Steuerung). Die Steuerung selbst rendert ohne Drehung bei NORTH.
- Animation „run“ nur, solange LIT (LIT sofort an, aus höchstens einmal je Sekunde gegen Flackern).
- Modell und Textur aus `tools/textures.py` (Stil: Skill `spacers-style`, „Große Maschinen“).

- **Maschine, die Strom abgibt** (`oil/GeothermalBlockEntity`): `store()` überschreiben (`store(0, OUT)`), am Ende von `work()` `GeneratorBlockEntity.push` von der Zelle des
  Anschlusses aus; Kabel holen nichts ab. Modellteil, der sich nach der Welt richtet (Sonde bis zur Lava): Knochen im Renderer strecken/verschieben (`client/GeothermalRenderer`).
- Renderer nur bei `FORMED` zeichnen lassen (`shouldRender`), sonst steht das ganze Modell schon über der einzelnen Steuerung.

## Inhalt beim Abbauen behalten

- Block-Entity: `collectImplicitComponents(DataComponentMap.Builder)` setzt eine eigene Int-Komponente
  (`Content.STORED_FUEL/WATER/ENERGY`), `applyImplicitComponents(DataComponentGetter)` liest sie zurück.
  Vanilla vergisst gelesene Komponenten danach (`applyComponents` → `patch.forget`), kein alter Wert nach Neuladen.
- Beutetabelle: am Eintrag `"modifier": [{"type": "minecraft:copy_components", "source": "block_entity", "include": [...]}]`.
- Prüfen: `data merge block …` füllen, `loot spawn x y z mine x y z minecraft:diamond_pickaxe`, `data get entity
  @e[type=item,…] Item`. **`setblock … {components:{…}}` wendet die Komponenten nicht an** – Setzen geht nur über
  das Item (`BlockItem.place` → `applyComponentsFromItemStack`).

## Neue Flüssigkeit oder neuer Treibstoff: alle Stellen (Teil 13zz7)

`Content` (Quelle, fließend, Block, Eimer, `FluidSpec`, Komponente `stored_…`), `neoforge/NeoFluids` (Typ), Fabric-Tag `water_like.json`, `SpaceRSClient.fluids` und
`tooltip`, `FuelTankBlockEntity` (Liste, Gewicht, beide Komponenten-Methoden), `include` in den Beutetabellen beider Tanks, Blockzustand, Modelle, Item, `lang`
(`block.`, `fluid_type.`, Eimer, `tooltip.`), Farbzeile in `tools/textures.py` (`oil()`). HUD und Verbrauch zählen von selbst nach den Triebwerken.
Slots nur für die Hand: eigener `SimpleContainer` je Zweck (`ElectrolyzerBlockEntity.ice`).
