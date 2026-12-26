# Graph Report - SpaceRS  (2026-12-26)

## Corpus Check
- 449 files · ~419,493 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8694 nodes · 30318 edges · 262 communities (117 shown, 145 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1851 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `04d1f463`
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
- SpaceRSFabricClient.java
- Writer
- Kind
- Core
- HullSitter
- net.minecraft.world.entity.Entity
- Reg
- Kind
- MirrorImage
- RiftSpanner
- net.minecraft.server.level.ServerPlayer
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.core.BlockPos
- Kind
- GantryBlockEntity
- Kind
- de.spacers.platform.BodyPart
- Organist
- org.spongepowered.asm.mixin.Mixin
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- org.jspecify.annotations.Nullable
- LanternJelly
- Burrower
- .smooth
- CleopatraGuardian
- .attributes
- Art
- Kind
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- DungeonMob
- .amount
- VenusTerrain
- Kind
- org.spongepowered.asm.mixin.Shadow
- JupiterMob
- Payloads
- SpaceRSJei.java
- Plan
- Kind
- Piece
- Piece
- .at
- FabricFluids.java
- Post
- Ship
- SkeletonLayout
- WinchCage
- NavScreen.java
- Hippocamp
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneSkyFx
- GasGiant
- .SpaceRSNeoForge
- Kind
- net.minecraft.sounds.SoundEvent
- net.minecraft.util.RandomSource
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- Seat
- SuitPanel.java
- FabricStores
- Pose
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- Eater
- Tank
- SpaceRSNeoForge.java
- com.mojang.serialization.MapCodec
- CallistoBaseLayout
- HarbourLayout
- SaturnSkyFx
- net.minecraft.world.level.material.Fluid
- JupiterAir
- DustStormFx
- .get
- RefineryBlockEntity
- UranusDensity
- DuneSkiff
- Moth
- TankerWreckLayout
- FluidSpec
- Samara
- .register
- TippingSlab
- PhobosTerrain
- GantryScreen
- GeothermalBlockEntity
- net.minecraft.server.level.ServerLevel
- .crosses
- GanymedeTerrain
- Hurled
- Weightless
- RingTerrain
- RigBlockEntity
- ShipPhysics
- ElectrolyzerBlockEntity
- Jelly
- .of
- IoTerrain
- CanyonPiper
- MarsDensity
- .spacers$space
- net.minecraft.world.entity.LivingEntity
- StationMachineBlockEntity
- .fbm
- GeneratorBlockEntity.java
- net.minecraft.world.phys.AABB
- ClientShips
- Act
- EuropaStationLayout
- EmberStar
- IceMineLayout
- org.spongepowered.asm.mixin.gen.Accessor
- CraterLeaper
- ShieldFx
- DiverLayout
- CloudStationLayout
- .at
- Shipyard.java
- RiftEel
- Worm
- UranusBuildsTest
- ServerPlayerMixin.java
- .at
- NeoFluids.java
- Fog
- net.minecraft.resources.Identifier
- Shard
- LivingEntityMixin
- LowGravity
- Act
- Piece
- net.minecraft.core.Direction
- JetpackLayer.java
- Arm
- .height
- JupiterBuild
- PlumeColony
- TitanAir
- NoiseBasedChunkGeneratorMixin.java
- Ball
- SpaceRSClient.java
- DriftRock
- MercuryTerrain
- SeaSteed
- .block
- BodyPart
- Piece
- .want
- .postProcess
- IrisMixin.java
- SeaGod
- Temperature
- SpaceRS.java
- SparkTrain
- OrganistArm
- HarbourLayoutTest
- Layer
- Tank
- TankScreen
- net.minecraft.world.phys.Vec3
- CallistoBaseLayoutTest
- .height
- .height
- ApproachTest
- SuitSlot
- ModernGui
- .axis
- .bump
- CraneConsoleBlock
- IceFurnaceBlock
- Content
- RingTerrainTest
- DriftStationLayout
- CatcherConsoleBlock
- DivingBell
- EuropaStationLayoutTest
- ShipHud
- FilingSwarm
- Hand
- VentGoal
- CrustRaft
- EnergyStore
- .azimuth
- NeptuneIce
- Act
- .LivelyRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 408 edges
2. `JupiterArt` - 154 edges
3. `Ship` - 132 edges
4. `Kind` - 125 edges
5. `SeaGod` - 98 edges
6. `Kind` - 98 edges
7. `Kind` - 97 edges
8. `Kind` - 94 edges
9. `SpaceRS` - 93 edges
10. `Kind` - 91 edges

## Surprising Connections (you probably didn't know these)
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java

## Import Cycles
- None detected.

## Communities (262 total, 145 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - ".middle"
Cohesion: 0.04
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.04
Nodes (43): Piece, SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK (+35 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (100): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+92 more)

### Community 10 - ".at"
Cohesion: 0.06
Nodes (21): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler, EuropaTerrain, Bed (+13 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (52): Piece, IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS (+44 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 16 - "HullSitter"
Cohesion: 0.09
Nodes (3): HullSitter, FrontRider, Rivetling

### Community 17 - "net.minecraft.world.entity.Entity"
Cohesion: 0.08
Nodes (5): Multipart, Ride, Entity, JumpDriveBlockEntity, Entity

### Community 18 - "Reg"
Cohesion: 0.09
Nodes (6): BlockItemMixin, Reg, Registrar, Blocks, Components, Items

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (22): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, Kind, AIR (+14 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.core.BlockPos"
Cohesion: 0.02
Nodes (47): OxygenGeneratorBlock, CallistoMob, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlockEntity, CasingBlock, ElectrolyzerBlock (+39 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 32 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (7): ItemEntityMixin, ProjectileUtilMixin, AbstractArrowMixin, ClientPacketListenerMixin, LivingEntityMixin, ProjectileUtilMixin, Methane

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (19): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+11 more)

### Community 35 - "org.jspecify.annotations.Nullable"
Cohesion: 0.04
Nodes (13): SystemRenderer, Body, SkyRendererMixin, Approach, Autopilot, CelestialBody, Look, RingMap (+5 more)

### Community 37 - "Burrower"
Cohesion: 0.05
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - ".attributes"
Cohesion: 0.02
Nodes (6): DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Floater, Hunter, Sinkling

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.05
Nodes (5): FabricPlatform, TankSlots, NeoPlatform, Platform, Holder

### Community 44 - "VentKraken"
Cohesion: 0.04
Nodes (16): VentKraken, Act, GRAB, HOLD, LIE, LIFT, LURE, OFF (+8 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "DungeonMob"
Cohesion: 0.03
Nodes (16): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MarsMob, Crawler (+8 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "Kind"
Cohesion: 0.09
Nodes (13): SeaRings, ThroneHallLayout, Kind, AIR, DEEP, HEAVY, ICE, LIGHT (+5 more)

### Community 52 - "org.spongepowered.asm.mixin.Shadow"
Cohesion: 0.13
Nodes (4): AbstractInterpolationHandlerMixin, EntityMixin, ParticleMixin, RidingInterpolation

### Community 53 - "JupiterMob"
Cohesion: 0.08
Nodes (5): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>, LightningEel

### Community 54 - "Payloads"
Cohesion: 0.17
Nodes (3): Hooks.Payloads, Slot, Payloads

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.11
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 58 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 60 - ".at"
Cohesion: 0.38
Nodes (3): CallistoTerrain, Crater, Point

### Community 61 - "FabricFluids.java"
Cohesion: 0.14
Nodes (5): FabricFluids, Heavy, Heavy, Heavy, CrudeOil

### Community 62 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 63 - "Ship"
Cohesion: 0.05
Nodes (13): GhostShip, Light, Jump, JupiterHazards, RamTest, Reentry, RingHazards, Rivets (+5 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 66 - "NavScreen.java"
Cohesion: 0.05
Nodes (8): ElectrolyzerScreen, ElectrolyzerMenu, Slot, Slot, Slot, Nav, NavMenu, ContainerData

### Community 67 - "Hippocamp"
Cohesion: 0.04
Nodes (4): Clinger, Hippocamp, Shroud, Siren

### Community 69 - "NeptuneSkyFx"
Cohesion: 0.08
Nodes (4): NeptuneSkyFx, Submission, NEPTUNE, Spot

### Community 70 - "GasGiant"
Cohesion: 0.09
Nodes (4): ChunkMapMixin, GasScoop, ShipSync, GasGiant

### Community 71 - ".SpaceRSNeoForge"
Cohesion: 0.09
Nodes (3): SpaceRSFabric, Content.Spawns, MothTests

### Community 72 - "Kind"
Cohesion: 0.11
Nodes (12): CassiniLayout, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (5): AuroraWraith, Flier, IceSwarmer, Brood, Runner

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (36): ChunkGeneratorMixin, OilField, Piece, BatteryBlock, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation (+28 more)

### Community 75 - "Roller"
Cohesion: 0.11
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.09
Nodes (4): HarbourLightFx, RingSky, LiquidCapture, Payload

### Community 78 - "SuitPanel.java"
Cohesion: 0.15
Nodes (3): SuitPanel, Tab, AbstractContainerScreenAccessor

### Community 79 - "FabricStores"
Cohesion: 0.12
Nodes (5): FabricStores, Cable, Energy, Move, Ports

### Community 80 - "Pose"
Cohesion: 0.09
Nodes (5): MultiPlayerGameModeMixin, Pose, Ride, Move, PoseTest

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.06
Nodes (5): Spawns, Newt, Weaver, PhobosMob, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (7): DriftRockRenderer, State, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 84 - "Tank"
Cohesion: 0.10
Nodes (3): JetpackTank, Tank, RefineryItems

### Community 86 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (48): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+40 more)

### Community 89 - "SaturnSkyFx"
Cohesion: 0.07
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

### Community 91 - "JupiterAir"
Cohesion: 0.06
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.11
Nodes (6): DustStormFx, Devil, Howl, EngineSound, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.08
Nodes (6): FabricTests, ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 95 - "UranusDensity"
Cohesion: 0.11
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 97 - "Moth"
Cohesion: 0.10
Nodes (3): Moth, LightGoal, RestGoal

### Community 99 - "FluidSpec"
Cohesion: 0.08
Nodes (4): SpaceRSFluid, Flowing, Source, FluidSpec

### Community 102 - "TippingSlab"
Cohesion: 0.04
Nodes (5): GanymedeMob, LightKite, Part, Parted, TippingSlab

### Community 106 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.07
Nodes (7): Hull, NeptuneMob, UranusMob, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 108 - "GanymedeTerrain"
Cohesion: 0.10
Nodes (14): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+6 more)

### Community 109 - "Hurled"
Cohesion: 0.11
Nodes (5): SeaGodRenderer, Hurled, DefaultedEntityGeoModel<T>, Steed, Trident

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "RigBlockEntity"
Cohesion: 0.06
Nodes (3): PumpjackBlockEntity, RigBlockEntity, SeismicBlockEntity

### Community 113 - "ShipPhysics"
Cohesion: 0.09
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 115 - "Jelly"
Cohesion: 0.04
Nodes (4): Jelly, Ray, WaterAvoidingRandomFlyingGoal, Slinger

### Community 117 - "IoTerrain"
Cohesion: 0.07
Nodes (18): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+10 more)

### Community 120 - "MarsDensity"
Cohesion: 0.12
Nodes (8): MarsCaves, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler, MarsCavesTest

### Community 121 - ".spacers$space"
Cohesion: 0.10
Nodes (3): Heat, EnvironmentAttributeSystemMixin, UranusAirTest

### Community 123 - "StationMachineBlockEntity"
Cohesion: 0.19
Nodes (3): HarbourConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 125 - ".fbm"
Cohesion: 0.09
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "net.minecraft.world.phys.AABB"
Cohesion: 0.06
Nodes (11): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+3 more)

### Community 128 - "ClientShips"
Cohesion: 0.16
Nodes (4): ClientShips, Entry, ClientLevelMixin, MinecraftMixin

### Community 129 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 132 - "IceMineLayout"
Cohesion: 0.15
Nodes (5): IceMineLayout, Picture, BENT, FLOWER, NET

### Community 133 - "org.spongepowered.asm.mixin.gen.Accessor"
Cohesion: 0.18
Nodes (3): ServerGamePacketListenerAccessor, ServerGamePacketListenerImplMixin, SteppedInterpolationDataAccessor

### Community 134 - "CraterLeaper"
Cohesion: 0.04
Nodes (8): CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 135 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "Shipyard.java"
Cohesion: 0.06
Nodes (12): BaseFireBlockMixin, ClientChunkCacheMixin, ContainerOpenersCounterMixin, ItemMixin, LevelExtractorMixin, LevelMixin, PlayerChunkSenderMixin, PlayerListMixin (+4 more)

### Community 140 - "RiftEel"
Cohesion: 0.07
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl

### Community 143 - "ServerPlayerMixin.java"
Cohesion: 0.19
Nodes (4): PlayerMixin, ServerPlayerMixin, SoundEngineMixin, BodyPart

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - "NeoFluids.java"
Cohesion: 0.21
Nodes (3): NeoFluids, Methane, StoreTests

### Community 146 - "Fog"
Cohesion: 0.10
Nodes (6): Fog, SpokeFx, TitanSkyFx, UranusSkyFx, VenusSkyFx, FogRendererMixin

### Community 147 - "net.minecraft.resources.Identifier"
Cohesion: 0.05
Nodes (13): SpaceRSClient.HudLayers, SpaceRSClient.Receivers, GantryHologram, Holo, MachineScreen, SpaceRSClient, Extraction, Fluids (+5 more)

### Community 148 - "Shard"
Cohesion: 0.09
Nodes (3): AshClump, Ember, Shard

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 153 - "net.minecraft.core.Direction"
Cohesion: 0.06
Nodes (7): NeoStores, Stores, Holder, CableBlock, Face, Taker, OrganPipeBlock

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 162 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (8): SpaceRSClient.Renderers, ElectrolyzerRenderer, GantryRenderer, GeoEntityRenderer<T, EntityRenderState>, Menus, Renderers, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 167 - "BodyPart"
Cohesion: 0.13
Nodes (4): LevelMixin, ServerLevelMixin, PartLevel, BodyPart

### Community 173 - "SeaGod"
Cohesion: 0.04
Nodes (8): SeaGod, SeaTrident, State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 175 - "SpaceRS.java"
Cohesion: 0.03
Nodes (27): Air, SurveyPayload, Hooks, Net, MachinePayload, Bar, AssistPayload, EnginePayload (+19 more)

### Community 177 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.10
Nodes (5): Tank, JetpackTank, Droplets, Held, DropletsTest

### Community 192 - "SuitSlot"
Cohesion: 0.10
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 204 - "Content"
Cohesion: 0.03
Nodes (11): Content, OxygenCandleItem, OxygenGeneratorBlockEntity, OxygenTankItem, SpaceSuitItem, TankMenu, Open, CrudeOilBlock (+3 more)

### Community 223 - "DriftStationLayout"
Cohesion: 0.13
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 229 - "ShipHud"
Cohesion: 0.14
Nodes (3): ShipHud, JumpCost, PilotPayload

### Community 249 - "EnergyStore"
Cohesion: 0.16
Nodes (3): Ports, EnergyStore, Ports

### Community 250 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 276 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

## Knowledge Gaps
- **848 isolated node(s):** `SLEEP`, `WAKE`, `REST`, `AIM`, `THROW` (+843 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1835 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **145 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `.middle`, `Core`, `HullSitter`, `net.minecraft.world.entity.Entity`, `Reg`, `MirrorImage`, `RiftSpanner`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Organist`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.client.multiplayer.ClientLevel`, `LanternJelly`, `Burrower`, `CleopatraGuardian`, `.attributes`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `JupiterMob`, `SpaceRSJei.java`, `FabricFluids.java`, `WinchCage`, `NavScreen.java`, `Hippocamp`, `.SpaceRSNeoForge`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `Roller`, `Seat`, `SuitPanel.java`, `net.minecraft.world.entity.EntityType`, `ShipRenderer.java`, `Eater`, `Tank`, `SpaceRSNeoForge.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.level.material.Fluid`, `.get`, `RefineryBlockEntity`, `DuneSkiff`, `Moth`, `FluidSpec`, `Samara`, `TippingSlab`, `GeothermalBlockEntity`, `RigBlockEntity`, `ElectrolyzerBlockEntity`, `Jelly`, `.of`, `CanyonPiper`, `net.minecraft.world.entity.LivingEntity`, `StationMachineBlockEntity`, `GeneratorBlockEntity.java`, `net.minecraft.world.phys.AABB`, `EmberStar`, `CraterLeaper`, `Shipyard.java`, `RiftEel`, `Worm`, `net.minecraft.resources.Identifier`, `Shard`, `net.minecraft.core.Direction`, `PlumeColony`, `SpaceRSClient.java`, `DriftRock`, `SeaSteed`, `SeaGod`, `SpaceRS.java`, `SparkTrain`, `Tank`, `net.minecraft.world.phys.Vec3`, `SuitSlot`, `CraneConsoleBlock`, `IceFurnaceBlock`, `CatcherConsoleBlock`, `DivingBell`, `FilingSwarm`, `Hand`, `CrustRaft`?**
  _High betweenness centrality (0.181) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `SLEEP`, `WAKE`, `REST` to the rest of the system?**
  _848 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Kind`, `Kind`, `net.minecraft.util.RandomSource`, `.crosses`, `SpaceRS.java`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09759759759759759 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `RingTerrain.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `Kind`, `TankerWreckLayout`, `.crosses`, `.fixedChunk`, `DiverLayout`, `UranusBuildsTest`, `.postProcess`, `SpaceRS.java`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._