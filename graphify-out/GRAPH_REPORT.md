# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 205 files · ~139,096 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3481 nodes · 11397 edges · 126 communities (52 shown, 74 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 384 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `5d224b8d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.injection.Inject
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
- ApproachTest
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- .postProcess
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- CockpitBlock.java
- Override
- Art
- SpaceSuitItem.java
- Content.java
- HeatShieldBlockEntity
- Kind
- IceStation
- net.minecraft.world.level.levelgen.structure.BoundingBox
- net.minecraft.core.Direction
- ShieldFx
- Kind
- .postProcess
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- .of
- Art
- Override
- .SpaceRS
- Colossus
- RigidBody
- AcidVentBlock.java
- MercuryTerrain
- Lurker
- Shipyard.java
- net.minecraft.world.level.block.Block
- NavMenu
- ShipHud
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.level.Level
- VenusTerrain
- PlayerListMixin.java
- net.minecraft.core.BlockPos
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.level.Level
- SuitSlot
- net.minecraft.server.level.ServerLevel
- SpaceRSClient.java
- net.minecraft.world.level.material.Fluid
- ClientChunkCacheMixin.java
- net.minecraft.network.chat.Component
- RigBlockEntity
- net.minecraft.world.phys.Vec3
- .get
- NavScreen
- LowGravity.java
- SulfurMine.java
- FrostEater
- VenusMob
- .postProcess
- SuitPanel.java
- .toSphere
- Reentry
- Override
- ShipRenderer.java
- NoiseBasedChunkGeneratorMixin.java
- Slinger
- .postProcess
- CloudStationLayout
- OxygenGeneratorBlockEntity
- net.minecraft.world.level.WorldGenLevel
- PhobosTerrain
- EnvironmentAttributeSystemMixin.java
- IrisMixin.java
- TankMenu.java
- .piece
- SulfurMineLayout
- CelestialBody
- EntityMixin.java
- Seat
- ClientShips
- org.jspecify.annotations.Nullable
- net.minecraft.sounds.SoundEvent
- ShieldFx.java
- com.mojang.blaze3d.vertex.VertexConsumer
- GeneratorBlock
- IceStationLayout
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- DustStormFx
- GantryBlock
- Air.java
- SurveyScreen.java
- CrudeOilBlock.java
- net.minecraft.world.level.block.state.BlockState
- .speed
- org.spongepowered.asm.mixin.Mixin
- .tick
- SulfurMineLayoutTest
- Shipyard
- .tick

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
2. `Ship` - 70 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Shipyard` - 46 edges
10. `Core` - 46 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (126 total, 74 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (4): PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin

### Community 3 - "Override"
Cohesion: 0.06
Nodes (8): Jelly, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.08
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.09
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (12): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+4 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (11): Temperature, Nav, Thrust, NavTest, TemperatureTest, ThrustTest, CratersTest, IceStationLayoutTest (+3 more)

### Community 23 - "CockpitBlock.java"
Cohesion: 0.09
Nodes (5): OilSlickBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.11
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (3): BatteryBlockEntity, CableBlock, Net

### Community 34 - "ShieldFx"
Cohesion: 0.13
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (3): OxygenCandleItem, OxygenTankItem, GeneratorBlockEntity

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.07
Nodes (5): Hopper, Moth, LightGoal, RestGoal, Roller

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (10): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, FuelTankBlock, HeatShieldBlock, Emitter, JumpDriveBlock, CoreTrophyBlock (+2 more)

### Community 55 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.19
Nodes (3): DungeonMob, Entity, Entity

### Community 57 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (3): ElectrolyzerBlockEntity, Multiblock, DustWebBlock

### Community 60 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.06
Nodes (4): FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, JumpDriveBlockEntity

### Community 61 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (3): AshClump, Ember, Shard

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (3): ShipPhysics, Body, Parts

### Community 64 - "SpaceRSClient.java"
Cohesion: 0.07
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 66 - "ClientChunkCacheMixin.java"
Cohesion: 0.13
Nodes (3): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 69 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.11
Nodes (4): Pose, Ship, Move, PoseTest

### Community 74 - "SulfurMine.java"
Cohesion: 0.10
Nodes (5): OilField, CloudStation, FreighterWreck, LavaTube, VenusProbe

### Community 76 - "VenusMob"
Cohesion: 0.11
Nodes (4): PhobosMob, Leaper, VenusMob, Ray

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 89 - "PhobosTerrain"
Cohesion: 0.14
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 95 - "CelestialBody"
Cohesion: 0.18
Nodes (3): Autopilot, CelestialBody, Space

### Community 98 - "ClientShips"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 99 - "org.jspecify.annotations.Nullable"
Cohesion: 0.11
Nodes (3): SolarPanelBlock, BlockEntity, NavComputerBlockEntity

### Community 101 - "ShieldFx.java"
Cohesion: 0.09
Nodes (3): EngineSound, GantryHologram, Holo

### Community 102 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.16
Nodes (3): LiquidCapture, SystemRenderer, Body

### Community 105 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.18
Nodes (3): ClientLevelMixin, InventoryMenuMixin, ParticleMixin

### Community 106 - "DustStormFx"
Cohesion: 0.09
Nodes (7): DustStormFx, Devil, Howl, VenusSkyFx, Mars, Wind, WindTest

### Community 119 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (6): ContainerOpenersCounterMixin, ItemMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 529 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **74 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `CockpitBlock.java`, `Override`, `HeatShieldBlockEntity`, `ShipHud.java`, `net.minecraft.core.Direction`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `AcidVentBlock.java`, `Lurker`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.Level`, `PlayerListMixin.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.material.Fluid`, `SulfurMine.java`, `FrostEater`, `VenusMob`, `Override`, `ShipRenderer.java`, `Slinger`, `TankMenu.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.sounds.SoundEvent`, `GantryBlock`, `net.neoforged.neoforge.registries.DeferredHolder`, `CrudeOilBlock.java`, `net.minecraft.world.level.block.state.BlockState`, `de.spacers.life.SpaceSuitItem`, `de.spacers.ship.NavMenu`?**
  _High betweenness centrality (0.108) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `IceStationLayout`, `SulfurMine.java`, `VenusVolcanoes`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10730804810360776 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `SulfurMine.java`, `.postProcess`, `CloudStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.05737704918032787 - nodes in this community are weakly interconnected._