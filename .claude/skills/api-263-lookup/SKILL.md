---
name: api-263-lookup
description: "26.3-Signaturen (javap) und Vanilla-Datenformate nachschlagen statt raten: Klasse/Methode nicht gefunden, Umbenennungen, FluidType, Entsprechungen NeoForge↔Fabric."
---

# 26.3 nachschlagen statt raten

## Werkzeuge (lokal, ohne Netz; nach dem ersten `./gradlew build`)

Kommt beim ersten Build „429“ von Maven Central: `docs/WERKZEUGE.md`, Abschnitt 4. Frische Session: die Jars fehlen, bis einmal `CI=true ./gradlew compileJava -q` lief. `JAVA_TOOL_OPTIONS= _JAVA_OPTIONS=`
vor `javap` spart die Proxy-Zeilen.

```
V=$(grep ^neo_version= /home/user/SpaceRS/gradle.properties | cut -d= -f2)   # aktuelle NeoForge-Version
J=$(ls -t /root/.gradle/caches/neoformruntime/intermediate_results/applyDevTransforms_*_output.jar | head -1)  # Minecraft, Mojang-Namen (neuestes)
N=$(ls /root/.gradle/caches/modules-2/files-2.1/net.neoforged/neoforge/$V/*/neoforge-$V-universal.jar)
S=$(ls /root/.gradle/caches/modules-2/files-2.1/net.neoforged/neoforge/$V/*/neoforge-$V-sources.jar)
javap -cp $J:$N net.minecraft.world.item.Item | grep use        # Signaturen
unzip -l $J | grep '/ItemOwner.class'                            # Paket einer Klasse finden
unzip -p $S net/neoforged/neoforge/event/.../X.java              # NeoForge-Quelltext (Events, Capabilities, Transfer)
```
Vanilla-Quelltext: MCP-Server `minecraft-dev` (`get_minecraft_source`, Version 26.3, mojmap) oder Klassen aus `$J`
entpacken und mit Vineflower dekompilieren. Vanilla-Daten (Loot, Advancements, Rezepte, Item-Modelle) als JSON:
`mcp__minecraft-dev__get_minecraft_source` bzw. das vom MCP angelegte `~/.config/minecraft-dev-mcp/decompiled/26.3/`.
Vor dem Schreiben eigener JSON-Dateien eine passende Vanilla-Datei ansehen.

FML-Klassen (`ModConfig`, `ModList`) liegen in `fancymodloader/loader-*.jar` im Gradle-Cache; GeckoLib im Modrinth-Jar
(`find /root/.gradle -name 'geckolib*.jar'`).

Zum Vergleich mit älteren Versionen (Tutorials, andere Mods) hilft `mcp__minecraft-dev__compare_versions` (Klassen/Methoden, die sich zwischen zwei
Versionen geändert haben).

## Wenn javap ohne `-c` nicht reicht

- **Wo ist eine geerbte Methode definiert?** `javap -p` nacheinander über die Oberklassen
  (`javap -cp $J:$N <Klasse> | head -2` zeigt `extends`/`implements`), z. B. `getLootContext` liegt in
  `BaseContainerBlockEntity`, nicht in `BlockEntity`.
- **Was macht eine Methode?** `javap -c -p -cp $J:$N <Klasse> > x.txt`, dann mit `grep -n "<Name>(" x.txt` die Zeile
  suchen und `sed -n "$n,$((n+60))p" x.txt | grep -E "invoke|getstatic|new "` – zeigt Aufrufe und Felder in Reihenfolge.
- **Pflicht-Parameter eines Loot-Kontexts:** in `LootContextParamSets` sind die Sätze Lambdas. Das Lambda finden,
  das die gesuchten Parameter nennt:
  `awk '/private static void lambda/{n=$0;b=""} {b=b"\n"$0} /return$/{if (b ~ /LootContextParams.CONTAINER:/) print n b}' x.txt | grep -E "lambda|required|optional|Params\."`
  (`CONTAINER_PROCESS`: BLOCK_ENTITY, BLOCK_STATE, CONTAINER (`SlotProvider`), ORIGIN; optional QUERIED_STACK).
  Typ eines Felds: `javap -s` bzw. die Signatur (`ContextKey<SlotProvider> CONTAINER`).
- **Vanilla-Daten im Client-Jar:** `/root/.gradle/caches/neoformruntime/artifacts/minecraft_26.3_client.jar`
  (z. B. `unzip -p … data/minecraft/timeline/day.json` – Tageszeit-Kurven: `visual/sun_angle` in Grad, Mittag = 0).
  Zeitabhängige Werte liest man über `level.environmentAttributes().getDimensionValue(EnvironmentAttributes.X)`.
