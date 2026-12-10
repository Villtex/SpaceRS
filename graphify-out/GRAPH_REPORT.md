# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 161 files · ~89,241 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2420 nodes · 7951 edges · 92 communities (33 shown, 59 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 235 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `919622cc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- net.minecraft.server.level.ServerLevel
- DustParticles.java
- Seat
- net.minecraft.util.RandomSource
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.level.Level
- MarsMob.java
- Moth
- SpaceRSClient.java
- SpaceRS
- OxygenGeneratorBlockEntity.java
- org.junit.jupiter.api.Test
- net.minecraft.world.damagesource.DamageSource
- Override
- Ship
- SpaceSuitItem.java
- net.minecraft.world.entity.EntityType
- Pose
- RigidBody
- net.minecraft.world.phys.shapes.VoxelShape
- IrisMixin.java
- net.minecraft.world.level.block.entity.BlockEntity
- net.minecraft.core.Direction
- GantryBlockEntity.java
- LowGravity.java
- Worm
- NavMenu.java
- MarsTerrain
- net.minecraft.world.level.WorldGenLevel
- BatteryBlockEntity
- RigBlockEntity.java
- MarsDensity
- .height
- PlayerListMixin.java
- ClientShips.java
- SolarPanelBlock
- BatteryBlock
- com.mojang.serialization.MapCodec
- Kind
- TankSlots.java
- EngineSound
- Entity
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- HeatShieldBlockEntity
- Air
- .axis
- .spacers$collideWithShips
- GantryHologram
- FuelTankBlockEntity
- .toSphere
- ShipyardData
- ShipSync.java
- TankScreen.java
- net.minecraft.world.level.block.Block
- EnvironmentAttributeSystemMixin.java
- MarsCaves
- net.minecraft.server.level.ServerLevel
- .orbit
- GeneratorBlockEntity.java
- net.minecraft.network.chat.Component
- MagmaChamberTest
- RigBlockEntity
- Shipyard.java
- RefineryBlockEntity
- ClientChunkCacheMixin.java
- ShipPhysics.java
- MarsCavesTest.java
- org.jspecify.annotations.Nullable
- ShipRenderer.java
- SurveyScreen.java
- Reentry
- net.minecraft.world.entity.player.Player
- PumpjackBlockEntity
- SeismicBlockEntity
- net.minecraft.world.level.material.Fluid
- .height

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
- `Content` --references--> `OxygenCandleItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenCandleItem.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (92 total, 59 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.06
Nodes (7): NavScreen, ShipHud, Heat, Approach, CelestialBody, JumpCost, Space

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (4): GeneratorBlock, RigBlock, CoreSummonerBlock, DustWebBlock

### Community 3 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.13
Nodes (4): Autopilot, ShipPhysics, Body, Engine

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 10 - "net.minecraft.util.RandomSource"
Cohesion: 0.12
Nodes (5): MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter, ProbeWreckFeature

### Community 11 - "LavaTube.java"
Cohesion: 0.08
Nodes (3): OilField, LavaTube, Piece

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.09
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.12
Nodes (9): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+1 more)

### Community 18 - "Moth"
Cohesion: 0.11
Nodes (3): Moth, LightGoal, RestGoal

### Community 19 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (4): GantryRenderer, LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 20 - "SpaceRS"
Cohesion: 0.09
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.13
Nodes (5): ApproachTest, JumpTest, CratersTest, PhobosTerrainTest, WindTest

### Community 24 - "Override"
Cohesion: 0.08
Nodes (4): Crawler, Drifter, Newt, Weaver

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 30 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.10
Nodes (6): OilSlickBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 32 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.11
Nodes (3): OxygenGeneratorBlock, ElectrolyzerBlock, GantryBlock

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.13
Nodes (3): CableBlock, Net, Multiblock

### Community 41 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (6): DungeonMob, BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, JumpDriveBlockEntity, Entity

### Community 43 - "MarsDensity"
Cohesion: 0.24
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 46 - "ClientShips.java"
Cohesion: 0.22
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.17
Nodes (3): MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 55 - "PlayerListMixin.java"
Cohesion: 0.22
Nodes (3): ClientLevelMixin, ParticleMixin, ServerLevelMixin

### Community 63 - "ShipyardData"
Cohesion: 0.12
Nodes (3): Frame, Ship, ShipyardData

### Community 65 - "TankScreen.java"
Cohesion: 0.08
Nodes (5): TankScreen, Tab, TankMenu, Open, Slot

### Community 66 - "net.minecraft.world.level.block.Block"
Cohesion: 0.10
Nodes (4): CasingBlock, HeatShieldBlock, Emitter, SeleniteBlock

### Community 69 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.10
Nodes (3): Shipyard, MagmaAltarBlock, SealBlock

### Community 76 - "Shipyard.java"
Cohesion: 0.13
Nodes (6): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerPlayerGameModeMixin, SoundEngineMixin

### Community 81 - "org.jspecify.annotations.Nullable"
Cohesion: 0.11
Nodes (3): FuelTankBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 82 - "ShipRenderer.java"
Cohesion: 0.06
Nodes (13): ShieldFx, Draw, Shade, Surface, ShipRenderer, Draw, Mesh, Quad (+5 more)

### Community 87 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.12
Nodes (3): OxygenCandleItem, OxygenTankItem, PortBlock

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 327 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **59 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `net.minecraft.world.entity.EntityType` to `GantryBlockEntity`, `DustParticles.java`, `SpaceRS.java`, `net.minecraft.util.RandomSource`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `net.minecraft.world.level.Level`, `MarsMob.java`, `Moth`, `SpaceRSClient.java`, `SpaceRS`, `net.minecraft.world.damagesource.DamageSource`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.level.block.entity.BlockEntity`, `GantryBlockEntity.java`, `Worm`, `NavMenu.java`, `RigBlockEntity.java`, `ShipHud.java`, `PlayerListMixin.java`, `TankSlots.java`, `TankScreen.java`, `net.minecraft.world.level.block.Block`, `GeneratorBlockEntity.java`, `.register`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.entity.player.Player`, `net.minecraft.world.level.material.Fluid`?**
  _High betweenness centrality (0.111) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.05761862658414382 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.core.BlockPos`, `GantryBlockEntity.java`, `RigBlockEntity.java`, `ShipHud.java`, `LavaTube.java`, `net.minecraft.world.entity.EntityType`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.06646825396825397 - nodes in this community are weakly interconnected._
- **Why does `ElectrolyzerBlockEntity` connect `RigBlockEntity.java` to `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.core.BlockPos`, `net.minecraft.core.Direction`, `.register`, `org.jspecify.annotations.Nullable`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1091581868640148 - nodes in this community are weakly interconnected._