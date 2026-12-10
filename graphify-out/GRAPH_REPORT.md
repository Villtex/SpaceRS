# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 159 files · ~88,019 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2363 nodes · 7758 edges · 99 communities (31 shown, 68 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 235 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `f2eeb7e6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- net.minecraft.world.damagesource.DamageSource
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.EntityType
- org.jspecify.annotations.Nullable
- net.minecraft.network.protocol.common.custom.CustomPacketPayload
- OxygenGeneratorBlockEntity.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- GantryBlockEntity.java
- Override
- Ship
- SpaceSuitItem.java
- net.minecraft.world.entity.EntityType
- Pose
- RigidBody
- NavComputerBlock
- IrisMixin.java
- net.minecraft.world.level.block.Block
- net.minecraft.core.Direction
- org.joml.Vector3d
- NavScreen
- JumpCost
- MarsTerrain
- org.junit.jupiter.api.Test
- BatteryBlockEntity
- RigBlockEntity.java
- .height
- MarsDensity
- ClientShips.java
- .SpaceRSClient
- net.minecraft.world.level.block.Block
- com.mojang.serialization.MapCodec
- Kind
- TankSlots.java
- Ship
- ShipHud
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- Approach
- Air
- .axis
- ShipHud.java
- .useItemOn
- FuelTankBlockEntity
- .toSphere
- ShipSync
- BlockItemMixin.java
- TankScreen.java
- io.netty.buffer.ByteBuf
- net.minecraft.world.phys.Vec3
- MarsCaves
- Shipyard.java
- OilSlickBlock.java
- GeneratorBlockEntity
- net.minecraft.network.chat.Component
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- RefineryBlockEntity
- ClientChunkCacheMixin.java
- ShipPhysics.java
- ShipRenderer.java
- EngineSound.java
- LivelyRenderer
- Reentry
- SurveyScreen.java
- net.minecraft.world.item.ItemStack
- PumpjackBlockEntity
- SeismicBlockEntity
- net.minecraft.world.level.material.Fluid
- .temperature
- .height
- MultiPlayerGameModeMixin.java
- ShieldFx.java
- CrudeOilBlock.java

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

## Communities (99 total, 68 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (8): GeneratorBlock, RigBlock, SolarPanelBlock, BlockEntity, CockpitBlock, GantryBlock, CoreSummonerBlock, DustWebBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (3): Autopilot, ShipPhysics, Body

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind (+1 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.06
Nodes (8): OilField, Piece, LavaTube, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter, ProbeWreckFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.07
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (9): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+1 more)

### Community 16 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.12
Nodes (3): OxygenCandleItem, Ember, Shard

### Community 20 - "net.minecraft.network.protocol.common.custom.CustomPacketPayload"
Cohesion: 0.08
Nodes (9): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 23 - "GantryBlockEntity.java"
Cohesion: 0.15
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (11): OxygenGeneratorBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, FuelTankBlock, GantryRailBlock, HeatShieldBlock, Emitter (+3 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.16
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 37 - "JumpCost"
Cohesion: 0.07
Nodes (6): TankMenu, Open, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 39 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (4): Approach, ApproachTest, CratersTest, MagmaChamberTest

### Community 41 - "RigBlockEntity.java"
Cohesion: 0.06
Nodes (5): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlock

### Community 45 - "MarsDensity"
Cohesion: 0.23
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 46 - "ClientShips.java"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "Ship"
Cohesion: 0.24
Nodes (3): Pose, Ship, Move

### Community 53 - "ShipHud"
Cohesion: 0.16
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (5): ChunkMapMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, WorldBorderMixin

### Community 55 - "PlayerListMixin.java"
Cohesion: 0.16
Nodes (3): ClientLevelMixin, EnvironmentAttributeSystemMixin, ParticleMixin

### Community 62 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 64 - "BlockItemMixin.java"
Cohesion: 0.17
Nodes (3): BlockItemMixin, PlayerListMixin, Jump

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.26
Nodes (3): ContainerOpenersCounterMixin, LevelExtractorMixin, SoundEngineMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.32
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 92 - ".height"
Cohesion: 0.15
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 325 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **68 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `net.minecraft.world.entity.EntityType` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.damagesource.DamageSource`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `net.minecraft.world.entity.EntityType`, `MarsMob.java`, `org.jspecify.annotations.Nullable`, `SpaceRSClient.java`, `net.minecraft.network.protocol.common.custom.CustomPacketPayload`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.Direction`, `JumpCost`, `RigBlockEntity.java`, `ShieldFx.java`, `TankSlots.java`, `ShipHud.java`, `BlockItemMixin.java`, `OilSlickBlock.java`, `.register`, `EngineSound.java`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.material.Fluid`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.129) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.048115477145148355 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerLevel`, `Seat`, `org.jspecify.annotations.Nullable`, `net.minecraft.network.protocol.common.custom.CustomPacketPayload`, `Ship`, `.transfer`, `ClientShips.java`, `org.spongepowered.asm.mixin.injection.Inject`, `Approach`, `ShipHud.java`, `ShipSync`, `BlockItemMixin.java`, `net.minecraft.world.phys.Vec3`, `Shipyard.java`, `ShipRenderer.java`, `ShipRenderer.java`, `Reentry`, `.collect`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10823311748381129 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `GantryRenderer.java`, `net.minecraft.server.level.ServerLevel`, `RigBlockEntity.java`, `Content.java`, `ShieldFx.java`, `MarsMob.java`, `GantryBlockEntity.java`, `net.minecraft.world.entity.EntityType`, `ShieldFx.java`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._
- **Should `net.minecraft.server.level.ServerLevel` be split into smaller, more focused modules?**
  _Cohesion score 0.11948790896159317 - nodes in this community are weakly interconnected._