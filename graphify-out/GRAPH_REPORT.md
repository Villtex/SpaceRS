# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 382 files · ~368,509 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7439 nodes · 25085 edges · 253 communities (112 shown, 141 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 1027 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `137f3d36`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- .middle
- Kind
- JupiterArt
- .at
- Kind
- net.minecraft.server.level.ServerLevel
- Writer
- Kind
- Core
- .register
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- net.minecraft.server.level.ServerPlayer
- Kind
- Worm
- Art
- net.minecraft.world.level.block.Block
- Bolas
- GantryBlockEntity
- Kind
- MagicIsland
- Organist
- MirrorBeetle
- Kind
- .register
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- mth
- Art
- net.minecraft.world.level.block.state.BlockState
- VentKraken
- CatcherLayout
- DriftRock
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- Floater
- CrustRaft
- Hooks.java
- SpaceRSJei.java
- Plan
- JupiterMob
- Pose
- ElectrolyzerBlockEntity
- .at
- Kind
- net.minecraft.world.level.Level
- JovianDensity
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- ShepherdMoon
- .register
- list
- ClientShips
- SpaceSuitItem.java
- CallistoBase.java
- net.minecraft.world.entity.LivingEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- TankScreen.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- FilingSwarm
- SpaceRS.java
- Kind
- HarbourLayout
- Part
- DuneSkiff
- JupiterAir
- DustStormFx
- ServerTests
- .speed
- IoObservatoryLayout
- GantryStartPayload
- CallistoBaseLayout
- net.minecraft.core.Direction
- Weightless
- LightGoal
- CableBlock
- LanternJelly
- PhobosTerrain
- GantryScreen
- Eater
- VenusVolcanoes
- RefineryLayout
- GanymedeTerrain
- CloudStationLayout
- Ship
- Body
- Part
- org.joml.Vector3d
- ElectrolyzerScreen
- Multiblock
- FabricPlatform.java
- FoldCrane
- CanyonPiper
- .customServerAiStep
- OxygenGeneratorBlockEntity
- SystemRenderer
- Toppler
- UranusDensity
- CelestialBody
- .fbm
- GanymedeMob
- SphereMap
- EmberStar
- IceStationLayout
- net.minecraft.nbt.CompoundTag
- Samara
- IceMineLayout
- PlumeColony
- CraterLeaper
- GeneratorBlockEntity.java
- DiverLayout
- Flier
- .at
- Shipyard.java
- EuropaStationLayoutTest
- Piece
- UranusBuildsTest
- TankerWreckLayout
- .at
- .azimuth
- VenusSkyFx
- ListeningPostLayout
- LightningEel
- OrganistArm
- Act
- RigBlockEntity
- Piece
- MarsDensity
- DriftRockRenderer.java
- Act
- Content.java
- MarsCaves
- NoiseBasedChunkGeneratorMixin.java
- SeismicBlockEntity
- SpaceRSClient.java
- TitanSkyFx
- Payload
- SulfurMineLayoutTest
- PilotPayload
- net.minecraft.world.item.Item
- Act
- DrinkGoal
- ShipHud
- com.mojang.serialization.MapCodec
- ElectrolyzerMenu
- Temperature
- ServerTests.java
- .toSystem
- .assemble
- HarbourLayoutTest
- .postProcess
- TankSlots
- JumpDriveBlockEntity
- Burrower
- ContainerOpenersCounterMixin.java
- ListeningPostLayoutTest
- MachinePayload
- .axis
- RingTerrain
- IoObservatoryLayoutTest
- .kind
- RidePayload
- TankMenu.java
- Content
- GantryHologram
- Hunter
- CallistoBaseLayoutTest
- .bump
- Seat
- AuroraWraith
- JumpCost
- IceSwarmer
- Ball
- Nav
- Picture
- DustWebBlock.java
- EngineSound
- .tick
- Layer
- SurveyScreen
- .block
- .LivelyRenderer
- SpaceRSFabric.java
- net.minecraft.world.phys.AABB

