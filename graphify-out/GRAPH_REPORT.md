# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 101 files · ~51,407 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1523 nodes · 4562 edges · 64 communities (23 shown, 41 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 146 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `320dca71`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Shard.java
- RigidBody
- org.junit.jupiter.api.Test
- ShipHud.java
- DustParticles.java
- net.minecraft.world.level.Level
- DustStormFx.java
- Content.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- MarsDensity
- Core
- SpaceSuitItem.java
- BlockItemMixin.java
- io.netty.buffer.ByteBuf
- LivelyRenderer.java
- ClientShips.java
- OxygenGeneratorBlockEntity.java
- Override
- .register
- org.spongepowered.asm.mixin.injection.Inject
- Shipyard.java
- .toWorld
- Ship
- net.minecraft.world.level.block.Block
- OxygenGeneratorBlockEntity
- ShipyardData
- net.minecraft.core.Direction
- net.minecraft.world.phys.Vec3
- ShipPhysics.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- Reentry
- MarsTerrain
- Worm
- LowGravity.java
- DustStormFx
- Air.java
- CoreTrophyBlock.java
- com.mojang.serialization.MapCodec
- .glowing
- net.minecraft.world.level.block.entity.BlockEntity
- net.minecraft.core.BlockPos
- org.jspecify.annotations.Nullable
- net.minecraft.server.level.ServerLevel
- Seat
- com.geckolib.animatable.instance.AnimatableInstanceCache
- ShipRenderer
- SpaceRS.java
- ElectrolyzerBlock
- .axis
- EngineBlock.java
- Temperature
- .height
- OxygenTankItem
- MarsCavesTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 98 edges
2. `Ship` - 60 edges
3. `Core` - 46 edges
4. `Pose` - 38 edges
5. `MarsTerrain` - 36 edges
6. `Shipyard` - 33 edges
7. `LavaTubeLayout` - 29 edges
8. `Writer` - 27 edges
9. `ShipPhysics` - 25 edges
10. `Worm` - 23 edges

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

## Communities (64 total, 41 thin omitted)

### Community 2 - "org.junit.jupiter.api.Test"
Cohesion: 0.15
Nodes (4): SphereMapTest, CratersTest, LavaTubeLayoutTest, WindTest

### Community 4 - "DustParticles.java"
Cohesion: 0.16
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 5 - "net.minecraft.world.level.Level"
Cohesion: 0.16
Nodes (4): OxygenCandleItem, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.07
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "MarsDensity"
Cohesion: 0.12
Nodes (9): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+1 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "io.netty.buffer.ByteBuf"
Cohesion: 0.20
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "ClientShips.java"
Cohesion: 0.14
Nodes (4): ClientShips, Entry, ClientLevelMixin, ParticleMixin

### Community 23 - "OxygenGeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (4): BatteryBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 24 - "Override"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 26 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (6): EnvironmentAttributeSystemMixin, LevelExtractorMixin, MinecraftMixin, ServerLevelMixin, SoundEngineMixin, WorldBorderMixin

### Community 27 - "Shipyard.java"
Cohesion: 0.11
Nodes (4): ContainerOpenersCounterMixin, PlayerListMixin, PlayerMixin, Shipyard

### Community 29 - "Ship"
Cohesion: 0.28
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.world.level.block.Block"
Cohesion: 0.11
Nodes (4): OxygenGeneratorBlock, BatteryBlock, FuelTankBlock, SeleniteBlock

### Community 32 - "ShipyardData"
Cohesion: 0.14
Nodes (3): ShipSync, ShipyardData, Space

### Community 35 - "ShipPhysics.java"
Cohesion: 0.05
Nodes (5): SystemRenderer, Body, CelestialBody, SphereMap, OrbitTest

### Community 36 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.11
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 41 - "DustStormFx"
Cohesion: 0.14
Nodes (4): DustStormFx, Devil, Howl, Wind

### Community 49 - "net.minecraft.core.BlockPos"
Cohesion: 0.10
Nodes (3): CoreSummonerBlock, DustWebBlock, SealBlock

### Community 52 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.17
Nodes (3): ShipPhysics, Body, Engine

### Community 55 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **10 isolated node(s):** `HEIGHT`, `REGION`, `CAVES`, `NEAR_TUBE`, `ICE` (+5 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 237 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **41 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Shard.java`, `ShipHud.java`, `net.minecraft.world.level.Level`, `DustStormFx.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `MarsDensity`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `SpaceRSClient.java`, `OxygenGeneratorBlockEntity.java`, `Override`, `net.minecraft.world.level.block.Block`, `ShipyardData`, `ShipPhysics.java`, `Worm`, `Air.java`, `CoreTrophyBlock.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.core.BlockPos`, `com.geckolib.animatable.instance.AnimatableInstanceCache`?**
  _High betweenness centrality (0.131) - this node is a cross-community bridge._
- **What connects `HEIGHT`, `REGION`, `CAVES` to the rest of the system?**
  _10 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.14855072463768115 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `ShipyardData`, `net.minecraft.world.phys.Vec3`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `net.minecraft.world.level.Level`, `Reentry`, `ShipRenderer.java`, `.assemble`, `net.minecraft.core.BlockPos`, `BlockItemMixin.java`, `net.minecraft.server.level.ServerLevel`, `Seat`, `ClientShips.java`, `ShipRenderer`, `io.netty.buffer.ByteBuf`, `.register`, `Shipyard.java`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `DustStormFx.java` be split into smaller, more focused modules?**
  _Cohesion score 0.1323529411764706 - nodes in this community are weakly interconnected._
- **Why does `OxygenGeneratorBlockEntity` connect `OxygenGeneratorBlockEntity` to `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.core.BlockPos`, `org.jspecify.annotations.Nullable`, `OxygenGeneratorBlockEntity.java`, `Shipyard.java`?**
  _High betweenness centrality (0.038) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.053075396825396824 - nodes in this community are weakly interconnected._