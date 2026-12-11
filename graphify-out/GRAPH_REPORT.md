# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 198 files · ~135,768 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3377 nodes · 11009 edges · 129 communities (47 shown, 82 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 356 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a706d6ce`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Override
- DustParticles.java
- Kind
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
- GantryRenderer.java
- Kind
- net.minecraft.world.level.levelgen.structure.BoundingBox
- net.minecraft.core.Direction
- org.joml.Vector3d
- Ship
- NavScreen
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- org.spongepowered.asm.mixin.injection.Inject
- Art
- Override
- BlockItemMixin.java
- Colossus
- Ship
- net.minecraft.server.level.ServerPlayer
- VenusVolcanoes.java
- GeneratorBlock
- MercuryTerrain
- Lurker
- net.minecraft.nbt.CompoundTag
- net.minecraft.world.level.block.entity.BlockEntity
- net.minecraft.world.level.WorldGenLevel
- ShipHud.java
- GantryBlock
- org.spongepowered.asm.mixin.injection.Inject
- Burrower
- NavMenu.java
- net.minecraft.world.level.Level
- CleopatraGuardian.java
- net.minecraft.world.entity.LivingEntity
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Body
- .SpaceRSClient
- TankScreen.java
- ClientChunkCacheMixin.java
- net.minecraft.network.chat.Component
- RigBlockEntity
- ClientLevelMixin.java
- .register
- net.minecraft.network.chat.Component
- LowGravity.java
- SulfurMine.java
- VenusMob
- net.minecraft.world.entity.EntitySpawnReason
- NavScreen
- net.minecraft.world.level.block.Block
- .toSphere
- Override
- ShipRenderer.java
- org.jspecify.annotations.Nullable
- org.joml.Vector3d
- .postProcess
- ShieldFx.java
- OxygenGeneratorBlockEntity
- GantryRenderer.java
- ApproachTest
- Shipyard.java
- com.geckolib.animatable.instance.AnimatableInstanceCache
- RigidBody
- SulfurMineLayout
- SystemRenderer
- CloudStationLayout
- Seat
- ClientShips.java
- net.minecraft.world.level.block.state.BlockState
- CrudeOilBlock.java
- DustStormFx.java
- net.minecraft.nbt.CompoundTag
- org.spongepowered.asm.mixin.Mixin
- IceStationLayout
- .inside
- Mars.java
- SolarPanelBlock
- HeatShieldBlock
- Air.java
- SurveyScreen.java
- net.minecraft.world.level.material.Fluid
- ClientLevelMixin.java
- BatteryBlock
- ElectrolyzerBlock
- OilSlickBlock.java
- OxygenGeneratorBlock
- GantryBlock
- SulfurMineLayoutTest
- GantryRailBlock
- BustBlock
- MarsCavesTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 189 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `CleopatraGuardian` - 55 edges
5. `Kind` - 54 edges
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

## Communities (129 total, 82 thin omitted)

### Community 0 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.05
Nodes (7): Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal, Slinger, WaterAvoidingRandomStrollGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.11
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (39): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+31 more)

### Community 10 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (7): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 12 - "DungeonMob"
Cohesion: 0.07
Nodes (8): Guardian, Mite, Shade, Wisp, Wraith, Drifter, WaterAvoidingRandomStrollGoal, Brood

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 16 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 20 - "SpaceRS.java"
Cohesion: 0.06
Nodes (12): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+4 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (7): Thrust, NavTest, ThrustTest, CratersTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsTerrainTest

### Community 24 - "Override"
Cohesion: 0.08
Nodes (4): Crawler, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 38 - "MarsTerrain"
Cohesion: 0.05
Nodes (11): Craters, MarsCaves, MarsTerrain, Volcano, MercuryTerrain, Spots, PhobosTerrain, VenusTerrain (+3 more)

### Community 39 - "CleopatraGuardian"
Cohesion: 0.08
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (3): EnvironmentAttributeSystemMixin, LevelExtractorMixin, ServerLevelMixin

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 45 - "Ship"
Cohesion: 0.16
Nodes (3): Pose, Ship, Move