## God Nodes (most connected - your core abstractions)
1. `Content` - 354 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `Kind` - 88 edges
8. `SpaceRS` - 85 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java
- `FabricPlatform` --implements--> `Platform`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/platform/Platform.java
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `JetpackItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/JetpackItem.java
- `Content` --references--> `OxygenCandleItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenCandleItem.java

## Import Cycles
- None detected.

## Communities (253 total, 141 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - ".middle"
Cohesion: 0.14
Nodes (4): RingMob, Helmling, Pilot, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.04
Nodes (8): GasScoop, ShipSync, Shipyard, ShipyardData, Control, HarbourLight, IoVolcanoes, Lump

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "SaturnSkyFx"
Cohesion: 0.07
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.Block"
Cohesion: 0.06
Nodes (12): OxygenGeneratorBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, FuelTankBlock, GantryBlock, HeatShieldBlock, JumpDriveBlock (+4 more)

### Community 27 - "Bolas"
Cohesion: 0.10
Nodes (3): Bolas, Drifter, LookControl

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Organist"
Cohesion: 0.06
Nodes (3): Organist, Arm, Hand

### Community 32 - "MirrorBeetle"
Cohesion: 0.07
Nodes (4): MirrorBeetle, Aim, Flee, Newt

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - ".register"
Cohesion: 0.09
Nodes (6): ShieldFx, Draw, Shade, Surface, SpokeFx, AvatarRenderStateModifier

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (13): Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT, IRON, LAVA (+5 more)

