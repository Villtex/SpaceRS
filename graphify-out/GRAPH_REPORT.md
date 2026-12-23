# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 274 files · ~222,311 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4992 nodes · 16273 edges · 162 communities (76 shown, 86 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 611 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `044ba9a9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- com.mojang.serialization.MapCodec
- Colossus
- Override
- net.minecraft.sounds.SoundEvent
- Kind
- JupiterArt
- EuropaTerrain
- .SpaceRSClient
- DungeonMob
- Writer
- Core
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- SystemRenderer.java
- net.minecraft.server.level.ServerLevel
- Kind
- Override
- Art
- Content
- GantryBlockEntity
- Kind
- Pose
- Plan
- PhobosDensity
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- ElectrolyzerScreen
- ElectrolyzerBlockEntity.java
- .smooth
- CleopatraGuardian
- ShieldFx.java
- Art
- Override
- SpaceRSClient.java
- VentKraken
- ClientShips.java
- Kind
- SpaceRS.java
- LanternJelly
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.Direction
- org.joml.Vector3d
- Override
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- SpaceRSJei.java
- Piece
- CallistoDensity
- net.minecraft.world.entity.EquipmentSlot
- .postProcess
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- FuelTankBlockEntity
- JupiterBuildsTest
- net.minecraft.world.entity.Entity
- VentCrab
- MarsDensity
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.injection.Inject
- .get
- .bump
- .temperature
- AcidVentBlock.java
- SphereMap
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- CraterLeaper
- TankScreen.java
- EuropaStationLayout
- net.minecraft.world.entity.EntityDimensions
- ShipRenderer.java
- net.minecraft.resources.Identifier
- ModernGui
- EuropaDensity
- EchoHunter
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- DustStormFx
- Ship
- SulfurMineLayout
- .postProcess
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- net.minecraft.world.entity.player.Inventory
- .of
- Piece
- RefineryBlockEntity
- PhobosTerrain
- GantryScreen
- ShipHud
- JupiterMob
- RefineryLayout
- Roller
- net.minecraft.world.phys.shapes.VoxelShape
- .postProcess
- Shipyard.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- SpaceSuitItem
- Temperature
- FrostEater
- net.minecraft.world.level.block.state.BlockState
- PlayerListMixin.java
- SulfurMineLayoutTest
- Nav
- Seat
- LowGravity
- ElectrolyzerMenu.java
- Hopper
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- FrostTick
- org.spongepowered.asm.mixin.Mixin
- SeismicBlockEntity
- JumpDriveBlockEntity
- Open
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.core.BlockPos
- .axis
- VenusDensity
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- MothTests
- EngineSound.java
- EuropaMob
- .azimuth
- JovianDensity
- MercuryDensity
- LightGoal
- Swimmer
- Act
- Ball
- RiftEel
- PumpjackBlockEntity
- EnvironmentAttributeSystemMixin.java
- CraterDensity
- OxygenTankItem
- Kind
- GantryStartPayload
- RidePayload
- Piece

## God Nodes (most connected - your core abstractions)
1. `Content` - 234 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `VentKraken` - 75 edges
5. `Kind` - 75 edges
6. `Kind` - 68 edges
7. `NavScreen` - 64 edges
8. `Kind` - 58 edges
9. `GantryBlockEntity` - 57 edges
10. `StormLeviathan` - 57 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CraterLeaper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java
- `Content` --references--> `FrostTick`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java

## Import Cycles
- None detected.

## Communities (162 total, 86 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (10): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, IceStation, JupiterBuild, LavaTube (+2 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (10): Brood, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner, VentGoal (+2 more)

### Community 4 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (10): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, Hunter, IceSwarmer (+2 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "EuropaTerrain"
Cohesion: 0.10
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.13
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "DungeonMob"
Cohesion: 0.05
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.08
Nodes (12): Piece, Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER (+4 more)

### Community 17 - "JupiterMob.java"
Cohesion: 0.08
Nodes (3): Entity, Entity, Europa

### Community 22 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.05
Nodes (4): Hull, StormLeviathan, GasScoop, ShipSync

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 27 - "Content"
Cohesion: 0.03
Nodes (3): Content, CrudeOilBlock, NavComputerBlockEntity

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "Pose"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 31 - "Plan"
Cohesion: 0.13
Nodes (7): Plan, Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK

### Community 32 - "PhobosDensity"
Cohesion: 0.23
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (7): ApproachTest, JumpTest, MoonSkyTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 37 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.04
Nodes (5): OxygenGeneratorBlockEntity, GeneratorBlockEntity, BatteryBlockEntity, HeatShieldBlockEntity, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "ShieldFx.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.08
Nodes (20): Piece, FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN (+12 more)

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (5): KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer, KrakenArm

### Community 45 - "ClientShips.java"
Cohesion: 0.09
Nodes (6): ClientShips, ChunkGeneratorMixin, ClientLevelMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

