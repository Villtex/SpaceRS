# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 127 files · ~69,388 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1886 nodes · 5967 edges · 73 communities (24 shown, 49 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 178 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `1ff25344`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- org.jspecify.annotations.Nullable
- OxygenGeneratorBlockEntity
- net.minecraft.server.level.ServerLevel
- DustStormFx.java
- net.minecraft.server.level.ServerPlayer
- ShipPhysics.java
- Content.java
- NavScreen
- net.minecraft.sounds.SoundEvent
- LavaTube.java
- com.mojang.serialization.MapCodec
- Core
- SpaceSuitItem.java
- NavMenu.java
- io.netty.buffer.ByteBuf
- LivelyRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.block.entity.BlockEntity
- Override
- .get
- net.minecraft.world.phys.Vec3
- org.spongepowered.asm.mixin.Mixin
- .toWorld
- ShipyardData
- net.minecraft.world.level.Level
- Nav
- Ship
- net.minecraft.core.Direction
- Worm
- Ember.java
- CoreTrophyBlock
- MarsTerrain
- asserttrue
- LowGravity.java
- FuelTankBlockEntity
- ShieldFx.java
- CelestialBody
- Colossus
- net.minecraft.world.level.block.state.BlockState
- ClientShips.java
- .glowing
- ShipHud.java
- Kind
- MagmaChamberFeature.java
- .step
- Seat
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- SpaceRS.java
- org.junit.jupiter.api.Test
- org.joml.Vector3d
- .axis
- BlockItemMixin.java
- Temperature
- .toSphere
- net.minecraft.core.BlockPos
- EngineBlock.java
- ShipHud
- PlayerListMixin.java
- Reentry
- .temperature
- Shipyard.java
- MarsTerrainTest
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 122 edges
2. `Ship` - 67 edges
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
- `Content` --references--> `Wisp`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (73 total, 49 thin omitted)

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.19
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "DustStormFx.java"
Cohesion: 0.06
Nodes (8): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTube.java"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.16
Nodes (5): AssistPayload, HeatShieldPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.19
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 23 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.06
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 27 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (5): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, PlayerMixin, SoundEngineMixin

### Community 29 - "ShipyardData"
Cohesion: 0.14
Nodes (3): ShipSync, ShipyardData, Space

### Community 30 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (6): OxygenGeneratorBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, HeatShieldBlock, SeleniteBlock

### Community 32 - "Ship"
Cohesion: 0.19
Nodes (3): Pose, Ship, Move

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 38 - "MarsTerrain"
Cohesion: 0.11
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 42 - "ShieldFx.java"
Cohesion: 0.06
Nodes (10): ShieldFx, Draw, Shade, Surface, ShipRenderer, Draw, Mesh, Quad (+2 more)

### Community 43 - "CelestialBody"
Cohesion: 0.11
Nodes (3): Air, CelestialBody, Mars

### Community 45 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.09
Nodes (6): SolarPanelBlock, BlockEntity, CockpitBlock, Emitter, NavComputerBlock, BustBlock

### Community 46 - "ClientShips.java"
Cohesion: 0.22
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 50 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.14
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 56 - "org.junit.jupiter.api.Test"
Cohesion: 0.18
Nodes (3): ApproachTest, JumpTest, CratersTest

### Community 62 - "net.minecraft.core.BlockPos"
Cohesion: 0.13
Nodes (3): CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

## Knowledge Gaps
- **18 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 275 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **49 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `org.jspecify.annotations.Nullable`, `DustStormFx.java`, `ShipPhysics.java`, `net.minecraft.sounds.SoundEvent`, `LavaTube.java`, `com.mojang.serialization.MapCodec`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `NavMenu.java`, `SpaceRSClient.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `Override`, `net.minecraft.world.level.Level`, `Worm`, `Ember.java`, `CoreTrophyBlock`, `NavScreen.java`, `CelestialBody`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.entity.EntityType`, `ShipHud.java`, `MagmaChamberFeature.java`, `net.neoforged.neoforge.registries.DeferredHolder`?**
  _High betweenness centrality (0.134) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `org.jspecify.annotations.Nullable` be split into smaller, more focused modules?**
  _Cohesion score 0.12554112554112554 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `Reentry`, `net.minecraft.server.level.ServerPlayer`, `Shipyard.java`, `ShieldFx.java`, `CelestialBody`, `ClientShips.java`, `.step`, `Seat`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `.get`, `io.netty.buffer.ByteBuf`, `org.joml.Vector3d`, `net.minecraft.world.phys.Vec3`, `BlockItemMixin.java`, `ShipyardData`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `DustStormFx.java` be split into smaller, more focused modules?**
  _Cohesion score 0.061018437225636525 - nodes in this community are weakly interconnected._
- **Why does `LavaTubeLayout` connect `LavaTube.java` to `ShieldFx.java`, `asserttrue`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `ShipPhysics.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10526315789473684 - nodes in this community are weakly interconnected._