# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 122 files · ~66,967 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1824 nodes · 5701 edges · 75 communities (24 shown, 51 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 165 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `93ca39e9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- DustWebBlock.java
- ElectrolyzerBlockEntity
- OxygenGeneratorBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- net.minecraft.world.level.Level
- ShipPhysics.java
- Content.java
- NavScreen
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- com.mojang.serialization.MapCodec
- Core
- SpaceSuitItem.java
- NavMenu.java
- identifier
- LivelyRenderer.java
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.core.BlockPos
- Override
- .register
- net.minecraft.world.entity.Entity
- org.spongepowered.asm.mixin.Mixin
- Pose
- net.minecraft.server.level.ServerPlayer
- net.minecraft.world.level.block.Block
- Nav
- Ship
- net.minecraft.core.Direction
- LavaTube.java
- SystemRenderer
- com.geckolib.animatable.instance.AnimatableInstanceCache
- MarsTerrain
- assertequals
- LowGravity.java
- FuelTankBlockEntity
- Air.java
- Colossus
- net.minecraft.world.level.block.state.BlockState
- ClientShips.java
- .SpaceRSClient
- ShipHud.java
- Kind
- MagmaChamberFeature.java
- RigidBody
- net.minecraft.world.phys.Vec3
- org.spongepowered.asm.mixin.injection.Inject
- SpaceRS.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- BlockItemMixin.java
- Temperature
- .toSphere
- MagmaAltarBlock
- DustStormFx.java
- EngineBlock
- ShipRenderer
- PlayerListMixin.java
- MarsCavesTest.java
- Shipyard.java
- .orbit
- .distance
- EnvironmentAttributeSystemMixin.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 117 edges
2. `Ship` - 65 edges
3. `NavScreen` - 64 edges
4. `Colossus` - 47 edges
5. `Core` - 46 edges
6. `Pose` - 38 edges
7. `MarsTerrain` - 36 edges
8. `Shipyard` - 33 edges
9. `LavaTubeLayout` - 29 edges
10. `Body` - 28 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Shade`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (75 total, 51 thin omitted)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.17
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 5 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (3): OxygenCandleItem, PortBlock, CockpitBlock

### Community 11 - "NavScreen"
Cohesion: 0.08
Nodes (3): NavScreen, ShipHud, Heat

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (6): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, Ember, Shard

### Community 20 - "identifier"
Cohesion: 0.16
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 23 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (4): BatteryBlockEntity, BlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Drifter, Newt, Worm

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.19
Nodes (5): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (7): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, FuelTankBlock, JumpDriveBlock, SeleniteBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (3): CableBlock, Net, SealBlock

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 45 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.11
Nodes (4): NavComputerBlock, BustBlock, CoreSummonerBlock, CoreTrophyBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 50 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.19
Nodes (3): ApproachTest, CratersTest, MagmaChamberTest

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (4): Approach, Autopilot, CelestialBody, Space

### Community 65 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 69 - "Shipyard.java"
Cohesion: 0.17
Nodes (3): LevelExtractorMixin, ServerLevelMixin, Shipyard

## Knowledge Gaps
- **18 isolated node(s):** `INSTANCE`, `CAVES`, `HEIGHT`, `NEAR_TUBE`, `REGION` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 268 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **51 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `DustParticles.java`, `net.minecraft.world.level.Level`, `ShipPhysics.java`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `NavMenu.java`, `SpaceRSClient.java`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.level.block.Block`, `net.minecraft.core.Direction`, `LavaTube.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Air.java`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `ShipHud.java`, `MagmaChamberFeature.java`, `DustStormFx.java`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.neoforge.registries.DeferredHolder`, `.register`?**
  _High betweenness centrality (0.104) - this node is a cross-community bridge._
- **What connects `INSTANCE`, `CAVES`, `HEIGHT` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.06939890710382514 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ShipRenderer`, `net.minecraft.core.Direction`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `org.spongepowered.asm.mixin.Mixin`, `ShipRenderer.java`, `ClientShips.java`, `identifier`, `net.minecraft.world.phys.Vec3`, `org.spongepowered.asm.mixin.injection.Inject`, `net.minecraft.core.BlockPos`, `org.joml.Vector3d`, `net.minecraft.world.entity.Entity`, `BlockItemMixin.java`, `Pose`, `net.minecraft.server.level.ServerPlayer`, `.register`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._
- **Should `net.minecraft.world.level.Level` be split into smaller, more focused modules?**
  _Cohesion score 0.1294871794871795 - nodes in this community are weakly interconnected._
- **Why does `MagmaChamber` connect `Kind` to `MarsMob.java`, `assertequals`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `ShipPhysics.java` be split into smaller, more focused modules?**
  _Cohesion score 0.13333333333333333 - nodes in this community are weakly interconnected._