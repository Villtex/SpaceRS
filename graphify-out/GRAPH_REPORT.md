# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 395 files · ~372,208 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7634 nodes · 25885 edges · 267 communities (108 shown, 159 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 1203 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `99108a36`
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
- ShipyardData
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
- net.minecraft.world.level.block.state.BlockState
- DeepEater
- GantryBlockEntity
- Kind
- MagicIsland
- Organist
- LightGoal
- Kind
- .register
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- mth
- Art
- ElectrolyzerBlockEntity
- net.minecraft.server.level.ServerPlayer
- VentKraken
- CatcherLayout
- DriftRockRenderer.java
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- Hunter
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
- Aim
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- NavScreen.java
- .register
- net.minecraft.world.phys.Vec3
- ClientShips
- ShipHud
- net.minecraft.world.level.levelgen.structure.StructureType
- net.minecraft.world.entity.LivingEntity
- com.mojang.blaze3d.vertex.VertexConsumer
- .registerGoals
- SuitPanel.java
- EuropaStationLayout
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- SpaceRS.java
- FabricStores.java
- HarbourLayout
- GeothermalBlockEntity
- JupiterAir
- DustStormFx
- ServerTests
- .speed
- Ship
- .wind
- CallistoBaseLayout
- net.minecraft.core.Direction
- Weightless
- net.minecraft.world.level.Level
- CableBlock
- LanternJelly
- PhobosTerrain
- GantryScreen
- Eater
- Piece
- RefineryLayout
- GanymedeTerrain
- TankScreen.java
- .rivetlings
- Body
- Part
- org.joml.Vector3d
- ElectrolyzerScreen
- Multiblock
- FabricPlatform.java
- FoldCrane
- CanyonPiper
- RefineryItems
- LookAtPlayerGoal
- org.joml.Vector3d
- net.minecraft.server.level.ServerLevel
- UranusDensity
- CelestialBody
- .fbm
- GanymedeMob
- OrbitTest
- EmberStar
- GanymedeMob
- net.minecraft.nbt.CompoundTag
- Samara
- IceMineLayout
- Flier
- CraterLeaper
- GeneratorBlockEntity.java
- DiverLayout
- Flier
- .at
- Shipyard.java
- EuropaStationLayoutTest
- IceStation
- UranusBuildsTest
- Lurker
- .at
- .azimuth
- VenusSkyFx
- SpaceRSFabric.java
- Builder
- OrganistArm
- Act
- FluidStore
- Piece
- DriftRockRenderer.java
- .inside
- Act
- com.mojang.serialization.MapCodec
- MarsCaves
- NoiseBasedChunkGeneratorMixin.java
- Payloads
- SurveyPayload
- GantryRenderer.java
- FrostEater
- Payload
- SulfurMineLayoutTest
- PilotPayload
- PlumeColony
- Act
- DrinkGoal
- net.minecraft.world.entity.LivingEntity
- com.mojang.serialization.MapCodec
- Temperature
- .height
- HuygensProbe
- JovianDensity
- HarbourLayoutTest
- .want
- Tank
- LightningEel
- Burrower
- MachinePayload
- Ports
- Piece
- .axis
- RingTerrain
- ApproachTest
- .bump
- .axis
- Ground
- .height
- Content
- .bodies
- .registerGoals
- CallistoBaseLayoutTest
- Arm
- RigBlockEntity
- Seat
- ElectrolyzerMenu
- Layer
- Ball
- Nav
- Picture
- DustWebBlock.java
- EngineSound
- .tick
- GantryScreen.java
- AuroraWraith
- .berm
- IoTerrainTest
- DungeonMob
- Kind
- .LivelyRenderer
- net.minecraft.world.phys.AABB
- .TrainRenderer
- LeapTest
- LavaTubeLayoutTest
- .block

## God Nodes (most connected - your core abstractions)
1. `Content` - 362 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `Kind` - 88 edges
8. `SpaceRS` - 86 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java

## Import Cycles
- None detected.

## Communities (267 total, 159 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - ".middle"
Cohesion: 0.05
Nodes (8): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan, FoldCrane

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.11
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 12 - "ShipyardData"
Cohesion: 0.09
Nodes (4): GasScoop, Jump, JupiterHazards, ShipyardData

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 16 - ".register"
Cohesion: 0.03
Nodes (4): VenusMob, Brood, Ray, Runner

### Community 18 - "SaturnSkyFx"
Cohesion: 0.07
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "TippingSlab"
Cohesion: 0.09
Nodes (3): Part, Parted, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (30): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+22 more)

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - ".register"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (5): JumpTest, MoonSkyTest, RingMapTest, MagmaChamberTest, MarsCavesTest

