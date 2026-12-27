# Graph Report - SpaceRS  (2026-12-27)

## Corpus Check
- 476 files · ~454,677 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 9391 nodes · 32940 edges · 319 communities (119 shown, 200 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 2005 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4242844b`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- FoldCrane
- DungeonMob
- JupiterArt
- .at
- Kind
- Tank
- Writer
- Kind
- Core
- HullSitter
- Content.java
- SeaSon
- Kind
- MirrorImage
- RiftSpanner
- .levelTick
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.core.BlockPos
- Kind
- net.minecraft.server.level.ServerPlayer
- IceStationLayout
- Organist
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- .SpaceRSNeoForge
- SpaceRSClient.java
- Burrower
- MarsTerrain
- CleopatraGuardian
- DeepEater
- Art
- Kind
- NeoPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- Lurker
- .smooth
- VenusTerrain
- ThroneHallLayout
- SeaTrident
- Submission
- Kind
- SpaceRSJei.java
- Plan
- Crew
- LightningEel
- GhostShip.java
- .at
- GeneratorBlockEntity.java
- net.minecraft.world.level.Level
- Hippocamp
- SkeletonLayout
- .middle
- FabricPlatform.java
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneAir
- CelestialBody
- LightKite
- Kind
- net.minecraft.sounds.SoundEvent
- net.minecraft.util.RandomSource
- net.minecraft.world.phys.AABB
- com.mojang.blaze3d.vertex.VertexConsumer
- TritonGeysers
- SuitPanel.java
- SpaceRSNeoForgeClient.java
- Ship
- Roller
- ShipRenderer.java
- CrustRaft
- NeoStores.java
- ServerTests.java
- EmberStar
- ElectrolyzerMenu
- Eater
- SaturnSkyFx
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- PumpjackBlockEntity
- UranusDensity
- TitanSkyFx
- ShepherdMoon
- .hash
- net.minecraft.world.level.material.Fluid
- IceBorer
- .register
- TippingSlab
- PhobosTerrain
- GantryScreen
- KnobLurker
- GasLeech
- RefineryLayout
- GanymedeTerrain
- Hurled
- Weightless
- RingTerrain
- GeothermalBlockEntity
- net.minecraft.world.phys.AABB
- HarbourLayoutTest
- Ray
- .of
- IoTerrain
- DuneSkiff
- .terrainSalts
- Vodyanoy
- Layer
- Toppler
- net.minecraft.core.BlockPos
- MarsDensity
- .fbm
- Content
- CinderHoop
- fabric/mixin/LivingEntityMixin.java
- Ilomba
- Worm
- Part
- HarbourLayout
- LookAtPlayerGoal
- Namazu
- DiverLayout
- Triton
- .at
- org.jspecify.annotations.Nullable
- RiftEel
- EuropaStationLayout
- UranusBuildsTest
- SulfurMineLayout
- .at
- net.minecraft.world.entity.Mob
- Fog
- .postProcess
- ShieldFx
- Act
- LowGravity
- Act
- .postProcess
- net.minecraft.core.Direction
- JetpackLayer.java
- Kind
- FluidSpec
- Nav
- PlumeColony
- CanyonPiper
- RingDensity
- .spacers$space
- DriftRock
- MercuryTerrain
- LanternJelly
- Slinger
- NeptuneBuildsTest
- WornFace.java
- CelestialBody.java
- .postProcess
- WinterCamp
- Payloads
- SeaGod
- Temperature
- Receivers
- SparkTrain
- OrganistArm
- net.minecraft.server.level.ServerPlayer
- .azimuth
- RefineryItems
- Samara
- .registerGoals
- .of
- .fans
- EchoHunter
- com.geckolib.renderer.GeoArmorRenderer
- MachinePayload
- Rivets
- Runner
- .height
- .postProcess
- ListeningPostLayoutTest
- SuitSlot
- DriftStationLayout
- org.joml.Vector3d
- Act
- .rings
- net.minecraft.resources.Identifier
- SphereMap
- VentCrab
- FilingSwarm
- Act
- CampPlaces
- .postProcess
- .want
- BodyPart
- WinchCage
- .amount
- DriftRockRenderer.java
- .submit
- NeptuneIce
- CampShip
- ShipHud
- .get
- SATURN
- VoyagerLayout
- Part
- .block
- EuropaStationLayoutTest
- NEPTUNE
- IoObservatoryLayoutTest
- .axis
- GhostShipLayout
- .bump
- Ground
- .height
- net.minecraft.world.entity.EntitySpawnReason
- Act
- Seat
- AuroraWraith
- State
- DriftRock
- Ball
- IoMob
- .state
- Light
- IceRule
- Rule

## God Nodes (most connected - your core abstractions)
1. `Content` - 435 edges
2. `JupiterArt` - 157 edges
3. `Ship` - 138 edges
4. `Kind` - 130 edges
5. `Kind` - 103 edges
6. `SpaceRS` - 102 edges
7. `Kind` - 102 edges
8. `Kind` - 101 edges
9. `Kind` - 99 edges
10. `SeaGod` - 98 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --implements--> `Platform`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/platform/Platform.java
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java

## Import Cycles
- None detected.

## Communities (319 total, 200 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 5 - "DungeonMob"
Cohesion: 0.04
Nodes (10): DungeonMob, Guardian, Mite, Shade, Wraith, Crawler, Drifter, MeleeAttackGoal (+2 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (99): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+91 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): Piece, IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS (+43 more)

### Community 12 - "Tank"
Cohesion: 0.13
Nodes (3): JetpackTank, Tank, Held

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): Piece, ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS (+50 more)

### Community 16 - "HullSitter"
Cohesion: 0.06
Nodes (4): Akupara, HullSitter, FrontRider, Rivetling

### Community 17 - "Content.java"
Cohesion: 0.09
Nodes (3): SeaSteed, Multipart, Ride

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (54): Piece, IceMineLayout, Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD (+46 more)

### Community 22 - ".levelTick"
Cohesion: 0.13
Nodes (3): IoVolcanoes, Lump, VenusVolcanoes

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (7): ApproachTest, JumpTest, RingMapTest, IoTerrainTest, LavaTubeLayoutTest, MarsCavesTest, UranusAirTest

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.core.BlockPos"
Cohesion: 0.02
Nodes (32): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+24 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (59): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+51 more)

### Community 31 - "Organist"
Cohesion: 0.05
Nodes (10): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+2 more)

### Community 32 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.02
Nodes (71): Air, TankMenu, Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload (+63 more)

### Community 33 - "Kind"
Cohesion: 0.03
Nodes (56): Piece, Site, BASE, OUTPOST, CallistoBaseLayout, Kind, ACCENT, AIR (+48 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (18): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+10 more)

### Community 35 - ".SpaceRSNeoForge"
Cohesion: 0.09
Nodes (4): SpaceRSFabric, StoreTests, SeismicBlockEntity, Space

### Community 36 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (3): SpaceRSFabricClient, SpaceRSClient.Renderers, FogRendererMixin

### Community 38 - "MarsTerrain"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.05
Nodes (4): CleopatraGuardian, Fissure, LightGoal, RestGoal

### Community 40 - "DeepEater"
Cohesion: 0.05
Nodes (5): DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Hunter, Sinkling

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (46): Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE, CHEST_CABIN (+38 more)

### Community 43 - "NeoPlatform.java"
Cohesion: 0.11
Nodes (3): NeoFluids, Methane, NeoPlatform

### Community 44 - "VentKraken"
Cohesion: 0.06
Nodes (3): VentKraken, Arm, Part

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 49 - ".smooth"
Cohesion: 0.18
Nodes (10): TritonTerrain, Column, Ground, CLEAR, DUSTED, ICE, LAVA, NITROGEN (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (4): VenusTerrain, Spot, Vent, VenusTerrainTest

### Community 54 - "Kind"
Cohesion: 0.03
Nodes (65): WinterCampLayout, Doing, SIT, SLEEP, STAND, WORK, Kind, AIR (+57 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 58 - "LightningEel"
Cohesion: 0.09
Nodes (4): Flier, Hull, IceSwarmer, LightningEel

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (18): ServerPlayerGameModeMixin, Stores, Holder, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO (+10 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - ".middle"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, SpokeFan

### Community 67 - "Siren"
Cohesion: 0.05
Nodes (3): Clinger, Shroud, Siren

### Community 69 - "NeptuneAir"
Cohesion: 0.10
Nodes (4): NeptuneSkyFx, NeptuneAir, Spot, NeptuneAirTest

### Community 72 - "Kind"
Cohesion: 0.09
Nodes (13): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+5 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (11): CallistoMob, CraterLeaper, MirrorBeetle, Wisp, Floater, Newt, Snail, Spitter (+3 more)

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (30): ChunkGeneratorMixin, OilField, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, DriftStation, Piece (+22 more)

### Community 75 - "net.minecraft.world.phys.AABB"
Cohesion: 0.06
Nodes (13): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SeaGodRenderer (+5 more)

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.07
Nodes (5): RingSky, LiquidCapture, SystemRenderer, Body, SkyRendererMixin

### Community 77 - "TritonGeysers"
Cohesion: 0.20
Nodes (4): TritonGeysers, Fan, Vent, TritonGeysersTest

### Community 78 - "SuitPanel.java"
Cohesion: 0.07
Nodes (7): ElectrolyzerScreen, SuitPanel, TankScreen, Tab, AbstractContainerScreenAccessor, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor

### Community 80 - "Ship"
Cohesion: 0.07
Nodes (8): AbstractInterpolationHandlerMixin, Pose, RidingInterpolation, Ship, ShipSync, Ride, Move, PoseTest

### Community 81 - "Roller"
Cohesion: 0.09
Nodes (3): Hopper, Leaper, Roller

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Frame, ShipRenderer, Draw, Mesh, Quad

### Community 85 - "ServerTests.java"
Cohesion: 0.04
Nodes (3): MothTests, Platform, Holder

### Community 87 - "ElectrolyzerMenu"
Cohesion: 0.09
Nodes (6): ElectrolyzerMenu, Slot, Slot, Slot, NavMenu, ContainerData

### Community 88 - "Eater"
Cohesion: 0.08
Nodes (3): Eater, FeedGoal, FrostEater

### Community 89 - "SaturnSkyFx"
Cohesion: 0.12
Nodes (3): SaturnSkyFx, SaturnAir, SaturnAirTest

### Community 91 - "JupiterAir"
Cohesion: 0.08
Nodes (9): JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 92 - "move"
Cohesion: 0.18
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.07
Nodes (7): FabricTests, ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 95 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 96 - "TitanSkyFx"
Cohesion: 0.11
Nodes (4): TitanSkyFx, Drop, UranusSkyFx, Gem

### Community 99 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.04
Nodes (12): FabricFluids, Heavy, Heavy, Heavy, SpaceRSFluid, Flowing, Source, OxygenGeneratorBlockEntity (+4 more)

### Community 100 - "IceBorer"
Cohesion: 0.08
Nodes (4): TritonSkyFx, Knot, Roar, IceBorer

### Community 105 - "KnobLurker"
Cohesion: 0.07
Nodes (4): FrostTick, KnobLurker, Folded, GoHome

### Community 106 - "GasLeech"
Cohesion: 0.11
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 108 - "GanymedeTerrain"
Cohesion: 0.11
Nodes (7): GanymedeMob, GanymedeTerrain, Band, Block, Column, Impacts, GanymedeTerrainTest

### Community 109 - "Hurled"
Cohesion: 0.11
Nodes (3): DefaultedEntityGeoModel<T>, DefaultedEntityGeoModel<T>, Steed

### Community 111 - "RingTerrain"
Cohesion: 0.09
Nodes (5): RingTerrain, Body, Moon, Rock, RingTerrainTest

### Community 112 - "GeothermalBlockEntity"
Cohesion: 0.07
Nodes (10): ElectrolyzerRenderer, GantryRenderer, GeothermalRenderer, SpaceRSClient, Fluids, GeoEntityRenderer<T, EntityRenderState>, Menus, Renderers (+2 more)

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.06
Nodes (10): Approach, Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull (+2 more)

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 120 - "Vodyanoy"
Cohesion: 0.15
Nodes (3): Cups, Vodyanoy, Tidies

### Community 121 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 123 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (18): LightningCollectorBlock, FusionReactorBlock, AcidVentBlock, BlackIceBlock, CampConsoleBlock, CatcherConsoleBlock, CoreSummonerBlock, CraneConsoleBlock (+10 more)

### Community 124 - "MarsDensity"
Cohesion: 0.13
Nodes (7): MarsCaves, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 125 - ".fbm"
Cohesion: 0.12
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "Content"
Cohesion: 0.03
Nodes (15): Content, OxygenCandleItem, OxygenTankItem, SpaceSuitItem, AshClump, Ember, Shard, CrudeOilBlock (+7 more)

### Community 128 - "fabric/mixin/LivingEntityMixin.java"
Cohesion: 0.13
Nodes (3): Hooks, Breath, CrudeOil

### Community 134 - "LookAtPlayerGoal"
Cohesion: 0.06
Nodes (5): Aim, Flee, WaterAvoidingRandomStrollGoal, LurkGoal, LookAtPlayerGoal

### Community 135 - "Namazu"
Cohesion: 0.08
Nodes (7): TritonMob, Namazu, Act, BURIED, CALM, THRASH, TWITCH

### Community 137 - "Triton"
Cohesion: 0.23
Nodes (3): Triton, Blow, Jet

### Community 138 - ".at"
Cohesion: 0.17
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.jspecify.annotations.Nullable"
Cohesion: 0.02
Nodes (39): HumanoidMobRendererMixin, LevelMixin, LivingEntityMixin, PlayerMixin, ProjectileUtilMixin, ServerLevelMixin, ServerPlayerMixin, ClientShips (+31 more)

### Community 140 - "RiftEel"
Cohesion: 0.11
Nodes (3): RiftEel, Swimmer, LookControl

### Community 146 - "Fog"
Cohesion: 0.13
Nodes (4): JupiterSkyFx, Fog, SpokeFx, VenusSkyFx

### Community 148 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 149 - "Act"
Cohesion: 0.13
Nodes (14): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+6 more)

### Community 150 - "LowGravity"
Cohesion: 0.09
Nodes (6): Leap, LowGravity, TitanAir, LeapTest, LowGravityTest, TitanAirTest

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 153 - "net.minecraft.core.Direction"
Cohesion: 0.03
Nodes (16): FabricStores, Cable, Move, Ports, NeoStores, Cable, Ports, RigBlockEntity (+8 more)

### Community 155 - "Kind"
Cohesion: 0.02
Nodes (157): AkuparaLayout, Kind, AIR, BLOSSOM, CLAY, DIRT, FARMLAND, FLOWER (+149 more)

### Community 160 - "RingDensity"
Cohesion: 0.15
Nodes (6): RingDensity, DRIFT_ICE_BLOCK, DRIFT_ICE_SOLID, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 163 - "DriftRock"
Cohesion: 0.12
Nodes (4): JupiterHazards, Reentry, RingHazards, UranusHazards

### Community 171 - "WinterCamp"
Cohesion: 0.04
Nodes (3): Piece, ThroneHall, WinterCamp

### Community 172 - "Payloads"
Cohesion: 0.16
Nodes (3): Hooks.Payloads, Slot, Payloads

### Community 175 - "Receivers"
Cohesion: 0.11
Nodes (5): EngineSound, GantryHologram, Holo, Receivers, SurveyScreen

### Community 177 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 180 - "RefineryItems"
Cohesion: 0.12
Nodes (4): Tank, JetpackTank, Droplets, DropletsTest

### Community 185 - ".of"
Cohesion: 0.07
Nodes (3): GasScoop, RingMap, GasGiant

### Community 193 - "MachinePayload"
Cohesion: 0.18
Nodes (3): MachineScreen, ModernGui, MachinePayload

### Community 198 - "Rivets"
Cohesion: 0.23
Nodes (3): UranusMob, Rivets, Seat

### Community 223 - "DriftStationLayout"
Cohesion: 0.13
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 224 - "org.joml.Vector3d"
Cohesion: 0.04
Nodes (9): Heat, Net, Europa, Neptune, Saturn, SaturnRings, Spokes, Uranus (+1 more)

### Community 226 - "Act"
Cohesion: 0.15
Nodes (12): Act, ANSWER, CALL, LISTEN, PLUNGE, PUFF, REST, RIDE (+4 more)

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.12
Nodes (5): SpaceRSClient.HudLayers, SpaceRSClient.Receivers, Extraction, HudLayers, NavComputerBlockEntity

### Community 232 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 237 - "FilingSwarm"
Cohesion: 0.12
Nodes (3): ItemEntityMixin, FilingSwarm, Methane

### Community 240 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 241 - "CampPlaces"
Cohesion: 0.33
Nodes (3): CampPlaces, Place, Voice

### Community 255 - "NeptuneIce"
Cohesion: 0.13
Nodes (5): NeptuneIce, Berg, NeptuneIceTest, ThroneHallLayoutTest, HydrophoneHears

### Community 258 - ".get"
Cohesion: 0.07
Nodes (7): GhostShip.Plan, GhostShip, Plan, Plan, RamTest, ShipyardData, Control

### Community 283 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 285 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.05
Nodes (8): Content.Spawns, Spawns, MarsMob, Weaver, MercuryMob, Strider, PhobosMob, VenusMob

### Community 286 - "Act"
Cohesion: 0.29
Nodes (7): Act, FROZEN, SIT, SLEEP, STAND, WAKE, WORK

### Community 289 - "State"
Cohesion: 0.33
Nodes (6): State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 295 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

## Knowledge Gaps
- **985 isolated node(s):** `FROZEN`, `WAKE`, `STAND`, `WORK`, `SIT` (+980 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 2055 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **200 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `FoldCrane`, `DungeonMob`, `Tank`, `Core`, `HullSitter`, `Content.java`, `SeaSon`, `MirrorImage`, `RiftSpanner`, `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerPlayer`, `Organist`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.client.multiplayer.ClientLevel`, `.SpaceRSNeoForge`, `SpaceRSClient.java`, `Burrower`, `CleopatraGuardian`, `DeepEater`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `Lurker`, `SeaTrident`, `SpaceRSJei.java`, `Crew`, `LightningEel`, `GhostShip.java`, `GeneratorBlockEntity.java`, `net.minecraft.world.level.Level`, `Hippocamp`, `.middle`, `FabricPlatform.java`, `Siren`, `LightKite`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `net.minecraft.world.phys.AABB`, `SuitPanel.java`, `Roller`, `CrustRaft`, `NeoStores.java`, `ServerTests.java`, `EmberStar`, `ElectrolyzerMenu`, `Eater`, `net.minecraft.world.level.material.Fluid`, `.get`, `PumpjackBlockEntity`, `ShepherdMoon`, `net.minecraft.world.level.material.Fluid`, `IceBorer`, `TippingSlab`, `KnobLurker`, `GasLeech`, `GeothermalBlockEntity`, `Ray`, `.of`, `DuneSkiff`, `Vodyanoy`, `Toppler`, `net.minecraft.core.BlockPos`, `CinderHoop`, `fabric/mixin/LivingEntityMixin.java`, `Ilomba`, `Worm`, `Namazu`, `org.jspecify.annotations.Nullable`, `RiftEel`, `net.minecraft.core.Direction`, `Kind`, `FluidSpec`, `PlumeColony`, `CanyonPiper`, `.attributes`, `LanternJelly`, `Slinger`, `SeaGod`, `SparkTrain`, `net.minecraft.server.level.ServerPlayer`, `RefineryItems`, `Samara`, `EchoHunter`, `Runner`, `org.joml.Vector3d`, `net.minecraft.resources.Identifier`, `VentCrab`, `FilingSwarm`, `WinchCage`, `DriftRockRenderer.java`, `net.minecraft.world.entity.EntitySpawnReason`, `Seat`, `AuroraWraith`, `DriftRock`?**
  _High betweenness centrality (0.181) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `FROZEN`, `WAKE`, `STAND` to the rest of the system?**
  _985 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Content.java`, `CatcherLayout`, `Plan`, `GhostShip.java`, `SkeletonLayout`, `Kind`, `.hash`, `RefineryLayout`, `DiverLayout`, `UranusBuildsTest`, `Kind`, `WinterCamp`, `org.joml.Vector3d`, `VoyagerLayout`, `.block`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.0931174089068826 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `Kind`, `GhostShip.java`, `net.minecraft.util.RandomSource`, `HarbourLayoutTest`, `HarbourLayout`, `Kind`, `WinterCamp`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._