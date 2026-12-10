# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 161 files · ~89,202 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2420 nodes · 7964 edges · 90 communities (34 shown, 56 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 254 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `bfb3912d`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- SpaceRS.java
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- PhobosDensity
- Core
- LowGravity
- MarsMob.java
- ShipHud.java
- net.minecraft.network.codec.StreamCodec
- OxygenGeneratorBlockEntity
- assertequals
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- RigidBody
- net.minecraft.world.phys.shapes.VoxelShape
- Nav
- net.minecraft.world.level.block.Block
- CableBlock.java
- ShieldFx
- ElectrolyzerBlockEntity
- NavMenu
- MarsTerrain
- org.junit.jupiter.api.Test
- net.minecraft.world.level.Level
- RigBlockEntity.java
- Moth
- LivelyRenderer.java
- Colossus
- MarsDensity
- ClientShips.java
- .SpaceRSClient
- .useItemOn
- .height
- Kind
- TankSlots.java
- Multiblock
- ShipHud
- org.spongepowered.asm.mixin.injection.Inject
- BlockItemMixin.java
- org.joml.Vector3d
- net.minecraft.resources.Identifier
- .axis
- EngineSound
- GantryHologram
- MultiPlayerGameModeMixin.java
- .toSphere
- net.minecraft.server.level.ServerPlayer
- JumpCost
- TankScreen
- CrudeOilBlock.java
- net.minecraft.world.phys.Vec3
- MarsCaves
- Shipyard.java
- .orbit
- GeneratorBlockEntity
- GantryScreen
- MarsCavesTest.java
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- LavaTubeLayoutTest
- ClientChunkCacheMixin.java
- Temperature
- ShipRenderer.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- Ship
- optional
- net.minecraft.world.item.ItemStack
- .temperature
- PhobosTerrain

## God Nodes (most connected - your core abstractions)
1. `Content` - 159 edges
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

## Communities (90 total, 56 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (5): GeneratorBlock, RigBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.18
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (8): OilField, Piece, LavaTube, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter, ProbeWreckFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "PhobosDensity"
Cohesion: 0.10
Nodes (9): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+1 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.09
Nodes (9): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, ShipsPayload, SteerPayload (+1 more)

### Community 22 - "assertequals"
Cohesion: 0.14
Nodes (3): CratersTest, PhobosTerrainTest, WindTest

### Community 23 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.08
Nodes (7): OilSlickBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (10): OxygenGeneratorBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, GantryBlock, HeatShieldBlock (+2 more)

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 39 - "org.junit.jupiter.api.Test"
Cohesion: 0.19
Nodes (3): ApproachTest, JumpTest, MagmaChamberTest

### Community 40 - "net.minecraft.world.level.Level"
Cohesion: 0.14
Nodes (4): OxygenCandleItem, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock

### Community 41 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (3): BatteryBlockEntity, HeatShieldBlockEntity, NavComputerBlockEntity

### Community 42 - "Moth"
Cohesion: 0.11
Nodes (3): Moth, LightGoal, RestGoal

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (3): Colossus, Ember, Shard

### Community 45 - "MarsDensity"
Cohesion: 0.27
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 46 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (4): ChunkMapMixin, IrisMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin

### Community 55 - "BlockItemMixin.java"
Cohesion: 0.14
Nodes (3): BlockItemMixin, PlayerListMixin, Jump

### Community 56 - "org.joml.Vector3d"
Cohesion: 0.13
Nodes (4): SystemRenderer, Body, Approach, Autopilot

### Community 57 - "net.minecraft.resources.Identifier"
Cohesion: 0.12
Nodes (3): Air, CelestialBody, Mars

### Community 63 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.14
Nodes (3): ShipSync, ShipyardData, Space

### Community 75 - "RigBlockEntity"
Cohesion: 0.05
Nodes (8): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (6): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin, WorldBorderMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 327 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **56 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustParticles.java`, `SpaceRS.java`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `Core`, `MarsMob.java`, `ShipHud.java`, `SpaceRSClient.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.Level`, `RigBlockEntity.java`, `Moth`, `LivelyRenderer.java`, `TankSlots.java`, `BlockItemMixin.java`, `net.minecraft.resources.Identifier`, `CrudeOilBlock.java`, `net.minecraft.world.entity.EntityType`, `RigBlockEntity`, `ShipPhysics.java`?**
  _High betweenness centrality (0.116) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.04487004103967168 - nodes in this community are weakly interconnected._
- **Why does `MagmaChamber` connect `Kind` to `.useItemOn`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.11212121212121212 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerLevel`, `Seat`, `Shipyard.java`, `ClientShips.java`, `ShipRenderer.java`, `net.minecraft.network.codec.StreamCodec`, `org.spongepowered.asm.mixin.injection.Inject`, `BlockItemMixin.java`, `org.joml.Vector3d`, `net.minecraft.resources.Identifier`, `Pose`, `.register`, `net.minecraft.server.level.ServerPlayer`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.07247223845704266 - nodes in this community are weakly interconnected._