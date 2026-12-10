# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 164 files · ~92,918 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2489 nodes · 8149 edges · 94 communities (34 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 274 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `007ecee0`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.entity.BlockEntity
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Ship
- SpaceRSClient.java
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- LowGravity.java
- net.minecraft.world.entity.EntityType
- TankSlots.java
- SpaceRS.java
- Shipyard.java
- org.junit.jupiter.api.Test
- RigBlockEntity.java
- Override
- .get
- SpaceSuitItem.java
- Content.java
- Pose
- org.jspecify.annotations.Nullable
- org.jspecify.annotations.Nullable
- Nav
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- RigidBody
- GeneratorBlockEntity.java
- MarsTerrain
- BlockItemMixin.java
- net.minecraft.core.BlockPos
- net.minecraft.world.level.Level
- Moth
- LivelyRenderer.java
- Colossus
- .jump
- ClientShips.java
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- ShipPhysics.java
- .height
- Kind
- Reentry
- SystemRenderer
- ShipHud
- ClientChunkCacheMixin.java
- GantryHologram
- GantryBlock
- GantryBlockEntity.java
- .axis
- EngineSound
- FuelTankBlockEntity
- GeneratorBlock
- .toSphere
- org.joml.Vector3d
- TankScreen.java
- ShieldFx.java
- org.spongepowered.asm.mixin.injection.Inject
- Temperature
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.phys.Vec3
- assertequals
- net.minecraft.resources.Identifier
- IrisMixin.java
- net.minecraft.world.level.material.Fluid
- RigBlockEntity
- PlayerListMixin.java
- net.minecraft.world.level.block.Block
- MarsDensity
- Shard.java
- ShipRenderer.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- ElectrolyzerBlockEntity
- Ship
- Air.java
- OxygenTankItem
- net.minecraft.world.level.levelgen.structure.BoundingBox
- MarsCaves
- PhobosTerrain
- ShipHud.java
- MarsCavesTest.java
- LavaTubeLayoutTest
- MarsCavesTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 156 edges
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
- `Piece` --references--> `FreighterWreckLayout`  [EXTRACTED]
  src/main/java/de/spacers/world/FreighterWreck.java → src/main/java/de/spacers/world/FreighterWreckLayout.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (94 total, 60 thin omitted)

### Community 1 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.13
Nodes (3): ElectrolyzerBlock, SolarPanelBlock, BlockEntity

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.15
Nodes (3): ShipPhysics, Body, Mars

### Community 4 - "DustParticles.java"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 5 - "Ship"
Cohesion: 0.21
Nodes (3): Pose, Ship, Move

### Community 6 - "SpaceRSClient.java"
Cohesion: 0.15
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (3): OilField, FreighterWreck, LavaTube

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.06
Nodes (18): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+10 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.05
Nodes (14): TankMenu, Open, Slot, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+6 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.17
Nodes (4): ApproachTest, CratersTest, FreighterWreckLayoutTest, MagmaChamberTest

### Community 23 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (5): OxygenGeneratorBlockEntity, BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (6): OilSlickBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.08
Nodes (6): MarsCaves, MarsTerrain, Volcano, PhobosTerrain, MarsTerrainTest, PhobosTerrainTest

### Community 40 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): RigBlock, Multiblock, CoreSummonerBlock, DustWebBlock

### Community 41 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Moth"
Cohesion: 0.11
Nodes (3): Moth, LightGoal, RestGoal

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 44 - "Colossus"
Cohesion: 0.08
Nodes (3): Colossus, Seat, Control

### Community 47 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - ".height"
Cohesion: 0.14
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 57 - "GantryBlockEntity.java"
Cohesion: 0.08
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 63 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (5): Approach, Autopilot, CelestialBody, Engine, Space

### Community 67 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.15
Nodes (4): ChunkMapMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (5): ContainerOpenersCounterMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 77 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (6): OxygenGeneratorBlock, CasingBlock, HeatShieldBlock, Emitter, SealBlock, SeleniteBlock

### Community 79 - "MarsDensity"
Cohesion: 0.17
Nodes (3): Piece, MagmaChamberFeature, MonolithFeature

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ElectrolyzerBlockEntity"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

## Knowledge Gaps
- **39 isolated node(s):** `NONE`, `AIR`, `HULL`, `EDGE`, `GLASS` (+34 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 356 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.entity.BlockEntity`, `GantryBlockEntity`, `SpaceRSClient.java`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `MarsMob.java`, `net.minecraft.world.entity.EntityType`, `TankSlots.java`, `SpaceRS.java`, `RigBlockEntity.java`, `Override`, `SpaceSuitItem.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.Direction`, `GeneratorBlockEntity.java`, `BlockItemMixin.java`, `Moth`, `LivelyRenderer.java`, `ShipPhysics.java`, `.height`, `GantryHologram`, `GantryBlock`, `GantryBlockEntity.java`, `SpaceRSClient.java`, `ShieldFx.java`, `net.minecraft.resources.Identifier`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.block.Block`, `MarsDensity`, `Shard.java`, `ShipHud.java`?**
  _High betweenness centrality (0.106) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _39 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.entity.BlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.12727272727272726 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.server.level.ServerLevel`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.world.phys.Vec3`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `RigidBody`, `Colossus`, `.jump`, `ShipRenderer.java`, `Reentry`, `ElectrolyzerBlockEntity`, `Ship`, `SpaceRS.java`, `Shipyard.java`, `.get`, `org.joml.Vector3d`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.resources.Identifier`, `net.minecraft.core.BlockPos`, `RigBlockEntity.java`, `GantryBlock`, `GantryBlockEntity.java`, `Content.java`, `ShipHud.java`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.1452991452991453 - nodes in this community are weakly interconnected._