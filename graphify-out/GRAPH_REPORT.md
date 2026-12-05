# Graph Report - SpaceRS  (2026-12-05)

## Corpus Check
- 108 files · ~56,155 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 1626 nodes · 4945 edges · 75 communities (20 shown, 55 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 148 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a348531f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Shard.java
- .step
- org.junit.jupiter.api.Test
- ShipHud.java
- DustParticles.java
- net.minecraft.world.level.Level
- ShipPhysics.java
- Content.java
- net.minecraft.sounds.SoundEvent
- LavaTube.java
- com.mojang.serialization.MapCodec
- Core
- SpaceSuitItem.java
- BlockItemMixin.java
- identifier
- LivelyRenderer.java
- net.minecraft.client.multiplayer.ClientLevel
- org.jspecify.annotations.Nullable
- Override
- .get
- org.spongepowered.asm.mixin.Mixin
- Shipyard.java
- .toWorld
- Ship
- net.minecraft.world.level.block.state.BlockState
- OxygenGeneratorBlockEntity.java
- net.minecraft.server.level.ServerLevel
- net.minecraft.util.RandomSource
- net.minecraft.world.phys.Vec3
- SystemRenderer.java
- org.spongepowered.asm.mixin.injection.Inject
- Reentry.java
- MarsTerrain
- Worm
- LowGravity.java
- DustStormFx
- Air.java
- Colossus
- CoreTrophyBlock.java
- ClientShips.java
- .glowing
- net.minecraft.world.level.block.entity.BlockEntity
- net.minecraft.core.BlockPos
- Kind
- org.joml.Vector3d
- Seat
- ShipRenderer
- SpaceRS.java
- CelestialBody
- .axis
- MagmaChamberFeature.java
- Temperature
- .toSphere
- net.minecraft.world.item.Item
- MarsCaves
- mth
- PlayerListMixin.java
- .height
- .temperature
- Howl
- .orbit

## God Nodes (most connected - your core abstractions)
1. `Content` - 107 edges
2. `Ship` - 60 edges
3. `Colossus` - 49 edges
4. `Core` - 46 edges
5. `Pose` - 38 edges
6. `MarsTerrain` - 36 edges
7. `Shipyard` - 33 edges
8. `LavaTubeLayout` - 29 edges
9. `Writer` - 27 edges
10. `ShipPhysics` - 25 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `Colossus`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Colossus.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java
- `Content` --references--> `Mite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (75 total, 55 thin omitted)

### Community 2 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (6): TemperatureTest, CratersTest, LavaTubeLayoutTest, LowGravityTest, MagmaChamberTest, WindTest

### Community 4 - "DustParticles.java"
Cohesion: 0.17
Nodes (4): DustParticles, Cloud, Grain, Swirl

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTube.java"
Cohesion: 0.05
Nodes (13): LavaTube, Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE (+5 more)

### Community 14 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (12): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+4 more)

### Community 16 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 20 - "identifier"
Cohesion: 0.21
Nodes (5): AssistPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 22 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.20
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 23 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (4): ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Drifter, Newt, Weaver

### Community 26 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.20
Nodes (4): ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin

### Community 29 - "Ship"
Cohesion: 0.23
Nodes (3): Pose, Ship, Move

### Community 30 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, EngineBlock, SeleniteBlock

### Community 33 - "net.minecraft.util.RandomSource"
Cohesion: 0.12
Nodes (3): CableBlock, Net, SealBlock

### Community 45 - "CoreTrophyBlock.java"
Cohesion: 0.11
Nodes (4): CockpitBlock, BustBlock, CoreTrophyBlock, Entity

### Community 46 - "ClientShips.java"
Cohesion: 0.13
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 49 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (4): BatteryBlockEntity, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 50 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.18
Nodes (3): ShipPhysics, Body, Engine

### Community 55 - "ShipRenderer"
Cohesion: 0.44
Nodes (4): ShipRenderer, Draw, Mesh, Quad

## Knowledge Gaps
- **18 isolated node(s):** `NONE`, `AIR`, `SHELL`, `FLOOR`, `LAVA` (+13 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 250 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **55 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Shard.java`, `ShipHud.java`, `DustParticles.java`, `net.minecraft.world.level.Level`, `ShipPhysics.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.sounds.SoundEvent`, `LavaTube.java`, `com.mojang.serialization.MapCodec`, `Core`, `SpaceSuitItem.java`, `MarsMob.java`, `SpaceRSClient.java`, `org.jspecify.annotations.Nullable`, `Override`, `net.minecraft.world.level.block.state.BlockState`, `OxygenGeneratorBlockEntity.java`, `Worm`, `Air.java`, `Colossus`, `CoreTrophyBlock.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.EntityType`, `MagmaChamberFeature.java`, `net.minecraft.world.item.Item`, `Mars.java`, `de.spacers.life.SpaceSuitItem`, `.caveSpawn`?**
  _High betweenness centrality (0.113) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `SHELL` to the rest of the system?**
  _18 weakly-connected nodes found - possible missing edges._
- **Should `org.junit.jupiter.api.Test` be split into smaller, more focused modules?**
  _Cohesion score 0.10695187165775401 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.server.level.ServerLevel`, `.step`, `net.minecraft.world.phys.Vec3`, `Reentry.java`, `ShipRenderer.java`, `ClientShips.java`, `net.minecraft.core.BlockPos`, `BlockItemMixin.java`, `org.joml.Vector3d`, `Seat`, `identifier`, `ShipRenderer`, `.get`, `org.spongepowered.asm.mixin.Mixin`, `Shipyard.java`?**
  _High betweenness centrality (0.051) - this node is a cross-community bridge._
- **Should `ShipPhysics.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10952380952380952 - nodes in this community are weakly interconnected._
- **Why does `Colossus` connect `Colossus` to `net.minecraft.world.level.Level`, `Worm`, `Content.java`, `net.minecraft.sounds.SoundEvent`, `MarsMob.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.EntityType`, `Override`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `Content.java` be split into smaller, more focused modules?**
  _Cohesion score 0.057912457912457915 - nodes in this community are weakly interconnected._