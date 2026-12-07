# Graph Report - SpaceRS  (2026-12-07)

## Corpus Check
- 147 files · ~80,305 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2203 nodes · 7207 edges · 81 communities (35 shown, 46 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 215 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `85e60041`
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
- LavaTubeLayout
- CraterDensity.java
- Core
- SpaceSuitItem.java
- MarsMob.java
- SpaceRS.java
- Seat.java
- net.minecraft.world.level.Level
- net.minecraft.world.level.storage.ValueOutput
- Override
- Ship
- Shard.java
- ShieldFx.java
- Pose
- net.minecraft.world.level.block.Block
- GeneratorBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- GantryRenderer.java
- net.minecraft.world.phys.Vec3
- MarsTerrain
- assertequals
- ElectrolyzerBlockEntity
- ShipRenderer.java
- OxygenGeneratorBlockEntity
- Colossus
- RigBlock.java
- ClientShips.java
- .SpaceRSClient
- SolarPanelBlock
- DustParticles.java
- Kind
- GeneratorBlockEntity.java
- .step
- net.minecraft.world.level.material.Fluid
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Temperature
- .tick
- net.minecraft.server.level.ServerPlayer
- Ship
- SystemRenderer
- net.minecraft.core.Direction
- net.minecraft.resources.Identifier
- .temperature
- Shipyard.java
- ShipHud.java
- SurveyScreen.java
- OxygenTankItem.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- LivelyRenderer
- RigBlockEntity
- net.minecraft.world.item.Item
- MagmaAltarBlock
- GantryBlock
- .orbit
- LavaTubeLayoutTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 141 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 53 edges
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

## Communities (81 total, 46 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (4): RigBlock, JumpDriveBlock, CoreSummonerBlock, DustWebBlock

### Community 2 - "GantryBlockEntity"
Cohesion: 0.06
Nodes (3): Piece, GantryBlockEntity, MagmaChamberFeature

### Community 4 - "DustStormFx"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 12 - "Override"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "Seat.java"
Cohesion: 0.10
Nodes (8): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (4): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock

### Community 23 - "net.minecraft.world.level.storage.ValueOutput"
Cohesion: 0.08
Nodes (3): BatteryBlockEntity, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Ship"
Cohesion: 0.10
Nodes (3): Jump, Ship, ShipCommands

### Community 26 - "Shard.java"
Cohesion: 0.07
Nodes (5): Air, Ember, Shard, LowGravity, LowGravityTest

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 29 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (4): CasingBlock, HeatShieldBlock, Emitter, SeleniteBlock

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.12
Nodes (3): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.14
Nodes (3): CableBlock, Net, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.12
Nodes (4): EntityMixin, EnvironmentAttributeSystemMixin, PlayerMixin, SoundEngineMixin

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 41 - "ElectrolyzerBlockEntity"
Cohesion: 0.09
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 42 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 45 - "RigBlock.java"
Cohesion: 0.09
Nodes (6): OilSlickBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.18
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "DustParticles.java"
Cohesion: 0.14
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (3): ClientChunkCacheMixin, ClientLevelMixin, ParticleMixin

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.15
Nodes (4): ApproachTest, NavTest, CratersTest, MagmaChamberTest

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.18
Nodes (3): Approach, Autopilot, CelestialBody

### Community 63 - "Ship"
Cohesion: 0.11
Nodes (3): ShipSync, ShipyardData, Space

### Community 64 - "SystemRenderer"
Cohesion: 0.20
Nodes (3): SystemRenderer, Body, Mars

### Community 69 - "Shipyard.java"
Cohesion: 0.13
Nodes (6): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, ServerLevelMixin, WorldBorderMixin, Shipyard

### Community 71 - "SurveyScreen.java"
Cohesion: 0.11
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 75 - "RigBlockEntity"
Cohesion: 0.08
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 314 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **46 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `SpaceRS.java`, `LavaTube.java`, `Override`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `Seat.java`, `net.minecraft.world.level.Level`, `net.minecraft.world.level.storage.ValueOutput`, `Override`, `Shard.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.block.Block`, `ElectrolyzerBlockEntity`, `RigBlock.java`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.entity.EntityType`, `SurveyScreen.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.item.Item`, `GantryBlock`?**
  _High betweenness centrality (0.085) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06060606060606061 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.phys.Vec3`, `Shipyard.java`, `Seat`, `ShipRenderer.java`, `ClientShips.java`, `GeneratorBlockEntity.java`, `Seat.java`, `net.minecraft.world.level.Level`, `org.joml.Vector3d`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `Pose`, `Ship`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.05960705960705961 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `NavScreen` to `net.minecraft.resources.Identifier`, `net.minecraft.client.gui.GuiGraphicsExtractor`, `NavScreen.java`, `net.minecraft.world.level.storage.ValueOutput`, `org.joml.Vector3d`?**
  _High betweenness centrality (0.021) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.1349206349206349 - nodes in this community are weakly interconnected._