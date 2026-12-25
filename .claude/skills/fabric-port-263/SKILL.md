---
name: fabric-port-263
description: "SpaceRS von NeoForge auf Fabric 26.3 portieren: Zuordnung NeoForge→Fabric API, Lücken, Class Tweaker, Loom-Modul, Mixins prüfen."
---

# Fabric-Port 26.3

Plan, Teile, Branch: `docs/FABRIC.md`. Signaturen hier am 25.12.2026 mit `javap` gegen Fabric API 0.170.0+26.3 und
Vanilla 26.3 geprüft, außer wo „ungeprüft“ steht. Neues nur geprüft eintragen.

## Versionen

Loom-Plugin `net.fabricmc.fabric-loom` 1.17.21 (nicht `fabric-loom`, nicht `…-remap`), Loader 0.20.1, Fabric API
0.170.0+26.3, GeckoLib `maven.modrinth:geckolib:kSxHvs99`, JEI `maven.modrinth:jei:E9rh5OqA`, Iris
`maven.modrinth:iris:fvZhQOqk`, Energie `teamreborn:energy:5.0.0` (`maven.fabricmc.net`; **nicht** Modrinth `energy`).
Mojang-Namen, kein `mappings`, kein `remapJar`, `implementation` statt `modImplementation`.

## Reihenfolge beim Ersetzen

1. Geht es mit Vanilla auf beiden Loadern? Dann so, ohne Naht.
2. Greift ein gemeinsames Mixin auf beiden? Dann eines in `de.spacers.mixin`.
3. Sonst `Platform` (Interface im gemeinsamen Code, je Loader eine Klasse, `Platform.set(…)` als erste Zeile im Start).
   Kein `ServiceLoader`: Seine Datei in `src/main/resources` läge auch im Fabric-Jar.

**Seit F2a:** Ereignisse, die beide Loader haben, ruft jeder aus seiner Einstiegsklasse in `platform/Hooks`
(`levelTick`, `breathe`, `breakBlock`, `payloads`); neue Ticks, Pakete und Atem-Regeln dort eintragen. Pakete senden mit
`platform/Net` (reines Vanilla). Loader-Dienste (Spielerdaten, Flaschen-Anhang, Tickets, Konfig, FakePlayer):
`platform/Platform`. `Player.tick` auf dem Server: `PlayerMixin` (`Weightless`, `Europa`).

Was NeoForge in Spielstände schreibt (Anhänge, `getPersistentData`, Tickets), dort nie ersetzen, nur hinter die Naht legen.

Nichts aus NeoForge kopieren (LGPL), auch keine nachgebauten Klassen unter `net.neoforged.*`.

## Zuordnung

`F.` = `net.fabricmc.fabric.api.`

