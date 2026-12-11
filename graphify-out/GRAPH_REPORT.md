# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 195 files · ~128,931 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3271 nodes · 10732 edges · 97 communities (46 shown, 51 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 352 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `dc22221e`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- DustWebBlock.java
- GantryBlockEntity
- Override
- net.minecraft.core.particles.SimpleParticleType
- PhobosTerrain
- net.minecraft.world.level.Level
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- Ember
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- net.minecraft.world.damagesource.DamageSource
- Art
- SpaceSuitItem.java
- Content
- Pose
- Kind
- ShieldFx.java
- Kind
- net.minecraft.nbt.CompoundTag
- net.minecraft.core.Direction
- ShieldFx
- Ship
- .postProcess
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- EnvironmentAttributeSystemMixin.java
- Art
- Override
- ChunkMapMixin.java
- Colossus
- PolarFilter.java
- net.minecraft.server.level.ServerLevel
- .tick
- AcidVentBlock.java
- .height
- Lurker
- IrisMixin.java
- net.minecraft.world.level.block.state.BlockState
- .postProcess
- net.minecraft.server.level.ServerPlayer
- .height
- Nav
- net.minecraft.core.BlockPos
- org.jspecify.annotations.Nullable
- net.minecraft.world.item.Item
- net.minecraft.world.level.levelgen.structure.BoundingBox
- ShipPhysics
- .SpaceRSClient
- TankScreen.java
- ClientChunkCacheMixin.java
- RigBlockEntity
- PlayerListMixin.java
- net.minecraft.world.phys.Vec3
- Slinger
- Temperature
- LowGravity
- CloudStation.java
- FrostEater
- NavScreen
- .toSphere
- Override
- ShipRenderer.java
- .tick
- VenusSkyFx
- OxygenGeneratorBlockEntity
- org.joml.Vector3d
- Shipyard.java
- .SpaceRS
- Seat
- Entity
- CrudeOilBlock.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- org.spongepowered.asm.mixin.Mixin
- MultiPlayerGameModeMixin.java
- VenusTerrain
- ClientShips.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 188 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `CleopatraGuardian` - 55 edges
5. `GantryBlockEntity` - 52 edges
6. `Art` - 49 edges
7. `Colossus` - 47 edges
8. `Core` - 46 edges
9. `Kind` - 43 edges
10. `Shipyard` - 39 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (97 total, 51 thin omitted)

### Community 0 - "Art"
Cohesion: 0.06
Nodes (39): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+31 more)

### Community 2 - "GantryBlockEntity"
Cohesion: 0.08
Nodes (3): GantryRenderer, Frame, GantryBlockEntity

### Community 3 - "Override"
Cohesion: 0.04
Nodes (11): Brood, Jelly, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, WaterAvoidingRandomFlyingGoal (+3 more)

### Community 4 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.06
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 6 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (3): MercuryMob, PhobosMob, VenusMob

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, WaterAvoidingRandomStrollGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (11): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (13): Thrust, LeapTest, ApproachTest, JumpTest, ThrustTest, CloudStationLayoutTest, FreighterWreckLayoutTest, IceStationLayoutTest (+5 more)

### Community 24 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.09
Nodes (19): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+11 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 31 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.13
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Ship"
Cohesion: 0.10
Nodes (3): Reentry, Ship, ShipyardData

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.05
Nodes (6): GantryScreen, Cube, SurveyScreen, GeneratorBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.12
Nodes (5): MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 46 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.15
Nodes (3): Autopilot, Body, Space

### Community 52 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.04
Nodes (17): OxygenGeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, CockpitBlock (+9 more)

### Community 56 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.14
Nodes (5): EntityMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (6): OxygenCandleItem, GeneratorBlock, PortBlock, FuelTankBlock, CleopatraAltarBlock, MagmaAltarBlock

### Community 60 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (8): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, BlockEntity, Entity, HeatShieldBlockEntity, JumpDriveBlockEntity, NavComputerBlockEntity

### Community 63 - "ShipPhysics"
Cohesion: 0.11
Nodes (4): RigidBody, ShipPhysics, Parts, RigidBodyTest

### Community 64 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 65 - "TankScreen.java"
Cohesion: 0.13
Nodes (3): TankMenu, Open, Slot

### Community 68 - "RigBlockEntity"
Cohesion: 0.05
Nodes (8): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 74 - "CloudStation.java"
Cohesion: 0.11
Nodes (6): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, VenusProbe

### Community 77 - "NavScreen"
Cohesion: 0.05
Nodes (6): NavScreen, ShipHud, TankScreen, Tab, Heat, CelestialBody

### Community 79 - ".toSphere"
Cohesion: 0.22
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.06
Nodes (5): Burrower, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.14
Nodes (5): SystemRenderer, Body, Approach, JumpCost, Engine

### Community 91 - "Shipyard.java"
Cohesion: 0.11
Nodes (4): BlockItemMixin, ServerLevelMixin, Jump, Shipyard

### Community 103 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (4): ContainerOpenersCounterMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 106 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

## Knowledge Gaps
- **129 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+124 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 478 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **51 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `GantryBlockEntity`, `Override`, `net.minecraft.core.particles.SimpleParticleType`, `net.minecraft.world.level.Level`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `SpaceRSClient.java`, `net.minecraft.world.damagesource.DamageSource`, `SpaceSuitItem.java`, `ShieldFx.java`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `ChunkMapMixin.java`, `AcidVentBlock.java`, `Lurker`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.BlockPos`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.item.Item`, `TankScreen.java`, `ShipHud.java`, `RigBlockEntity`, `Slinger`, `CloudStation.java`, `FrostEater`, `de.spacers.life.SpaceSuitItem`, `Override`, `Shipyard.java`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.135) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _129 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05660377358490566 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `CloudStation.java`, `net.minecraft.world.level.levelgen.structure.BoundingBox`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.08106473079249849 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `CloudStation.java`, `net.minecraft.world.level.levelgen.structure.BoundingBox`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.04257703081232493 - nodes in this community are weakly interconnected._