### Community 36 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (13): NeoStores, FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, DustWebBlock, HarbourConsoleBlock, MagmaAltarBlock, OrganPipeBlock (+5 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "mth"
Cohesion: 0.06
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.04
Nodes (9): FabricPlatform, TankSlots, NeoPlatform, Platform, Holder, ShipSync, Ride, Control (+1 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 46 - "DriftRockRenderer.java"
Cohesion: 0.11
Nodes (3): DriftRockRenderer, State, DriftRock

### Community 47 - "NeedleWalker"
Cohesion: 0.06
Nodes (4): IoMob, CinderHoop, NeedleWalker, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (9): CallistoMob, CraterLeaper, MirrorBeetle, Sinkling, Drifter, Newt, Moth, DuneSkiff (+1 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 54 - "Hooks.java"
Cohesion: 0.13
Nodes (8): AssistPayload, EnginePayload, HeatShieldPayload, PilotPayload, RidePayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 58 - "Pose"
Cohesion: 0.11
Nodes (3): AbstractInterpolationHandlerMixin, Pose, PoseTest

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.09
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (14): OxygenCandleItem, Stores, Holder, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO (+6 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.08
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 69 - "NavScreen.java"
Cohesion: 0.11
Nodes (3): Nav, NavMenu, ContainerData

### Community 71 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (12): Frame, EnvironmentAttributeSystemMixin, SkyRendererMixin, GasGiant, Mars, Saturn, SaturnRings, Titan (+4 more)

### Community 72 - "ClientShips"
Cohesion: 0.09
Nodes (7): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 74 - "net.minecraft.world.level.levelgen.structure.StructureType"
Cohesion: 0.07
Nodes (7): OilField, CloudStation, EuropaStation, Piece, IoObservatory, LavaTube, ListeningPost

### Community 75 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.10
Nodes (4): Leap, Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.11
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - ".registerGoals"
Cohesion: 0.07
Nodes (8): Guardian, Mite, Shade, net.minecraft.world.entity.ai.goal.MeleeAttackGoal, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, VentGoal, WaterAvoidingRandomStrollGoal

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.09
Nodes (3): MarsMob, Weaver, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.05
Nodes (4): MothTests, SpaceRSNeoForge, SpaceRSNeoForgeClient, StoreTests

### Community 86 - "SpaceRS.java"
Cohesion: 0.03
Nodes (37): SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE (+29 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - ".speed"
Cohesion: 0.14
Nodes (3): LowGravity, LowGravityTest, TitanAirTest

### Community 95 - "Ship"
Cohesion: 0.08
Nodes (3): RingHazards, Ship, Shipyard

### Community 98 - "net.minecraft.core.Direction"
Cohesion: 0.14
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (5): AshClump, Ember, LookControl, LookControl, BlackIceBlock

### Community 101 - "CableBlock"
Cohesion: 0.15
Nodes (3): CallistoBase, FreighterWreck, IceMine

### Community 102 - "LanternJelly"
Cohesion: 0.04
Nodes (6): EuropaMob, EchoHunter, LanternJelly, RiftEel, Swimmer, VentCrab

### Community 104 - "GantryScreen"
Cohesion: 0.23
Nodes (3): GantryScreen, Cube, GantryPreviewPayload

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 109 - "TankScreen.java"
Cohesion: 0.15
Nodes (3): TankMenu, Open, Slot

### Community 110 - ".rivetlings"
Cohesion: 0.11
Nodes (5): RamTest, Reentry, Rivets, Seat, UranusHazards

### Community 113 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 120 - "LookAtPlayerGoal"
Cohesion: 0.12
Nodes (4): DrinkGoal, NearestAttackableTargetGoal<>, LookAtPlayerGoal, WaterAvoidingRandomFlyingGoal

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (6): SystemRenderer, Body, Approach, RingMap, SphereMap, SphereMapTest

### Community 122 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.05
Nodes (5): Toppler, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.10
Nodes (3): CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.15
Nodes (10): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+2 more)

### Community 126 - "GanymedeMob"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin, SoundEngineMixin

### Community 130 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (8): Harbour, Piece, Piece, Piece, Piece, Piece, VenusProbe, Piece

### Community 134 - "CraterLeaper"
Cohesion: 0.11
Nodes (3): KnobLurker, Folded, GoHome

### Community 135 - "GeneratorBlockEntity.java"
Cohesion: 0.06
Nodes (3): OxygenGeneratorBlockEntity, GeneratorBlockEntity, JumpDriveBlockEntity

### Community 137 - "Flier"
Cohesion: 0.05
Nodes (10): FabricStores, Cable, Energy, Move, Ports, Cable, Energy, Ports (+2 more)

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "Shipyard.java"
Cohesion: 0.04
Nodes (23): AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin, ContainerOpenersCounterMixin (+15 more)

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - "VenusSkyFx"
Cohesion: 0.06
Nodes (6): EngineSound, GantryHologram, Holo, TitanSkyFx, UranusSkyFx, VenusSkyFx

### Community 149 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "FluidStore"
Cohesion: 0.09
Nodes (4): Tank, RefineryBlockEntity, FluidStore, Held

### Community 155 - ".inside"
Cohesion: 0.07
Nodes (25): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, MagmaChamber, Kind (+17 more)

### Community 156 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 157 - "com.mojang.serialization.MapCodec"
Cohesion: 0.08
Nodes (15): AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, GanymedeRule, IoRule, KrakenAltarFeature (+7 more)

### Community 162 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (6): ElectrolyzerRenderer, GantryRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 164 - "Payload"
Cohesion: 0.18
Nodes (3): Net, HarbourLight, Payload

### Community 169 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 170 - "DrinkGoal"
Cohesion: 0.14
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 171 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (6): Air, Heat, Wisp, Shard, Hooks, Breath

### Community 177 - "JovianDensity"
Cohesion: 0.17
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 180 - "Tank"
Cohesion: 0.10
Nodes (4): Tank, JetpackTank, Droplets, DropletsTest

### Community 182 - "Burrower"
Cohesion: 0.05
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Spitter, Strider

### Community 183 - "MachinePayload"
Cohesion: 0.36
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 200 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 204 - "Content"
Cohesion: 0.03
Nodes (8): Content, OxygenTankItem, SpaceSuitItem, CrudeOilBlock, BlueprintItem, Slot, CoreSummonerBlock, SealBlock

### Community 226 - "RigBlockEntity"
Cohesion: 0.06
Nodes (4): PumpjackBlockEntity, RigBlockEntity, SeismicBlockEntity, FuelTankBlockEntity

### Community 228 - "ElectrolyzerMenu"
Cohesion: 0.12
Nodes (3): ElectrolyzerScreen, ModernGui, ElectrolyzerMenu

### Community 229 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 233 - "DustWebBlock.java"
Cohesion: 0.17
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 240 - "DungeonMob"
Cohesion: 0.10
Nodes (4): FrostTick, DungeonMob, Wraith, Crawler

### Community 241 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (10): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+2 more)

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1600 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **159 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `.middle`, `Core`, `.register`, `net.minecraft.world.phys.Vec3`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `Worm`, `net.minecraft.world.level.block.state.BlockState`, `DeepEater`, `GantryBlockEntity`, `MagicIsland`, `Organist`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `mth`, `ElectrolyzerBlockEntity`, `VentKraken`, `DriftRockRenderer.java`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `Hunter`, `CrustRaft`, `Hooks.java`, `SpaceRSJei.java`, `JupiterMob`, `ElectrolyzerBlockEntity`, `net.minecraft.world.level.Level`, `WinchCage`, `Rivetling`, `SparkTrain`, `NavScreen.java`, `net.minecraft.world.phys.Vec3`, `net.minecraft.world.level.levelgen.structure.StructureType`, `net.minecraft.world.entity.LivingEntity`, `.registerGoals`, `SuitPanel.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSClient.java`, `SpaceRS.java`, `FabricStores.java`, `GeothermalBlockEntity`, `Ship`, `net.minecraft.world.level.Level`, `CableBlock`, `LanternJelly`, `Eater`, `TankScreen.java`, `.rivetlings`, `ElectrolyzerScreen`, `FabricPlatform.java`, `FoldCrane`, `CanyonPiper`, `RefineryItems`, `net.minecraft.server.level.ServerLevel`, `EmberStar`, `Samara`, `CraterLeaper`, `GeneratorBlockEntity.java`, `Lurker`, `Builder`, `FluidStore`, `com.mojang.serialization.MapCodec`, `GantryRenderer.java`, `FrostEater`, `PlumeColony`, `net.minecraft.world.entity.LivingEntity`, `com.mojang.serialization.MapCodec`, `Tank`, `LightningEel`, `Burrower`, `.axis`, `RigBlockEntity`, `Seat`, `ElectrolyzerMenu`, `AuroraWraith`, `DungeonMob`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.183) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `RingTerrain.java`, `CatcherLayout`, `Plan`, `Kind`, `SkeletonLayout`, `RefineryLayout`, `net.minecraft.nbt.CompoundTag`, `DiverLayout`, `UranusBuildsTest`, `NoiseBasedChunkGeneratorMixin.java`, `.block`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09759759759759759 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `HarbourLayout`, `CableBlock`, `net.minecraft.nbt.CompoundTag`, `.inside`, `HarbourLayoutTest`, `.tower`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._