### Community 46 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (4): CableBlock, Face, Net, Multiblock

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (7): SystemRenderer, Body, SkyRendererMixin, Approach, CelestialBody, Look, Space

### Community 53 - "Override"
Cohesion: 0.05
Nodes (10): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider (+2 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "CallistoDensity"
Cohesion: 0.18
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 60 - ".at"
Cohesion: 0.11
Nodes (8): CallistoTerrain, Crater, Point, GanymedeTerrain, Point, Ray, CallistoTerrainTest, GanymedeTerrainTest

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 67 - "MarsDensity"
Cohesion: 0.18
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 69 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.08
Nodes (6): ChunkMapMixin, ClientChunkCacheMixin, ItemMixin, MultiPlayerGameModeMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 70 - ".get"
Cohesion: 0.10
Nodes (3): Autopilot, Jump, ShipCommands

### Community 74 - "SphereMap"
Cohesion: 0.18
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 77 - "CraterLeaper"
Cohesion: 0.04
Nodes (8): CallistoMob, CraterLeaper, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Entry, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.resources.Identifier"
Cohesion: 0.09
Nodes (11): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+3 more)

### Community 85 - "EuropaDensity"
Cohesion: 0.13
Nodes (7): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Rule, RuleEvaluator

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (9): JupiterSkyFx, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 92 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.08
Nodes (4): JupiterHazards, Reentry, Ship, ShipyardData

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 108 - "Roller"
Cohesion: 0.15
Nodes (3): PhobosMob, Leaper, Roller

### Community 110 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.06
Nodes (7): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 112 - "Shipyard.java"
Cohesion: 0.08
Nodes (5): BlockItemMixin, ContainerOpenersCounterMixin, ServerLevelMixin, ServerPlayerGameModeMixin, Shipyard

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 115 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.29
Nodes (3): Sampler, Sampler, Sampler

### Community 116 - "SpaceSuitItem"
Cohesion: 0.16
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 119 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (24): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, RigBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, SolarPanelBlock (+16 more)

### Community 124 - "LowGravity"
Cohesion: 0.15
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 125 - "ElectrolyzerMenu.java"
Cohesion: 0.09
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.15
Nodes (4): Frame, AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (6): GeoArmorRendererMixin, IrisMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 135 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.17
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 137 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (13): Piece, LightningCollectorBlock, AcidGeyserFeature, CleopatraFeature, CoreSummonerBlock, DustWebBlock, HoarfrostFeature, HollowSnailFeature (+5 more)

### Community 139 - "VenusDensity"
Cohesion: 0.29
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 146 - "JovianDensity"
Cohesion: 0.24
Nodes (4): JovianDensity, GANYMEDE_HEIGHT, GANYMEDE_REGION, Sampler

### Community 147 - "MercuryDensity"
Cohesion: 0.31
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 155 - "CraterDensity"
Cohesion: 0.36
Nodes (3): CraterDensity, INSTANCE, POLE

### Community 157 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **371 isolated node(s):** `CLAW`, `CLUB`, `SHOVEL`, `LURE`, `REST` (+366 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 876 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **86 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `com.mojang.serialization.MapCodec`, `Override`, `net.minecraft.sounds.SoundEvent`, `DungeonMob`, `identifier`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `net.minecraft.server.level.ServerLevel`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `ElectrolyzerScreen`, `ElectrolyzerBlockEntity.java`, `CleopatraGuardian`, `ShieldFx.java`, `Override`, `SpaceRSClient.java`, `VentKraken`, `SpaceRS.java`, `LanternJelly`, `Override`, `net.minecraft.world.entity.EntityType`, `VentCrab`, `AcidVentBlock.java`, `PlumeColony`, `CraterLeaper`, `net.minecraft.resources.Identifier`, `EchoHunter`, `JupiterMob`, `Roller`, `net.minecraft.world.phys.shapes.VoxelShape`, `FrostEater`, `net.minecraft.world.level.block.state.BlockState`, `ElectrolyzerMenu.java`, `Hopper`, `net.minecraft.world.level.material.Fluid`, `FrostTick`, `Open`, `net.minecraft.core.BlockPos`, `RiftEel`?**
  _High betweenness centrality (0.113) - this node is a cross-community bridge._
- **What connects `CLAW`, `CLUB`, `SHOVEL` to the rest of the system?**
  _371 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `VentKraken` connect `VentKraken` to `Override`, `JupiterMob.java`, `Content`, `SpaceRSClient.java`, `net.minecraft.world.entity.EntityDimensions`, `net.minecraft.resources.Identifier`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.BlockPos`, `.azimuth`, `Act`, `Kind`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `com.mojang.serialization.MapCodec` be split into smaller, more focused modules?**
  _Cohesion score 0.05922865013774105 - nodes in this community are weakly interconnected._
- **Why does `EuropaTerrain` connect `EuropaTerrain` to `JupiterMob.java`, `.smooth`, `EuropaTerrain.java`?**
  _High betweenness centrality (0.028) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09435707678075855 - nodes in this community are weakly interconnected._