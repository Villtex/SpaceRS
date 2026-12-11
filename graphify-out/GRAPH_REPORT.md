# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 169 files · ~98,206 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2582 nodes · 8442 edges · 105 communities (37 shown, 68 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 286 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4b2373e8`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustStormFx
- ClientShips.java
- GantryRenderer.java
- MagmaChamberFeature.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- LowGravity.java
- PhobosMob.java
- net.minecraft.server.level.ServerPlayer
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- Shipyard.java
- org.junit.jupiter.api.Test
- Nav
- Override
- .register
- SpaceSuitItem.java
- Content.java
- Pose
- Ship
- GeneratorBlockEntity.java
- SolarPanelBlock
- net.minecraft.core.BlockPos
- net.minecraft.core.Direction
- ShieldFx
- RigidBody
- TankMenu
- MarsTerrain
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.Level
- Art
- Override
- SpaceRSClient.java
- Colossus
- org.joml.Vector3d
- DustParticles.java
- .SpaceRSClient
- org.jspecify.annotations.Nullable
- Kind
- Shipyard
- AssistPayload
- ShipHud
- net.minecraft.world.level.storage.ValueInput
- MothTests.java
- Roller
- net.minecraft.world.level.levelgen.structure.BoundingBox
- GantryBlockEntity.java
- CockpitBlock
- net.minecraft.world.entity.LivingEntity
- PlayerListMixin.java
- .toSphere
- Space.java
- Mars.java
- TankScreen.java
- PhobosTerrain
- ClientChunkCacheMixin.java
- org.spongepowered.asm.mixin.Mixin
- CelestialBody.java
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.network.chat.Component
- IrisMixin.java
- Air.java
- RigBlockEntity
- ElectrolyzerBlockEntity
- Leaper
- SurveyScreen.java
- Shard.java
- LightGoal
- ShipRenderer.java
- ShipHud.java
- ClientLevelMixin.java
- ElectrolyzerBlock
- Temperature
- HeatShieldBlock
- LavaTube.java
- .height
- MercuryTerrain
- BlockItemMixin.java
- Reentry
- MultiPlayerGameModeMixin.java
- ShieldFx.java
- EngineSound
- Seat
- CasingBlock
- CrudeOilBlock.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 161 edges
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
- `Content` --references--> `SpaceSuitItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/SpaceSuitItem.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (105 total, 68 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (9): OxygenGeneratorBlock, BatteryBlock, GantryBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.14
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Mars, Wind

### Community 5 - "ClientShips.java"
Cohesion: 0.22
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (21): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+13 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.31
Nodes (7): SurveyPayload, EnginePayload, GantryPreviewPayload, PilotPayload, ShipsPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (7): Thrust, LeapTest, ApproachTest, ThrustTest, LowGravityTest, MarsCavesTest, WindTest

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.09
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Ship"
Cohesion: 0.15
Nodes (3): EntityMixin, Ship, Move

### Community 30 - "GeneratorBlockEntity.java"
Cohesion: 0.09
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (6): OilSlickBlock, RigBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.26
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "TankMenu"
Cohesion: 0.22
Nodes (3): TankMenu, Open, Slot

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (4): ChunkMapMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 40 - "net.minecraft.world.level.Level"
Cohesion: 0.12
Nodes (4): OxygenCandleItem, GeneratorBlock, PortBlock, FuelTankBlock

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 45 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (5): Approach, Autopilot, CelestialBody, JumpCost, JumpTest

### Community 46 - "DustParticles.java"
Cohesion: 0.16
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 47 - ".SpaceRSClient"
Cohesion: 0.16
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "org.jspecify.annotations.Nullable"
Cohesion: 0.06
Nodes (5): BatteryBlockEntity, BlockEntity, HeatShieldBlockEntity, JumpDriveBlock, NavComputerBlockEntity

### Community 50 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 58 - "GantryBlockEntity.java"
Cohesion: 0.08
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 62 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 66 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (4): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.08
Nodes (4): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, SeismicBlockEntity

### Community 76 - "ElectrolyzerBlockEntity"
Cohesion: 0.10
Nodes (5): FluidStacksResourceHandler, ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 80 - "Shard.java"
Cohesion: 0.11
Nodes (3): OxygenTankItem, Ember, Shard

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 88 - "LavaTube.java"
Cohesion: 0.10
Nodes (4): OilField, EngineBlock, FreighterWreck, LavaTube

### Community 91 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

## Knowledge Gaps
- **41 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+36 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 363 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **68 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `MagmaChamberFeature.java`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `Core`, `PhobosMob.java`, `TankSlots.java`, `net.minecraft.network.codec.StreamCodec`, `Override`, `SpaceSuitItem.java`, `GeneratorBlockEntity.java`, `net.minecraft.core.BlockPos`, `TankMenu`, `net.minecraft.world.level.Level`, `Override`, `SpaceRSClient.java`, `DustParticles.java`, `NavScreen.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.storage.ValueInput`, `MothTests.java`, `Roller`, `GantryBlockEntity.java`, `net.minecraft.world.entity.LivingEntity`, `Mars.java`, `Air.java`, `ElectrolyzerBlockEntity`, `Shard.java`, `ShipHud.java`, `LavaTube.java`, `BlockItemMixin.java`, `ShieldFx.java`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.128) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _41 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.06281920326864147 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `Seat`, `net.minecraft.server.level.ServerLevel`, `org.spongepowered.asm.mixin.Mixin`, `ClientShips.java`, `org.spongepowered.asm.mixin.injection.Inject`, `org.joml.Vector3d`, `Pose`, `ShipRenderer.java`, `Shipyard`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.network.codec.StreamCodec`, `.register`, `BlockItemMixin.java`, `Reentry`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1346153846153846 - nodes in this community are weakly interconnected._
- **Why does `Core` connect `Core` to `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.EntityType`, `net.minecraft.sounds.SoundEvent`, `PhobosMob.java`, `net.minecraft.world.level.storage.ValueInput`, `Override`, `GantryBlockEntity.java`, `Ship`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.13813813813813813 - nodes in this community are weakly interconnected._