# Graph Report - SpaceRS  (2026-12-24)

## Corpus Check
- 342 files · ~319,969 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6618 nodes · 22050 edges · 220 communities (85 shown, 135 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 886 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `75be81c7`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- net.minecraft.world.phys.Vec3
- Kind
- JupiterArt
- EuropaTerrain
- Kind
- Content.java
- Writer
- Kind
- Core
- GantryRenderer.java
- Kind
- ApproachTest
- SparkTrain
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.phys.shapes.VoxelShape
- Content
- GantryBlockEntity
- Kind
- MagicIsland
- RiftSpanner
- KnobLurker
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.world.level.Level
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.phys.AABB
- VentKraken
- RigidBody
- ShipHud.java
- NeedleWalker
- Moth
- MercuryTerrain
- VenusTerrain
- LightKite
- Floater
- CrustRaft
- SpaceRSJei.java
- Plan
- JovianDensity
- Ship
- GeothermalBlockEntity
- CallistoTerrain
- Piece
- ServerTests
- net.minecraft.world.entity.EntitySpawnReason
- net.minecraft.core.Direction
- WinchCage
- EmberStar
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- MachinePayload
- .register
- net.minecraft.world.phys.Vec3
- TippingSlab
- SuitSlot
- com.mojang.serialization.MapCodec
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- ServerGamePacketListenerImplMixin.java
- EuropaStationLayout
- VenusVolcanoes
- ShipRenderer.java
- SystemRenderer.java
- net.minecraft.server.level.ServerPlayer
- FilingSwarm
- SpaceRS.java
- CinderHoop
- HarbourLayout
- HarbourLayoutTest
- DuneSkiff
- JupiterAir
- DustStormFx
- IceMineLayout
- net.neoforged.neoforge.transfer.fluid.FluidResource
- SeismicBlockEntity
- CallistoBaseLayout
- Swimmer
- .of
- .findGenerationPoint
- CelestialBody.java
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- DeepEater
- RefineryLayout
- GanymedeMob
- GantryBlockEntity.java
- IoObservatoryLayout
- RingTerrain
- Part
- ShipyardData
- .struck
- SpaceRS.java
- JetpackLayer.java
- ElectrolyzerBlockEntity.java
- net.minecraft.world.entity.player.Inventory
- net.minecraft.world.level.material.Fluid
- ElectrolyzerBlockEntity
- SpokeFx
- .toWorld
- Arm
- CelestialBody
- .fbm
- Piece
- .hash
- JetpackItem
- TankerWreckLayout
- hashmap
- CanyonPiper
- RigBlockEntity
- VentCrab
- .toSystem
- net.minecraft.core.BlockPos
- TankSlots.java
- RefineryBlockEntity
- .block
- Shipyard.java
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- Samara
- Slinger
- PumpjackBlockEntity
- .azimuth
- EchoHunter
- PlumeColony
- net.neoforged.neoforge.entity.PartEntity
- Act
- net.minecraft.sounds.SoundEvent
- Part
- .assemble
- Lurker
- MarsCaves
- NavTest
- MagmaChamberTest.java
- IceMineLayoutTest
- VenusSkyFx
- TitanSkyFx
- .block
- ModernGui
- .bump
- .axis
- IoObservatoryLayoutTest
- MothTests
- ShipHud
- Kind
- LowGravity
- Temperature
- Burrower
- Post
- LightGoal
- .Drifter
- Picture
- FuelTankBlockEntity
- IoMob
- .want
- .at
- SphereMap
- SpaceSuitItem.java
- .LivelyRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 333 edges
2. `Kind` - 118 edges
3. `Ship` - 99 edges
4. `Kind` - 91 edges
5. `Kind` - 90 edges
6. `Kind` - 87 edges
7. `JupiterArt` - 87 edges
8. `Kind` - 82 edges
9. `Kind` - 81 edges
10. `SpaceRS` - 77 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `DuneSkiff`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/TitanMob.java
- `Content` --references--> `Samara`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/TitanMob.java
- `IslandRenderer` --references--> `MagicIsland`  [EXTRACTED]
  src/main/java/de/spacers/client/IslandRenderer.java → src/main/java/de/spacers/mob/TitanMob.java
- `Content` --references--> `MagicIsland`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/TitanMob.java

## Import Cycles
- None detected.

## Communities (220 total, 135 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.07
Nodes (4): Bolas, Drifter, Helmling, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.04
Nodes (42): SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG (+34 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "EuropaTerrain"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "Content.java"
Cohesion: 0.05
Nodes (16): AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, GanymedeRule, IoRule, KrakenAltarFeature (+8 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 18 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (7): ElectrolyzerRenderer, GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "ApproachTest"
Cohesion: 0.13
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Worm"
Cohesion: 0.08
Nodes (4): MarsMob, Newt, Worm, LookAtPlayerGoal

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.04
Nodes (10): OilSlickBlock, CasingBlock, SolarPanelBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock (+2 more)

### Community 27 - "Content"
Cohesion: 0.04
Nodes (4): Content, AshClump, Shard, Methane

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 32 - "KnobLurker"
Cohesion: 0.05
Nodes (8): CallistoMob, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (3): GanymedeTerrainTest, LavaTubeLayoutTest, MarsCavesTest

### Community 36 - "IoTerrain"
Cohesion: 0.10
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (14): OxygenCandleItem, OxygenGeneratorBlock, GeneratorBlock, ElectrolyzerBlock, PortBlock, FuelTankBlock, GantryBlock, HeatShieldBlock (+6 more)

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (19): DustParticles, Cloud, Grain, Spoke, Swirl, LavaParticles, Blob, Fountain (+11 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.04
Nodes (7): CraterLeaper, LanternJelly, Sinkling, Weaver, Entity, JumpDriveBlockEntity, Entity

### Community 43 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (9): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, SlingerRenderer, SpannerRenderer (+1 more)

### Community 48 - "Moth"
Cohesion: 0.05
Nodes (4): Moth, Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.17
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.05
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 58 - "Ship"
Cohesion: 0.06
Nodes (8): AbstractInterpolationHandlerMixin, Pose, RidingInterpolation, Seat, Ship, Ride, Shipyard, Move

### Community 60 - "CallistoTerrain"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 64 - "net.minecraft.core.Direction"
Cohesion: 0.04
Nodes (12): Piece, Piece, Piece, Piece, Piece, Piece, Piece, Piece (+4 more)

### Community 67 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 69 - "MachinePayload"
Cohesion: 0.17
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 71 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.09
Nodes (4): Frame, RingMob, Pilot, ShepherdMoon

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.06
Nodes (27): OilField, BatteryBlock, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, HuygensProbe (+19 more)

### Community 75 - "Roller"
Cohesion: 0.12
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (11): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, Spitter (+3 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.07
Nodes (7): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, TankMenu, Open, Slot

### Community 79 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.10
Nodes (6): ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerAccessor, ServerGamePacketListenerImplMixin, SteppedInterpolationDataAccessor

### Community 80 - "EuropaStationLayout"
Cohesion: 0.12
Nodes (7): EuropaStationLayout, Ball, CREW, DOME, LOCK, POD, WRECK

### Community 81 - "VenusVolcanoes"
Cohesion: 0.11
Nodes (6): IoVolcanoes, Lump, SeismographBlock, Quake, Vent, VenusVolcanoes

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (7): DriftRockRenderer, State, GantryRenderer, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SystemRenderer.java"
Cohesion: 0.09
Nodes (4): Jupiter, SaturnRings, Spokes, Titan

### Community 84 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.11
Nodes (3): GasScoop, ShipSync, Control

### Community 86 - "SpaceRS.java"
Cohesion: 0.07
Nodes (13): SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, RidePayload (+5 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.15
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 101 - "CelestialBody.java"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 102 - "RiftEel"
Cohesion: 0.11
Nodes (3): EuropaMob, RiftEel, Europa

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "DeepEater"
Cohesion: 0.03
Nodes (12): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, DrinkGoal, NearestAttackableTargetGoal<> (+4 more)

### Community 109 - "GantryBlockEntity.java"
Cohesion: 0.04
Nodes (4): CrudeOilBlock, CableBlock, Face, Net

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipyardData"
Cohesion: 0.08
Nodes (9): Autopilot, Jump, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 114 - ".struck"
Cohesion: 0.09
Nodes (4): JupiterHazards, Reentry, RingHazards, DriftRock

### Community 115 - "SpaceRS.java"
Cohesion: 0.03
Nodes (46): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+38 more)

### Community 118 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.07
Nodes (5): ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 124 - "CelestialBody"
Cohesion: 0.08
Nodes (7): SystemRenderer, Body, EnvironmentAttributeSystemMixin, SkyRendererMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.15
Nodes (10): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+2 more)

### Community 135 - "net.minecraft.core.BlockPos"
Cohesion: 0.02
Nodes (20): RigBlock, BatteryBlockEntity, LightningCollectorBlock, Multiblock, BlockEntity, FusionReactorBlock, HeatShieldBlockEntity, JumpDriveBlock (+12 more)

### Community 139 - "Shipyard.java"
Cohesion: 0.03
Nodes (26): ClientShips, Entry, AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin (+18 more)

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 152 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.04
Nodes (4): Satellite, AuroraWraith, Drifter, Brood

### Community 157 - "Lurker"
Cohesion: 0.12
Nodes (3): Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 158 - "MarsCaves"
Cohesion: 0.15
Nodes (3): MarsCaves, Sampler, MarsTerrainTest

### Community 160 - "MagmaChamberTest.java"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 163 - "TitanSkyFx"
Cohesion: 0.15
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 173 - "LowGravity"
Cohesion: 0.14
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 175 - "Burrower"
Cohesion: 0.05
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 176 - "Post"
Cohesion: 0.12
Nodes (7): Post, CALLISTO, EUROPA, GANYMEDE, IO, HarbourLight, Payload

### Community 188 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 200 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 204 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (5): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem

## Knowledge Gaps
- **640 isolated node(s):** `NONE`, `AIR`, `WHITE`, `BAND`, `PLINTH` (+635 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1407 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **135 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `Content.java`, `Core`, `.register`, `JupiterMob.java`, `SparkTrain`, `StormLeviathan`, `Worm`, `net.minecraft.world.phys.shapes.VoxelShape`, `GantryBlockEntity`, `MagicIsland`, `RiftSpanner`, `KnobLurker`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.phys.AABB`, `VentKraken`, `ShipHud.java`, `NeedleWalker`, `Moth`, `LightKite`, `Floater`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `Ship`, `GeothermalBlockEntity`, `net.minecraft.world.entity.EntitySpawnReason`, `WinchCage`, `EmberStar`, `net.minecraft.world.phys.Vec3`, `TippingSlab`, `com.mojang.serialization.MapCodec`, `Roller`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `VenusVolcanoes`, `ShipRenderer.java`, `SystemRenderer.java`, `FilingSwarm`, `SpaceRS.java`, `CinderHoop`, `DuneSkiff`, `net.neoforged.neoforge.transfer.fluid.FluidResource`, `SeismicBlockEntity`, `RiftEel`, `Eater`, `DeepEater`, `GantryBlockEntity.java`, `.struck`, `SpaceRS.java`, `ElectrolyzerBlockEntity.java`, `net.minecraft.world.entity.player.Inventory`, `net.minecraft.world.level.material.Fluid`, `ElectrolyzerBlockEntity`, `JetpackItem`, `CanyonPiper`, `VentCrab`, `net.minecraft.core.BlockPos`, `TankSlots.java`, `RefineryBlockEntity`, `Shipyard.java`, `Samara`, `Slinger`, `PumpjackBlockEntity`, `EchoHunter`, `PlumeColony`, `ServerTests.java`, `net.minecraft.sounds.SoundEvent`, `Lurker`, `Burrower`, `FuelTankBlockEntity`, `SpaceSuitItem.java`?**
  _High betweenness centrality (0.183) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `NONE`, `AIR`, `WHITE` to the rest of the system?**
  _640 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `net.minecraft.core.Direction`, `com.mojang.serialization.MapCodec`, `HarbourLayout`, `HarbourLayoutTest`, `MagmaChamberTest.java`, `.tower`?**
  _High betweenness centrality (0.057) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.08974358974358974 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `com.mojang.serialization.MapCodec`, `EuropaStationLayout`, `.state`, `EuropaStationLayoutTest`, `MagmaChamberTest.java`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._