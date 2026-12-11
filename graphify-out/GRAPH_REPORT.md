# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 183 files · ~114,095 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2892 nodes · 9477 edges · 103 communities (41 shown, 62 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 315 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `34451efd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .statusBar
- net.minecraft.world.level.block.state.BlockState
- GantryBlockEntity
- ApproachTest
- DustParticles.java
- PhobosTerrain
- HeatShieldBlockEntity
- LivelyRenderer.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- Ship
- Air.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- Nav
- Override
- PlayerListMixin.java
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- SpaceRSClient.java
- .postProcess
- Mars.java
- CableBlock.java
- org.joml.Vector3d
- .jump
- GeneratorBlockEntity.java
- MarsTerrain
- Shipyard.java
- .spacers$collideWithShips
- Art
- Override
- net.minecraft.server.level.ServerLevel
- Colossus
- ShipPhysics.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- GantryRenderer.java
- org.spongepowered.asm.mixin.Mixin
- AcidVentBlock.java
- OxygenGeneratorBlockEntity
- Body
- Colossus.java
- .of
- .height
- ClientChunkCacheMixin.java
- net.minecraft.world.level.levelgen.structure.BoundingBox
- NavMenu.java
- net.minecraft.world.level.Level
- net.minecraft.world.item.Item
- ClientShips.java
- net.minecraft.resources.ResourceKey
- .axis
- OilSlickBlock.java
- TankScreen
- .tick
- DustWebBlock.java
- RigBlockEntity
- Air
- .get
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- LowGravity
- CrudeOilBlock.java
- MercuryTerrain
- SurveyScreen.java
- .orbit
- Override
- ShipRenderer.java
- FuelTankBlockEntity
- Piece
- net.minecraft.world.level.WorldGenLevel
- .tick
- net.minecraft.core.BlockPos
- ShipHud.java
- ShipyardData
- .toSphere
- net.minecraft.world.phys.shapes.VoxelShape
- IrisMixin.java
- Reentry
- SolarPanelBlock
- EngineSound
- Seat
- Temperature
- VenusTerrain
- HeatShieldBlock
- MagmaAltarBlock
- net.minecraft.client.multiplayer.ClientLevel
- GantryBlock

## God Nodes (most connected - your core abstractions)
1. `Content` - 173 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Kind` - 43 edges
8. `Shipyard` - 39 edges
9. `Pose` - 38 edges
10. `MarsTerrain` - 36 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Engine` --references--> `EngineBlock`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/EngineBlock.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java

## Import Cycles
- None detected.

## Communities (103 total, 62 thin omitted)

### Community 1 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.08
Nodes (3): RigBlock, CasingBlock, CockpitBlock

### Community 3 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 4 - "DustParticles.java"
Cohesion: 0.05
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.10
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.world.level.WorldGenLevel"
Cohesion: 0.12
Nodes (6): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (3): AshClump, Ember, Shard

### Community 18 - "Ship"
Cohesion: 0.19
Nodes (3): Pose, Ship, Move

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (10): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (7): LeapTest, NavTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest, WindTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 30 - "SpaceRSClient.java"
Cohesion: 0.07
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "Shipyard.java"
Cohesion: 0.15
Nodes (3): BlockItemMixin, ServerGamePacketListenerImplMixin, Shipyard

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, PhobosMob, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 46 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.14
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 48 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.21
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, SoundEngineMixin

### Community 51 - "Body"
Cohesion: 0.10
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.15
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 61 - "ClientShips.java"
Cohesion: 0.21
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.17
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 65 - "TankScreen"
Cohesion: 0.09
Nodes (5): TankScreen, Tab, TankMenu, Open, Slot

### Community 68 - "RigBlockEntity"
Cohesion: 0.07
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 71 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (4): MultiPlayerGameModeMixin, PlayerMixin, ServerLevelMixin, WorldBorderMixin

### Community 76 - "MercuryTerrain"
Cohesion: 0.21
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (5): BatteryBlockEntity, Multiblock, BlockEntity, JumpDriveBlock, NavComputerBlockEntity

### Community 88 - "ShipHud.java"
Cohesion: 0.11
Nodes (3): GantryHologram, Holo, GantryStartPayload

### Community 90 - ".toSphere"
Cohesion: 0.22
Nodes (3): Space, SphereMap, SphereMapTest

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.07
Nodes (9): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 106 - "VenusTerrain"
Cohesion: 0.21
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.17
Nodes (3): ClientLevelMixin, EnvironmentAttributeSystemMixin, ParticleMixin

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 413 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **62 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.state.BlockState`, `GantryBlockEntity`, `DustParticles.java`, `HeatShieldBlockEntity`, `LivelyRenderer.java`, `net.minecraft.world.level.WorldGenLevel`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `Air.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `SpaceRSClient.java`, `Mars.java`, `GeneratorBlockEntity.java`, `Override`, `ShipPhysics.java`, `GantryRenderer.java`, `AcidVentBlock.java`, `Colossus.java`, `NavMenu.java`, `net.minecraft.world.level.Level`, `net.minecraft.world.item.Item`, `net.minecraft.resources.ResourceKey`, `OilSlickBlock.java`, `TankScreen`, `RigBlockEntity`, `IceStation.java`, `CrudeOilBlock.java`, `net.minecraft.resources.Identifier`, `de.spacers.life.SpaceSuitItem`, `Override`, `net.minecraft.core.BlockPos`, `ShipHud.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `GantryBlock`?**
  _High betweenness centrality (0.097) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.state.BlockState` be split into smaller, more focused modules?**
  _Cohesion score 0.08414634146341464 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `IceStation.java`, `org.junit.jupiter.api.Test`, `.postProcess`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `net.minecraft.server.level.ServerLevel` to `.tick`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `Colossus.java`, `net.minecraft.core.BlockPos`, `Override`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `ApproachTest` be split into smaller, more focused modules?**
  _Cohesion score 0.11857707509881422 - nodes in this community are weakly interconnected._