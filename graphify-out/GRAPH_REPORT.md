# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 149 files · ~82,341 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2228 nodes · 7298 edges · 78 communities (29 shown, 49 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 216 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `fe604ef2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustStormFx
- Seat
- SpaceRS.java
- Content.java
- LavaTube.java
- Override
- Writer
- CraterDensity.java
- Core
- SpaceSuitItem.java
- LavaTubeLayout
- Seat.java
- OxygenGeneratorBlockEntity
- net.minecraft.world.level.Level
- net.minecraft.world.level.storage.ValueOutput
- Override
- .register
- Ship
- RigidBody
- BatteryBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- GantryRenderer.java
- LivelyRenderer.java
- NavMenu.java
- MarsTerrain
- assertequals
- RigBlockEntity
- .postProcess
- ShipRenderer.java
- Ship
- Colossus
- GantryBlockEntity.java
- ClientShips.java
- .SpaceRSClient
- GeneratorBlock
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Kind
- ShipPhysics.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- .tick
- ClientChunkCacheMixin.java
- PlayerListMixin.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Temperature
- FuelTankBlockEntity
- .toSphere
- net.minecraft.server.level.ServerPlayer
- SystemRenderer
- GantryHologram
- .orbit
- net.minecraft.world.entity.Entity
- Shipyard.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- GeneratorBlockEntity
- OxygenTankItem.java
- LowGravity.java
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- LavaTubeLayoutTest.java
- MarsCavesTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 141 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 55 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 31 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `GantryRenderer` --references--> `GantryBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/client/GantryRenderer.java → src/main/java/de/spacers/ship/GantryBlockEntity.java
- `Content` --references--> `GantryBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/ship/GantryBlockEntity.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (78 total, 49 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.06
Nodes (6): GantryScreen, Cube, NavScreen, ShipHud, Heat, NavComputerBlockEntity

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (7): RigBlock, Multiblock, BlockEntity, FuelTankBlock, JumpDriveBlock, NavComputerBlock, DustWebBlock

### Community 4 - "DustStormFx"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 12 - "Override"
Cohesion: 0.07
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 14 - "CraterDensity.java"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 18 - "LavaTubeLayout"
Cohesion: 0.16
Nodes (7): LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 20 - "Seat.java"
Cohesion: 0.11
Nodes (7): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "net.minecraft.world.level.Level"
Cohesion: 0.14
Nodes (3): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 23 - "net.minecraft.world.level.storage.ValueOutput"
Cohesion: 0.06
Nodes (5): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.08
Nodes (4): MarsMob, Crawler, Newt, Worm

### Community 28 - "Ship"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (12): OxygenGeneratorBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, CockpitBlock, GantryRailBlock, HeatShieldBlock, Emitter (+4 more)

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.27
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "RigBlockEntity"
Cohesion: 0.10
Nodes (4): RigBlockEntity, EngineBlock, Engine, Entity

### Community 42 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 43 - "Ship"
Cohesion: 0.12
Nodes (3): Jump, Reentry, Ship

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (3): Colossus, Ember, Shard

### Community 45 - "GantryBlockEntity.java"
Cohesion: 0.07
Nodes (3): CrudeOilBlock, OilSlickBlock, SealBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.19
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.21
Nodes (3): ApproachTest, CratersTest, MagmaChamberTest

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.13
Nodes (5): Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 67 - "net.minecraft.world.entity.Entity"
Cohesion: 0.16
Nodes (4): EntityMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): SurveyScreen, PumpjackBlockEntity, RefineryBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (5): BlockItemMixin, ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 314 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **49 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustStormFx`, `SpaceRS.java`, `LavaTube.java`, `Override`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `net.minecraft.world.level.storage.ValueOutput`, `Override`, `net.minecraft.world.entity.EntityType`, `ShipHud.java`, `net.minecraft.world.level.block.Block`, `NavMenu.java`, `RigBlockEntity`, `Colossus`, `GantryBlockEntity.java`, `GeneratorBlock`, `ShipPhysics.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`?**
  _High betweenness centrality (0.079) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.056207446037954516 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `Seat`, `SpaceRS.java`, `Shipyard.java`, `ShipRenderer.java`, `org.spongepowered.asm.mixin.Mixin`, `ClientShips.java`, `Seat.java`, `net.minecraft.world.level.Level`, `org.joml.Vector3d`, `Ship`, `.register`, `net.minecraft.server.level.ServerPlayer`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06004543979227524 - nodes in this community are weakly interconnected._
- **Why does `Colossus` connect `Colossus` to `net.minecraft.core.BlockPos`, `GantryBlockEntity.java`, `Core`, `MarsMob.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._