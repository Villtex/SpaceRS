# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 169 files · ~98,033 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2575 nodes · 8425 edges · 95 communities (35 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 286 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0e408714`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- Body
- Grain
- ClientShips
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- LowGravity.java
- ShipSync.java
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- Shipyard.java
- assertequals
- Nav
- Override
- .get
- SpaceSuitItem.java
- Content.java
- .toWorld
- Ship
- net.minecraft.resources.Identifier
- SolarPanelBlock
- net.minecraft.core.BlockPos
- net.minecraft.core.Direction
- ShieldFx
- .step
- NavScreen
- TankScreen.java
- MarsTerrain
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.Level
- Art
- Override
- LivelyRenderer.java
- Colossus
- Approach
- GeneratorBlockEntity
- .SpaceRSClient
- GantryBlockEntity.java
- Kind
- net.minecraft.server.level.ServerLevel
- SystemRenderer
- ShipHud
- OxygenGeneratorBlockEntity
- MothTests.java
- Roller
- LavaTube.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- CockpitBlock
- net.minecraft.world.entity.LivingEntity
- BlockItemMixin.java
- .toSphere
- org.joml.Vector3d
- TankScreen
- org.junit.jupiter.api.Test
- ClientChunkCacheMixin.java
- SpaceRS.java
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.WorldGenLevel
- GantryScreen
- IrisMixin.java
- net.minecraft.world.level.material.Fluid
- RigBlockEntity
- FuelTankBlockEntity
- .leapTo
- .axis
- Shard
- LightGoal
- ShipRenderer.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.client.multiplayer.ClientLevel
- Temperature
- HeatShieldBlock
- net.minecraft.resources.ResourceKey
- .temperature
- .height
- .orbit
- ShieldFx.java
- Seat

## God Nodes (most connected - your core abstractions)
1. `Content` - 158 edges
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

## Communities (95 total, 60 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (7): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, GantryBlock, JumpDriveBlock, NavComputerBlock, SeleniteBlock

### Community 3 - "Body"
Cohesion: 0.16
Nodes (3): Autopilot, ShipPhysics, Body

### Community 4 - "Grain"
Cohesion: 0.07
Nodes (11): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, EngineSound (+3 more)

### Community 5 - "ClientShips"
Cohesion: 0.18
Nodes (3): ClientShips, Entry, MultiPlayerGameModeMixin

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (4): MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (20): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+12 more)

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.11
Nodes (9): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload (+1 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Ship"
Cohesion: 0.18
Nodes (4): Pose, Ship, ShipyardData, Move

### Community 30 - "net.minecraft.resources.Identifier"
Cohesion: 0.15
Nodes (3): NavComputerBlockEntity, NavMenu, ContainerData

### Community 32 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (10): OilSlickBlock, RigBlock, CasingBlock, GantryRailBlock, Emitter, BustBlock, CoreSummonerBlock, CoreTrophyBlock (+2 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.09
Nodes (4): CableBlock, Net, Multiblock, SealBlock

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "TankScreen.java"
Cohesion: 0.11
Nodes (3): TankMenu, Open, Slot

### Community 38 - "MarsTerrain"
Cohesion: 0.07
Nodes (8): MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, MarsTerrainTest, PhobosTerrainTest

### Community 39 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (5): ChunkMapMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 40 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, OxygenTankItem, PortBlock, FuelTankBlock, MagmaAltarBlock

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 45 - "Approach"
Cohesion: 0.16
Nodes (3): Approach, JumpCost, JumpTest

### Community 47 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 49 - "GantryBlockEntity.java"
Cohesion: 0.06
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 50 - "Kind"
Cohesion: 0.13
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 56 - "Roller"
Cohesion: 0.16
Nodes (3): PhobosMob, Leaper, Roller

### Community 61 - "BlockItemMixin.java"
Cohesion: 0.15
Nodes (3): BlockItemMixin, PlayerListMixin, Jump

### Community 63 - "org.joml.Vector3d"
Cohesion: 0.15
Nodes (3): CelestialBody, Engine, Space

### Community 66 - "org.junit.jupiter.api.Test"
Cohesion: 0.16
Nodes (4): ApproachTest, CratersTest, MagmaChamberTest, MarsCavesTest

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (4): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, MinecraftMixin, SoundEngineMixin

### Community 75 - "RigBlockEntity"
Cohesion: 0.07
Nodes (5): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 82 - "ShipRenderer.java"
Cohesion: 0.14
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.13
Nodes (3): SurveyScreen, GantryStartPayload, HeatShieldPayload

### Community 88 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (4): OilField, FreighterWreck, LavaTube, Piece

## Knowledge Gaps
- **41 isolated node(s):** `MERCURY_HEIGHT`, `MERCURY_REGION`, `ICE`, `ORE`, `SPAWNER` (+36 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 360 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `Grain`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `PhobosMob.java`, `TankSlots.java`, `net.minecraft.network.codec.StreamCodec`, `Override`, `SpaceSuitItem.java`, `net.minecraft.resources.Identifier`, `SolarPanelBlock`, `net.minecraft.core.BlockPos`, `net.minecraft.core.Direction`, `TankScreen.java`, `net.minecraft.world.level.Level`, `Override`, `LivelyRenderer.java`, `ShipHud.java`, `GantryBlockEntity.java`, `Roller`, `net.minecraft.world.entity.LivingEntity`, `BlockItemMixin.java`, `SpaceRSClient.java`, `SpaceRS.java`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.resources.ResourceKey`, `ShieldFx.java`?**
  _High betweenness centrality (0.106) - this node is a cross-community bridge._
- **What connects `MERCURY_HEIGHT`, `MERCURY_REGION`, `ICE` to the rest of the system?**
  _41 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.07373417721518988 - nodes in this community are weakly interconnected._
- **Why does `GantryBlockEntity` connect `GantryBlockEntity` to `net.minecraft.core.BlockPos`, `net.minecraft.world.level.block.Block`, `ShipHud.java`, `GantryBlockEntity.java`, `PhobosMob.java`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `Content.java`, `ShieldFx.java`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10460992907801418 - nodes in this community are weakly interconnected._
- **Why does `Writer` connect `LavaTubeLayout` to `net.minecraft.resources.ResourceKey`, `LavaTube.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.WorldGenLevel`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `Grain` be split into smaller, more focused modules?**
  _Cohesion score 0.06594071385359952 - nodes in this community are weakly interconnected._