### Community 46 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.10
Nodes (3): ShipSync, ShipyardData, Space

### Community 50 - "Lurker"
Cohesion: 0.12
Nodes (5): Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.18
Nodes (3): EntityMixin, ServerGamePacketListenerImplMixin, WorldBorderMixin

### Community 57 - "Burrower"
Cohesion: 0.12
Nodes (3): MercuryMob, Burrower, Strider

### Community 58 - "NavMenu.java"
Cohesion: 0.11
Nodes (3): Nav, NavMenu, ContainerData

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, Multiblock, PortBlock, CleopatraAltarBlock, MagmaAltarBlock

### Community 60 - "CleopatraGuardian.java"
Cohesion: 0.06
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 61 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.11
Nodes (3): OxygenTankItem, AshClump, Ember

### Community 63 - "Body"
Cohesion: 0.13
Nodes (4): ShipPhysics, Body, Engine, Parts

### Community 64 - ".SpaceRSClient"
Cohesion: 0.22
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 65 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): TankScreen, Tab, TankMenu, Slot

### Community 68 - "RigBlockEntity"
Cohesion: 0.05
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 74 - "SulfurMine.java"
Cohesion: 0.12
Nodes (4): CloudStation, FreighterWreck, LavaTube, VenusProbe

### Community 78 - "net.minecraft.world.level.block.Block"
Cohesion: 0.12
Nodes (3): CasingBlock, JumpDriveBlock, SeleniteBlock

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.06
Nodes (4): Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.16
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "org.jspecify.annotations.Nullable"
Cohesion: 0.11
Nodes (3): FuelTankBlock, NavComputerBlock, NavComputerBlockEntity

### Community 90 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 92 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.15
Nodes (4): DungeonMob, Entity, JumpDriveBlockEntity, Entity

### Community 95 - "SystemRenderer"
Cohesion: 0.20
Nodes (3): SystemRenderer, Body, Mars

### Community 98 - "ClientShips.java"
Cohesion: 0.23
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 103 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.18
Nodes (5): ContainerOpenersCounterMixin, PlayerMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin

## Knowledge Gaps
- **167 isolated node(s):** `NONE`, `AIR`, `BRICK`, `COBBLE`, `ROCK` (+162 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 518 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **82 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `LivelyRenderer.java`, `net.minecraft.util.RandomSource`, `DungeonMob`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `SpaceRSClient.java`, `Override`, `SpaceSuitItem.java`, `GantryRenderer.java`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `BlockItemMixin.java`, `VenusVolcanoes.java`, `GeneratorBlock`, `Lurker`, `net.minecraft.world.level.block.entity.BlockEntity`, `ShipHud.java`, `Burrower`, `NavMenu.java`, `net.minecraft.world.level.Level`, `CleopatraGuardian.java`, `net.minecraft.world.entity.LivingEntity`, `TankScreen.java`, `SulfurMine.java`, `VenusMob`, `net.minecraft.world.entity.EntitySpawnReason`, `NavScreen`, `net.minecraft.world.level.block.Block`, `VenusProbeLayout`, `Override`, `org.jspecify.annotations.Nullable`, `GantryRenderer.java`, `net.minecraft.world.level.block.state.BlockState`, `CrudeOilBlock.java`, `Mars.java`, `HeatShieldBlock`, `Air.java`, `net.minecraft.world.level.material.Fluid`, `OilSlickBlock.java`, `GantryBlock`, `GantryRailBlock`?**
  _High betweenness centrality (0.117) - this node is a cross-community bridge._
- **What connects `NONE`, `AIR`, `BRICK` to the rest of the system?**
  _167 weakly-connected nodes found - possible missing edges._
- **Should `com.geckolib.animatable.instance.AnimatableInstanceCache` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `IceStationLayout`, `SulfurMine.java`, `VenusVolcanoes`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.052) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.13900134952766532 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `assertequals`, `SulfurMine.java`, `net.minecraft.world.level.levelgen.structure.BoundingBox`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.04588607594936709 - nodes in this community are weakly interconnected._