### Community 36 - "IoTerrain"
Cohesion: 0.08
Nodes (17): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+9 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (14): LightningCollectorBlock, FusionReactorBlock, RefineryBurnerBlock, BlackIceBlock, CatcherConsoleBlock, CraneConsoleBlock, DivingBell, HarbourConsoleBlock (+6 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "mth"
Cohesion: 0.05
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.04
Nodes (12): OilSlickBlock, RigBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, AcidVentBlock (+4 more)

### Community 44 - "VentKraken"
Cohesion: 0.06
Nodes (7): VentKraken, Arm, Kind, CLAW, CLUB, LURE, SHOVEL

### Community 45 - "CatcherLayout"
Cohesion: 0.15
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (10): Satellite, Wisp, MarsMob, Crawler, Drifter, Spitter, Moth, Brood (+2 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "Floater"
Cohesion: 0.05
Nodes (3): DeepEater, Floater, Sinkling

### Community 54 - "Hooks.java"
Cohesion: 0.17
Nodes (6): Net, EnginePayload, GantryPreviewPayload, HeatShieldPayload, ShipsPayload, TransitionPayload

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (5): Plan, JupiterProbeLayout, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 58 - "Pose"
Cohesion: 0.11
Nodes (4): AbstractInterpolationHandlerMixin, Pose, RidingInterpolation, PoseTest

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.09
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.07
Nodes (4): OxygenCandleItem, DirectionFinderBlock, SonarBlock, StormAltarBlock

### Community 63 - "JovianDensity"
Cohesion: 0.10
Nodes (9): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, GanymedeRule, IO_GROUND, IO_HEIGHT, IO_REGION (+1 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 71 - "list"
Cohesion: 0.05
Nodes (8): Jump, GasGiant, Saturn, SaturnRings, Titan, Uranus, UranusAir, UranusAirTest

### Community 72 - "ClientShips"
Cohesion: 0.08
Nodes (7): ClientShips, Entry, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerAccessor, ServerGamePacketListenerImplMixin, SteppedInterpolationDataAccessor

### Community 73 - "SpaceSuitItem.java"
Cohesion: 0.08
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin

### Community 74 - "CallistoBase.java"
Cohesion: 0.07
Nodes (18): OilField, BatteryBlock, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, IceMine (+10 more)

### Community 75 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.04
Nodes (7): AshClump, Ember, Hopper, Leaper, Roller, Shard, LowGravity

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.11
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.04
Nodes (11): Wraith, net.minecraft.world.entity.ai.goal.MeleeAttackGoal, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal (+3 more)

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (8): SuitPanel, TankScreen, Tab, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.05
Nodes (6): FrostTick, DungeonMob, Guardian, Shade, Weaver, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.07
Nodes (3): MothTests, SpaceRSNeoForge, SpaceRSNeoForgeClient

### Community 86 - "SpaceRS.java"
Cohesion: 0.03
Nodes (35): SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE (+27 more)

### Community 87 - "Kind"
Cohesion: 0.15
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - ".speed"
Cohesion: 0.17
Nodes (3): Leap, LeapTest, LowGravityTest

### Community 96 - "GantryStartPayload"
Cohesion: 0.17
Nodes (4): Hooks.Payloads, Hooks, Payloads, GantryStartPayload

### Community 98 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (9): Piece, Site, BASE, OUTPOST, IceStation, Piece, Piece, SulfurMine (+1 more)

### Community 99 - "Weightless"
Cohesion: 0.14
Nodes (3): Push, Weightless, PushTest

### Community 101 - "CableBlock"
Cohesion: 0.08
Nodes (4): BatteryBlockEntity, CableBlock, Face, Net

### Community 102 - "LanternJelly"
Cohesion: 0.06
Nodes (6): EuropaMob, LanternJelly, RiftEel, Swimmer, LookControl, Europa

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "VenusVolcanoes"
Cohesion: 0.20
Nodes (3): Quake, Vent, VenusVolcanoes

### Community 108 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 110 - "Ship"
Cohesion: 0.08
Nodes (9): JupiterHazards, Reentry, RingHazards, Rivets, Seat, Ship, Ride, Move (+1 more)

### Community 113 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (10): Approach, Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull (+2 more)

### Community 115 - "Multiblock"
Cohesion: 0.10
Nodes (3): GeothermalBlockEntity, Multiblock, HeatShieldBlockEntity

### Community 116 - "FabricPlatform.java"
Cohesion: 0.06
Nodes (4): FabricPlatform, NeoPlatform, Platform, Holder

### Community 121 - "SystemRenderer"
Cohesion: 0.16
Nodes (3): SystemRenderer, Body, SkyRendererMixin

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 128 - "EmberStar"
Cohesion: 0.06
Nodes (3): EchoHunter, CinderHoop, EmberStar

### Community 130 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (6): Piece, HuygensProbe, Piece, Piece, Piece, Piece

### Community 133 - "PlumeColony"
Cohesion: 0.05
Nodes (3): PlumeColony, VentCrab, Slinger

### Community 134 - "CraterLeaper"
Cohesion: 0.07
Nodes (5): CallistoMob, CraterLeaper, KnobLurker, Folded, GoHome

### Community 137 - "Flier"
Cohesion: 0.17
Nodes (3): WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "Shipyard.java"
Cohesion: 0.04
Nodes (22): AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, EntityMixin (+14 more)

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 149 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "RigBlockEntity"
Cohesion: 0.04
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, EngineBlock, FuelTankBlockEntity

### Community 153 - "MarsDensity"
Cohesion: 0.18
Nodes (5): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION

### Community 154 - "DriftRockRenderer.java"
Cohesion: 0.10
Nodes (5): DriftRockRenderer, State, GantryRenderer, Frame, JetpackLayer

### Community 156 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 157 - "Content.java"
Cohesion: 0.06
Nodes (3): VenusMob, NearTubeFilter, PolarFilter

### Community 162 - "SpaceRSClient.java"
Cohesion: 0.06
Nodes (5): GeothermalRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 163 - "TitanSkyFx"
Cohesion: 0.09
Nodes (4): TitanSkyFx, UranusSkyFx, TitanAir, TitanAirTest

### Community 166 - "PilotPayload"
Cohesion: 0.27
Nodes (3): AssistPayload, PilotPayload, SteerPayload

### Community 168 - "net.minecraft.world.item.Item"
Cohesion: 0.07
Nodes (5): Tank, OxygenTankItem, FluidStacksResourceHandler, BlueprintItem, FluidStacksResourceHandler

### Community 169 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 172 - "com.mojang.serialization.MapCodec"
Cohesion: 0.09
Nodes (11): Piece, AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature (+3 more)

### Community 173 - "ElectrolyzerMenu"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 175 - "ServerTests.java"
Cohesion: 0.06
Nodes (10): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, RingDensity, RINGS_BLOCK, RINGS_SOLID (+2 more)

### Community 180 - "TankSlots"
Cohesion: 0.06
Nodes (6): Air, Heat, JetpackItem, Container, TankSlots, Breath

### Community 181 - "JumpDriveBlockEntity"
Cohesion: 0.11
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 182 - "Burrower"
Cohesion: 0.06
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 188 - "MachinePayload"
Cohesion: 0.33
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 192 - "RingTerrain"
Cohesion: 0.15
Nodes (3): RingTerrain, Rock, RingTerrainTest

### Community 201 - "TankMenu.java"
Cohesion: 0.24
Nodes (3): TankMenu, Open, Slot

### Community 204 - "Content"
Cohesion: 0.04
Nodes (10): Content, CrudeOilBlock, PortBlock, NavComputerBlockEntity, CleopatraAltarBlock, KrakenAltarBlock, Methane, TopplerAltarBlock (+2 more)

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 236 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (11): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+3 more)

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1582 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **141 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `.middle`, `Core`, `.register`, `net.minecraft.world.phys.Vec3`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `Worm`, `net.minecraft.world.level.block.Block`, `Bolas`, `GantryBlockEntity`, `MagicIsland`, `Organist`, `MirrorBeetle`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `mth`, `net.minecraft.world.level.block.state.BlockState`, `VentKraken`, `DriftRock`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `Floater`, `CrustRaft`, `Hooks.java`, `SpaceRSJei.java`, `JupiterMob`, `ElectrolyzerBlockEntity`, `net.minecraft.world.level.Level`, `WinchCage`, `Rivetling`, `SparkTrain`, `ShepherdMoon`, `list`, `SpaceSuitItem.java`, `CallistoBase.java`, `net.minecraft.world.entity.LivingEntity`, `Lurker`, `TankScreen.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSNeoForge.java`, `RiftSpanner`, `FilingSwarm`, `SpaceRS.java`, `DuneSkiff`, `CableBlock`, `LanternJelly`, `Eater`, `Multiblock`, `FoldCrane`, `CanyonPiper`, `OxygenGeneratorBlockEntity`, `Toppler`, `EmberStar`, `Samara`, `PlumeColony`, `CraterLeaper`, `GeneratorBlockEntity.java`, `LightningEel`, `RigBlockEntity`, `DriftRockRenderer.java`, `Content.java`, `SeismicBlockEntity`, `SpaceRSClient.java`, `net.minecraft.world.item.Item`, `com.mojang.serialization.MapCodec`, `ElectrolyzerMenu`, `ServerTests.java`, `TankSlots`, `JumpDriveBlockEntity`, `Burrower`, `TankMenu.java`, `Hunter`, `Seat`, `AuroraWraith`, `IceSwarmer`, `DustWebBlock.java`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.216) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `CatcherLayout`, `Plan`, `Kind`, `SkeletonLayout`, `list`, `RefineryLayout`, `net.minecraft.nbt.CompoundTag`, `DiverLayout`, `UranusBuildsTest`, `TankerWreckLayout`, `.block`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09759759759759759 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `CallistoBase.java`, `EuropaStationLayout`, `EuropaStationLayoutTest`, `Piece`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._