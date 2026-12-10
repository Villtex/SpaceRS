# Graph Report - SpaceRS  (2026-12-10)

## Corpus Check
- 159 files · ~87,896 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2363 nodes · 7755 edges · 86 communities (30 shown, 56 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 235 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `6664110a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Body
- DustParticles.java
- Seat
- GantryRenderer.java
- LavaTube.java
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- CraterDensity.java
- net.minecraft.server.level.ServerLevel
- Shard.java
- MarsMob.java
- net.minecraft.world.level.Level
- SpaceRS.java
- OxygenGeneratorBlockEntity
- assertequals
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Override
- ShipCommands.java
- SpaceSuitItem.java
- Content.java
- Pose
- RigidBody
- NavComputerBlock
- Nav
- net.minecraft.world.level.block.Block
- CableBlock.java
- org.joml.Vector3d
- LivelyRenderer.java
- CasingBlock
- NavMenu.java
- MarsTerrain
- org.junit.jupiter.api.Test
- IrisMixin.java
- org.jspecify.annotations.Nullable
- Ship
- Colossus
- MarsDensity
- ClientShips.java
- .SpaceRSClient
- net.minecraft.resources.ResourceKey
- .height
- Kind
- TankSlots.java
- EnvironmentAttributeSystemMixin.java
- JumpCost
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.client.multiplayer.ClientLevel
- .of
- Air.java
- .axis
- Open
- .useItemOn
- FuelTankBlockEntity
- .tick
- ShipSync
- BlockItemMixin.java
- TankScreen.java
- LowGravity.java
- net.minecraft.world.phys.Vec3
- MarsCaves
- Shipyard.java
- OilSlickBlock.java
- net.minecraft.world.item.ItemStack
- MarsCavesTest.java
- RigBlockEntity
- org.spongepowered.asm.mixin.Mixin
- .orbit
- Temperature
- ShipRenderer
- EnginePayload
- Reentry
- net.minecraft.world.level.material.Fluid
- PhobosTerrain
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

## Communities (86 total, 56 thin omitted)

### Community 0 - "NavScreen"
Cohesion: 0.06
Nodes (5): GantryScreen, Cube, NavScreen, ShipHud, SurveyScreen

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (6): GeneratorBlock, RigBlock, BatteryBlock, Multiblock, CoreSummonerBlock, DustWebBlock

### Community 4 - "DustParticles.java"
Cohesion: 0.07
Nodes (9): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, Wind (+1 more)

### Community 11 - "LavaTube.java"
Cohesion: 0.06
Nodes (9): OilField, Piece, LavaTube, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter, ProbeWreckFeature (+1 more)

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.07
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 14 - "CraterDensity.java"
Cohesion: 0.13
Nodes (9): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+1 more)

### Community 18 - "net.minecraft.world.level.Level"
Cohesion: 0.15
Nodes (3): MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, PortBlock

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (10): SurveyPayload, AssistPayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 23 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (4): OxygenCandleItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 32 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (13): OxygenGeneratorBlock, ElectrolyzerBlock, SolarPanelBlock, CockpitBlock, FuelTankBlock, GantryBlock, GantryRailBlock, HeatShieldBlock (+5 more)

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.13
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 37 - "NavMenu.java"
Cohesion: 0.11
Nodes (4): TankMenu, Slot, NavMenu, ContainerData

### Community 39 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (4): Approach, ApproachTest, CratersTest, MagmaChamberTest

### Community 41 - "org.jspecify.annotations.Nullable"
Cohesion: 0.06
Nodes (5): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, HeatShieldBlockEntity

### Community 43 - "Ship"
Cohesion: 0.10
Nodes (3): Jump, Ship, ShipyardData

### Community 45 - "MarsDensity"
Cohesion: 0.20
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 46 - "ClientShips.java"
Cohesion: 0.19
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 47 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 54 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, PlayerMixin, ServerLevelMixin

### Community 56 - ".of"
Cohesion: 0.15
Nodes (3): Autopilot, CelestialBody, Space

### Community 69 - "Shipyard.java"
Cohesion: 0.17
Nodes (3): ContainerOpenersCounterMixin, PlayerListMixin, Shipyard

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 76 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.33
Nodes (3): LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin

### Community 82 - "ShipRenderer"
Cohesion: 0.32
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 92 - "PhobosTerrain"
Cohesion: 0.16
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

## Knowledge Gaps
- **22 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+17 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 325 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **56 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `DustParticles.java`, `LavaTube.java`, `net.minecraft.sounds.SoundEvent`, `CraterDensity.java`, `net.minecraft.server.level.ServerLevel`, `Shard.java`, `MarsMob.java`, `net.minecraft.world.level.Level`, `SpaceRSClient.java`, `SpaceRS.java`, `Override`, `SpaceSuitItem.java`, `net.minecraft.world.level.block.Block`, `NavMenu.java`, `org.jspecify.annotations.Nullable`, `ShipHud.java`, `TankSlots.java`, `Air.java`, `BlockItemMixin.java`, `OilSlickBlock.java`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.material.Fluid`, `ShieldFx.java`?**
  _High betweenness centrality (0.110) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _22 weakly-connected nodes found - possible missing edges._
- **Should `NavScreen` be split into smaller, more focused modules?**
  _Cohesion score 0.06230529595015576 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `BlockItemMixin.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `Body`, `Seat`, `Shipyard.java`, `ClientShips.java`, `ShipRenderer`, `net.minecraft.world.level.Level`, `SpaceRS.java`, `Reentry`, `org.spongepowered.asm.mixin.injection.Inject`, `.of`, `ShipCommands.java`, `Pose`, `ShipSync`, `ShieldFx.java`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.05536568694463431 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `Body`, `org.jspecify.annotations.Nullable`, `GantryRenderer.java`, `ShipHud.java`, `MarsMob.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Content.java`, `ShieldFx.java`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10823311748381129 - nodes in this community are weakly interconnected._