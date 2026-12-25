---
name: transfer-capabilities-263
description: "Energie, Flüssigkeiten, Items mit den Transfer-APIs von NeoForge 26.3 und Fabric (EnergyHandler/ResourceHandler, Transaktionen, Capabilities, c:-Tags)."
---

# Transfer-API und Capabilities (NeoForge 26.3)

**In SpaceRS** kennt der gemeinsame Code diese API nicht (Fabric-Port F3): Maschinen nutzen `platform/EnergyStore`, `FluidStore`,
`Stores` und `Ports` (Skill `spacers-machines`), nur `neoforge/NeoStores` und `RefineryItems` die Typen unten.

## 26.3-API

Paket `net.neoforged.neoforge.transfer` (`energy`, `fluid`, `item`, `transaction`, `access`). Die Forge/1.21.1-Typen
`IEnergyStorage`, `IFluidHandler`, `IItemHandler`, `EnergyStorage`, `FluidTank`, `ItemStackHandler` gibt es nicht mehr (Tutorials und ältere Mods nutzen sie noch).

## Typen

| Tutorials/ältere Mods | 26.3 |
|---|---|
| `Capabilities.EnergyStorage.BLOCK` (`IEnergyStorage`) | `Capabilities.Energy.BLOCK` (`EnergyHandler`), auch `ENTITY`, `ITEM` |
| `Capabilities.FluidHandler.BLOCK` (`IFluidHandler`) | `Capabilities.Fluid.BLOCK` (`ResourceHandler<FluidResource>`) |
| `Capabilities.ItemHandler.BLOCK` (`IItemHandler`) | `Capabilities.Item.BLOCK` (`ResourceHandler<ItemResource>`) |
| `EnergyStorage` | `SimpleEnergyHandler` (+ `LimitingEnergyHandler`, `InfiniteEnergyHandler`, `EmptyEnergyHandler`) |
| `FluidTank` | `FluidStacksResourceHandler` |
| `ItemStackHandler` | `ItemStacksResourceHandler`; Vanilla-`Container` → `VanillaContainerWrapper.of(c)` |
| `SlotItemHandler` (Menü) | `ResourceHandlerSlot` |
| `receiveEnergy(n, simulate)` | `insert(n, tx)` in einer Transaktion |
| `fill/drain(stack, action)` | `insert/extract(resource, amount, tx)` |

`EnergyHandler`: `getAmountAsLong()`, `getCapacityAsLong()`, `insert(int, TransactionContext)`, `extract(int, tx)`.
Hilfen: `EnergyHandlerUtil`. Mengen sind `long`/`int`; rechnet der Mod intern mit eigenen Einheiten, nur an der Capability-Grenze umrechnen.

## Transaktionen

```java
try (var tx = Transaction.openRoot()) {
    int moved = target.insert(amount, tx);
    if (moved > 0) { source.extract(moved, tx); tx.commit(); }
}   // ohne commit wird alles zurückgerollt (= simulate)
```
- Simulieren = Transaktion ohne `commit`. Verschachteln: `Transaction.open(parent)`.
- Eigene Speicher, die bei Abbruch zurückrollen müssen: `SnapshotJournal` (Vorbild `SimpleEnergyHandler.EnergyJournal`);
  Seiteneffekte (setChanged, Sync) erst in `onRootCommit`.
- Bestehende fill/drain-Logik ohne Transaktionen: Mengen vormerken und erst in `onRootCommit` ausführen
  (Vorlage HeroMC `mods/tconstruct/.../smeltery/LiquidHandler`).

## Registrieren

Mod-Bus: `modBus.addListener(RegisterCapabilitiesEvent.class, ModCapabilities::register);`
```java
event.registerBlockEntity(Capabilities.Energy.BLOCK, MY_BE.get(), (be, side) -> be.energyFor(side));
event.registerBlockEntity(Capabilities.Fluid.BLOCK, MY_BE.get(), (be, side) -> be.tank);
event.registerItem(Capabilities.Energy.ITEM, (stack, access) -> new ItemAccessEnergyHandler(access, ENERGY.get(), capacity), ITEM.get());
```
- Items bekommen einen `ItemAccess` statt des Stapels: Änderungen über `access.exchange(...)` bzw. die
  `ItemAccess…Handler`-Klassen (Akkus, Raumanzug-Module, Sauerstoff- und Treibstoffkanister).