- **Was früher eine Methode war, ist oft eine Daten-Komponente:** `unzip -l $J | grep -i <stichwort>` findet
  z. B. `item/component/CookingFuel` (Brennwert, `DataComponents.COOKING_FUEL`, aufgelöst über `ResolvableInt`).
- NeoForge-Quelle durchsuchen ohne Index: `unzip -Z1 $S | grep '\.java$'`, dann gezielt `unzip -p $S <datei> | grep -n`.

## Datenformate

- Loot: Bedingungen unter `"condition"` (ein Objekt; mehrere über `{"type":"minecraft:all_of","terms":[...]}`),
  Funktionen unter `"modifier"`, Diskriminator überall `"type"`. Blockzustand: `minecraft:match_block` mit `"blocks"`
  und `"state"`. Zahlen in `enchanted_count_increase` brauchen `{"type":"minecraft:uniform",...}`. Block-Entity-Daten
  ins Item: `copy_components` statt `copy_nbt`. Falsche Tabellen brechen den Serverstart ab – das ist der Test.
- Advancement-Kriterien: `conditions.entity` ist **ein** Prädikat-Objekt
  `{"type":"minecraft:entity_properties","entity":"this","predicate":{"minecraft:entity_type":"ns:id"}}`.
  Nur per Code vergebene Erfolge: `{"trigger":"minecraft:impossible"}`, im Code `player.getAdvancements().award(holder, "<kriterium>")`.
- Rezept-Ergebnis `{"id": "...", "count": n, "components": {...}}`; Zutaten als String `"ns:item"` / `"#ns:tag"`.
- Item-Modell-Definitionen `assets/<ns>/items/<id>.json`: `{"model":{"type":"minecraft:model","model":"<ns>:item/<id>"}}`.
- Tags mit Einträgen anderer Mods: `{"id": "othermod:x", "required": false}`.

## Umbenennungen gegenüber älteren Versionen

Tutorials und ältere Mods nutzen noch die linke Spalte; in 26.3 gilt die rechte.

| älter (Tutorials) | 26.3 |
|---|---|
| `Blocks.WHITE_WOOL` … | `Blocks.WOOL.white()`, `Blocks.WOOL.asList()` |
| `entity.hurtMarked = true` | `entity.syncVelocity = true`; `hasImpulse` → `needsSync` |
| `entity.invulnerableTime = n` | `setInvulnerableTime(n)` |
| `player.drop(stack, false)` | `drop(stack, false, Prediction.SERVER_ONLY)` |
| `swing(hand)` | `swing(hand, SwingAnimation.DEFAULT, true)` |
| `EnderMan` / `FarmBlock` | `Enderman` / `FarmlandBlock` |
| `simpleCodec`/`codec()` an `BaseEntityBlock` | entfällt |
| `Component.translatable(key, obj)` | Argumente nur Text/Zahl/Boolean/Component, sonst Laufzeitfehler |
| `ItemOwner` | `net.minecraft.world.entity.ItemOwner` |
| `TriState` | `net.minecraft.util.TriState` |
| `TextureAtlas.LOCATION_BLOCKS` | `AtlasIds.BLOCKS` („Invalid atlas id“ sonst) |
| `ArmorItem`, `Registries.ARMOR_MATERIAL`, `ArmorItem.Type` | kein `ArmorItem` mehr: Item mit Komponente `DataComponents.EQUIPPABLE` und Ausrüstungs-Asset; `ArmorMaterial` ist ein Record, `ArmorType` ersetzt `ArmorItem.Type` |
| `TicketType.create(name, cmp, timeout)`, `addRegionTicket(t, pos, 0, pos)` | `new TicketType(timeout, FLAG_LOADING)` in `Registries.TICKET_TYPE` registrieren, `addTicketWithRadius(t, pos, 0)` |
| `new Explosion(level, …)`, `ex.getToBlow()` | `new ServerExplosion(sl, src, dmgSrc, new ExplosionDamageCalculator(), Vec3, r, fire, mode)`; Blockliste im `ExplosionEvent.Detonate(level, ex, entities, blocks)` |
| `onExplosionHit(state, Level, …)` / `FallingBlockEntity.tick` protected | `ServerLevel` / `public` |
| `spawnAtLocation(item)` / `entity.getTags()` / `noCulling` | `spawnAtLocation(serverLevel, item)` / `entityTags()` / weg (Renderer `affectedByCulling`) |
| `player.playNotifySound(..)` / `BlockPos.getCenter()` | `player.level().playSound(..)` bzw. Vanilla-`playSound` mit Spieler (Signatur per javap prüfen) / `Vec3.atCenterOf(pos)` |
| `chunk.setUnsaved(true)` / `getMinSection()`, `getMaxSection()` | `markUnsaved()` / `getMinSectionY()`, `getMaxSectionY() + 1` |
| `new PalettedContainer<>(Block.BLOCK_STATE_REGISTRY, air, Strategy.SECTION_STATES)` | `level.palettedContainerFactory().createForBlockStates()` |
| `dimensionType().ultraWarm()` / `getDayTime()` | `environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, pos)` / `getOverworldClockTime()` |
| `Clearable.tryClear(be)` / `ItemContainerContents.nonEmptyItems()` | `if (be instanceof Clearable c) c.clearContent()` / `nonEmptyItemCopyStream()` (`nonEmptyItems` = Vorlagen) |
| `TagsUpdatedEvent.getUpdateCause() == SERVER_DATA_LOAD` | `event instanceof TagsUpdatedEvent.ServerDataLoad` |
| `state.isSolidRender(getter, pos)` / `Item.isEnchantable` | `isSolidRender()` / weg (Komponente `enchantable`) |
| `new DustParticleOptions(Vector3f, s)` / `new ItemParticleOption(T, new ItemStack(x))` | `(ARGB-Int & 0xFFFFFF, s)` / `(T, x)` (Item oder `ItemStackTemplate`) |
| `IModFile.findResource(p)` (Datei im Mod-Jar) | `getContents().openFile(p)` (InputStream, `null` wenn fehlt) |
| `NativeImage.getPixelRGBA(x, y)` (ABGR) | `getPixel(x, y)` liefert **ARGB** – Rot/Blau tauschen |
| JEI `mezz.jei.api.recipe.RecipeType`, `createFromVanilla`, `addRecipeCatalysts`, `addItemStack`/`addFluidStack` | `recipe.types.IRecipeType` (`create(ns, path, cls)`, `create(vanillaType)` → `IRecipeHolderType`), `addCraftingStation`, `add(..)` |
| Attachment `serialize(RecordCodecBuilder.create(..))` | `RecordCodecBuilder.mapCodec(..)` – Felder flach, Felder flach wie in älteren Versionen |

