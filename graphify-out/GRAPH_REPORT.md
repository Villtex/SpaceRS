# Graph Report - SpaceRS  (2026-12-17)

## Corpus Check
- 231 files · ~163,959 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3855 nodes · 12770 edges · 140 communities (53 shown, 87 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 453 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d921a212`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- ClientChunkCacheMixin.java
- GantryBlockEntity
- Override
- GantryBlockEntity.java
- Kind
- RigidBody
- net.minecraft.world.level.block.Block
- .SpaceRSClient
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- VenusVolcanoes.java
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- SystemRenderer.java
- org.junit.jupiter.api.Test
- net.minecraft.sounds.SoundEvent
- net.minecraft.sounds.SoundEvent
- Art
- net.minecraft.resources.ResourceKey
- Content.java
- CelestialBody
- Kind
- net.minecraft.world.phys.Vec3
- PhobosTerrain
- CableBlock.java
- ShieldFx
- CelestialBody.java
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- SpaceRSClient.java
- Colossus
- SuitSlot
- SpaceSuitItem
- FreighterWreckLayout
- .smooth
- VenusTerrain
- ElectrolyzerScreen.java
- SphereMap
- .jump
- ShipHud
- ServerTests.java
- VenusProbeLayout
- MachinePayload
- net.minecraft.server.level.ServerPlayer
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.entity.EntityType
- .SpaceRS
- net.minecraft.world.phys.AABB
- SpaceRSJei.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.client.gui.GuiGraphicsExtractor
- Shipyard
- .register
- OxygenGeneratorBlockEntity
- ShipyardData
- LowGravity
- EnvironmentAttributeSystemMixin.java
- RigBlockEntity
- HeatShieldBlockEntity
- net.minecraft.network.codec.StreamCodec
- SuitPanel.java
- GeneratorBlockEntity
- Eater
- ShipRenderer.java
- Override
- ClientShips
- ShipSync.java
- CloudStationLayout
- SpaceRS.java
- TankScreen
- Heat.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- JupiterAir
- FuelTankBlockEntity
- .temperature
- .plan
- .postProcess
- Burrower
- .postProcess
- SteerPayload.java
- Strider
- Snail
- com.geckolib.animatable.instance.AnimatableInstanceCache
- com.mojang.blaze3d.vertex.VertexConsumer
- .height
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- .of
- ServerGamePacketListenerAccessor.java
- DustStormFx
- net.minecraft.core.BlockPos
- .postProcess
- .bump
- .postProcess
- .of
- ModernGui
- .speed
- Seat
- LookAtPlayerGoal
- net.minecraft.world.level.Level
- Piece
- SulfurMineLayoutTest
- SurveyScreen
- PlayerListMixin.java
- net.minecraft.world.entity.player.Inventory
- .tick
- EntityMixin.java
- .block
- .height
- Shipyard.java
- OxygenTankItem
- Layer
- net.minecraft.world.level.storage.ValueInput
- net.neoforged.neoforge.network.handling.IPayloadContext
- .axis
- SurveyPayload.java
- .tick

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
2. `Ship` - 77 edges
3. `NavScreen` - 64 edges
4. `Kind` - 58 edges
5. `GantryBlockEntity` - 57 edges
6. `CleopatraGuardian` - 55 edges
7. `Shipyard` - 50 edges
8. `Art` - 48 edges
9. `Colossus` - 47 edges
10. `Kind` - 45 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `SulfurMine` --references--> `Kind`  [EXTRACTED]
  src/main/java/de/spacers/world/SulfurMine.java → src/main/java/de/spacers/world/SulfurMineLayout.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (140 total, 87 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "ClientChunkCacheMixin.java"
Cohesion: 0.13
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, FrostEater, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, WaterAvoidingRandomFlyingGoal (+3 more)

### Community 4 - "GantryBlockEntity.java"
Cohesion: 0.04
Nodes (3): RefineryBlockEntity, BatteryBlockEntity, ElectrolyzerBlock

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (6): GantryRailBlock, HeatShieldBlock, Emitter, JumpDriveBlock, MagmaAltarBlock, SeleniteBlock

### Community 11 - ".SpaceRSClient"
Cohesion: 0.09
Nodes (5): JupiterSkyFx, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "Override"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.13
Nodes (6): ChunkGeneratorMixin, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (5): Temperature, ApproachTest, JumpTest, TemperatureTest, MercuryTerrainTest

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 27 - "Content.java"
Cohesion: 0.03
Nodes (3): Content, AshClump, CrudeOilBlock

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 33 - "CableBlock.java"
Cohesion: 0.17
Nodes (3): CableBlock, Face, Net

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (7): EngineSound, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.04
Nodes (5): ElectrolyzerRenderer, GantryRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 47 - "SpaceSuitItem"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "SphereMap"
Cohesion: 0.13
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 53 - ".jump"
Cohesion: 0.11
Nodes (4): Approach, Autopilot, Jump, JumpCost

### Community 55 - "ServerTests.java"
Cohesion: 0.09
Nodes (3): MothTests, ServerTests, Test

### Community 57 - "MachinePayload"
Cohesion: 0.26
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 58 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.13
Nodes (5): JupiterHazards, Ship, ShipSync, Ride, Move

### Community 60 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (4): ClientLevelMixin, EntityMixin, ParticleMixin, ServerLevelMixin

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.14
Nodes (6): ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 64 - "SpaceRSJei.java"
Cohesion: 0.06
Nodes (6): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, PumpjackBlockEntity, ElectrolyzerBlockEntity

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.09
Nodes (4): RigBlock, RigBlockEntity, FluidStacksResourceHandler, EngineBlock

### Community 76 - "HeatShieldBlockEntity"
Cohesion: 0.10
Nodes (3): BlueprintItem, Multiblock, HeatShieldBlockEntity

### Community 77 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.14
Nodes (5): EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 89 - "Heat.java"
Cohesion: 0.12
Nodes (3): Air, AcidVentBlock, Jupiter

### Community 98 - "SteerPayload.java"
Cohesion: 0.16
Nodes (3): AssistPayload, SteerPayload, TransitionPayload

### Community 102 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.15
Nodes (3): LiquidCapture, SystemRenderer, Body

### Community 106 - ".of"
Cohesion: 0.13
Nodes (3): GasScoop, Reentry, Space

### Community 108 - "DustStormFx"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 110 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (11): OilSlickBlock, CasingBlock, SolarPanelBlock, BlockEntity, CockpitBlock, NavComputerBlock, NavComputerBlockEntity, BustBlock (+3 more)

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (11): OxygenCandleItem, OxygenGeneratorBlock, ItemMixin, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, GeneratorBlock, BatteryBlock, PortBlock (+3 more)

### Community 125 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 128 - "EntityMixin.java"
Cohesion: 0.27
Nodes (3): Frame, AbstractInterpolationHandlerMixin, RidingInterpolation

### Community 131 - "Shipyard.java"
Cohesion: 0.13
Nodes (6): ContainerOpenersCounterMixin, InventoryMenuMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 133 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

## Knowledge Gaps
- **174 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+169 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 552 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **87 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `GantryBlockEntity.java`, `net.minecraft.world.level.block.Block`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `VenusVolcanoes.java`, `MercuryMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.resources.ResourceKey`, `net.minecraft.core.Direction`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `SpaceRSClient.java`, `ServerTests.java`, `net.minecraft.world.entity.EntityType`, `RigBlockEntity`, `Eater`, `Override`, `SpaceRS.java`, `Heat.java`, `Burrower`, `Strider`, `Snail`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.player.Inventory`?**
  _High betweenness centrality (0.105) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _174 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `.unit`, `SulfurMineLayout`, `VenusVolcanoes.java`, `SulfurMineLayoutTest`, `net.minecraft.resources.ResourceKey`, `net.minecraft.core.Direction`, `.plan`, `.postProcess`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `ClientChunkCacheMixin.java` be split into smaller, more focused modules?**
  _Cohesion score 0.1339031339031339 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStationLayout`, `VenusVolcanoes.java`, `net.minecraft.world.level.levelgen.structure.BoundingBox`, `net.minecraft.core.Direction`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.08953418027828192 - nodes in this community are weakly interconnected._