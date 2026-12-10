# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 161 files · ~89,241 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2421 nodes · 7970 edges · 92 communities (32 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 255 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `65a32717`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.state.BlockState
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- Writer
- GantryRenderer.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- PhobosDensity
- Core
- LowGravity
- ShipHud.java
- net.minecraft.util.RandomSource
- net.minecraft.network.codec.StreamCodec
- OxygenGeneratorBlockEntity
- org.junit.jupiter.api.Test
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- BatteryBlock
- CockpitBlock
- Nav
- net.minecraft.world.level.block.Block
- CableBlock.java
- ShieldFx
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- NavMenu
- MarsTerrain
- ApproachTest
- net.minecraft.world.level.Level
- Moth
- LivelyRenderer.java
- Colossus
- PolarFilter.java
- ClientShips.java
- .SpaceRSClient
- .useItemOn
- .height
- Kind
- TankSlots.java
- net.minecraft.core.BlockPos
- ShipHud
- org.spongepowered.asm.mixin.injection.Inject
- SolarPanelBlock
- org.joml.Vector3d
- net.minecraft.resources.Identifier
- .axis
- EngineSound
- FuelTankBlockEntity
- HeatShieldBlock
- .toSphere
- net.minecraft.server.level.ServerPlayer
- Air
- TankScreen
- Shard.java
- net.minecraft.world.phys.Vec3
- GeneratorBlock
- .blockChanged
- EnvironmentAttributeSystemMixin.java
- GeneratorBlockEntity
- GantryScreen
- IrisMixin.java
- net.minecraft.world.entity.EntityType
- RigBlockEntity
- Shipyard.java
- OxygenGeneratorBlock
- OilField.java
- GantryBlock
- Shard
- ShipRenderer.java
- SurveyScreen
- CasingBlock
- Ship
- .tick
- OxygenTankItem
- .temperature
- PhobosTerrain

## God Nodes (most connected - your core abstractions)
1. `Content` - 158 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 33 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `Content` --references--> `Crawler`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/MarsMob.java
- `Crawler` --inherits--> `DungeonMob`  [EXTRACTED]
  src/main/java/de/spacers/mob/MarsMob.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (92 total, 60 thin omitted)

### Community 1 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.07
Nodes (5): RigBlock, GantryRailBlock, NavComputerBlock, CoreSummonerBlock, DustWebBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (5): RigidBody, ShipPhysics, Body, Engine, RigidBodyTest

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind (+1 more)

### Community 6 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 11 - "LavaTube.java"
Cohesion: 0.10
Nodes (5): OilField, LavaTube, MagmaChamberFeature, MonolithFeature, ProbeWreckFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 14 - "PhobosDensity"
Cohesion: 0.09
Nodes (15): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+7 more)

### Community 18 - "ShipHud.java"
Cohesion: 0.12
Nodes (3): TankMenu, Open, Slot

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (5): Temperature, TemperatureTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 30 - "CockpitBlock"
Cohesion: 0.13
Nodes (3): CockpitBlock, Entity, Entity

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (6): OilSlickBlock, ElectrolyzerBlock, JumpDriveBlock, BustBlock, CoreTrophyBlock, SeleniteBlock

### Community 34 - "ShieldFx"
Cohesion: 0.15
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (4): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 42 - "Moth"
Cohesion: 0.10
Nodes (3): Moth, LightGoal, RestGoal

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.06
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 46 - "ClientShips.java"
Cohesion: 0.15
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.15
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 51 - "TankSlots.java"
Cohesion: 0.06
Nodes (4): TankSlots, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 56 - "org.joml.Vector3d"
Cohesion: 0.14
Nodes (4): Autopilot, CelestialBody, JumpCost, JumpTest

### Community 62 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 63 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.10
Nodes (4): ShipSync, ShipyardData, Control, Space

### Community 75 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 76 - "Shipyard.java"
Cohesion: 0.10
Nodes (8): BlockItemMixin, ChunkMapMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerListMixin, PlayerMixin, WorldBorderMixin, Shipyard

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 92 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 327 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.state.BlockState`, `GantryBlockEntity`, `DustParticles.java`, `GantryRenderer.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `PhobosDensity`, `Core`, `MarsMob.java`, `ShipHud.java`, `net.minecraft.network.codec.StreamCodec`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.Level`, `RigBlockEntity.java`, `Moth`, `LivelyRenderer.java`, `TankSlots.java`, `net.minecraft.resources.Identifier`, `HeatShieldBlock`, `Shard.java`, `net.minecraft.world.entity.EntityType`, `RigBlockEntity`, `GantryBlock`, `GantryBlockEntity.java`?**
  _High betweenness centrality (0.119) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.state.BlockState` be split into smaller, more focused modules?**
  _Cohesion score 0.0726950354609929 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerLevel`, `Seat`, `net.minecraft.world.level.Level`, `Shipyard.java`, `ClientShips.java`, `ShipRenderer.java`, `net.minecraft.core.BlockPos`, `net.minecraft.network.codec.StreamCodec`, `org.spongepowered.asm.mixin.injection.Inject`, `org.joml.Vector3d`, `.register`, `Pose`, `net.minecraft.server.level.ServerPlayer`, `GantryBlockEntity.java`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1072463768115942 - nodes in this community are weakly interconnected._
- **Why does `MarsTerrain` connect `MarsTerrain` to `.height`, `MarsCaves.java`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.10289115646258504 - nodes in this community are weakly interconnected._