| NeoForge | Fabric |
|---|---|
| `@Mod`, Mod-Bus | `ModInitializer`, `ClientModInitializer` in `fabric.mod.json` |
| `DeferredRegister` | `Registry.register(BuiltInRegistries.X, id, obj)`; Id vorher in `Properties.setId` |
| `NewDatapackRegistryEvent` | `F.event.registry.DynamicRegistries.registerSynced(key, codec)` |
| `RegisterPayloadHandlersEvent` | `F.networking.v1.PayloadTypeRegistry.clientboundPlay()/serverboundPlay().register(type, codec)`, große Pakete `registerLarge` |
| Handler mit `IPayloadContext` | `ServerPlayNetworking`/`ClientPlayNetworking.registerGlobalReceiver(type, handler)` |
| `PacketDistributor` | `ServerPlayNetworking.send(player, payload)`, Client `ClientPlayNetworking.send(payload)` |
| `RegisterCommandsEvent` | `F.command.v2.CommandRegistrationCallback.EVENT` |
| `LevelTickEvent.Post` | `F.event.lifecycle.v1.ServerTickEvents.END_LEVEL_TICK` (nur Server) |
| `PlayerTickEvent.Post` | keins; gemeinsames Mixin am Ende von `Player.tick` (läuft auf beiden Seiten) |
| `LevelEvent.Load`, `ChunkEvent.Load` | `ServerLevelEvents.LOAD`, `ServerChunkEvents.CHUNK_LOAD` |
| `EntityJoinLevelEvent` | `ServerEntityEvents.ENTITY_LOAD`; abbrechen: `ALLOW_LOAD` |
| Login, Logout, Respawn | `F.entity.event.v1.ServerPlayerEvents.JOIN`, `LEAVE`, `AFTER_RESPAWN` |
| `PlayerChangedDimensionEvent` | `ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL` |
| `BreakBlockEvent` | `F.event.player.PlayerBlockBreakEvents.BEFORE`/`AFTER` |
| `PlayerInteractEvent.RightClickItem` | `F.event.player.UseItemCallback.EVENT` |
| `BlockEntity.onLoad`/`onChunkUnloaded` | `ServerBlockEntityEvents.BLOCK_ENTITY_LOAD`/`BLOCK_ENTITY_UNLOAD` |
| `AttachmentType` | `F.attachment.v1.AttachmentRegistry.create(id, b -> b.persistent(codec).initializer(…).syncWith(streamCodec, …))`; `getAttachedOrCreate`, `setAttached` |
| `Capabilities.*.BLOCK`, `level.getCapability` | `FluidStorage.SIDED`, `ItemStorage.SIDED`, `EnergyStorage.SIDED`, jeweils `.find(level, pos, side)` |
| `RegisterCapabilitiesEvent` | `LOOKUP.registerForBlockEntity((be, side) -> …, TYPE)` |
| `Transaction.openRoot()` | `Transaction.openOuter()`; `commit()`, sonst Abbruch beim Schließen |
| `FluidStacksResourceHandler`, `SimpleEnergyHandler` | `SingleVariantStorage<FluidVariant>`, `team.reborn.energy.api.base.SimpleEnergyStorage` |
| `FakePlayerFactory` | `F.entity.FakePlayer.get(level, profile)` |
| `CreativeModeTab.builder()` | `F.creativetab.v1.FabricCreativeModeTab.builder()` |
| `RegisterSpawnPlacementsEvent` | `SpawnPlacements.register(…)`, von Fabric API freigegeben |
| `RegisterMenuScreensEvent` | `MenuScreens.register(…)`, von Fabric API freigegeben |
| `ExtractLevelRenderStateEvent` | `F.client.rendering.v1.level.LevelExtractionEvents.END_EXTRACTION` |
| `SubmitCustomGeometryEvent` | `LevelRenderEvents.COLLECT_SUBMITS` (`submitNodeCollector()`, `poseStack()`) |
| `ExtractBlockOutlineRenderStateEvent` | `LevelExtractionEvents.AFTER_BLOCK_OUTLINE_EXTRACTION`, `LevelRenderEvents.BEFORE_BLOCK_OUTLINE` |
| `setRenderData`/`getRenderData` (`ContextKey`) | auf beiden GeckoLibs Daten (Abschnitt „Client“) |
| `EntityRenderersEvent.RegisterRenderers`, `AddLayers` | `EntityRendererRegistry`, `BlockEntityRendererRegistry`, `LivingEntityRenderLayerRegistrationCallback` |
| `RegisterGuiLayersEvent` | `F.client.rendering.v1.hud.HudElementRegistry.attachElementAfter(VanillaHudElements.X, id, e)` |
| `RegisterKeyMappingsEvent` | `F.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(k)` |
| `RegisterParticleProvidersEvent` | `F.client.particle.v1.ParticleProviderRegistry.getInstance().register(…)` |
| `RegisterFluidModelsEvent` | `F.client.render.fluid.v1.FluidRenderingRegistry.register(still, flowing, model)` |
| `ScreenEvent.Init.Post`, `ItemTooltipEvent` | `ScreenEvents.AFTER_INIT`, `ItemTooltipCallback.EVENT` |
| `data/spacers/neoforge/biome_modifier/`, `neoforge:add_features` | `data/spacers/fabric/biome_modifier/`, `fabric:add_features`; Felder `biomes`, `features`, `step` gleich |

## Anhänge auf Fabric (F2a, `javap -c`)

- `setAttached` mit demselben, geänderten Objekt tut nichts (Vergleich per `equals`): kein Sync, nicht als geändert
  markiert. `removeAttached`, dann `setAttached` (`FabricPlatform.syncTanks`).
- `initializer` und Codec kennen den Besitzer nicht, `copyOnDeath` behält das Objekt: Besitzer beim Holen setzen.

## Anmeldung (F2b, erledigt)

- Neues kommt in `Content` über `platform/Registrar` (Blöcke `Registrar.Blocks`, Items `Registrar.Items`), Attribute in
  `Content.attributes`, Spawn-Regeln in `Content.spawns`, Test-Funktionen über einen `Registrar` in der Testklasse. Nie
  `DeferredRegister` im gemeinsamen Code. `Reg<T>` ist kein `Holder`: `state.is(X.get())`.
- Fabric ordnet nichts selbst: neue Registry-Art in `SpaceRSFabric.ORDER` eintragen, wenn ein anderer Eintrag sie beim
  Erzeugen braucht.
- Blockzustände, Flüssigkeitszustände und `Item.BY_BLOCK` trägt Fabric API nach (`registry-sync`, `BootstrapMixin`).
- Flüssigkeiten: `FluidSpec` in `Content`, Werte nur dort; `FluidType` nur in `neoforge/NeoFluids`, im gemeinsamen Code
  nach Tag fragen.

