# Auftrag: Fabric F2b – Registrierung

Für: Sonnet, Aufwand hoch (eine Klasse mit rund 370 Anmeldungen, Fehler fallen erst im Spiel auf), neue Session.
Erstellt: 25.12.2026 von Opus. **Erst beginnen, wenn F2a und F3 fertig und auf dem Branch sind.**

## Ziel
`Content` meldet Blöcke, Items, Kreaturen und alles Weitere ohne NeoForge an; beide Loader benutzen dieselbe Liste. Auf
NeoForge bleiben alle Ids, Namen und Eigenschaften gleich.

## Branch
Wie in `docs/auftraege/fabric-f2a-naht.md`, Abschnitt „Branch“ (ohne die Sperrliste, F3 ist dann fertig).

## Zuerst lesen
- `docs/FABRIC.md` 4 und 5, Skill `fabric-port-263`, `docs/auftraege/fabric-f2a-naht.md` (Naht `Platform`, `Hooks`)
- Unbekannte Signaturen mit `api-263-lookup`. Code: `Content.java`, `ServerTests.java` ab Zeile 70, `MothTests.java`

## Schritte
1. **Vergleichsliste zuerst.** Vor jeder Änderung einen kleinen GameTest `registry_ids` in `ServerTests` schreiben, der alle
   Ids mit Namensraum `spacers` aus `BuiltInRegistries.REGISTRY` sortiert als `registry/id` nach
   `run/gametest/registry_ids.txt` schreibt. Laufen lassen, Datei wegkopieren. Am Ende vergleichen, dann Test löschen.
2. **`de.spacers.platform.Registrar<R>` und `Reg<T>`** (vor dem Umbau von `Content` kompilieren):
   - `Registrar(ResourceKey<? extends Registry<R>> key)`; jede Instanz trägt sich in `Registrar.ALL` ein.
     `register(String, Supplier)` und `register(String, Function<Identifier, …>)` merken nur vor und geben `Reg<T>` zurück.
     `create(BiConsumer<Identifier, R> sink)` erzeugt in Anmeldereihenfolge. `entries()` für den Kreativ-Tab.
   - `Reg<T> implements Supplier<T>`: `get()` (vor dem Erzeugen `IllegalStateException` mit der Id), `getId()`, `getKey()`,
     `holder()` über `wrapAsHolder`. **Nicht** `implements Holder`: in Vanilla versiegelt.
   - `Registrar.Blocks`: `registerBlock(name, factory, Supplier<Properties>)`, `registerSimpleBlock(name, Supplier<Properties>)`.
     `Registrar.Items`: `registerItem(name, factory)`, `registerSimpleItem(name[, UnaryOperator])`,
     `registerSimpleBlockItem(Reg<? extends Block>[, UnaryOperator<Properties>])`. Beide setzen `setId(…)` in den
     Properties. Block-Items brauchen zusätzlich `useBlockDescriptionPrefix()`, sonst fehlen ihre Namen.
   - Datenkomponenten: `registerComponentType(name, UnaryOperator<DataComponentType.Builder<D>>)`.
3. **`Content` umstellen**: Typen `DeferredBlock/Item/Holder` → `Reg`, die Aufrufe bleiben wie sie sind.
   - `state.is(Content.X)` und ähnliche Holder-Aufrufe → `Content.X.get()` (der Compiler nennt sie, rund 15).
   - `new BlockEntityType<>(f, A.get(), B.get())` → `new BlockEntityType<>(f, Set.of(A.get(), B.get()))` (18 Stellen).
   - Kreativ-Tab: `displayItems((params, out) -> ITEMS.entries().forEach(r -> out.accept(r.get())))`, Reihenfolge gleich;
     Bild `new ItemStack(COCKPIT.get())`. `CreativeModeTab.builder()` gibt es in Vanilla nur mit Argumenten: über
     `Platform.tab()`.
   - Attribute: `static void attributes(BiConsumer<EntityType<? extends LivingEntity>, AttributeSupplier> out)`.
     Spawn-Regeln: `static void spawns(Spawns out)`, Interface mit einer generischen Methode
     `<T extends Mob> void add(EntityType<T>, SpawnPlacementType, Heightmap.Types, SpawnPlacements.SpawnPredicate<T>)`.
   - Die Anschlüsse hat F3 schon aus `Content` geholt (`platform/Ports`, `neoforge/NeoStores`). `Content.register(IEventBus)` entfällt.
