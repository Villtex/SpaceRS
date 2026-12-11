# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 173 files · ~101,842 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2699 nodes · 8883 edges · 101 communities (39 shown, 62 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 290 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ff99ef15`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- ShipPhysics.java
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- net.minecraft.util.RandomSource
- Override
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- LowGravity.java
- .SpaceRS
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- .approach
- Override
- SpaceSuitItem.java
- Content.java
- Pose
- net.minecraft.sounds.SoundEvent
- NavMenu.java
- Piece
- net.minecraft.core.BlockPos
- net.minecraft.core.Direction
- ShieldFx
- .thrust
- net.minecraft.world.item.ItemStack
- MarsTerrain
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.Level
- Art
- Override
- org.jspecify.annotations.Nullable
- Colossus
- org.joml.Vector3d
- ChunkMapMixin.java
- .SpaceRSClient
- net.minecraft.world.level.block.entity.BlockEntity
- Kind
- Ship
- net.minecraft.world.level.material.Fluid
- ShipHud.java
- OxygenGeneratorBlockEntity
- Worm
- GantryBlockEntity.java
- net.minecraft.nbt.CompoundTag
- com.geckolib.animatable.instance.AnimatableInstanceCache
- GantryBlock
- Shipyard.java
- PlayerListMixin.java
- .toSphere
- .axis
- TankMenu
- TankScreen.java
- PhobosTerrain
- ClientChunkCacheMixin.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.WorldGenLevel
- net.minecraft.network.chat.Component
- IrisMixin.java
- Air.java
- RigBlockEntity
- FuelTankBlockEntity
- SystemRenderer
- SurveyScreen.java
- net.minecraft.world.entity.LivingEntity
- Override
- ShipRenderer.java
- SolarPanelBlock
- ClientShips.java
- Reentry
- Temperature
- HeatShieldBlock
- LavaTube.java
- Strider
- .height
- MercuryTerrain
- BatteryBlock
- GeneratorBlock
- MultiPlayerGameModeMixin.java
- ShieldFx.java
- EnginePayload
- Seat
- CasingBlock
- GantryStartPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 170 edges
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
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `RigBlock` --references--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RigBlock.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (101 total, 62 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (7): ElectrolyzerBlock, CockpitBlock, GantryRailBlock, Emitter, BustBlock, CoreTrophyBlock, SeleniteBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.16
Nodes (3): Autopilot, ShipPhysics, Body

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.06
Nodes (5): GantryRenderer, Frame, LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (3): HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "Override"
Cohesion: 0.07
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (21): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+13 more)

### Community 18 - ".SpaceRS"
Cohesion: 0.14
Nodes (3): ShipSync, ShipyardData, Space

### Community 20 - "SpaceRS.java"
Cohesion: 0.08
Nodes (9): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (6): ApproachTest, JumpTest, NavTest, FreighterWreckLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.09
Nodes (3): Drifter, Newt, Weaver

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (6): OilSlickBlock, RigBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.14
Nodes (4): ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 40 - "net.minecraft.world.level.Level"
Cohesion: 0.15
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 41 - "Art"
Cohesion: 0.10
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "org.jspecify.annotations.Nullable"
Cohesion: 0.15
Nodes (3): JumpDriveBlock, NavComputerBlock, NavComputerBlockEntity

### Community 45 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (4): Approach, CelestialBody, JumpCost, Engine

### Community 47 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 58 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.12
Nodes (4): DungeonMob, Entity, JumpDriveBlockEntity, Entity

### Community 62 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 64 - "TankMenu"
Cohesion: 0.24
Nodes (3): TankMenu, Open, Slot

### Community 66 - "PhobosTerrain"
Cohesion: 0.14
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, PlayerMixin, SoundEngineMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 80 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.13
Nodes (3): AshClump, Ember, Shard

### Community 81 - "Override"
Cohesion: 0.06
Nodes (7): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 88 - "LavaTube.java"
Cohesion: 0.12
Nodes (3): OilField, FreighterWreck, LavaTube

### Community 91 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

## Knowledge Gaps
- **41 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+36 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 362 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **62 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `ShipPhysics.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `Override`, `com.mojang.serialization.MapCodec`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.sounds.SoundEvent`, `NavMenu.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.Level`, `Override`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.level.material.Fluid`, `ShipHud.java`, `Worm`, `GantryBlockEntity.java`, `GantryBlock`, `TankMenu`, `SpaceRSClient.java`, `Air.java`, `net.minecraft.world.entity.LivingEntity`, `Override`, `LavaTube.java`, `Strider`, `ShieldFx.java`?**
  _High betweenness centrality (0.123) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _41 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.0734567901234568 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `net.minecraft.network.chat.Component`, `Content.java`, `MercuryMob.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `GantryBlockEntity.java`, `net.minecraft.nbt.CompoundTag`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `GantryBlock`, `ShieldFx.java`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._
- **Why does `JumpDriveBlockEntity` connect `com.geckolib.animatable.instance.AnimatableInstanceCache` to `net.minecraft.core.BlockPos`, `MercuryMob.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.block.entity.BlockEntity`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.060153776571687016 - nodes in this community are weakly interconnected._