## Energie, Flüssigkeiten, Items (F3, erledigt)

- Gemeinsam: `platform/EnergyStore`, `FluidStore` (mB, Speicherformat wie NeoForge), `Stores` (Naht: anbieten, entnehmen, Eimer),
  `Ports` (Liste der Anschlüsse). Je Loader eine Sicht mit Transaktionen: `neoforge/NeoStores`, `fabric/FabricStores`.
- **Je Speicher genau eine Sicht** (`store.view`): Zwei Sichten desselben Speichers nähmen sich beim Abbruch gegenseitig Stände zurück.
- Fabric behält je Block nur **einen** Anbieter (`registerForBlocks` warnt beim zweiten), NeoForge fragt alle: `FabricStores` sammelt erst.
- Fabric braucht kein `invalidateCapabilities`: `BlockApiCache` fragt den Anbieter bei jedem `find`.
- Droplets: nur ganze mB annehmen (`platform/Droplets`), der Rest bleibt beim Geber. Bei `SingleVariantItemStorage` die Menge vor
  `super.insert`/`extract` auf Vielfache von 81 abrunden.
- Vanillas `BaseContainerBlockEntity.getLootContext(level)` hat nur einen Parameter, der zweite kommt von NeoForge.
- Name einer Flüssigkeit ohne `FluidType`: `fluid.defaultFluidState().createLegacyBlock().getBlock().getName()`.
- JEI zählt in der Einheit des Loaders: `getPlatformFluidHelper().bucketVolume()`.

## Trefferzonen, Atmen, Flüssigkeiten (F4, erledigt)

- **Trefferzonen:** Kreatur `implements Multipart` (oder `GanymedeMob.Parted`), Teile `extends BodyPart`. `BodyPart` gibt es zweimal (`src/main`, `fabric/src/main`),
  Änderungen in beiden. Vanillas `dragonParts()` nimmt nur `EnderDragonPart` (ClassCastException), darum `PartLevel`. Die Suche läuft über drei Methoden in
  `Level`: `getEntities` mit `Entity`, `getEntities` mit `EntityTypeTest`, `hasEntities`. Speere (`KineticWeapon`) und `ChunkMap` brauchen nichts, wie auf NeoForge.
- **Atmen:** `LivingEntityMixin` rechnet vor `isEyeInFluid` in `baseTick` und lenkt nur bei Widerspruch um. Fabric API hängt mit `@ModifyExpressionValue` an
  derselben Stelle (eigene Flüssigkeiten); auf die Reihenfolge der beiden nicht verlassen, sondern dahinter ansetzen.
- **Flüssigkeiten:** Bewegung und Ertrinken je Tag in `FabricFluids`, neue Flüssigkeit dort und in `fabric/src/main/resources/data/spacers/tags/fluid/` eintragen.
  `getFluidHeight(tag)` geht auch ohne `FluidBehavior`. Items: `ItemEntityMixin`.
- **Biom-Modifier** nur unter `data/spacers/neoforge/biome_modifier` pflegen, `fabric/build.gradle` macht daraus die für Fabric.
- `Slot.setBackground`, `DataComponentGetter.has`, `onLoad`/`onChunkUnloaded` gibt es nur auf NeoForge: `getNoItemIcon` überschreiben, `get(…) != null`,
  `setLevel` und `setRemoved` (kommt auch beim Entladen; NeoForges `onLoad` läuft erst nach dem Tick der Lebewesen). Tod des Spielers: `ServerLivingEntityEvents.AFTER_DEATH`.
- `ItemStack.useOn` gibt in Vanilla ein neues `Success` zurück: `consumesAction()` fragen, nie `== SUCCESS`.

## Client (F5, erledigt)

- Neues am Client in `client/SpaceRSClient` eintragen (`renderers`, `menus`, `keys`, `hud`, `pipelines`, `particles`, `fluids`, `receivers`, `tick`, `fog`, `extract`,
  `submit`, `tooltip`, `screen`), nie in den Einstiegsklassen. Pakete zum Server: `SpaceRSClient.send`.
