# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 159 files · ~88,088 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2364 nodes · 7761 edges · 95 communities (28 shown, 67 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 235 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `e36dbbcb`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- .statusBar
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.EntityType
- MarsMob.java
- TankMenu.java
- SpaceRSClient.java
- list
- OxygenGeneratorBlockEntity.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- JumpDriveBlockEntity
- Override
- Ship
- SpaceSuitItem.java
- net.minecraft.world.entity.EntityType
- Pose
- RigidBody
- net.minecraft.world.phys.shapes.VoxelShape
- IrisMixin.java
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- ElectrolyzerBlockEntity
- NavMenu.java
- MarsTerrain
- org.junit.jupiter.api.Test
- BatteryBlockEntity
- Colossus.java
- AssistPayload
- .height
- ClientShips.java
- .SpaceRSClient
- .height
- com.mojang.serialization.MapCodec
- Kind
- TankSlots.java
- Ship
- ShipHud
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- Approach
- Air.java
- .axis
- GantryStartPayload
- GantryHologram
- FuelTankBlockEntity
- .toSphere
- ShipyardData
- ShipSync.java
- TankScreen.java
- CasingBlock
- net.minecraft.world.phys.Vec3
- MarsCaves
- Shipyard.java
- EnginePayload
- GeneratorBlockEntity
- net.minecraft.network.chat.Component
- SurveyPayload
- net.minecraft.world.level.Level
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- RefineryBlockEntity
- ClientChunkCacheMixin.java
- ShipPhysics.java
- GantryPreviewPayload
- net.minecraft.resources.Identifier
- ShipRenderer.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- HeatShieldPayload
- Reentry
- PilotPayload
- net.minecraft.world.item.ItemStack
- PumpjackBlockEntity
- SeismicBlockEntity
- net.minecraft.world.level.material.Fluid
- .temperature
- .height
- ShieldFx.java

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
10. `RigBlockEntity` - 34 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `TankScreen` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/client/TankScreen.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (95 total, 67 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (9): GeneratorBlock, RigBlock, SolarPanelBlock, BlockEntity, CockpitBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock (+1 more)

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind (+1 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.06
Nodes (4): OilField, LavaTube, Mars, ProbeWreckFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.06
Nodes (13): Piece, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (19): CraterDensity, INSTANCE, Sampler, MagmaChamberFeature, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+11 more)

### Community 16 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (4): Ember, Shard, LowGravity, LowGravityTest

### Community 18 - "TankMenu.java"
Cohesion: 0.17
Nodes (3): TankMenu, Open, Slot

### Community 20 - "list"
Cohesion: 0.37
Nodes (3): ShipsPayload, TransitionPayload, SpaceRS

### Community 22 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.11
Nodes (4): JumpTest, NavTest, LavaTubeLayoutTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 27 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.04
Nodes (3): Content, OxygenCandleItem, CrudeOilBlock

### Community 30 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.08
Nodes (7): OilSlickBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock, Entity

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (9): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock, HeatShieldBlock, JumpDriveBlock (+1 more)

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 46 - "ClientShips.java"
Cohesion: 0.13
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 52 - "Ship"
Cohesion: 0.18
Nodes (3): Pose, Ship, Move

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (3): ChunkMapMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin

### Community 55 - "PlayerListMixin.java"
Cohesion: 0.19
Nodes (3): ClientLevelMixin, ParticleMixin, PlayerListMixin

### Community 56 - "Approach"
Cohesion: 0.13
Nodes (3): Autopilot, CelestialBody, Space

### Community 62 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 63 - "ShipyardData"
Cohesion: 0.10
Nodes (3): Jump, JumpCost, ShipyardData

### Community 69 - "Shipyard.java"
Cohesion: 0.13
Nodes (4): ContainerOpenersCounterMixin, PlayerMixin, ServerLevelMixin, Shipyard

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.17
Nodes (4): BlockItemMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 325 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **67 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `net.minecraft.world.entity.EntityType` to `GantryBlockEntity`, `DustParticles.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `MarsMob.java`, `TankMenu.java`, `SpaceRSClient.java`, `list`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.level.block.Block`, `NavMenu.java`, `Colossus.java`, `GeneratorBlockEntity.java`, `TankSlots.java`, `ShipHud`, `Air.java`, `ShipSync.java`, `net.minecraft.world.level.Level`, `net.neoforged.neoforge.network.handling.IPayloadContext`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.109) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.046886446886446886 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerLevel`, `Seat`, `DustParticles.java`, `Shipyard.java`, `org.spongepowered.asm.mixin.Mixin`, `ClientShips.java`, `ShipRenderer.java`, `list`, `Reentry`, `org.spongepowered.asm.mixin.injection.Inject`, `Approach`, `Ship`, `ShipyardData`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.09653092006033183 - nodes in this community are weakly interconnected._
- **Why does `NavScreen` connect `.statusBar` to `TankScreen.java`, `NavScreen`, `NavMenu.java`, `NavScreen.java`, `net.minecraft.resources.Identifier`, `IrisMixin.java`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.14583333333333334 - nodes in this community are weakly interconnected._