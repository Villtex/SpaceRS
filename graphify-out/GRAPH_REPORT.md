# Graph Report - SpaceRS  (2026-12-08)

## Corpus Check
- 154 files · ~84,941 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2309 nodes · 7606 edges · 95 communities (28 shown, 67 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 226 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `5717cbc3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- Air.java
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- SpaceSuitItem.java
- org.jspecify.annotations.Nullable
- SpaceRS.java
- OxygenGeneratorBlockEntity.java
- net.minecraft.world.level.Level
- GantryBlockEntity.java
- Override
- .get
- Pose
- RigidBody
- BatteryBlock
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- GantryRenderer
- GantryRenderer.java
- NavMenu.java
- MarsTerrain
- assertequals
- net.minecraft.world.level.storage.ValueInput
- ShieldFx.java
- Ship
- Colossus
- CrudeOilBlock.java
- ClientShips.java
- .SpaceRSClient
- GeneratorBlock
- Kind
- TankSlots.java
- TankScreen.java
- net.minecraft.world.phys.Vec3
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- ApproachTest
- .of
- .axis
- IrisMixin.java
- Temperature
- FuelTankBlockEntity
- .toSphere
- ShipSync
- net.minecraft.client.gui.GuiGraphicsExtractor
- TankScreen
- .orbit
- net.minecraft.world.entity.Entity
- ShipHud
- Shipyard.java
- GantryStartPayload
- GeneratorBlockEntity.java
- org.junit.jupiter.api.Test
- LowGravity.java
- HeatShieldBlockEntity
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- ElectrolyzerBlockEntity
- net.minecraft.world.level.block.state.properties.BooleanProperty
- SeismicBlockEntity.java
- ShipRenderer
- EnginePayload
- SurveyScreen.java
- Reentry
- RigBlock
- SolarPanelBlock
- .temperature
- GantryBlock
- BlockItemMixin.java
- MultiPlayerGameModeMixin.java
- JumpCost
- Jump.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 155 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 56 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Shipyard` - 39 edges
8. `Pose` - 38 edges
9. `MarsTerrain` - 36 edges
10. `RigBlockEntity` - 35 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (95 total, 67 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (4): CoreSummonerBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.18
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.06
Nodes (7): OilField, Piece, LavaTube, Piece, MagmaChamberFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.10
Nodes (10): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+2 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.05
Nodes (6): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, Ember, Shard

### Community 18 - "org.jspecify.annotations.Nullable"
Cohesion: 0.10
Nodes (5): OxygenGeneratorBlock, ElectrolyzerBlock, HeatShieldBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 20 - "SpaceRS.java"
Cohesion: 0.08
Nodes (9): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 22 - "net.minecraft.world.level.Level"
Cohesion: 0.14
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 23 - "GantryBlockEntity.java"
Cohesion: 0.09
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (7): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 38 - "MarsTerrain"
Cohesion: 0.12
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 39 - "assertequals"
Cohesion: 0.15
Nodes (3): JumpTest, CratersTest, WindTest

### Community 46 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "TankScreen.java"
Cohesion: 0.13
Nodes (3): TankMenu, Open, Slot

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, PlayerMixin, ServerGamePacketListenerImplMixin

### Community 57 - ".of"
Cohesion: 0.18
Nodes (3): Autopilot, CelestialBody, Space

### Community 69 - "Shipyard.java"
Cohesion: 0.15
Nodes (4): ContainerOpenersCounterMixin, ServerLevelMixin, ServerPlayerGameModeMixin, Shipyard

### Community 75 - "RigBlockEntity"
Cohesion: 0.10
Nodes (4): RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, EngineBlock

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.15
Nodes (4): EnvironmentAttributeSystemMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 82 - "ShipRenderer"
Cohesion: 0.32
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **18 isolated node(s):** `INSTANCE`, `CAVES`, `HEIGHT`, `NEAR_TUBE`, `REGION` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 322 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **67 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustParticles.java`, `Seat`, `Air.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `org.jspecify.annotations.Nullable`, `SpaceRSClient.java`, `SpaceRS.java`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.level.Level`, `GantryBlockEntity.java`, `Override`, `net.minecraft.world.entity.EntityType`, `ShipHud.java`, `net.minecraft.world.level.block.Block`, `NavMenu.java`, `net.minecraft.world.level.storage.ValueInput`, `ShieldFx.java`, `CrudeOilBlock.java`, `TankSlots.java`, `TankScreen.java`, `GeneratorBlockEntity.java`, `HeatShieldBlockEntity`, `RigBlockEntity`, `ElectrolyzerBlockEntity`, `ShipPhysics.java`, `SeismicBlockEntity.java`, `GantryBlock`, `Jump.java`?**
  _High betweenness centrality (0.097) - this node is a cross-community bridge._
- **What connects `INSTANCE`, `CAVES`, `HEIGHT` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06448412698412699 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `ShipHud.java`, `LavaTube.java`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1465149359886202 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `Seat`, `Air.java`, `ShieldFx.java`, `ClientShips.java`, `ShipRenderer`, `SpaceRS.java`, `Reentry`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.world.phys.Vec3`, `.of`, `BlockItemMixin.java`, `Pose`, `.get`, `ShipSync`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06448412698412699 - nodes in this community are weakly interconnected._