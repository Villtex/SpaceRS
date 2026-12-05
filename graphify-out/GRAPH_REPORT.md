# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 117 files · ~65,808 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1791 nodes · 5576 edges · 74 communities (27 shown, 47 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 159 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `14fa1a1a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- ElectrolyzerBlockEntity
- LavaTubeLayoutTest
- net.minecraft.server.level.ServerLevel
- DustStormFx.java
- net.minecraft.world.level.Level
- Content.java
- NavScreen
- net.minecraft.sounds.SoundEvent
- Writer
- com.mojang.serialization.MapCodec
- Core
- SpaceSuitItem.java
- MarsMob.java
- NavMenu.java
- AssistPayload.java
- LivelyRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- OxygenGeneratorBlockEntity.java
- Override
- .get
- net.minecraft.world.phys.Vec3
- org.spongepowered.asm.mixin.Mixin
- .toWorld
- Ship
- net.minecraft.world.level.block.Block
- org.junit.jupiter.api.Test
- ShipyardData
- net.minecraft.core.Direction
- LavaTube.java
- SystemRenderer.java
- LavaTubeLayout
- MarsTerrain
- LowGravity.java
- .tick
- ShipRenderer.java
- Air.java
- Colossus
- NavComputerBlock.java
- ClientShips.java
- .glowing
- Worm
- Kind
- MagmaChamberFeature.java
- RigidBody
- net.minecraft.world.level.storage.ValueInput
- net.minecraft.server.level.ServerPlayer
- SpaceRS.java
- ApproachTest
- org.joml.Vector3d
- .axis
- BlockItemMixin.java
- Temperature
- .toSphere
- MagmaAltarBlock
- EngineBlock.java
- Kind
- MarsCavesTest.java
- Shipyard.java
- OrbitTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 110 edges
2. `Ship` - 64 edges
3. `NavScreen` - 64 edges
4. `Colossus` - 47 edges
5. `Core` - 46 edges
6. `Pose` - 38 edges
7. `MarsTerrain` - 36 edges
8. `Shipyard` - 33 edges
9. `LavaTubeLayout` - 29 edges
10. `Body` - 27 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Entry` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/client/ClientShips.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipsPayload` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipsPayload.java → src/main/java/de/spacers/ship/Ship.java
- `Shipyard` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/Shipyard.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (74 total, 47 thin omitted)

### Community 0 - "net.minecraft.core.BlockPos"
Cohesion: 0.14
Nodes (3): BlockEntity, NavComputerBlockEntity, DustWebBlock

### Community 1 - "ElectrolyzerBlockEntity"
Cohesion: 0.09
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.19
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustStormFx.java"
Cohesion: 0.06
Nodes (10): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+2 more)

### Community 5 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, OxygenTankItem, MultiPlayerGameModeMixin, PlayerListMixin, PortBlock

### Community 11 - "NavScreen"
Cohesion: 0.06
Nodes (3): NavScreen, ShipHud, Heat

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.20
Nodes (4): Writer, Fill, Room, Tube

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "AssistPayload.java"
Cohesion: 0.21
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (4): ClientLevelMixin, LevelExtractorMixin, ParticleMixin, ServerLevelMixin

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (5): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin

### Community 29 - "Ship"
Cohesion: 0.15
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (6): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, FuelTankBlock, SeleniteBlock

### Community 31 - "org.junit.jupiter.api.Test"
Cohesion: 0.15
Nodes (4): Nav, NavTest, CratersTest, MagmaChamberTest

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (3): CableBlock, Net, SealBlock

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 42 - "ShipRenderer.java"
Cohesion: 0.16
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 44 - "Colossus"
Cohesion: 0.07
Nodes (3): Colossus, Ember, Shard

### Community 45 - "NavComputerBlock.java"
Cohesion: 0.10
Nodes (5): CockpitBlock, NavComputerBlock, BustBlock, CoreTrophyBlock, Entity

### Community 46 - "ClientShips.java"
Cohesion: 0.21
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 54 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.13
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 57 - "org.joml.Vector3d"
Cohesion: 0.13
Nodes (4): Autopilot, CelestialBody, Space, SphereMap

### Community 66 - "Kind"
Cohesion: 0.33
Nodes (6): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 263 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **47 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.core.BlockPos`, `DustStormFx.java`, `net.minecraft.world.level.Level`, `net.minecraft.sounds.SoundEvent`, `com.mojang.serialization.MapCodec`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `NavMenu.java`, `OxygenGeneratorBlockEntity.java`, `Override`, `net.minecraft.world.level.block.Block`, `ShipyardData`, `LavaTube.java`, `Air.java`, `Colossus`, `NavComputerBlock.java`, `net.minecraft.world.entity.EntityType`, `Worm`, `MagmaChamberFeature.java`, `Mars.java`, `de.spacers.life.SpaceSuitItem`, `net.neoforged.neoforge.registries.DeferredHolder`, `.caveSpawn`?**
  _High betweenness centrality (0.096) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.14260249554367202 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ShipyardData`, `net.minecraft.core.Direction`, `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerLevel`, `Shipyard.java`, `org.spongepowered.asm.mixin.Mixin`, `ShipRenderer.java`, `ClientShips.java`, `AssistPayload.java`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.server.level.ServerPlayer`, `org.joml.Vector3d`, `net.minecraft.world.phys.Vec3`, `BlockItemMixin.java`, `.get`?**
  _High betweenness centrality (0.059) - this node is a cross-community bridge._
- **Should `ElectrolyzerBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.0944741532976827 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTubeLayout` to `Kind`, `LavaTube.java`, `LavaTubeLayoutTest`, `list`, `Writer`, `MagmaChamberFeature.java`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `DustStormFx.java` be split into smaller, more focused modules?**
  _Cohesion score 0.056338028169014086 - nodes in this community are weakly interconnected._