Optionale Mods für 26.3 suchen: `curl -s -G https://api.modrinth.com/v2/project/<slug>/version --data-urlencode
'loaders=["neoforge"]' --data-urlencode 'game_versions=["26.3"]'`; API-Jar herunterladen und mit `javap` prüfen.

Private Synch-Daten von Vanilla: zur Laufzeit gelten Mojang-Namen, Reflection auf das Feld geht.

## Eigene Flüssigkeiten (FluidType): Entities frieren ein

NeoForge 26.3 bewegt ein Lebewesen in einer eigenen Flüssigkeit **gar nicht**, solange `FluidType.move` `false`
liefert und die Flüssigkeit nicht `isWaterLike(true)` ist (`LivingEntity.travelInFluid`).
- Wasserähnlich (Treibstoff, Kühlmittel?) → `FluidType.Properties...isWaterLike(true)`.
- Sonst `FluidType` ableiten und `move` wie Luft überschreiben (Vorlage HeroMC `tconstruct.smeltery.TFluids.MoltenType`).
- Prüfen: Mob über einem Becken beschwören, `data get entity … Pos` mehrmals, Y muss sinken.
- Flüssigkeits-Texturen und -Tönung kommen in 26.3 aus `net.minecraft.client.renderer.block.FluidModel`
  (registrieren mit NeoForge `RegisterFluidModelsEvent`, Tönung `client.fluid.FluidTintSource`), nicht mehr aus
  `IClientFluidTypeExtensions`. Vorlage HeroMC `mods/mantle` (`FluidRenderer`, `FluidTextureManager`).

## Blöcke ohne Codec, Reiten nur speicherbarer Entities

- `Block`/`DirectionalBlock`/`HorizontalDirectionalBlock` haben in 26.3 **kein** `codec()`/`simpleCodec` mehr
  (Tutorials 1.20.5–1.21: `MapCodec CODEC = simpleCodec(..)`) – weglassen.
- `Entity.startRiding` lehnt am Server Fahrzeuge mit `!getType().canSerialize()` ab: ein Sitz-Entity-Typ darf kein
  `noSave()` haben.
- `Options.hideGui` gibt es nicht mehr (GUI-Ebenen werden bei F1 ohnehin nicht gezeichnet).
- `KeyMapping` braucht eine `KeyMapping.Category` (eigene: `new Category(Identifier)` + `RegisterKeyMappingsEvent.registerCategory`,
  Sprachschlüssel `key.category.<ns>.<pfad>`); Tastencodes in `InputConstants.KEY_*` (kein LWJGL-`GLFW` im Klassenpfad).

## Maustasten zählen ab 1

