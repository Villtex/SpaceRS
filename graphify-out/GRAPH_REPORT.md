# Graph Report - SpaceRS  (2026-12-16)

## Corpus Check
- 230 files · ~160,745 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3825 nodes · 12672 edges · 141 communities (54 shown, 87 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 449 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `460d1465`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.world.item.Item
- GantryBlockEntity
- Override
- SystemRenderer.java
- Kind
- org.jspecify.annotations.Nullable
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- ServerTests.java
- org.junit.jupiter.api.Test
- .SpaceRSClient
- Override
- Art
- SpaceSuitItem.java
- Content.java
- SphereMap
- Kind
- Pose
- SulfurMine.java
- PhobosTerrain
- CableBlock.java
- ShieldFx
- org.spongepowered.asm.mixin.Mixin
- .postProcess
- Kind
- MarsTerrain
- CleopatraGuardian
- DustStormFx
- Art
- Override
- Colossus
- net.minecraft.core.BlockPos
- TankScreen.java
- net.minecraft.world.level.block.Block
- MercuryTerrain
- VenusTerrain
- net.minecraft.network.chat.Component
- .amount
- NavMenu.java
- ShipHud.java
- CelestialBody
- org.joml.Vector3d
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.world.phys.Vec3
- Nav
- net.minecraft.client.multiplayer.ClientLevel
- Heat.java
- .postProcess
- net.minecraft.world.phys.AABB
- SpaceRSJei.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- GantryScreen
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.minecraft.core.Direction
- .register
- OxygenGeneratorBlockEntity
- net.minecraft.server.level.ServerPlayer
- LowGravity
- ShipPhysics.java
- RigBlockEntity
- BatteryBlock
- ServerGamePacketListenerAccessor.java
- SuitPanel.java
- GeneratorBlockEntity.java
- Override
- ShipRenderer
- AssistPayload
- net.minecraft.world.entity.Entity
- CelestialBody.java
- CloudStationLayout
- VenusProbeLayout
- net.minecraft.world.level.levelgen.structure.BoundingBox
- EngineSound.java
- SeismicBlockEntity
- JupiterAir
- ShipyardData
- net.minecraft.world.item.ItemStack
- .postProcess
- Temperature
- Override
- VenusSkyFx
- ElectrolyzerBlockEntity.java
- net.minecraft.world.level.storage.ValueInput
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.Level
- IceStationLayout
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.server.level.ServerLevel
- ModernGui
- DustParticles.java
- SulfurMineLayout
- .x
- IrisMixin.java
- CrudeOilBlock.java
- net.minecraft.world.level.material.Fluid
- .of
- .height
- FuelTankBlockEntity
- Seat
- FreighterWreckLayout
- net.minecraft.world.phys.shapes.VoxelShape
- GantryRenderer
- SulfurMineLayoutTest
- net.minecraft.world.entity.EntityType
- RefineryBlockEntity.java
- TankMenu
- JupiterSkyFx
- MultiPlayerGameModeMixin.java
- EntityMixin.java
- PlayerListMixin.java
- GantryBlock
- Shipyard.java
- .block
- EnginePayload
- RidePayload
- Open

## God Nodes (most connected - your core abstractions)
1. `Content` - 180 edges
2. `Ship` - 78 edges
3. `NavScreen` - 64 edges
4. `Kind` - 58 edges
5. `GantryBlockEntity` - 57 edges
6. `CleopatraGuardian` - 55 edges
7. `Shipyard` - 51 edges
8. `Art` - 48 edges
9. `Colossus` - 47 edges
10. `Kind` - 45 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Body` --references--> `CelestialBody`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/CelestialBody.java
- `Body` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/client/SystemRenderer.java → src/main/java/de/spacers/ship/Pose.java
- `PumpjackBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/PumpjackBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java
- `RefineryBlockEntity` --inherits--> `RigBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/oil/RefineryBlockEntity.java → src/main/java/de/spacers/oil/RigBlockEntity.java

## Import Cycles
- None detected.

## Communities (141 total, 87 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (13): FrostEater, Jelly, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+5 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "org.jspecify.annotations.Nullable"
Cohesion: 0.07
Nodes (6): SolarPanelBlock, BlockEntity, JumpDriveBlock, NavComputerBlock, NavComputerBlockEntity, Mars

### Community 10 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.12
Nodes (6): Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (7): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Brood

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 20 - "SpaceRS.java"
Cohesion: 0.15
Nodes (7): SurveyPayload, Bar, GantryPreviewPayload, PilotPayload, ShipsPayload, TransitionPayload, SpaceRS

### Community 21 - "ServerTests.java"
Cohesion: 0.08
Nodes (3): MothTests, ServerTests, Test

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (8): Impulse, Thrust, ApproachTest, ImpulseTest, ThrustTest, IceStationLayoutTest, MarsCavesTest, MarsTerrainTest

### Community 23 - ".SpaceRSClient"
Cohesion: 0.14
Nodes (5): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "SulfurMine.java"
Cohesion: 0.08
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 33 - "CableBlock.java"
Cohesion: 0.14
Nodes (3): CableBlock, Face, Net

### Community 34 - "ShieldFx"
Cohesion: 0.21
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (7): ContainerOpenersCounterMixin, GeoArmorRendererMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 37 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "DustStormFx"
Cohesion: 0.18
Nodes (3): DustStormFx, Devil, Howl

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 45 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (5): RigBlock, AcidVentBlock, CoreSummonerBlock, DustWebBlock, MagmaAltarBlock

### Community 48 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, ElectrolyzerBlock, HeatShieldBlock, SealBlock, SeleniteBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 53 - "NavMenu.java"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 55 - "CelestialBody"
Cohesion: 0.20
Nodes (3): EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 56 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): Approach, Autopilot, JumpCost, Space, JumpTest

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.09
Nodes (5): MachineScreen, SurveyScreen, MachinePayload, GantryStartPayload, HeatShieldPayload

### Community 58 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.16
Nodes (4): JupiterHazards, Ship, Ride, Move

### Community 61 - "Heat.java"
Cohesion: 0.16
Nodes (3): Air, Heat, Jupiter

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 64 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.21
Nodes (3): AbstractArrowMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (6): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin, PlayerMixin, ServerLevelMixin

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.04
Nodes (9): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+1 more)

### Community 82 - "ShipRenderer"
Cohesion: 0.20
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "net.minecraft.world.entity.Entity"
Cohesion: 0.14
Nodes (3): ClientShips, ClientPacketListenerMixin, MinecraftMixin

### Community 88 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.08
Nodes (3): Piece, Piece, Piece

### Community 91 - "JupiterAir"
Cohesion: 0.16
Nodes (8): JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER, JupiterAirTest

### Community 102 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.13
Nodes (3): LiquidCapture, SystemRenderer, Body

### Community 103 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (5): OxygenCandleItem, GeneratorBlock, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 108 - "DustParticles.java"
Cohesion: 0.21
Nodes (7): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Plume

### Community 119 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.06
Nodes (7): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, BustBlock, CoreTrophyBlock

### Community 122 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.08
Nodes (3): AshClump, PhobosMob, VenusMob

### Community 128 - "EntityMixin.java"
Cohesion: 0.19
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

## Knowledge Gaps
- **174 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+169 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 551 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **87 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.item.Item`, `GantryBlock`, `Override`, `SystemRenderer.java`, `GantryBlockEntity`, `org.jspecify.annotations.Nullable`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `ServerTests.java`, `Override`, `SulfurMine.java`, `CleopatraGuardian`, `Override`, `net.minecraft.core.BlockPos`, `net.minecraft.world.level.block.Block`, `net.minecraft.network.chat.Component`, `NavMenu.java`, `Override`, `net.minecraft.world.item.ItemStack`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.world.level.Level`, `DustParticles.java`, `CrudeOilBlock.java`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.entity.EntityType`, `TankMenu`?**
  _High betweenness centrality (0.111) - this node is a cross-community bridge._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _174 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `.postProcess`, `assertequals`, `CloudStationLayout`, `SulfurMine.java`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10823311748381129 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `net.minecraft.world.phys.Vec3` to `EntityMixin.java`, `ServerGamePacketListenerImplMixin.java`, `Shipyard.java`, `org.spongepowered.asm.mixin.Mixin`, `.register`, `net.minecraft.server.level.ServerPlayer`, `ShipPhysics.java`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.core.BlockPos`, `SpaceRS.java`, `Seat`, `org.joml.Vector3d`, `ShipyardData`, `Pose`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.03087114110736158 - nodes in this community are weakly interconnected._