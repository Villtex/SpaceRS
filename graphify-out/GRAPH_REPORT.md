# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 164 files · ~92,764 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2488 nodes · 8148 edges · 111 communities (32 shown, 79 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 274 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d1bac9c3`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.RenderShape
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.Level
- GantryRenderer.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- PhobosDensity
- Core
- LowGravity
- MarsMob.java
- ShipHud.java
- net.minecraft.util.RandomSource
- SpaceRS
- OxygenGeneratorBlockEntity
- org.junit.jupiter.api.Test
- RigBlockEntity.java
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- BatteryBlock
- org.jspecify.annotations.Nullable
- Nav
- net.minecraft.world.phys.shapes.VoxelShape
- CableBlock.java
- ShieldFx
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- NavMenu
- MarsTerrain
- BlockItemMixin.java
- net.minecraft.core.BlockPos
- Art
- Moth
- SpaceRSClient.java
- Colossus
- JumpCost
- net.minecraft.client.multiplayer.ClientLevel
- .SpaceRSClient
- ShipPhysics.java
- DustParticles.java
- Kind
- HeatShieldBlockEntity
- net.minecraft.core.BlockPos
- ShipHud
- org.spongepowered.asm.mixin.injection.Inject
- MothTests.java
- Air.java
- .axis
- EngineSound
- FuelTankBlockEntity
- net.minecraft.util.RandomSource
- .toSphere
- net.minecraft.server.level.ServerPlayer
- TankScreen
- Shard.java
- net.minecraft.world.phys.Vec3
- GeneratorBlock
- Shipyard.java
- EnvironmentAttributeSystemMixin.java
- GeneratorBlockEntity
- GantryScreen
- IrisMixin.java
- net.minecraft.world.level.WorldGenLevel
- RigBlockEntity
- PlayerListMixin.java
- net.minecraft.world.level.block.Block
- .postProcess
- MagmaChamberFeature.java
- Shard
- ShipRenderer.java
- SurveyScreen
- ClientShips.java
- Ship
- OxygenTankItem
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .of
- ElectrolyzerBlockEntity
- MagmaAltarBlock
- org.spongepowered.asm.mixin.Mixin
- BatteryBlockEntity
- CasingBlock
- EnginePayload
- .orbit
- AssistPayload
- LavaTubeLayoutTest.java
- MarsCavesTest.java
- SurveyPayload
- GantryPreviewPayload
- GantryStartPayload
- HeatShieldPayload
- PilotPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 157 edges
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
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (111 total, 79 thin omitted)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (4): Autopilot, CelestialBody, ShipPhysics, Body

### Community 4 - "DustParticles.java"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 5 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.12
Nodes (3): Seat, Control, Move

### Community 11 - "LavaTube.java"
Cohesion: 0.10
Nodes (3): OilField, FreighterWreck, LavaTube

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "PhobosDensity"
Cohesion: 0.07
Nodes (17): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+9 more)

### Community 18 - "ShipHud.java"
Cohesion: 0.17
Nodes (3): TankMenu, Open, Slot

### Community 20 - "SpaceRS"
Cohesion: 0.28
Nodes (4): ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.20
Nodes (3): ApproachTest, CratersTest, FreighterWreckLayoutTest

### Community 23 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (4): Entity, JumpDriveBlockEntity, CoreTrophyBlock, Entity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 30 - "org.jspecify.annotations.Nullable"
Cohesion: 0.10
Nodes (4): SolarPanelBlock, BlockEntity, NavComputerBlock, NavComputerBlockEntity

### Community 32 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.12
Nodes (3): OilSlickBlock, GantryRailBlock, BustBlock

### Community 33 - "CableBlock.java"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.16
Nodes (3): Approach, RigidBody, RigidBodyTest

### Community 38 - "MarsTerrain"
Cohesion: 0.07
Nodes (7): Craters, MarsCaves, MarsTerrain, Volcano, PhobosTerrain, MarsTerrainTest, PhobosTerrainTest

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Moth"
Cohesion: 0.11
Nodes (3): Moth, LightGoal, RestGoal

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 47 - ".SpaceRSClient"
Cohesion: 0.15
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "DustParticles.java"
Cohesion: 0.16
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 50 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 67 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.13
Nodes (5): EntityMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 69 - "Shipyard.java"
Cohesion: 0.18
Nodes (3): ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, Shipyard

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 77 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (8): OxygenGeneratorBlock, ElectrolyzerBlock, FuelTankBlock, GantryBlock, HeatShieldBlock, Emitter, JumpDriveBlock, SeleniteBlock

### Community 82 - "ShipRenderer.java"
Cohesion: 0.17
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.23
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 85 - "Ship"
Cohesion: 0.10
Nodes (3): Reentry, Ship, ShipyardData

## Knowledge Gaps
- **39 isolated node(s):** `NONE`, `AIR`, `HULL`, `EDGE`, `GLASS` (+34 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 356 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **79 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `net.minecraft.world.level.Level`, `GantryRenderer.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `PhobosDensity`, `Core`, `MarsMob.java`, `ShipHud.java`, `net.minecraft.util.RandomSource`, `SpaceRS`, `RigBlockEntity.java`, `Override`, `SpaceSuitItem.java`, `BatteryBlock`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.phys.shapes.VoxelShape`, `NavMenu`, `BlockItemMixin.java`, `Moth`, `SpaceRSClient.java`, `ShipPhysics.java`, `DustParticles.java`, `HeatShieldBlockEntity`, `MothTests.java`, `Air.java`, `GantryBlockEntity.java`, `Shard.java`, `net.minecraft.world.level.block.Block`, `MagmaChamberFeature.java`, `Shard`, `OxygenTankItem`, `NavScreen.java`, `ShieldFx.java`, `.suit`, `.caveSpawn`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _39 weakly-connected nodes found - possible missing edges._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `net.minecraft.world.phys.Vec3`, `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `Core`, `ShipRenderer.java`, `ClientShips.java`, `SpaceRS`, `.register`, `Pose`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.11738648947951273 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `net.minecraft.world.level.block.Block`, `RigBlockEntity.java`, `GantryBlockEntity.java`, `Content.java`, `org.jspecify.annotations.Nullable`, `ShieldFx.java`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10158730158730159 - nodes in this community are weakly interconnected._