- Seitenabhängig (Treibstoff-Ein-/Ausgang, Triebwerks-Ports): `side` auswerten, `null` = intern.
- Aus mehreren Blöcken bestehende Geräte (Schiff, Tankgruppe): Capability am Port-Block registrieren und an den Controller weiterreichen; nach Umbau
  `level.invalidateCapabilities(pos)` aufrufen, sonst halten Nachbarn den alten Handler.

## Nachbarn abfragen (Leitungen, Rohre)

- `BlockCapabilityCache.create(Capabilities.Energy.BLOCK, serverLevel, pos, side)` statt jedes Tick
  `level.getCapability` – der Cache merkt Invalidierungen.
- Leitungsnetze (Treibstoff, Strom, Sauerstoff): Neuberechnung bei `onPlace`/`affectNeighborsAfterRemoval`, nicht pro Tick.

## Eimer und Flüssigkeiten

- Klasse genau `BucketItem` → NeoForge meldet die Fluid-Item-Capability selbst an.
- `FluidStack` nie beim Laden von Daten oder in statischen Initialisierern bauen (Registry noch nicht gebunden).
- Flüssigkeits-Darstellung: Skill `api-263-lookup` (FluidModel) und `client-render-263`.

## Tags und Rezepte

- Konventions-Tags wie NeoForge `Tags`: `c:ingots/iron`, `c:ores/…`, `c:raw_materials/…`, `c:storage_blocks/…`,
  `c:nuggets/…`, `c:dusts/…`. Abbaustufe über `minecraft:needs_{stone,iron,diamond}_tool`, Werkzeug über
  `minecraft:mineable/pickaxe`.
- Rezepte mit Metallen über Tags (`#c:ingots/iron`); ein Rezept mit einem Tag, das evtl. niemand füllt, braucht
  `"neoforge:conditions":[{"type":"neoforge:not","value":{"type":"neoforge:tag_empty","tag":"…"}}]`.
- Rezepte für optionale Mods: `{"type":"neoforge:mod_loaded","modid":"…"}`.

## Prüfen

- Am Testserver (Skill `server-tests-263`): Quelle, Leitung, Verbraucher setzen, ticken lassen, Speicherstand per
  `data get block x y z` lesen. Fremde Mods mit Rohren/Kabeln für 26.3 (z. B. Pipez) von Modrinth nach `run/server/mods`.
- Vorlagen in HeroMC: `mods/*/…/ItemCapabilities.java` (alle BE-Typen eines Namensraums auf einmal), Mantle
  `fluid.compat.FluidHandlers`/`inventory.compat.ItemHandlers` (Beispiele für Handler auf der Transfer-API).

## Fabric: Speicher und Anhänge

- Gemeinsam: `platform/EnergyStore`, `FluidStore` (mB, Speicherformat wie NeoForge), `Stores` (Naht: anbieten, entnehmen, Eimer),
  `Ports` (Liste der Anschlüsse). Je Loader eine Sicht mit Transaktionen: `neoforge/NeoStores`, `fabric/FabricStores`.
- **Je Speicher genau eine Sicht** (`store.view`): Zwei Sichten desselben Speichers nähmen sich beim Abbruch gegenseitig Stände zurück.
- Fabric behält je Block nur **einen** Anbieter (`registerForBlocks` warnt beim zweiten), NeoForge fragt alle: `FabricStores` sammelt erst.
- Fabric braucht kein `invalidateCapabilities`: `BlockApiCache` fragt den Anbieter bei jedem `find`.
- Droplets: nur ganze mB annehmen (`platform/Droplets`), der Rest bleibt beim Geber. Bei `SingleVariantItemStorage` die Menge vor
  `super.insert`/`extract` auf Vielfache von 81 abrunden.
- Vanillas `BaseContainerBlockEntity.getLootContext(level)` hat nur einen Parameter, der zweite kommt von NeoForge.
- Name einer Flüssigkeit ohne `FluidType`: `fluid.defaultFluidState().createLegacyBlock().getBlock().getName()`.
- **JEI** zählt in der Einheit des Loaders: `getPlatformFluidHelper().bucketVolume()`.

- `setAttached` mit demselben, geänderten Objekt tut nichts (Vergleich per `equals`): kein Sync, nicht als geändert
  markiert. `removeAttached`, dann `setAttached` (`FabricPlatform.syncTanks`).
- `initializer` und Codec kennen den Besitzer nicht, `copyOnDeath` behält das Objekt: Besitzer beim Holen setzen.
