# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 364 files · ~348,177 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 7044 nodes · 23498 edges · 248 communities (99 shown, 149 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 964 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `2abcfeb6`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- net.minecraft.world.phys.Vec3
- Kind
- JupiterArt
- .at
- Kind
- com.mojang.serialization.MapCodec
- Writer
- Kind
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- SaturnSkyFx
- Kind
- UranusAir
- SparkTrain
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.level.block.Block
- net.minecraft.world.level.Level
- GantryBlockEntity
- Kind
- MagicIsland
- Organist
- KnobLurker
- Kind
- .SpaceRSClient
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.minecraft.world.phys.AABB
- VentKraken
- PolarFilter.java
- list
- NeedleWalker
- Jelly
- MercuryTerrain
- VenusTerrain
- Organist
- Floater
- CrustRaft
- SpaceRSClient.java
- SpaceRSJei.java
- Plan
- JovianDensity
- Ship
- GantryRenderer.java
- .at
- Piece
- .SpaceRS
- JumpDriveBlockEntity
- SkeletonLayout
- WinchCage
- EmberStar
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- MachineScreen.java
- .register
- Heat.java
- SATURN
- TankScreen.java
- CallistoBase.java
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- net.minecraft.world.level.block.entity.BlockEntity
- EuropaStationLayout
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- mth
- ShipyardData
- FilingSwarm
- ServerTests.java
- net.minecraft.world.entity.EntityDimensions
- HarbourLayout
- .kind
- DuneSkiff
- JupiterAir
- DustStormFx
- ServerTests
- Shard
- EuropaDensity
- RigBlockEntity
- CallistoBaseLayout
- Moth
- .of
- net.minecraft.core.Direction
- RiftEel
- PhobosTerrain
- ShipHud.java
- Eater
- net.minecraft.server.level.ServerLevel
- RefineryLayout
- GanymedeMob
- ElectrolyzerBlockEntity.java
- RingTerrain
- Part
- ShipPhysics
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- JetpackLayer.java
- GeneratorBlockEntity.java
- ShieldFx.java
- RingDensity
- ElectrolyzerBlockEntity.java
- .toSystem
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- UranusDensity
- org.joml.Vector3d
- .fbm
- IoObservatoryLayoutTest
- SphereMap
- TitanDensity
- TankerWreckLayout
- net.minecraft.nbt.CompoundTag
- CanyonPiper
- .postProcess
- CallistoDensity
- .toSystem
- net.minecraft.world.entity.LivingEntity
- ElectrolyzerBlockEntity
- .block
- net.minecraft.world.entity.Entity
- EuropaStationLayoutTest
- FuelTankBlockEntity
- EuropaDensity
- .registerGoals
- .weightless
- .azimuth
- DriftRock
- PlumeColony
- ServerTests.java
- CallistoDensity
- Act
- PhobosDensity
- net.minecraft.util.RandomSource
- PhobosDensity
- IoObservatoryLayoutTest
- HarbourLight
- Lurker
- MarsDensity
- Nav
- LurkGoal
- Nav
- Piece
- .SpaceRSClient
- .block
- CraterDensity
- MercuryDensity
- CraterLeaper
- FrostTick
- Part
- ShipHud
- Kind
- Snail
- Temperature
- Burrower
- .toSystem
- VentGoal
- RingDensity
- org.joml.Quaterniondc
- DriftRock
- net.minecraft.sounds.SoundEvent
- .postProcess
- DivingBell
- HarbourLight
- DrinkGoal
- RingTerrain
- .want
- .at
- GasGiant
- TitanAir
- IrisMixin.java
- Content
- net.minecraft.client.renderer.entity.state.EntityRenderState
- EngineSound.java
- CallistoBaseLayoutTest
- ModernGui
- .assemble
- HarbourLayoutTest
- Strider
- Ball
- ElectrolyzerScreen
- Picture
- Seat
- IoMob
- .LivelyRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 344 edges
2. `Kind` - 119 edges
3. `JupiterArt` - 106 edges
4. `Ship` - 106 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `Kind` - 88 edges
8. `Kind` - 83 edges
9. `Kind` - 82 edges
10. `SpaceRS` - 81 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `JetpackItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/JetpackItem.java
- `Content` --references--> `OxygenCandleItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenCandleItem.java
- `Content` --references--> `OxygenGeneratorBlock`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlock.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java

## Import Cycles
- None detected.

## Communities (248 total, 149 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (72): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+64 more)

### Community 10 - ".at"
Cohesion: 0.10
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 12 - "com.mojang.serialization.MapCodec"
Cohesion: 0.12
Nodes (4): JupiterHazards, Reentry, RingHazards, UranusHazards

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (6): Writer, Fill, LavaTubeLayout, Room, Tube, LavaTubeLayoutTest

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "SaturnSkyFx"
Cohesion: 0.09
Nodes (4): SaturnSkyFx, Brush, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "UranusAir"
Cohesion: 0.12
Nodes (9): UranusAir, Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER (+1 more)

