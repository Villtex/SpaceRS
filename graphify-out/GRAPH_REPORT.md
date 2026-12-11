# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 183 files · ~113,494 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 2884 nodes · 9459 edges · 96 communities (36 shown, 60 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 318 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4acb92a6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- NavScreen
- net.minecraft.world.level.block.Block
- GantryBlockEntity
- org.joml.Vector3d
- DustParticles.java
- org.junit.jupiter.api.Test
- net.minecraft.world.entity.EntityType
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- Override
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.world.damagesource.DamageSource
- net.minecraft.world.entity.LivingEntity
- Ship
- TankSlots.java
- list
- MothTests.java
- assertequals
- Nav
- net.minecraft.sounds.SoundEvent
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Jump.java
- CableBlock.java
- ShieldFx
- RigidBody
- GeneratorBlockEntity
- MarsTerrain
- net.minecraft.world.phys.Vec3
- Art
- Override
- GantryRenderer.java
- Colossus
- ShieldFx.java
- SpaceRSClient
- DustStormFx
- OxygenGeneratorBlockEntity
- Kind
- GeneratorBlock
- net.minecraft.world.level.Level
- ShipHud.java
- IrisMixin.java
- Temperature
- Shipyard.java
- SpaceRS.java
- JumpDriveBlockEntity
- IceStationLayout
- net.minecraft.core.Registry
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.nbt.CompoundTag
- .axis
- .orbit
- TankScreen.java
- VenusVolcanoes
- .SpaceRS
- net.minecraft.network.chat.Component
- LowGravity.java
- RigBlockEntity
- org.junit.jupiter.api.Test
- SurveyScreen.java
- Override
- ShipRenderer.java
- AcidVentBlock.java
- net.minecraft.world.level.WorldGenLevel
- VenusVolcanoes.java
- NavMenu.java
- net.minecraft.server.level.ServerPlayer
- org.joml.Vector3d
- net.minecraft.world.phys.shapes.VoxelShape
- net.minecraft.core.Direction
- EnginePayload
- EngineSound
- Seat
- PilotPayload
- CelestialBody
- net.minecraft.world.level.block.state.properties.BooleanProperty
- EnvironmentAttributeSystemMixin.java
- GantryBlock
- CrudeOilBlock.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 172 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Kind` - 43 edges
8. `Shipyard` - 39 edges
9. `Pose` - 38 edges
10. `MarsTerrain` - 36 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Engine` --references--> `EngineBlock`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/EngineBlock.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java

## Import Cycles
- None detected.

## Communities (96 total, 60 thin omitted)

### Community 1 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (8): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, BlockEntity, FuelTankBlock, HeatShieldBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 3 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 4 - "DustParticles.java"
Cohesion: 0.11
Nodes (7): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain

### Community 5 - "org.junit.jupiter.api.Test"
Cohesion: 0.13
Nodes (5): ApproachTest, CratersTest, LavaTubeLayoutTest, MagmaChamberTest, MarsCavesTest

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.18
Nodes (4): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "Override"
Cohesion: 0.06
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.13
Nodes (3): AshClump, Ember, Shard

### Community 20 - "list"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 24 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.11
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 34 - "ShieldFx"
Cohesion: 0.14
Nodes (6): ShieldFx, Draw, Shade, Surface, SystemRenderer, Body

### Community 35 - "RigidBody"
Cohesion: 0.16
Nodes (4): ShipPhysics, Body, Engine, Parts

### Community 38 - "MarsTerrain"
Cohesion: 0.06
Nodes (10): MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, VenusTerrain, Spot (+2 more)

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 47 - "SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 48 - "DustStormFx"
Cohesion: 0.10
Nodes (6): DustStormFx, Devil, Howl, Mars, Wind, WindTest

### Community 50 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 52 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 56 - "Shipyard.java"
Cohesion: 0.06
Nodes (14): BlockItemMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin, IrisMixin, LevelExtractorMixin, ParticleMixin (+6 more)

### Community 58 - "JumpDriveBlockEntity"
Cohesion: 0.16
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 59 - "IceStationLayout"
Cohesion: 0.14
Nodes (3): OxygenCandleItem, MultiPlayerGameModeMixin, PortBlock

### Community 61 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.11
Nodes (4): ClientShips, Entry, MinecraftMixin, SoundEngineMixin

### Community 62 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.13
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 75 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 87 - "VenusVolcanoes.java"
Cohesion: 0.04
Nodes (7): GeneratorBlock, RigBlock, Multiblock, CockpitBlock, CoreSummonerBlock, DustWebBlock, SealBlock

### Community 88 - "NavMenu.java"
Cohesion: 0.11
Nodes (5): TankMenu, Open, Slot, NavMenu, ContainerData

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.10
Nodes (5): OilSlickBlock, GantryRailBlock, Emitter, BustBlock, CoreTrophyBlock

### Community 111 - "net.minecraft.world.level.block.state.properties.BooleanProperty"
Cohesion: 0.11
Nodes (3): CasingBlock, MagmaAltarBlock, SeleniteBlock

## Knowledge Gaps
- **75 isolated node(s):** `VENUS_HEIGHT`, `VENUS_REGION`, `ICE`, `ORE`, `SPAWNER` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 413 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **60 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.level.block.Block`, `GantryBlockEntity`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.world.damagesource.DamageSource`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `list`, `MothTests.java`, `net.minecraft.sounds.SoundEvent`, `SpaceRSClient.java`, `SpaceSuitItem.java`, `Jump.java`, `GeneratorBlockEntity`, `Override`, `GantryRenderer.java`, `ShieldFx.java`, `net.minecraft.world.level.Level`, `JumpDriveBlockEntity`, `IceStationLayout`, `net.minecraft.core.Registry`, `net.minecraft.client.multiplayer.ClientLevel`, `net.minecraft.nbt.CompoundTag`, `net.minecraft.network.chat.Component`, `RigBlockEntity`, `Override`, `AcidVentBlock.java`, `NavMenu.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `PilotPayload`, `GantryBlock`, `CrudeOilBlock.java`, `de.spacers.life.SpaceSuitItem`?**
  _High betweenness centrality (0.112) - this node is a cross-community bridge._
- **What connects `VENUS_HEIGHT`, `VENUS_REGION`, `ICE` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `net.minecraft.world.level.block.Block` be split into smaller, more focused modules?**
  _Cohesion score 0.07030812324929972 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `Seat`, `org.joml.Vector3d`, `RigidBody`, `.SpaceRS`, `net.minecraft.world.phys.Vec3`, `ShipRenderer.java`, `list`, `VenusVolcanoes.java`, `Shipyard.java`, `net.minecraft.server.level.ServerPlayer`, `Pose`, `net.minecraft.client.multiplayer.ClientLevel`, `net.minecraft.core.Direction`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._
- **Should `org.joml.Vector3d` be split into smaller, more focused modules?**
  _Cohesion score 0.10256410256410256 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `IceStation.java`, `assertequals`, `net.minecraft.world.level.levelgen.structure.BoundingBox`?**
  _High betweenness centrality (0.021) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11265969802555169 - nodes in this community are weakly interconnected._