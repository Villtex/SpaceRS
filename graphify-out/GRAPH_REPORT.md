# Graph Report - SpaceRS  (2026-12-09)

## Corpus Check
- 157 files · ~86,996 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2351 nodes · 7701 edges · 96 communities (32 shown, 64 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 235 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `fddad2ea`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Body
- Grain
- Seat
- ChunkMapMixin.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- Core
- Shard.java
- net.minecraft.world.level.block.state.BlockState
- SpaceRS
- OxygenGeneratorBlockEntity
- net.minecraft.world.item.ItemStack
- CockpitBlock
- Override
- .register
- SpaceSuitItem.java
- Content
- Pose
- RigidBody
- BatteryBlock
- Nav
- net.minecraft.world.level.block.Block
- CableBlock.java
- ShieldFx
- GantryRenderer.java
- CoreSummonerBlock.java
- net.minecraft.resources.Identifier
- MarsTerrain
- org.junit.jupiter.api.Test
- net.minecraft.world.level.block.entity.BlockEntity
- ShipPhysics.java
- Ship
- net.minecraft.server.level.ServerLevel
- PhobosDensity
- ClientShips.java
- .SpaceRSClient
- ElectrolyzerBlock
- com.mojang.serialization.MapCodec
- Kind
- TankSlots.java
- net.minecraft.util.RandomSource
- .shipAt
- org.spongepowered.asm.mixin.injection.Inject
- PlayerListMixin.java
- org.joml.Vector3d
- SpaceRS.java
- .axis
- TankMenu.java
- MagmaAltarBlock
- FuelTankBlockEntity
- .tick
- net.minecraft.server.level.ServerPlayer
- net.minecraft.network.chat.Component
- TankScreen.java
- LowGravity
- net.minecraft.world.phys.Vec3
- .of
- Shipyard.java
- ShipHud.java
- GeneratorBlockEntity
- MultiPlayerGameModeMixin.java
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- CrudeOilBlock.java
- .orbit
- Temperature
- SystemRenderer
- ShipRenderer.java
- EngineSound
- SurveyScreen.java
- ShipyardData
- .tick
- SolarPanelBlock
- .temperature
- net.minecraft.world.level.material.Fluid
- PhobosTerrain
- net.minecraft.client.renderer.rendertype.RenderType

## God Nodes (most connected - your core abstractions)
1. `Content` - 153 edges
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
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (96 total, 64 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (3): Multiblock, JumpDriveBlock, DustWebBlock

### Community 3 - "Body"
Cohesion: 0.15
Nodes (3): ShipPhysics, Body, Engine

### Community 4 - "Grain"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Mars (+1 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.08
Nodes (3): OilField, LavaTube, Piece

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (9): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+1 more)

### Community 18 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.08
Nodes (5): GeneratorBlock, RigBlock, PortBlock, FuelTankBlock, GantryBlock

### Community 20 - "SpaceRS"
Cohesion: 0.11
Nodes (9): SurveyPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 24 - "Override"
Cohesion: 0.05
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (9): OxygenGeneratorBlock, OilSlickBlock, GantryRailBlock, HeatShieldBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (3): GantryRenderer, Frame, LivelyRenderer

### Community 37 - "net.minecraft.resources.Identifier"
Cohesion: 0.15
Nodes (3): NavComputerBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (8): ApproachTest, JumpTest, TemperatureTest, CratersTest, LavaTubeLayoutTest, MarsCavesTest, MarsTerrainTest, WindTest

### Community 41 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.06
Nodes (4): BatteryBlockEntity, HeatShieldBlockEntity, JumpDriveBlockEntity, Entity

### Community 45 - "PhobosDensity"
Cohesion: 0.20
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 46 - "ClientShips.java"
Cohesion: 0.18
Nodes (4): ClientShips, Entry, MinecraftMixin, ParticleMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 48 - "ElectrolyzerBlock"
Cohesion: 0.13
Nodes (3): ElectrolyzerBlock, ElectrolyzerBlockEntity, FluidStacksResourceHandler

### Community 50 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 53 - ".shipAt"
Cohesion: 0.18
Nodes (3): PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin

### Community 56 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (4): Approach, Autopilot, CelestialBody, JumpCost

### Community 59 - "TankMenu.java"
Cohesion: 0.14
Nodes (3): TankMenu, Open, Slot

### Community 62 - ".tick"
Cohesion: 0.20
Nodes (3): Space, SphereMap, SphereMapTest

### Community 69 - "Shipyard.java"
Cohesion: 0.10
Nodes (4): BlockItemMixin, ContainerOpenersCounterMixin, Jump, Shipyard

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.22
Nodes (3): EnvironmentAttributeSystemMixin, LevelExtractorMixin, WorldBorderMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 92 - "PhobosTerrain"
Cohesion: 0.14
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

## Knowledge Gaps
- **22 isolated node(s):** `PHOBOS_HEIGHT`, `PHOBOS_REGION`, `DEIMOS_HEIGHT`, `DEIMOS_REGION`, `ICE` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 324 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **64 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Grain`, `ChunkMapMixin.java`, `Content.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `Core`, `Shard.java`, `MarsMob.java`, `net.minecraft.world.level.block.state.BlockState`, `SpaceRSClient.java`, `SpaceRS`, `net.minecraft.world.item.ItemStack`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.Block`, `CoreSummonerBlock.java`, `net.minecraft.resources.Identifier`, `net.minecraft.world.level.block.entity.BlockEntity`, `ShipPhysics.java`, `com.mojang.serialization.MapCodec`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SpaceRS.java`, `TankMenu.java`, `Shipyard.java`, `ShipHud.java`, `.caveSpawn`, `CrudeOilBlock.java`, `Mars.java`, `net.minecraft.world.level.material.Fluid`, `net.neoforged.neoforge.registries.DeferredHolder`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.103) - this node is a cross-community bridge._
- **What connects `PHOBOS_HEIGHT`, `PHOBOS_REGION`, `DEIMOS_HEIGHT` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.08325624421831637 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `GantryRenderer.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `ShipPhysics.java`, `net.minecraft.world.level.block.state.BlockState`, `Override`, `Content`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10374149659863946 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `Body`, `Shipyard.java`, `Seat`, `ClientShips.java`, `ShipRenderer.java`, `SpaceRS`, `ShipyardData`, `.shipAt`, `org.joml.Vector3d`, `.register`, `Pose`, `net.minecraft.server.level.ServerPlayer`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Body` be split into smaller, more focused modules?**
  _Cohesion score 0.14772727272727273 - nodes in this community are weakly interconnected._