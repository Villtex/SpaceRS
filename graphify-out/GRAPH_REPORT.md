# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 198 files · ~135,888 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3378 nodes · 11009 edges · 117 communities (45 shown, 72 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 356 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a149f197`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.core.Registry
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
- Hopper
- LivelyRenderer.java
- net.minecraft.util.RandomSource
- DungeonMob
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- DustStormFx
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- Override
- Art
- SpaceSuitItem.java
- Content
- .toWorld
- Kind
- Kind
- .postProcess
- net.minecraft.core.Direction
- org.joml.Vector3d
- NavScreen
- GeneratorBlockEntity
- MarsTerrain
- CleopatraGuardian
- EnvironmentAttributeSystemMixin.java
- Art
- Override
- BlockItemMixin.java
- Colossus
- Ship
- ShipyardData
- GantryBlockEntity.java
- GeneratorBlock
- MercuryTerrain
- Lurker
- net.minecraft.nbt.CompoundTag
- net.minecraft.world.level.Level
- MarsDensity
- ShipHud.java
- Roller
- net.minecraft.world.phys.Vec3
- VenusTerrainTest
- NavMenu.java
- net.minecraft.core.BlockPos
- CleopatraGuardian.java
- net.minecraft.world.entity.LivingEntity
- TankMenu
- Body
- .SpaceRSClient
- TankScreen.java
- net.minecraft.server.level.ServerPlayer
- net.minecraft.network.chat.Component
- RigBlockEntity
- ClientLevelMixin.java
- .register
- .statusBar
- net.minecraft.network.chat.Component
- LowGravity.java
- SulfurMine.java
- VenusMob
- net.minecraft.world.entity.EntitySpawnReason
- MercuryDensity
- .toSphere
- Reentry
- Override
- ShipRenderer.java
- net.minecraft.resources.Identifier
- .speed
- .postProcess
- .SpaceRSClient
- OxygenGeneratorBlockEntity
- GantryRenderer.java
- assertequals
- org.joml.Vector3d
- Shipyard.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- RigidBody
- SystemRenderer
- CloudStationLayout
- Seat
- ClientShips.java
- .axis
- DustStormFx.java
- LightGoal
- org.spongepowered.asm.mixin.Mixin
- IceStationLayout
- GantryStartPayload
- Mars
- SolarPanelBlock
- LavaTubeLayoutTest
- .inside
- .SpaceRS
- SurveyScreen.java
- ClientLevelMixin.java
- net.minecraft.world.phys.shapes.VoxelShape
- SulfurMineLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 188 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Art` - 49 edges
8. `Colossus` - 47 edges
9. `Core` - 46 edges
10. `Kind` - 43 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Piece` --references--> `SulfurMineLayout`  [EXTRACTED]
  src/main/java/de/spacers/world/SulfurMine.java → src/main/java/de/spacers/world/SulfurMineLayout.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java
- `ShipyardData` --references--> `Body`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/ShipPhysics.java

## Import Cycles
- None detected.

## Communities (117 total, 72 thin omitted)

### Community 0 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.04
Nodes (8): FrostEater, Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal, Slinger, WaterAvoidingRandomStrollGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (8): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, WaterAvoidingRandomStrollGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.10
Nodes (13): CraterDensity, INSTANCE, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+5 more)

### Community 16 - "DustStormFx"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 20 - "SpaceRS.java"
Cohesion: 0.09
Nodes (8): SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, ShipsPayload, SteerPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.11
Nodes (5): ApproachTest, NavTest, CratersTest, IceStationLayoutTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.09
Nodes (4): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.13
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.05
Nodes (11): Craters, MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, VenusTerrain (+3 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 45 - "Ship"
Cohesion: 0.24
Nodes (3): Pose, Ship, Move

### Community 50 - "Lurker"
Cohesion: 0.10
Nodes (5): Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 52 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (12): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock, HeatShieldBlock (+4 more)

### Community 53 - "MarsDensity"
Cohesion: 0.20
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 59 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (8): RigBlock, CockpitBlock, NavComputerBlock, NavComputerBlockEntity, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 60 - "CleopatraGuardian.java"
Cohesion: 0.06
Nodes (6): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 61 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (4): AshClump, Ember, MercuryMob, Shard

### Community 62 - "TankMenu"
Cohesion: 0.24
Nodes (3): TankMenu, Open, Slot

### Community 63 - "Body"
Cohesion: 0.16
Nodes (4): ShipPhysics, Body, Engine, Parts

### Community 64 - ".SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 66 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.10
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, ServerGamePacketListenerImplMixin

### Community 68 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 74 - "SulfurMine.java"
Cohesion: 0.04
Nodes (10): OilField, CloudStation, FreighterWreck, Piece, IceStation, LavaTube, Piece, SulfurMine (+2 more)

### Community 76 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.13
Nodes (3): MarsMob, Strider, PhobosMob

### Community 78 - "MercuryDensity"
Cohesion: 0.31
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (5): Burrower, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.15
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 86 - ".SpaceRSClient"
Cohesion: 0.18
Nodes (3): GantryHologram, Holo, VenusSkyFx

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.12
Nodes (6): Approach, Autopilot, CelestialBody, JumpCost, Space, JumpTest

### Community 92 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.12
Nodes (4): DungeonMob, Entity, JumpDriveBlockEntity, Entity

### Community 98 - "ClientShips.java"
Cohesion: 0.16
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 103 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.16
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerMixin, ServerPlayerGameModeMixin, SkyRendererMixin, WorldBorderMixin

### Community 117 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.08
Nodes (5): OilSlickBlock, CasingBlock, GantryRailBlock, BustBlock, CoreTrophyBlock

## Knowledge Gaps
- **168 isolated node(s):** `NONE`, `AIR`, `BRICK`, `COBBLE`, `ROCK` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 519 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **72 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `Hopper`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `DungeonMob`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `SpaceRSClient.java`, `Override`, `SpaceSuitItem.java`, `ShipPhysics.java`, `CleopatraGuardian`, `Override`, `BlockItemMixin.java`, `GantryBlockEntity.java`, `GeneratorBlock`, `Lurker`, `net.minecraft.world.level.Level`, `Roller`, `NavMenu.java`, `net.minecraft.core.BlockPos`, `CleopatraGuardian.java`, `net.minecraft.world.entity.LivingEntity`, `TankMenu`, `net.minecraft.server.level.ServerPlayer`, `RigBlockEntity`, `ClientLevelMixin.java`, `SulfurMine.java`, `VenusMob`, `net.minecraft.world.entity.EntitySpawnReason`, `Override`, `net.minecraft.resources.Identifier`, `GantryRenderer.java`, `.SpaceRS`, `net.minecraft.world.phys.shapes.VoxelShape`?**
  _High betweenness centrality (0.135) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `BRICK` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `com.geckolib.animatable.instance.AnimatableInstanceCache` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `.postProcess`, `IceStationLayout`, `SulfurMine.java`, `VenusVolcanoes`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.044) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.03706140350877193 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `com.geckolib.animatable.instance.AnimatableInstanceCache` to `CloudStationLayout`, `assertequals`, `SulfurMine.java`, `NavScreen`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `DustParticles.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10453283996299723 - nodes in this community are weakly interconnected._