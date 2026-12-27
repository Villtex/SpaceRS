# Graph Report - SpaceRS  (2026-12-27)

## Corpus Check
- 474 files · ~449,256 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 9297 nodes · 32594 edges · 298 communities (124 shown, 174 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1990 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `9ef3d894`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- FoldCrane
- Kind
- JupiterArt
- .at
- Kind
- Tank
- Writer
- Kind
- Core
- HullSitter
- Content.java
- Reg
- Kind
- MirrorImage
- RiftSpanner
- net.minecraft.server.level.ServerLevel
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.core.BlockPos
- Kind
- net.minecraft.server.level.ServerPlayer
- Kind
- SeaSteed
- Organist
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- .SpaceRSNeoForge
- Eater
- MarsTerrain
- CleopatraGuardian
- Floater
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
- org.spongepowered.asm.mixin.Mixin
- .at
- net.minecraft.world.level.material.Fluid
- Post
- Hippocamp
- SkeletonLayout
- .middle
- FabricPlatform.java
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneAir
- CelestialBody
- Kind
- JupiterBuild
- net.minecraft.sounds.SoundEvent
- net.minecraft.util.RandomSource
- net.minecraft.world.phys.AABB
- com.mojang.blaze3d.vertex.VertexConsumer
- TritonGeysers
- net.minecraft.resources.Identifier
- net.minecraft.client.renderer.rendertype.RenderType
- Ship
- Roller
- ShipRenderer.java
- CrustRaft
- NeoStores.java
- SpaceRSClient.java
- EmberStar
- ClientShips.java
- Eater
- SaturnSkyFx
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- RigBlockEntity
- UranusDensity
- TitanSkyFx
- Moth
- .hash
- SpaceRSFluid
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
- Jelly
- .of
- IoTerrain
- DuneSkiff
- EngineSound
- Vodyanoy
- Layer
- Toppler
- StationMachineBlockEntity
- .fbm
- Content
- net.minecraft.client.renderer.entity.state.EntityRenderState
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- Floater
- Ilomba
- net.minecraft.world.entity.EntityDimensions
- IceMineLayout
- HarbourLayout
- CraterLeaper
- Namazu
- DiverLayout
- Triton
- .at
- org.spongepowered.asm.mixin.injection.Inject
- RiftEel
- ListeningPostLayout
- UranusBuildsTest
- SulfurMineLayout
- .at
- .postProcess
- Fog
- SpaceRSClient
- Ember
- Act
- LowGravity
- Act
- .postProcess
- net.minecraft.world.level.Level
- JetpackLayer.java
- Kind
- FluidSpec
- Nav
- PlumeColony
- CanyonPiper
- CloudStationLayout
- Cable
- DriftRock
- MercuryTerrain
- LanternJelly
- Slinger
- JUPITER
- WornFace.java
- Shipyard.java
- SulfurMine
- Newt
- SeaGod
- Temperature
- SpaceRS.java
- SparkTrain
- OrganistArm
- net.minecraft.server.level.ServerPlayer
- .azimuth
- RefineryItems
- Samara
- AbstractInterpolationHandlerMixin.java
- Hand
- .toSystem
- .fans
- EchoHunter
- org.spongepowered.asm.mixin.Mixin
- .extractBackground
- JupiterSkyFx
- Arm
- .height
- ListeningPostLayoutTest
- .block
- DriftStationLayout
- org.joml.Vector3d
- net.minecraft.world.entity.Entity
- AbstractInterpolationHandlerMixin.java
- .rings
- net.minecraft.client.gui.GuiGraphicsExtractor
- .submit
- .toSphere
- .postProcess
- FilingSwarm
- Act
- Ports
- .postProcess
- PlayerListMixin.java
- WinchCage
- .amount
- DriftRockRenderer.java
- .submit
- NeptuneIce
- CampShip
- JumpCost
- .get
- SulfurMineLayoutTest
- SaturnAir
- VoyagerLayout
- SpokeFx
- .block
- NEPTUNE
- Shard
- OrganPipeBlock
- WinterCampLayoutTest
- .bump
- Act
- Layer
- .add
- Act
- Kind
- Piece
- Piece
- Picture

## God Nodes (most connected - your core abstractions)
1. `Content` - 432 edges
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
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java

## Import Cycles
- None detected.

## Communities (298 total, 174 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (99): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+91 more)

### Community 10 - ".at"
Cohesion: 0.10
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (52): Piece, IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS (+44 more)

### Community 12 - "Tank"
Cohesion: 0.11
Nodes (5): Move, Tank, Tank, Held, DropletsTest

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 16 - "HullSitter"
Cohesion: 0.06
Nodes (4): Akupara, HullSitter, FrontRider, Rivetling

### Community 17 - "Content.java"
Cohesion: 0.06
Nodes (6): Weaver, BodyPart, Ride, Entity, Entity, Entity

### Community 18 - "Reg"
Cohesion: 0.12
Nodes (4): Reg, Blocks, Components, Items

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "RiftSpanner"
Cohesion: 0.06
Nodes (5): GanymedeMob, Part, Parted, RiftSpanner, GanymedeTerrainTest

### Community 22 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.06
Nodes (9): IoMob, NeptuneMob, TritonMob, UranusMob, Rivets, Seat, IoVolcanoes, Lump (+1 more)

### Community 23 - "Kind"
Cohesion: 0.03
Nodes (60): EuropaStationLayout, Ball, CREW, DOME, LOCK, POD, WRECK, Kind (+52 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (20): Approach, Thrust, Ground, BRIGHT, CLIFF, DARK, FROST, RIFT (+12 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.core.BlockPos"
Cohesion: 0.02
Nodes (46): OxygenCandleItem, OxygenGeneratorBlock, CallistoMob, GeneratorBlock, OilSlickBlock, RigBlock, Stores, Holder (+38 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 32 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.02
Nodes (64): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+56 more)

### Community 33 - "Kind"
Cohesion: 0.03
Nodes (56): Piece, Site, BASE, OUTPOST, CallistoBaseLayout, Kind, ACCENT, AIR (+48 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (20): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+12 more)

### Community 35 - ".SpaceRSNeoForge"
Cohesion: 0.12
Nodes (4): SpaceRSFabric, MothTests, SpaceRSNeoForge, Registrar

### Community 37 - "Eater"
Cohesion: 0.06
Nodes (5): Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 38 - "MarsTerrain"
Cohesion: 0.09
Nodes (6): MarsCaves, Sampler, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - "Floater"
Cohesion: 0.03
Nodes (11): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter (+3 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 43 - "NeoPlatform.java"
Cohesion: 0.09
Nodes (4): NeoFluids, Methane, NeoPlatform, StoreTests

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "NeedleWalker"
Cohesion: 0.06
Nodes (3): NeedleWalker, Part, Part

### Community 48 - "Lurker"
Cohesion: 0.05
Nodes (9): NearestAttackableTargetGoal<>, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, VentGoal (+1 more)

### Community 49 - ".smooth"
Cohesion: 0.19
Nodes (10): TritonTerrain, Column, Ground, CLEAR, DUSTED, ICE, LAVA, NITROGEN (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (4): VenusTerrain, Spot, Vent, VenusTerrainTest

### Community 51 - "ThroneHallLayout"
Cohesion: 0.18
Nodes (3): ThroneHallLayout, ThroneHallLayoutTest, HydrophoneHears

### Community 52 - "SeaTrident"
Cohesion: 0.09
Nodes (7): SeaTrident, State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 53 - "Submission"
Cohesion: 0.16
Nodes (3): HarbourLightFx, Submission, UranusSkyFx

### Community 54 - "Kind"
Cohesion: 0.03
Nodes (65): WinterCampLayout, Doing, SIT, SLEEP, STAND, WORK, Kind, AIR (+57 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "Crew"
Cohesion: 0.06
Nodes (11): Crew, Act, FROZEN, SIT, SLEEP, STAND, WAKE, WORK (+3 more)

### Community 59 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (6): ProjectileUtilMixin, AbstractArrowMixin, ClientPacketListenerMixin, LivingEntityMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.14
Nodes (6): FabricFluids, Heavy, Heavy, Heavy, ItemEntityMixin, Methane

### Community 62 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - ".middle"
Cohesion: 0.04
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 67 - "Siren"
Cohesion: 0.07
Nodes (3): Clinger, Shroud, Siren

### Community 69 - "NeptuneAir"
Cohesion: 0.11
Nodes (4): NeptuneSkyFx, NeptuneAir, Spot, NeptuneAirTest

### Community 70 - "CelestialBody"
Cohesion: 0.06
Nodes (8): Extraction, SystemRenderer, Body, EnvironmentAttributeSystemMixin, SkyRendererMixin, CelestialBody, Look, SphereMap

### Community 71 - "Kind"
Cohesion: 0.06
Nodes (29): CampShipLayout, Kind, AIR, BAND, BARREL, BED_FOOT, BED_HEAD, CHEST (+21 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (12): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MarsMob, Crawler (+4 more)

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (37): OilField, Piece, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, DriftStation, Piece (+29 more)

### Community 75 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (8): BolasRenderer, IslandRenderer, KiteRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer, SpannerRenderer, TrainRenderer

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.10
Nodes (6): RingSky, ShieldFx, Draw, Shade, Surface, LiquidCapture

### Community 77 - "TritonGeysers"
Cohesion: 0.25
Nodes (4): TritonGeysers, Fan, Vent, TritonGeysersTest

### Community 78 - "net.minecraft.resources.Identifier"
Cohesion: 0.04
Nodes (15): ElectrolyzerScreen, SuitPanel, TankScreen, Tab, SuitSlot, TankMenu, Open, Slot (+7 more)

### Community 79 - "net.minecraft.client.renderer.rendertype.RenderType"
Cohesion: 0.14
Nodes (4): GantryHologram, Holo, TritonSkyFx, Knot

### Community 80 - "Ship"
Cohesion: 0.08
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 81 - "Roller"
Cohesion: 0.08
Nodes (4): Leap, Hopper, Leaper, Roller

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (5): Frame, ShipRenderer, Draw, Mesh, Quad

### Community 85 - "SpaceRSClient.java"
Cohesion: 0.02
Nodes (6): Hooks.Payloads, SpaceRSFabricClient, SpaceRSClient.Renderers, SpaceRSNeoForgeClient, Hooks, Payloads

### Community 87 - "ClientShips.java"
Cohesion: 0.14
Nodes (5): ClientShips, Entry, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 88 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 92 - "move"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.07
Nodes (7): FabricTests, ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 94 - "RigBlockEntity"
Cohesion: 0.07
Nodes (3): PumpjackBlockEntity, RigBlockEntity, ElectrolyzerBlockEntity

### Community 95 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 96 - "TitanSkyFx"
Cohesion: 0.20
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 97 - "Moth"
Cohesion: 0.10
Nodes (3): Moth, LightGoal, RestGoal

### Community 99 - "SpaceRSFluid"
Cohesion: 0.10
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 105 - "KnobLurker"
Cohesion: 0.14
Nodes (3): KnobLurker, Folded, GoHome

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 109 - "Hurled"
Cohesion: 0.09
Nodes (6): DefaultedEntityGeoModel<T>, SeaGodRenderer, Hurled, DefaultedEntityGeoModel<T>, Steed, Trident

### Community 110 - "Weightless"
Cohesion: 0.15
Nodes (3): Push, Weightless, PushTest

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "GeothermalBlockEntity"
Cohesion: 0.07
Nodes (5): ElectrolyzerRenderer, GantryRenderer, GeothermalRenderer, GeoBlockRenderer<T, BlockEntityRenderState>, GeothermalBlockEntity

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.04
Nodes (13): Autopilot, GasScoop, Jump, RigidBody, ShipPhysics, Body, Contact, Engine (+5 more)

### Community 115 - "Jelly"
Cohesion: 0.07
Nodes (3): VenusMob, Jelly, Ray

### Community 117 - "IoTerrain"
Cohesion: 0.10
Nodes (17): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+9 more)

### Community 120 - "Vodyanoy"
Cohesion: 0.14
Nodes (3): Cups, Vodyanoy, Tidies

### Community 121 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 123 - "StationMachineBlockEntity"
Cohesion: 0.09
Nodes (7): CampConsoleBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, IceFurnaceBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "Content"
Cohesion: 0.02
Nodes (17): Content, OxygenGeneratorBlockEntity, OxygenTankItem, SpaceSuitItem, CrudeOilBlock, GeneratorBlockEntity, EnergyStore, BatteryBlockEntity (+9 more)

### Community 127 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.10
Nodes (5): KrakenRenderer, LivelyRenderer, GeoEntityRenderer<T, EntityRenderState>, Renderers, LivelyRenderer<T>

### Community 128 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.08
Nodes (6): HumanoidMobRendererMixin, LivingEntityMixin, ClientLevelMixin, EntityMixin, InventoryMenuMixin, ParticleMixin

### Community 134 - "CraterLeaper"
Cohesion: 0.05
Nodes (5): CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (8): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, ItemMixin, LevelMixin, PlayerChunkSenderMixin, PlayerMixin, ServerPlayerGameModeMixin

### Community 140 - "RiftEel"
Cohesion: 0.10
Nodes (4): EuropaMob, RiftEel, Swimmer, LookControl

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 146 - "Fog"
Cohesion: 0.22
Nodes (3): Fog, VenusSkyFx, FogRendererMixin

### Community 147 - "SpaceRSClient"
Cohesion: 0.20
Nodes (3): SpaceRSClient, Fluids, Menus

### Community 149 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 153 - "net.minecraft.world.level.Level"
Cohesion: 0.02
Nodes (13): FabricStores, Ports, Spawns, BaseFireBlockMixin, PhobosMob, NeoStores, CableBlock, Face (+5 more)

### Community 155 - "Kind"
Cohesion: 0.04
Nodes (66): AkuparaLayout, Kind, AIR, BLOSSOM, CLAY, DIRT, FARMLAND, FLOWER (+58 more)

### Community 161 - "Cable"
Cohesion: 0.16
Nodes (3): Cable, Ports, Taker

### Community 163 - "DriftRock"
Cohesion: 0.08
Nodes (5): JupiterHazards, Reentry, RingHazards, UranusHazards, DriftRock

### Community 164 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 169 - "Shipyard.java"
Cohesion: 0.10
Nodes (3): ChunkGeneratorMixin, NoiseBasedChunkGeneratorMixin, Shipyard

### Community 175 - "SpaceRS.java"
Cohesion: 0.05
Nodes (21): MachineScreen, Receivers, SurveyScreen, MercuryMob, SurveyPayload, MachinePayload, Bar, AssistPayload (+13 more)

### Community 177 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 178 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.04
Nodes (5): StormLeviathan, SeismicBlockEntity, Platform, Holder, Control

### Community 179 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 180 - "RefineryItems"
Cohesion: 0.08
Nodes (3): JetpackTank, RefineryItems, Droplets

### Community 192 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.09
Nodes (10): PlayerMixin, ServerPlayerMixin, GeoRenderProvider, DefaultedGeoModel<>, BlockItemMixin, ContainerOpenersCounterMixin, GeoArmorRendererMixin, ServerLevelMixin (+2 more)

### Community 224 - "org.joml.Vector3d"
Cohesion: 0.05
Nodes (14): Air, Heat, Net, Space, SpaceRS, Europa, GasGiant, Jupiter (+6 more)

### Community 225 - "net.minecraft.world.entity.Entity"
Cohesion: 0.08
Nodes (6): LevelMixin, ServerLevelMixin, PartLevel, SpaceRSClient.Receivers, BodyPart, Multipart

### Community 229 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.12
Nodes (3): SpaceRSClient.HudLayers, ShipHud, HudLayers

### Community 240 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 248 - "WinchCage"
Cohesion: 0.08
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 249 - ".amount"
Cohesion: 0.06
Nodes (3): Cable, Energy, Energy

### Community 255 - "NeptuneIce"
Cohesion: 0.15
Nodes (3): NeptuneIce, Berg, NeptuneIceTest

### Community 258 - ".get"
Cohesion: 0.07
Nodes (6): AkuparaGarden, GhostShip.Plan, GhostShip, Plan, Plan, RamTest

### Community 273 - "SaturnAir"
Cohesion: 0.10
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 283 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 284 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 286 - "Act"
Cohesion: 0.40
Nodes (5): Act, BURIED, CALM, THRASH, TWITCH

### Community 287 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 295 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **974 isolated node(s):** `BURIED`, `TWITCH`, `CALM`, `THRASH`, `NONE` (+969 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 2029 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **174 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `FoldCrane`, `Core`, `HullSitter`, `Content.java`, `Reg`, `MirrorImage`, `RiftSpanner`, `net.minecraft.core.BlockPos`, `net.minecraft.server.level.ServerPlayer`, `SeaSteed`, `Organist`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.client.multiplayer.ClientLevel`, `.SpaceRSNeoForge`, `FabricTests.java`, `Eater`, `CleopatraGuardian`, `Floater`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `Lurker`, `SeaTrident`, `SpaceRSJei.java`, `Crew`, `net.minecraft.world.level.material.Fluid`, `Hippocamp`, `.middle`, `FabricPlatform.java`, `Siren`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `net.minecraft.world.phys.AABB`, `net.minecraft.resources.Identifier`, `Roller`, `CrustRaft`, `NeoStores.java`, `SpaceRSClient.java`, `EmberStar`, `Eater`, `net.minecraft.world.level.material.Fluid`, `.get`, `RigBlockEntity`, `Moth`, `IceBorer`, `TippingSlab`, `KnobLurker`, `GasLeech`, `Hurled`, `GeothermalBlockEntity`, `Jelly`, `.of`, `IoTerrain`, `DuneSkiff`, `Vodyanoy`, `Toppler`, `StationMachineBlockEntity`, `Floater`, `Ilomba`, `net.minecraft.world.entity.EntityDimensions`, `CraterLeaper`, `Namazu`, `RiftEel`, `SpaceRSClient`, `Ember`, `net.minecraft.world.level.Level`, `Kind`, `FluidSpec`, `PlumeColony`, `CanyonPiper`, `.attributes`, `DriftRock`, `LanternJelly`, `Slinger`, `Newt`, `SeaGod`, `SpaceRS.java`, `SparkTrain`, `net.minecraft.server.level.ServerPlayer`, `RefineryItems`, `Samara`, `Hand`, `EchoHunter`, `org.joml.Vector3d`, `FilingSwarm`, `WinchCage`, `DriftRockRenderer.java`, `Shard`, `OrganPipeBlock`?**
  _High betweenness centrality (0.142) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `BURIED`, `TWITCH`, `CALM` to the rest of the system?**
  _974 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `Content.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `.hash`, `RefineryLayout`, `DiverLayout`, `UranusBuildsTest`, `.postProcess`, `Kind`, `.fixedChunk`, `VoyagerLayout`, `.block`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.12043010752688173 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.util.RandomSource`, `HarbourLayoutTest`, `HarbourLayout`, `Kind`, `Piece`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._