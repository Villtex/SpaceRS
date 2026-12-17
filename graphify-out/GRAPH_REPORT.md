# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 241 files · ~174,504 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4015 nodes · 13204 edges · 150 communities (57 shown, 93 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 474 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `47f62fe2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ClientChunkCacheMixin.java
- GantryBlockEntity
- Override
- net.minecraft.world.level.block.entity.BlockEntity
- Kind
- JupiterArt
- net.minecraft.world.level.Level
- .SpaceRSClient
- Override
- Writer
- identifier
- net.minecraft.sounds.SoundEvent
- org.junit.jupiter.api.Test
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- Temperature
- Ship
- Override
- Art
- ServerTests.java
- Content.java
- SystemRenderer
- Kind
- .toWorld
- SulfurMine.java
- PhobosTerrain
- Lurker
- ShieldFx
- ShipPhysics.java
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- Shard.java
- Kind
- SpaceSuitItem.java
- Roller
- MercuryTerrain
- VenusTerrain
- net.minecraft.network.chat.Component
- SphereMap
- .SpaceRS
- ShipHud.java
- SpaceRSJei.java
- .block
- MachinePayload
- CockpitBlock
- Nav
- ClientShips.java
- Open
- net.minecraft.server.level.ServerLevel
- Plan
- net.minecraft.world.entity.Entity
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- GantryScreen
- net.minecraft.client.gui.GuiGraphicsExtractor
- Shipyard.java
- .register
- OxygenGeneratorBlockEntity
- ShipyardData
- LowGravity
- org.joml.Vector3d
- ElectrolyzerBlockEntity
- CableBlock.java
- net.minecraft.network.codec.StreamCodec
- TankScreen.java
- GeneratorBlockEntity.java
- Eater
- ShipRenderer.java
- Override
- EngineSound.java
- Heat.java
- ServerTests
- SpaceRS.java
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- FuelTankBlockEntity
- .temperature
- .postProcess
- Burrower
- .postProcess
- AssistPayload.java
- Strider
- Snail
- net.minecraft.world.level.storage.ValueInput
- com.mojang.blaze3d.vertex.VertexConsumer
- GantryRenderer
- Hopper
- .tick
- RefineryLayout
- DustStormFx
- SulfurMineLayout
- net.minecraft.world.level.block.Block
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .bump
- .jump
- NoiseBasedChunkGeneratorMixin.java
- ModernGui
- Seat
- FeedGoal
- net.minecraft.world.item.ItemStack
- SulfurMineLayoutTest
- net.neoforged.neoforge.network.handling.IPayloadContext
- GeneratorBlock
- net.minecraft.world.level.block.LiquidBlock
- NavMenu.java
- Mars.java
- NavMenu
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.item.Item
- Layer
- org.jspecify.annotations.Nullable
- SteerPayload.java
- .axis
- .speed
- SeismicBlockEntity
- net.minecraft.core.BlockPos
- GantryBlock
- HeatShieldBlock
- OilSlickBlock.java
- net.minecraft.client.renderer.rendertype.RenderType
- EnginePayload.java
- LightGoal
- PumpjackBlockEntity

## God Nodes (most connected - your core abstractions)
1. `Content` - 187 edges
2. `JupiterArt` - 84 edges
3. `Ship` - 77 edges
4. `NavScreen` - 64 edges
5. `Kind` - 58 edges
6. `GantryBlockEntity` - 57 edges
7. `CleopatraGuardian` - 55 edges
8. `Shipyard` - 50 edges
9. `Art` - 48 edges
10. `Colossus` - 47 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (150 total, 93 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "ClientChunkCacheMixin.java"
Cohesion: 0.14
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 3 - "Override"
Cohesion: 0.03
Nodes (12): VenusMob, Brood, FrostEater, Jelly, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+4 more)

### Community 4 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.06
Nodes (5): RefineryBlockEntity, RigBlockEntity, BatteryBlockEntity, HeatShieldBlockEntity, Entity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (58): JupiterArt, ACCENT, AIR, BAND, BARREL, BARS, BATTERY_NEG, BATTERY_POS (+50 more)

### Community 10 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (4): Multiblock, SolarPanelBlock, BlockEntity, Mars

### Community 11 - ".SpaceRSClient"
Cohesion: 0.17
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (5): ApproachTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest, MarsTerrainTest

