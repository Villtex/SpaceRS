# Graph Report - SpaceRS  (2026-12-18)

## Corpus Check
- 242 files · ~179,712 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4156 nodes · 13632 edges · 151 communities (52 shown, 99 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 484 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b1a5808a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Override
- net.minecraft.world.level.storage.ValueInput
- Kind
- JupiterArt
- net.minecraft.world.damagesource.DamageSource
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- org.junit.jupiter.api.Test
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- Temperature
- Shipyard
- Override
- Art
- ServerTests.java
- Content.java
- GantryBlockEntity
- Kind
- Ship
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- .registerGoals
- ShieldFx
- net.minecraft.world.phys.Vec3
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Heat.java
- MarsTerrain
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- SpaceRSClient.java
- net.minecraft.world.entity.LivingEntity
- Lurker
- Kind
- SpaceSuitItem.java
- SolarPanelBlock
- MercuryTerrain
- VenusTerrain
- .wind
- org.joml.Vector3d
- Eater
- ShipHud.java
- SpaceRSJei.java
- .block
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.core.BlockPos
- .postProcess
- ClientShips
- net.minecraft.world.entity.EntityType
- ServerTests
- RigidBody
- .block
- ServerGamePacketListenerImplMixin.java
- SkyRendererMixin.java
- NavScreen.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- CelestialBody.java
- .register
- LightningEel
- net.minecraft.server.level.ServerPlayer
- .of
- Hunter
- net.minecraft.core.Direction
- AssistPayload
- SuitPanel.java
- GeneratorBlockEntity
- Override
- ShipRenderer.java
- SpaceRS.java
- EngineSound
- Slinger
- .postProcess
- DeepEater
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- .SpaceRS
- TankScreen.java
- .postProcess
- .height
- Flier
- .postProcess
- Shipyard.java
- .postProcess
- com.geckolib.animatable.instance.AnimatableInstanceCache
- com.mojang.blaze3d.vertex.VertexConsumer
- .customServerAiStep
- GantryScreen
- FuelTankBlockEntity
- .tick
- RefineryLayout
- net.minecraft.world.level.levelgen.structure.StructurePiece
- SulfurMineLayout
- net.minecraft.world.level.block.Block
- .bump
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.level.StructureManager
- Nav
- Seat
- Plan
- net.minecraft.world.level.Level
- SulfurMineLayoutTest
- ModernGui
- CrudeOilBlock.java
- NavMenu.java
- LowGravity
- GeneratorBlock
- org.joml.Quaterniondc
- TankerWreckLayout
- JumpCost
- Mars.java
- net.minecraft.network.chat.Component
- .piece
- EnginePayload
- .axis
- AuroraWraith
- IceSwarmer
- MagmaAltarBlock
- OxygenTankItem.java
- HeatShieldBlock
- JupiterMob
- HeatShieldPayload
- GantryStartPayload
- SurveyPayload
- GantryPreviewPayload
- PilotPayload
- ShipsPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 195 edges
2. `JupiterArt` - 85 edges
3. `Ship` - 77 edges
4. `NavScreen` - 64 edges
5. `Kind` - 58 edges
6. `GantryBlockEntity` - 57 edges
7. `CleopatraGuardian` - 55 edges
8. `Shipyard` - 50 edges
9. `Art` - 48 edges
10. `Colossus` - 47 edges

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

## Communities (151 total, 99 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.05
Nodes (5): FrostEater, Jelly, Ray, Runner, VentGoal

### Community 4 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.04
Nodes (6): OxygenGeneratorBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, BatteryBlockEntity, HeatShieldBlockEntity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (58): JupiterArt, ACCENT, AIR, BAND, BARREL, BARS, BATTERY_NEG, BATTERY_POS (+50 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.10
Nodes (6): ElectrolyzerRenderer, GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, Brood

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (24): CraterDensity, INSTANCE, POLE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (6): Approach, ApproachTest, SphereMapTest, MagmaChamberTest, MarsCavesTest, MarsTerrainTest

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.15
Nodes (5): AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "Ship"
Cohesion: 0.12
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.08
Nodes (12): OilField, FreighterWreck, IceStation, JupiterBuild, Kind, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 33 - ".registerGoals"
Cohesion: 0.11
Nodes (6): LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.10
Nodes (3): Strider, EngineBlock, Engine

### Community 36 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.15
Nodes (3): CloudStation, Frame, Piece

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 46 - "Kind"
Cohesion: 0.12
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 47 - "SpaceSuitItem.java"
Cohesion: 0.13
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - ".wind"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.13
Nodes (5): SystemRenderer, Body, SphereMap, MoonSkyTest, OrbitTest

### Community 54 - "ShipHud.java"
Cohesion: 0.10
Nodes (4): ShipHud, EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.05
Nodes (7): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step, PumpjackBlockEntity, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.17
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 58 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): RigBlock, BatteryBlock, LightningCollectorBlock, BlockEntity, NavComputerBlockEntity, AcidVentBlock, CoreSummonerBlock, DustWebBlock (+1 more)

### Community 60 - "ClientShips"
Cohesion: 0.20
Nodes (3): ClientShips, Entry, SoundEngineMixin

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.10
Nodes (3): DungeonMob, PhobosMob, VenusMob

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.11
Nodes (4): ClientPacketListenerMixin, ServerGamePacketListenerAccessor, ServerGamePacketListenerImplMixin, SteppedInterpolationDataAccessor

### Community 76 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (4): CableBlock, Face, Net, Multiblock

### Community 77 - "AssistPayload"
Cohesion: 0.19
Nodes (3): AssistPayload, SteerPayload, TransitionPayload

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.06
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Spitter, LurkGoal

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, VenusSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 97 - "Flier"
Cohesion: 0.15
Nodes (3): WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal

### Community 99 - "Shipyard.java"
Cohesion: 0.04
Nodes (20): AbstractArrowMixin, BlockItemMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin, EntityMixin, InventoryMenuMixin (+12 more)

### Community 101 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.13
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 110 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (12): OxygenGeneratorBlock, OilSlickBlock, CasingBlock, ElectrolyzerBlock, CockpitBlock, GantryBlock, GantryRailBlock, JumpDriveBlock (+4 more)

### Community 113 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.09
Nodes (8): Autopilot, GasScoop, ShipPhysics, Body, Contact, Hull, Parts, Space

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.09
Nodes (6): OxygenCandleItem, MultiPlayerGameModeMixin, PortBlock, FuelTankBlock, RefineryBurnerBlock, CleopatraAltarBlock

### Community 125 - "NavMenu.java"
Cohesion: 0.09
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

## Knowledge Gaps
- **236 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+231 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 644 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **99 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `Mars.java`, `net.minecraft.network.chat.Component`, `de.spacers.life.SpaceSuitItem`, `Override`, `net.minecraft.world.level.storage.ValueInput`, `AuroraWraith`, `net.minecraft.world.damagesource.DamageSource`, `IceSwarmer`, `net.minecraft.sounds.SoundEvent`, `HeatShieldBlock`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `OxygenTankItem.java`, `JupiterMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SystemRenderer.java`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `net.minecraft.resources.ResourceKey`, `net.minecraft.world.phys.Vec3`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `SpaceRSClient.java`, `net.minecraft.world.entity.LivingEntity`, `Lurker`, `Eater`, `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.EntityType`, `NavScreen.java`, `LightningEel`, `GantryBlockEntity.java`, `Hunter`, `Override`, `SpaceRS.java`, `Slinger`, `DeepEater`, `JupiterAir`, `net.minecraft.world.level.block.Block`, `SulfurMine.java`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.Level`, `CrudeOilBlock.java`, `NavMenu.java`?**
  _High betweenness centrality (0.119) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _236 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `.block`, `TankerWreckLayout`, `RefineryLayout`, `Plan`, `.block`, `.hash`, `net.minecraft.resources.ResourceKey`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11219512195121951 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `GantryBlockEntity.java`, `SulfurMineLayout`, `SulfurMine.java`, `SulfurMineLayoutTest`, `.postProcess`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Override` be split into smaller, more focused modules?**
  _Cohesion score 0.04664938911514254 - nodes in this community are weakly interconnected._