4. **Flüssigkeiten**: `record FluidSpec(String name, Supplier<FlowingFluid> source, flowing, Supplier<LiquidBlock> block,
   Supplier<Item> bucket, int tickRate, int slope, int dropOff)`; `Platform.source(spec)` und `flowing(spec)`.
   - NeoForge: `BaseFlowingFluid` wie bisher; Standardwerte 5, 4, 1 (geprüft), Rohöl 30, 2, 2.
     Alle sechs `FluidType` (gleiche Ids und Werte) und `Titan.Methane` ziehen nach `neoforge/NeoFluids`.
   - Fabric: eine Unterklasse von `FlowingFluid`; keine neue Quelle aus zwei Quellen.
   - Tag `data/spacers/tags/fluid/methane.json` mit `spacers:methane` und `spacers:flowing_methane`, Konstante in
     `Content`. Die Vergleiche mit `METHANE_TYPE` in `Heat`, `TitanMob` (638, 739) und `TitanSkyFx` werden
     `fluidState.is(TAG)`. `TitanMob` Zeile 662 (`getFluidHeight(METHANE_TYPE) > 0`) → `Platform.inMethane(Entity)`.
5. **NeoForge anschließen**: ein Zuhörer auf `RegisterEvent`; für jeden `Registrar` mit gleichem Schlüssel
   `e.register(key, helper -> r.create(helper::register))`. `Content` und die Testklassen müssen vorher geladen sein.
   Dazu `EntityAttributeCreationEvent` (`e::put`) und `RegisterSpawnPlacementsEvent` (`Operation.REPLACE`).
6. **Tests**: `ServerTests` und `MothTests` melden ihre Funktionen über einen `Registrar` für `Registries.TEST_FUNCTION` an.
   `instances(Function<Identifier, Holder<TestEnvironmentDefinition<?>>> env, BiConsumer<Identifier, GameTestInstance> out)`
   ruft der NeoForge-Zuhörer mit `RegisterGameTestsEvent`. Fabric dafür erst in F4.
7. **Fabric anschließen** in `SpaceRSFabric`: Registrare in fester Reihenfolge erzeugen, denn hier ordnet kein Ereignis:
   Datenkomponenten, Sounds, Partikel, Flüssigkeiten, Blöcke, Kreaturen, Items, Block-Entities, Menüs, Rest, zuletzt der
   Tab. Attribute über `FabricDefaultAttributeRegistry.register`, Spawn-Regeln über `SpawnPlacements.register`.

## Nicht anfassen
- Keine Id, kein Wert, keine Reihenfolge im Kreativ-Tab ändern. Kein Aufräumen in `Content` nebenbei.
- `client/` nur so weit, wie `Reg` statt `DeferredHolder` es verlangt. `PartEntity` bleibt (F4).
- Unklares in `docs/TODO.md`, Anmerkungen nach `docs/NOTIZEN.md`.

## Fertig, wenn
- `CI=true ./gradlew build` grün; `./gradlew runGameTestServer`: 57 Tests grün; Liste aus Schritt 1 unverändert.
- Server mit einem Spielstand von vorher: keine „unknown registry“-Meldung, Schiff und Maschinen da.
- NeoForge-Client (`headless-client`): Kreativ-Tab ansehen, alle Namen übersetzt, keine lila Kacheln; Öl, Methan und
  Kerosin ausgießen, sie fließen wie vorher. Im Methan sinkt ein Tier, ein Boot schwimmt nicht (GameTest `methane_sinks`).
- Im gemeinsamen Code kein NeoForge-Import außer `PartEntity` (und `client/`, `compat/`).
- Fabric-Fehlerzahl neu messen und in `docs/FABRIC.md` bei F2b eintragen; Skill ergänzen; `graphify update .`.

## Commit
`Fabric F2b: gemeinsame Registrierung für beide Loader`; pushen und zusammenführen wie in F2a.

## Ergebnis (25.12.2026)
**Gebaut:** `platform/Registrar`, `Reg`, `FluidSpec`; `Platform.tab()`, `source()`, `flowing()`, `inMethane()`;
`neoforge/NeoFluids` (FluidTypes und `Methane`); `fabric/SpaceRSFluid` und die Anmeldung in `SpaceRSFabric`; Tag
`spacers:methane`; `Content`, `ServerTests`, `MothTests` umgestellt.

**Geprüft:** `build` grün (237 JUnit), 58 GameTests (seit F3 sind es 58). Vergleich vorher/nachher, erweitert um Block-,
Item-, Kreatur- und Flüssigkeitswerte, Attribute, Spawn-Regeln und Tab-Reihenfolge: kein Unterschied. Welt vom alten Stand
lädt ohne Fehlermeldung. Testclient: Tab, Namen, Öl, Methan, Kerosin. Fabric: 300 Fehler in 42 Dateien.

**Anders als im Auftrag:** `registerSimpleItem` nimmt `Supplier<Item.Properties>` (so rufen die vorhandenen Stellen);
`Reg` ohne `getKey()`/`holder()` (ruft niemand); es waren fünf `FluidType` und 17 `BlockEntityType`, nicht sechs und 18.

**Offen:** Die Fabric-Seite ist nur kompiliert, nicht gelaufen (F4).