- **Nebel:** `FogRendererMixin` am Ende von `setupFog`, Farbe und Reichweite zusammen (`Fog.data`, `Fog.color()`); auf NeoForge liegt dort auch das Ereignis.
- **Render-State:** eigene Daten mit GeckoLib (`((GeoRenderState) state).addGeckolibData(ticket, wert)`), geht auf beiden. Der State wird wiederverwendet: jedes Mal setzen, auch `null`.
- **Sichtbox** (`getRenderBoundingBox`): ohne `@Override` stehen lassen. Nur NeoForge schneidet danach weg, Vanilla zeichnet alles aus sichtbaren Abschnitten.
- **`shouldRiderSit`:** `platform/Ride`. **`canRiderInteract`:** nur das Krustenfloß, `ProjectileUtilMixin` (Fabric).
- `OitPipelineSet.builder` nimmt in Vanilla nur einen `String` (Namensraum `minecraft`): Namen mit `spacers_` beginnen. `BlockStateModel.collectParts(random, teile)` und
  `hasMaterialFlag(flag)` gibt es auf beiden, die Fassungen mit Level und Position nicht. `leftPos`/`topPos`: `AbstractContainerScreenAccessor`.
- `Camera.getCullFrustum()` ersetzt `getFrustum()` des NeoForge-Ereignisses.

## Zugriffsrechte (Class Tweaker)

NeoForge macht vieles selbst öffentlich, Fabric nicht. Datei `fabric/src/main/resources/spacers.classtweaker`, erste Zeile
`classTweaker v1 official`, dann z. B. `accessible method <klasse> <init> (Z)V`. Eintragen in `loom.accessWidenerPath` und
`fabric.mod.json` → `"accessWidener"`. Drin: `SimpleParticleType.<init>`, `BlockSetType.register`,
`Item.getPlayerPOVHitResult`. Nicht nötig, weil Fabric API die Stelle ersetzt: `SpriteParticleRegistration`
(`ParticleProviderRegistry`), `LivingEntityRenderer.addLayer` (`LivingEntityRenderLayerRegistrationCallback`).

## Vanilla-Form, die auf beiden Loadern geht

`new BlockEntityType<>(factory, Set.of(block))` statt Varargs; `fluidState.is(TAG)` statt `getFluidType()`;
`state.getSoundType()` ohne Argumente. `SavedDataType` hat in Vanilla einen vierten Parameter `DataFixTypes`: Vanilla
stürzt beim Laden mit `null` ab, Fabric API hat dafür ein Mixin (`SavedDataStorageMixin`; Laden beim ersten Start prüfen).

## Fallen

- Fluid-Mengen: NeoForge mB (1000 je Eimer), Fabric Droplets (81000 je Eimer). 1 mB = 81 Droplets; Mengen sind `long`.
- `SoundEngineMixin` nennt `play` und `playWithoutEvent` (fügt NeoForge ein): Mixin verlangt nur einen Treffer insgesamt.
- Methoden aus NeoForge-Erweiterungen ohne `@Override` kompilieren auf Fabric und werden nie aufgerufen.
- Erst Client-Code ausschließen und den Server starten; Client-Mixins prüft der Serverstart nicht.

## Prüfen

- `python3 tools/mixin_check.py` nach jeder Mixin-Änderung (Vanilla-Jar kommt aus dem Loom-Cache).
- Beide übersetzen (rund 20 s): `CI=true ./gradlew compileJava --continue > build.log 2>&1; grep -n 'error:' build.log | head`. `build` baut beide Jars.
- **Aufgaben immer mit Doppelpunkt** (`:runServer`, `:fabric:runServer`): `./gradlew runServer` startet beide Loader zugleich.
- Bilder beider Clients nebeneinander: `tools/duo.py`, Ablauf im Skill `headless-client`.
- Nur versteckte Abhängigkeiten sehen: NeoForge-Klassen ohne Patches als `compileOnly` mit `transitive = false` dazulegen:
  `net.neoforged:neoforge:26.3.0.119:universal`, `net.neoforged.fancymodloader:loader:12.0.17`, `net.neoforged:bus:8.0.5`.
  Ausgangswert 25.12.2026: 123.
- Server: nach „Done“ im Log auf `FAILED during APPLY|was not applied|Couldn't parse` suchen.
- Mixins des Moduls: `python3 tools/mixin_check.py <vanilla.jar> fabric/src/main/java/de/spacers/fabric/mixin` (Jar unter `~/.gradle/caches/fabric-loom/minecraftMaven`).
- GameTests beider Loader zugleich (rund 45 s): `CI=true ./gradlew :runGameTestServer :fabric:runGametest --parallel --continue`, Auswahl `-Ptests=spacers:<name>`.
  Fabric meldet sie in `FabricTests` über `DynamicRegistrySetupCallback` an, dort auch Tests nur für Fabric.
- **Loader vergleichen:** beide Server zugleich (`:runServer :fabric:runServer --parallel`), Ordner `run/server` und `fabric/run/server`, gleicher `level-seed`, verschiedene
  `server-port`/`rcon.port`; dieselben Befehle an beide, mit `tick freeze` und `tick step <n>` lassen sich Werte auf den Tick vergleichen.