### Community 19 - "TankSlots.java"
Cohesion: 0.08
Nodes (5): GeoRenderProvider, SuitSlot, Container, TankSlots, GeoArmorRendererMixin

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 23 - "Ship"
Cohesion: 0.15
Nodes (4): Pose, Ship, Ride, Move

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "SulfurMine.java"
Cohesion: 0.07
Nodes (8): OilField, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine, VenusProbe

### Community 32 - "PhobosTerrain"
Cohesion: 0.12
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.12
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 44 - "Shard.java"
Cohesion: 0.11
Nodes (3): AshClump, Ember, Shard

### Community 46 - "Kind"
Cohesion: 0.16
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 48 - "Roller"
Cohesion: 0.15
Nodes (3): PhobosMob, Leaper, Roller

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 54 - "ShipHud.java"
Cohesion: 0.13
Nodes (3): ShipHud, CelestialBody, Look

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "MachinePayload"
Cohesion: 0.25
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 60 - "ClientShips.java"
Cohesion: 0.13
Nodes (3): ClientShips, MinecraftMixin, SoundEngineMixin

### Community 62 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.11
Nodes (7): ShipPhysics, Body, Contact, Engine, Hull, Parts, Space

### Community 64 - "Plan"
Cohesion: 0.18
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.16
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.13
Nodes (3): IrisMixin, ItemMixin, PlayerMixin

### Community 69 - "Shipyard.java"
Cohesion: 0.08
Nodes (3): BlockItemMixin, ContainerOpenersCounterMixin, Shipyard

### Community 76 - "CableBlock.java"
Cohesion: 0.12
Nodes (4): CableBlock, Face, Net, SealBlock

### Community 77 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.15
Nodes (5): SurveyPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 91 - "JupiterAir"
Cohesion: 0.09
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 108 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 110 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): CasingBlock, ElectrolyzerBlock, GantryRailBlock, Emitter, JumpDriveBlock, BustBlock, CoreTrophyBlock, SeleniteBlock

### Community 111 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.07
Nodes (4): Piece, Piece, Piece, Piece

### Community 113 - ".jump"
Cohesion: 0.10
Nodes (4): Approach, Autopilot, JumpCost, JumpTest

### Community 119 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.10
Nodes (6): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, Slot, PortBlock, CleopatraAltarBlock

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.12
Nodes (5): AbstractInterpolationHandlerMixin, EntityMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, RidingInterpolation

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.08
Nodes (10): ChunkGeneratorMixin, ClientLevelMixin, EnvironmentAttributeSystemMixin, InventoryMenuMixin, LevelExtractorMixin, ParticleMixin, PlayerListMixin, ServerLevelMixin (+2 more)

### Community 133 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 134 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (4): BatteryBlock, FuelTankBlock, NavComputerBlock, NavComputerBlockEntity

### Community 139 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (7): RigBlock, LightningCollectorBlock, RefineryBurnerBlock, AcidVentBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

## Knowledge Gaps
- **236 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+231 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 624 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **93 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `net.minecraft.world.item.Item`, `net.minecraft.world.level.block.entity.BlockEntity`, `org.jspecify.annotations.Nullable`, `net.minecraft.core.BlockPos`, `Override`, `GantryBlock`, `identifier`, `net.minecraft.sounds.SoundEvent`, `OilSlickBlock.java`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SystemRenderer.java`, `Override`, `ServerTests.java`, `SulfurMine.java`, `Lurker`, `ShipPhysics.java`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `Shard.java`, `SpaceRSClient.java`, `Roller`, `net.minecraft.network.chat.Component`, `net.minecraft.world.entity.EntityType`, `Open`, `Shipyard.java`, `Eater`, `Override`, `Heat.java`, `Burrower`, `AssistPayload.java`, `Strider`, `Snail`, `Hopper`, `net.minecraft.world.level.block.Block`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.block.LiquidBlock`, `NavMenu.java`, `Mars.java`?**
  _High betweenness centrality (0.121) - this node is a cross-community bridge._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _236 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Plan`, `TankerWreckLayout`, `RefineryLayout`, `Kind`, `.block`, `.hash`, `JupiterAir`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Should `ClientChunkCacheMixin.java` be split into smaller, more focused modules?**
  _Cohesion score 0.13675213675213677 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `SulfurMineLayout`, `org.junit.jupiter.api.Test`, `SulfurMineLayoutTest`, `SulfurMine.java`, `.postProcess`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.05352743561030235 - nodes in this community are weakly interconnected._