### Community 21 - "SparkTrain"
Cohesion: 0.04
Nodes (5): GanymedeMob, Part, Parted, RiftSpanner, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.07
Nodes (21): Piece, VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE (+13 more)

### Community 26 - "net.minecraft.world.level.block.Block"
Cohesion: 0.03
Nodes (25): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+17 more)

### Community 27 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (4): LookControl, LookControl, TitanMob, CrudeOilBlock

### Community 28 - "GantryBlockEntity"
Cohesion: 0.07
Nodes (4): GantryBlockEntity, ShipSync, Ride, Control

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Organist"
Cohesion: 0.04
Nodes (13): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+5 more)

### Community 32 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.03
Nodes (42): Impulse, Thrust, CassiniLayout, Kind, CASSINI, LIGHTNING, OBSERVATORY, PROBE (+34 more)

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (10): OxygenCandleItem, PortBlock, RefineryBurnerBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, MagmaAltarBlock, OrganPipeBlock (+2 more)

### Community 38 - ".smooth"
Cohesion: 0.11
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (14): Cloud, Shred, Spoke, Swirl, LavaParticles, Blob, Fountain, Gas (+6 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (9): BolasRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer, SpannerRenderer (+1 more)

### Community 48 - "Jelly"
Cohesion: 0.05
Nodes (8): VenusMob, FrostEater, Jelly, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.20
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "Floater"
Cohesion: 0.04
Nodes (5): DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Floater, Hunter

### Community 53 - "CrustRaft"
Cohesion: 0.05
Nodes (3): ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, CrustRaft

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.13
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.07
Nodes (11): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, GanymedeRule, RuleEvaluator, IO_GROUND, IO_HEIGHT (+3 more)

### Community 58 - "Ship"
Cohesion: 0.09
Nodes (4): Pose, Ship, Move, PoseTest

### Community 59 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (6): ElectrolyzerRenderer, GantryRenderer, Frame, SpaceRSClient, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 69 - "MachineScreen.java"
Cohesion: 0.15
Nodes (4): MachineScreen, SurveyScreen, SurveyPayload, MachinePayload

### Community 71 - "Heat.java"
Cohesion: 0.09
Nodes (7): GasScoop, Europa, Jupiter, Saturn, SaturnRings, Titan, Uranus

### Community 73 - "TankScreen.java"
Cohesion: 0.18
Nodes (3): TankMenu, Open, Slot

### Community 74 - "CallistoBase.java"
Cohesion: 0.06
Nodes (14): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, HuygensProbe, IceMine (+6 more)

### Community 75 - "Roller"
Cohesion: 0.05
Nodes (8): NoiseBasedChunkGeneratorMixin, Leap, Hopper, Leaper, Roller, LowGravity, LeapTest, LowGravityTest

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (16): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, AuroraWraith, IceSwarmer (+8 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.06
Nodes (5): ElectrolyzerScreen, SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - "net.minecraft.world.level.block.entity.BlockEntity"
Cohesion: 0.10
Nodes (3): Multiblock, HeatShieldBlockEntity, SonarBlock

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "mth"
Cohesion: 0.09
Nodes (10): Bar, AssistPayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload (+2 more)

### Community 86 - "ServerTests.java"
Cohesion: 0.08
Nodes (7): Rule, RuleEvaluator, Sampler, VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 96 - "RigBlockEntity"
Cohesion: 0.07
Nodes (4): PumpjackBlockEntity, RigBlockEntity, SimpleEnergyHandler, SeismicBlockEntity

### Community 98 - "Moth"
Cohesion: 0.10
Nodes (3): Moth, LightGoal, RestGoal

### Community 99 - ".of"
Cohesion: 0.11
Nodes (3): JetpackItem, Container, Weightless

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.04
Nodes (10): CableBlock, Face, Net, LightningCollectorBlock, Piece, Site, BASE, OUTPOST (+2 more)

### Community 102 - "RiftEel"
Cohesion: 0.07
Nodes (4): EuropaMob, EchoHunter, RiftEel, Swimmer

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.05
Nodes (9): JupiterMob, Flier, GasLeech, Hull, LightningEel, IoVolcanoes, Lump, Vent (+1 more)

### Community 108 - "GanymedeMob"
Cohesion: 0.10
Nodes (14): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+6 more)

### Community 113 - "ShipPhysics"
Cohesion: 0.09
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 117 - "GeneratorBlockEntity.java"
Cohesion: 0.09
Nodes (7): FusionReactorBlock, CraneConsoleBlock, HarbourConsoleBlock, SawConsoleBlock, SeismographBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 121 - ".toSystem"
Cohesion: 0.09
Nodes (4): SystemRenderer, Body, SkyRendererMixin, Approach

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.12
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 127 - "SphereMap"
Cohesion: 0.17
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 128 - "TitanDensity"
Cohesion: 0.12
Nodes (7): TitanDensity, Rule, RuleEvaluator, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 130 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (7): Piece, Piece, Piece, Piece, Piece, Piece, Piece

### Community 135 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, AshClump, Ember

### Community 137 - "ElectrolyzerBlockEntity"
Cohesion: 0.07
Nodes (3): RefineryBlockEntity, ElectrolyzerBlockEntity, EngineBlock

### Community 138 - ".block"
Cohesion: 0.22
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "net.minecraft.world.entity.Entity"
Cohesion: 0.03
Nodes (29): ClientShips, Entry, AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin (+21 more)

### Community 141 - "FuelTankBlockEntity"
Cohesion: 0.16
Nodes (3): FuelTankBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 142 - "EuropaDensity"
Cohesion: 0.15
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 143 - ".registerGoals"
Cohesion: 0.09
Nodes (7): net.minecraft.world.entity.ai.goal.MeleeAttackGoal, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 149 - "CallistoDensity"
Cohesion: 0.16
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "PhobosDensity"
Cohesion: 0.16
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 152 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (11): ChunkGeneratorMixin, Piece, AcidGeyserFeature, CleopatraFeature, Piece, HoarfrostFeature, HollowSnailFeature, Piece (+3 more)

### Community 158 - "MarsDensity"
Cohesion: 0.17
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 163 - ".SpaceRSClient"
Cohesion: 0.09
Nodes (4): GantryHologram, Holo, TitanSkyFx, UranusSkyFx

### Community 166 - "CraterDensity"
Cohesion: 0.20
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 167 - "MercuryDensity"
Cohesion: 0.20
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 168 - "CraterLeaper"
Cohesion: 0.08
Nodes (4): SuitSlot, CallistoMob, CraterLeaper, MirrorBeetle

### Community 171 - "ShipHud"
Cohesion: 0.11
Nodes (3): ShipHud, Heat, JumpCost

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 178 - "RingDensity"
Cohesion: 0.16
Nodes (5): RingDensity, RINGS_BLOCK, RINGS_SOLID, Rule, Sampler

### Community 192 - "RingTerrain"
Cohesion: 0.15
Nodes (3): RingTerrain, Rock, RingTerrainTest

### Community 204 - "Content"
Cohesion: 0.03
Nodes (6): Content, OxygenTankItem, NavComputerBlockEntity, DustWebBlock, Methane, Hoist

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 231 - "ElectrolyzerScreen"
Cohesion: 0.09
Nodes (5): BlueprintItem, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **679 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+674 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1492 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **149 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `net.minecraft.server.level.ServerLevel`, `.register`, `net.minecraft.world.entity.LivingEntity`, `SparkTrain`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.Block`, `net.minecraft.world.level.Level`, `GantryBlockEntity`, `MagicIsland`, `Organist`, `KnobLurker`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.phys.AABB`, `VentKraken`, `list`, `NeedleWalker`, `Jelly`, `Organist`, `Floater`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `GantryRenderer.java`, `JumpDriveBlockEntity`, `WinchCage`, `EmberStar`, `GanymedeTerrain`, `Heat.java`, `TankScreen.java`, `CallistoBase.java`, `Roller`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `net.minecraft.world.level.block.entity.BlockEntity`, `net.minecraft.world.entity.EntitySpawnReason`, `mth`, `FilingSwarm`, `ServerTests.java`, `net.minecraft.world.entity.EntityDimensions`, `DuneSkiff`, `Shard`, `RigBlockEntity`, `Moth`, `.of`, `net.minecraft.core.Direction`, `RiftEel`, `Eater`, `net.minecraft.server.level.ServerLevel`, `mth`, `ElectrolyzerBlockEntity.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `JetpackLayer.java`, `GeneratorBlockEntity.java`, `ShieldFx.java`, `ElectrolyzerBlockEntity.java`, `CanyonPiper`, `CallistoDensity`, `net.minecraft.world.entity.LivingEntity`, `ElectrolyzerBlockEntity`, `net.minecraft.world.entity.Entity`, `FuelTankBlockEntity`, `PlumeColony`, `net.minecraft.util.RandomSource`, `Lurker`, `CraterLeaper`, `FrostTick`, `Snail`, `Burrower`, `DriftRock`, `DivingBell`, `EngineSound.java`, `Strider`, `ElectrolyzerScreen`, `Seat`?**
  _High betweenness centrality (0.212) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _679 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Organist` connect `Organist` to `net.minecraft.world.entity.LivingEntity`, `SparkTrain`, `net.minecraft.world.level.Level`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.AABB`, `Content`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `EngineSound.java`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09388335704125178 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `Kind`, `org.junit.jupiter.api.Test`, `CallistoBase.java`, `RingDensity`, `net.minecraft.nbt.CompoundTag`, `.postProcess`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._