`InputConstants.MOUSE_BUTTON_LEFT = 1`, `MIDDLE = 2`, `RIGHT = 3` (SDL3). `event.button() == 0` trifft nie.
Slot-Klicks ans Menü (`handleInventoryMouseClick`, PICKUP mit 0/1) sind davon nicht betroffen.

## NeoForge und Fabric: was entspricht was

`F.` = `net.fabricmc.fabric.api.`; Signaturen am 25.12.2026 mit `javap` gegen Fabric API 0.170.0+26.3 geprüft. Wo neuer Code hingehört: `docs/FABRIC.md`, „Regeln für neuen Code“.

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
| Login, Logout, Respawn | `F.entity.event.v1.ServerPlayerEvents.JOIN`, `LEAVE` (nicht beim Server-Stopp: `ServerLifecycleEvents.SERVER_STOPPING`), `AFTER_RESPAWN` |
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
| `setRenderData`/`getRenderData` (`ContextKey`) | auf beiden GeckoLibs Daten (Skill `client-render-263`, „Beide Loader“) |
| `EntityRenderersEvent.RegisterRenderers`, `AddLayers` | `EntityRendererRegistry`, `BlockEntityRendererRegistry`, `LivingEntityRenderLayerRegistrationCallback` |
| `RegisterGuiLayersEvent` | `F.client.rendering.v1.hud.HudElementRegistry.attachElementAfter(VanillaHudElements.X, id, e)` |
| `RegisterKeyMappingsEvent` | `F.client.keymapping.v1.KeyMappingHelper.registerKeyMapping(k)` |
| `RegisterParticleProvidersEvent` | `F.client.particle.v1.ParticleProviderRegistry.getInstance().register(…)` |
| `RegisterFluidModelsEvent` | `F.client.render.fluid.v1.FluidRenderingRegistry.register(still, flowing, model)` |
| `ScreenEvent.Init.Post`, `ItemTooltipEvent` | `ScreenEvents.AFTER_INIT`, `ItemTooltipCallback.EVENT` |
| `data/spacers/neoforge/biome_modifier/`, `neoforge:add_features` | `data/spacers/fabric/biome_modifier/`, `fabric:add_features`; Felder `biomes`, `features`, `step` gleich |

### Nur auf einem Loader

- **Biom-Modifier** nur unter `data/spacers/neoforge/biome_modifier` pflegen, `fabric/build.gradle` macht daraus die für Fabric.
- `Slot.setBackground`, `DataComponentGetter.has`, `onLoad`/`onChunkUnloaded` gibt es nur auf NeoForge: `getNoItemIcon` überschreiben, `get(…) != null`,
  `setLevel` und `setRemoved` (kommt auch beim Entladen; NeoForges `onLoad` läuft erst nach dem Tick der Lebewesen). Tod des Spielers: `ServerLivingEntityEvents.AFTER_DEATH`.
- `ItemStack.useOn` gibt in Vanilla ein neues `Success` zurück: `consumesAction()` fragen, nie `== SUCCESS`.
- Fluid-Mengen: NeoForge mB (1000 je Eimer), Fabric Droplets (81000 je Eimer). 1 mB = 81 Droplets; Mengen sind `long`.
- `SoundEngineMixin` nennt `play` und `playWithoutEvent` (fügt NeoForge ein): Mixin verlangt nur einen Treffer insgesamt.
- Methoden aus NeoForge-Erweiterungen ohne `@Override` kompilieren auf Fabric und werden nie aufgerufen.
- Client-Mixins prüft der Serverstart nicht: erst der Clientstart zeigt, ob sie greifen.

### Zugriffsrechte (Class Tweaker)

NeoForge macht vieles selbst öffentlich, Fabric nicht. Datei `fabric/src/main/resources/spacers.classtweaker`, erste Zeile
`classTweaker v1 official`, dann z. B. `accessible method <klasse> <init> (Z)V`. Eintragen in `loom.accessWidenerPath` und
`fabric.mod.json` → `"accessWidener"`. Drin: `SimpleParticleType.<init>`, `BlockSetType.register`,
`Item.getPlayerPOVHitResult`. Nicht nötig, weil Fabric API die Stelle ersetzt: `SpriteParticleRegistration`
(`ParticleProviderRegistry`), `LivingEntityRenderer.addLayer` (`LivingEntityRenderLayerRegistrationCallback`).

### Vanilla-Form, die auf beiden geht

`new BlockEntityType<>(factory, Set.of(block))` statt Varargs; `fluidState.is(TAG)` statt `getFluidType()`;
`state.getSoundType()` ohne Argumente. `SavedDataType` hat in Vanilla einen vierten Parameter `DataFixTypes`: Vanilla
stürzt beim Laden mit `null` ab, Fabric API hat dafür ein Mixin (`SavedDataStorageMixin`; Laden beim ersten Start prüfen).
