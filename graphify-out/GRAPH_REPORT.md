# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 192 files · ~125,667 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3185 nodes · 10518 edges · 115 communities (46 shown, 69 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 347 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7ebda038`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Override
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- SpaceRSClient.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.world.damagesource.DamageSource
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerLevel
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- Override
- Art
- SpaceSuitItem.java
- Content
- Pose
- Kind
- GantryRenderer.java
- Kind
- Burrower
- net.minecraft.core.Direction
- ShieldFx
- Ship
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- net.minecraft.world.phys.Vec3
- Art
- Override
- BlockItemMixin.java
- Colossus
- Roller
- Body
- net.minecraft.world.level.block.Block
- GeneratorBlock
- MercuryTerrain
- Lurker
- IrisMixin.java
- net.minecraft.world.level.Level
- ShipHud.java
- org.jspecify.annotations.Nullable
- net.minecraft.server.level.ServerPlayer
- Eater
- Nav
- net.minecraft.world.level.Level
- GantryBlockEntity.java
- Mars.java
- Piece
- RigidBody
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- TankScreen.java
- ClientChunkCacheMixin.java
- RigBlockEntity
- net.minecraft.client.multiplayer.ClientLevel
- .get
- Slinger
- net.minecraft.client.gui.GuiGraphicsExtractor
- LowGravity.java
- IceStation.java
- FrostEater
- Brood
- NavScreen
- SurveyScreen.java
- .toSphere
- VenusProbeLayout
- Override
- ShipRenderer.java
- WaterAvoidingRandomStrollGoal
- FuelTankBlockEntity
- .jump
- .SpaceRSClient
- OxygenGeneratorBlockEntity
- CockpitBlock
- org.joml.Vector3d
- Shipyard.java
- net.minecraft.world.phys.shapes.VoxelShape
- .block
- Strider
- Hopper
- .SpaceRS
- Seat
- FreighterWreckLayout
- CoreTrophyBlock
- GantryBlockEntity.java
- EngineSound
- Reentry
- org.spongepowered.asm.mixin.Mixin
- Leaper
- MultiPlayerGameModeMixin.java
- VenusTerrain
- com.geckolib.renderer.base.GeoRenderState
- LightGoal
- FeedGoal
- MarsCavesTest.java
- ClientShips.java
- RigBlockEntity

## God Nodes (most connected - your core abstractions)
1. `Content` - 187 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `CleopatraGuardian` - 55 edges
5. `GantryBlockEntity` - 52 edges
6. `Colossus` - 47 edges
7. `Core` - 46 edges
8. `Kind` - 43 edges
9. `Shipyard` - 39 edges
10. `Pose` - 38 edges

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

## Communities (115 total, 69 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (5): RigBlock, BlockEntity, AcidVentBlock, DustWebBlock, MagmaAltarBlock

### Community 3 - "Override"
Cohesion: 0.06
Nodes (5): Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.15
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 10 - "SpaceRSClient.java"
Cohesion: 0.11
Nodes (3): LivelyRenderer, MothRenderer, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (8): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.12
Nodes (3): AshClump, Ember, Shard

### Community 20 - "SpaceRS.java"
Cohesion: 0.05
Nodes (13): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+5 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): Temperature, Thrust, LeapTest, ApproachTest, TemperatureTest, ThrustTest, CratersTest, IceStationLayoutTest (+1 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 31 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Ship"
Cohesion: 0.11
Nodes (3): Pose, Ship, Move

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 46 - "Body"
Cohesion: 0.17
Nodes (3): ShipPhysics, Body, Parts

### Community 47 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (5): CasingBlock, HeatShieldBlock, CoreSummonerBlock, SealBlock, SeleniteBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (4): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock

### Community 55 - "org.jspecify.annotations.Nullable"
Cohesion: 0.13
Nodes (3): GantryBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 56 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.11
Nodes (6): ChunkMapMixin, PlayerMixin, ServerGamePacketListenerImplMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (3): OxygenCandleItem, PortBlock, CleopatraAltarBlock

### Community 60 - "GantryBlockEntity.java"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 64 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 65 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): TankScreen, Tab, TankMenu, Slot

### Community 68 - "RigBlockEntity"
Cohesion: 0.08
Nodes (4): PumpjackBlockEntity, RefineryBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity

### Community 74 - "IceStation.java"
Cohesion: 0.05
Nodes (8): OilField, FreighterWreck, Piece, IceStation, LavaTube, Piece, VenusProbe, Piece

### Community 76 - "Brood"
Cohesion: 0.12
Nodes (4): Brood, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "FuelTankBlockEntity"
Cohesion: 0.17
Nodes (3): FuelTankBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 86 - ".SpaceRSClient"
Cohesion: 0.19
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.13
Nodes (6): SystemRenderer, Body, Approach, Autopilot, CelestialBody, Space

### Community 91 - "Shipyard.java"
Cohesion: 0.12
Nodes (4): ContainerOpenersCounterMixin, PlayerListMixin, Jump, Shipyard

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.09
Nodes (5): OilSlickBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock

### Community 106 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "ClientShips.java"
Cohesion: 0.14
Nodes (4): ClientShips, Entry, MinecraftMixin, SoundEngineMixin

### Community 115 - "RigBlockEntity"
Cohesion: 0.13
Nodes (3): RigBlockEntity, EngineBlock, Engine

## Knowledge Gaps
- **92 isolated node(s):** `NONE`, `AIR`, `HULL`, `BAND`, `MELT` (+87 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 443 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **69 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSClient.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.world.damagesource.DamageSource`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `SpaceRSClient.java`, `Override`, `SpaceSuitItem.java`, `GantryRenderer.java`, `Burrower`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `BlockItemMixin.java`, `Roller`, `net.minecraft.world.level.block.Block`, `Lurker`, `net.minecraft.world.level.Level`, `org.jspecify.annotations.Nullable`, `Eater`, `net.minecraft.world.level.Level`, `GantryBlockEntity.java`, `Mars.java`, `TankScreen.java`, `VenusVolcanoes.java`, `Slinger`, `IceStation.java`, `FrostEater`, `Brood`, `Override`, `Shipyard.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `Strider`, `Hopper`, `GantryBlockEntity.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `RigBlockEntity`?**
  _High betweenness centrality (0.139) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _92 weakly-connected nodes found - possible missing edges._
- **Should `com.geckolib.animatable.instance.AnimatableInstanceCache` be split into smaller, more focused modules?**
  _Cohesion score 0.12 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStation.java`, `VenusVolcanoes.java`, `Piece`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.0689484126984127 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `.SpaceRS`, `Seat`, `net.minecraft.core.BlockPos`, `Reentry`, `.get`, `net.minecraft.world.phys.Vec3`, `BlockItemMixin.java`, `Body`, `ClientShips.java`, `ShipRenderer.java`, `SpaceRS.java`, `.jump`, `net.minecraft.server.level.ServerPlayer`, `org.joml.Vector3d`, `Shipyard.java`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10434782608695652 - nodes in this community are weakly interconnected._