# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 172 files · ~101,428 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2692 nodes · 8865 edges · 97 communities (37 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 289 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `74a1200a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.phys.shapes.VoxelShape
- GantryBlockEntity
- Override
- DustParticles.java
- .type
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- net.minecraft.server.level.ServerLevel
- LowGravity.java
- Ship
- TankSlots.java
- SpaceRS.java
- RefineryBlockEntity
- org.junit.jupiter.api.Test
- ApproachTest
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- net.minecraft.network.chat.Component
- .postProcess
- net.minecraft.core.BlockPos
- net.minecraft.core.Direction
- ShieldFx
- Body
- GeneratorBlockEntity
- MarsTerrain
- MultiPlayerGameModeMixin.java
- net.minecraft.world.level.Level
- Art
- Override
- LivelyRenderer.java
- Colossus
- ApproachTest
- PumpjackBlockEntity
- SpaceRSClient
- net.minecraft.world.level.block.entity.BlockEntity
- Kind
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.level.material.Fluid
- ShipHud.java
- OxygenGeneratorBlockEntity
- Heat
- SeismicBlockEntity
- Air.java
- JumpDriveBlockEntity
- GantryBlock
- net.minecraft.world.entity.LivingEntity
- BlockItemMixin.java
- .tick
- .axis
- GantryHologram
- TankScreen.java
- org.junit.jupiter.api.Test
- ClientChunkCacheMixin.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.WorldGenLevel
- NavScreen.java
- IrisMixin.java
- net.minecraft.resources.Identifier
- RigBlockEntity
- FuelTankBlockEntity
- .axis
- net.minecraft.nbt.CompoundTag
- AshClump.java
- Override
- ShipRenderer.java
- Ember
- ClientShips.java
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.level.block.Block
- LavaTube.java
- .temperature
- MercuryTerrain
- .place
- net.minecraft.world.item.Item
- Temperature
- .type

## God Nodes (most connected - your core abstractions)
1. `Content` - 171 edges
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
- `Content` --references--> `AshClump`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/AshClump.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (97 total, 60 thin omitted)

### Community 1 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.05
Nodes (9): OilSlickBlock, CockpitBlock, Entity, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 3 - "Override"
Cohesion: 0.10
Nodes (6): Autopilot, CelestialBody, ShipPhysics, Body, Engine, Space

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 5 - ".type"
Cohesion: 0.18
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (4): CrudeOilBlock, DustWebBlock, HollowSnailFeature, MagmaChamberFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (19): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+11 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (5): Air, TankSlots, FluidStacksResourceHandler, NearTubeFilter, PolarFilter

### Community 20 - "SpaceRS.java"
Cohesion: 0.08
Nodes (10): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (6): TemperatureTest, FreighterWreckLayoutTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest, WindTest

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (4): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, MothTests

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.network.chat.Component"
Cohesion: 0.07
Nodes (5): TankMenu, Open, Slot, NavMenu, ContainerData

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (6): RigBlock, ElectrolyzerBlock, ElectrolyzerBlockEntity, Multiblock, SolarPanelBlock, BlockEntity

### Community 34 - "ShieldFx"
Cohesion: 0.18
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "MultiPlayerGameModeMixin.java"
Cohesion: 0.13
Nodes (4): ChunkMapMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 40 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, GeneratorBlock, BatteryBlock, PortBlock, FuelTankBlock

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.07
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.12
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 47 - "SpaceRSClient"
Cohesion: 0.18
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.05
Nodes (3): BatteryBlockEntity, HeatShieldBlockEntity, SealBlock

### Community 50 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 53 - "ShipHud.java"
Cohesion: 0.13
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 61 - "BlockItemMixin.java"
Cohesion: 0.15
Nodes (3): BlockItemMixin, PlayerListMixin, Jump

### Community 62 - ".tick"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 66 - "org.junit.jupiter.api.Test"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin, Shipyard

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.17
Nodes (3): ClientLevelMixin, EntityMixin, ParticleMixin

### Community 87 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (7): OxygenGeneratorBlock, CasingBlock, HeatShieldBlock, JumpDriveBlock, CoreSummonerBlock, MagmaAltarBlock, SeleniteBlock

### Community 88 - "LavaTube.java"
Cohesion: 0.13
Nodes (3): OilField, FreighterWreck, LavaTube

### Community 91 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

## Knowledge Gaps
- **41 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+36 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 362 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.phys.shapes.VoxelShape`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.network.chat.Component`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.Level`, `Override`, `LivelyRenderer.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.level.material.Fluid`, `GantryBlock`, `BlockItemMixin.java`, `SpaceRSClient.java`, `net.minecraft.resources.Identifier`, `AshClump.java`, `Override`, `net.minecraft.world.level.block.Block`, `LavaTube.java`, `ShipHud.java`?**
  _High betweenness centrality (0.129) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _41 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.phys.shapes.VoxelShape` be split into smaller, more focused modules?**
  _Cohesion score 0.05406746031746032 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.core.BlockPos`, `Air.java`, `net.minecraft.world.level.WorldGenLevel`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11414141414141414 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `net.minecraft.server.level.ServerLevel` to `net.minecraft.core.BlockPos`, `.type`, `Override`, `.type`, `org.spongepowered.asm.mixin.Mixin`, `MultiPlayerGameModeMixin.java`, `ShipRenderer.java`, `Ship`, `ClientShips.java`, `net.minecraft.world.phys.Vec3`, `SpaceRS.java`, `.register`, `Pose`, `BlockItemMixin.java`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.09831649831649832 - nodes in this community are weakly interconnected._