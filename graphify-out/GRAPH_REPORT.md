# Graph Report - SpaceRS  (2026-12-24)

## Corpus Check
- 334 files · ~309,960 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6421 nodes · 21461 edges · 224 communities (100 shown, 124 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 859 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `669ba89a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Runner
- net.minecraft.world.phys.Vec3
- Kind
- JupiterArt
- EuropaTerrain
- Kind
- DungeonMob
- Writer
- Kind
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.phys.shapes.VoxelShape
- Kind
- Nav
- SparkTrain
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.nbt.CompoundTag
- Content
- GantryBlockEntity
- Kind
- MagicIsland
- RiftSpanner
- KnobLurker
- Kind
- ShieldFx
- IoTerrain
- net.minecraft.world.level.Level
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Moth
- net.minecraft.world.phys.AABB
- VentKraken
- ClientShips.java
- Floater
- NeedleWalker
- Jelly
- MercuryTerrain
- VenusTerrain
- LightKite
- IrisMixin.java
- CrustRaft
- SpaceRSJei.java
- Plan
- JovianDensity
- ShipyardData
- GantryRenderer.java
- CallistoTerrain
- DriftRockRenderer.java
- ServerTests
- net.minecraft.world.entity.EntitySpawnReason
- net.minecraft.util.RandomSource
- WinchCage
- EmberStar
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerGamePacketListenerAccessor.java
- .register
- com.mojang.serialization.MapCodec
- TippingSlab
- Frame
- CallistoBase.java
- Strider
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- ServerGamePacketListenerImplMixin.java
- EuropaStationLayout
- RigidBody
- ShipRenderer.java
- list
- .SpaceRS
- FilingSwarm
- SpaceRS.java
- CloudStationLayout
- IceStationLayout
- DuneSkiff
- JupiterAir
- DustStormFx
- net.minecraft.core.BlockPos
- .inside
- SpaceSuitItem.java
- RigBlockEntity
- CallistoBaseLayout
- Piece
- net.minecraft.world.item.ItemStack
- Piece
- CelestialBody.java
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- DeepEater
- RefineryLayout
- EuropaDensity
- net.minecraft.core.Direction
- IoObservatoryLayout
- Body
- .toWorld
- ShipPhysics
- .struck
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Air.java
- GeneratorBlockEntity.java
- ElectrolyzerMenu
- ListeningPostLayoutTest
- IceMineLayout
- SulfurMineLayoutTest
- Ship
- Shard.java
- CelestialBody
- .fbm
- Kind
- .hash
- org.joml.Quaterniondc
- TankerWreckLayout
- hashmap
- RingTerrain
- RingDensity
- LanternJelly
- ListeningPostLayout
- net.minecraft.world.level.block.state.BlockState
- JetpackLayer.java
- Kind
- VenusDensity.java
- Shipyard.java
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- Samara
- Slinger
- MirrorBeetle
- .azimuth
- PlayerListMixin.java
- PlumeColony
- Part
- Act
- Ball
- JupiterMob
- JovianDensity.java
- NoiseBasedChunkGeneratorMixin.java
- Piece
- CallistoDensity
- Lurker
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- Piece
- .kind
- SuitSlot
- .SpaceRSClient
- .block
- ShipHud
- TitanSkyFx
- Temperature
- Burrower
- VenusMob
- Arm
- org.jspecify.annotations.Nullable
- TitanDensity
- Picture
- OxygenGeneratorBlockEntity
- .want
- org.junit.jupiter.api.Test
- .crosses
- org.joml.Vector3d
- Weightless
- net.minecraft.resources.Identifier
- Kind

## God Nodes (most connected - your core abstractions)
1. `Content` - 326 edges
2. `Ship` - 99 edges
3. `Kind` - 89 edges
4. `Kind` - 88 edges
5. `JupiterArt` - 87 edges
6. `Kind` - 85 edges
7. `Kind` - 80 edges
8. `Kind` - 79 edges
9. `SpaceRS` - 75 edges
10. `VentKraken` - 75 edges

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

## Communities (224 total, 124 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (3): Colossus, Ember, LurkGoal

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "EuropaTerrain"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "DungeonMob"
Cohesion: 0.05
Nodes (11): DungeonMob, Guardian, Mite, Shade, Wraith, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<> (+3 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (6): Writer, Fill, LavaTubeLayout, Room, Tube, LavaTubeLayoutTest

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 15 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.07
Nodes (5): Core, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 18 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.05
Nodes (12): OilSlickBlock, CasingBlock, CockpitBlock, Entity, GantryRailBlock, Emitter, NavComputerBlock, BustBlock (+4 more)

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "SparkTrain"
Cohesion: 0.06
Nodes (3): Part, Parted, SparkTrain

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.06
Nodes (22): VenusProbe, Piece, VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST (+14 more)

### Community 26 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.06
Nodes (4): Piece, Piece, Piece, Piece

### Community 27 - "Content"
Cohesion: 0.03
Nodes (7): Content, OxygenTankItem, PhobosMob, CrudeOilBlock, FuelTankBlock, SealBlock, Methane

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "KnobLurker"
Cohesion: 0.13
Nodes (3): KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (8): OxygenCandleItem, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, SonarBlock, StormAltarBlock, WinchBlock

### Community 38 - ".smooth"
Cohesion: 0.09
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (19): DustParticles, Cloud, Grain, Spoke, Swirl, LavaParticles, Blob, Fountain (+11 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Moth"
Cohesion: 0.06
Nodes (4): Moth, LightGoal, RestGoal, Roller

### Community 43 - "net.minecraft.world.phys.AABB"
Cohesion: 0.06
Nodes (9): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, SlingerRenderer (+1 more)

### Community 45 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MultiPlayerGameModeMixin, ParticleMixin

### Community 47 - "NeedleWalker"
Cohesion: 0.05
Nodes (4): IoMob, CinderHoop, NeedleWalker, Part

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.17
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 57 - "JovianDensity"
Cohesion: 0.11
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Quake

### Community 58 - "ShipyardData"
Cohesion: 0.12
Nodes (3): RamTest, ShipyardData, Control

### Community 59 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (5): ElectrolyzerRenderer, GantryRenderer, Frame, GeothermalRenderer, GeothermalBlockEntity

### Community 60 - "CallistoTerrain"
Cohesion: 0.19
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 62 - "ServerTests"
Cohesion: 0.09
Nodes (3): MothTests, ServerTests, Test

### Community 64 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (3): Piece, CleopatraFeature, MonolithFeature

### Community 67 - "GanymedeTerrain"
Cohesion: 0.09
Nodes (15): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+7 more)

### Community 71 - "com.mojang.serialization.MapCodec"
Cohesion: 0.15
Nodes (7): AcidGeyserFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, NearTubeFilter, PolarFilter

### Community 74 - "CallistoBase.java"
Cohesion: 0.14
Nodes (9): OilField, CloudStation, EuropaStation, FreighterWreck, IceMine, IoObservatory, JupiterBuild, LavaTube (+1 more)

### Community 75 - "Strider"
Cohesion: 0.08
Nodes (4): Leap, Strider, Hopper, Leaper

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (8): Satellite, AuroraWraith, IceSwarmer, MarsMob, Crawler, Drifter, Spitter, Brood

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.15
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "list"
Cohesion: 0.05
Nodes (5): Jupiter, Mars, SaturnRings, Spokes, Titan

### Community 86 - "SpaceRS.java"
Cohesion: 0.05
Nodes (17): MachineScreen, SurveyScreen, SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload (+9 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): LightningCollectorBlock, FusionReactorBlock, Seat, CraneConsoleBlock, SawConsoleBlock, SeismographBlock, StationConsoleBlock, StationMachineBlockEntity (+1 more)

### Community 95 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (5): Tank, FluidStacksResourceHandler, BlueprintItem, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 96 - "RigBlockEntity"
Cohesion: 0.03
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, SeismicBlockEntity, ElectrolyzerBlockEntity, EngineBlock

### Community 101 - "CelestialBody.java"
Cohesion: 0.13
Nodes (5): CallistoBase, Piece, Site, BASE, OUTPOST

### Community 102 - "RiftEel"
Cohesion: 0.09
Nodes (7): EuropaMob, RiftEel, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.08
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "DeepEater"
Cohesion: 0.05
Nodes (7): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel

### Community 108 - "EuropaDensity"
Cohesion: 0.13
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 109 - "net.minecraft.core.Direction"
Cohesion: 0.06
Nodes (5): CableBlock, Face, Net, Multiblock, HeatShieldBlockEntity

### Community 113 - "ShipPhysics"
Cohesion: 0.09
Nodes (8): Autopilot, Jump, ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 114 - ".struck"
Cohesion: 0.15
Nodes (3): JupiterHazards, Reentry, RingHazards

### Community 115 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (16): CraterDensity, INSTANCE, POLE, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+8 more)

### Community 118 - "ElectrolyzerMenu"
Cohesion: 0.09
Nodes (5): ElectrolyzerScreen, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 122 - "Ship"
Cohesion: 0.10
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 124 - "CelestialBody"
Cohesion: 0.09
Nodes (6): Heat, EnvironmentAttributeSystemMixin, SkyRendererMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.11
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "Kind"
Cohesion: 0.10
Nodes (16): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, MagmaChamber, Kind (+8 more)

### Community 128 - "org.joml.Quaterniondc"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 132 - "RingDensity"
Cohesion: 0.17
Nodes (4): RingDensity, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 133 - "LanternJelly"
Cohesion: 0.05
Nodes (3): EchoHunter, LanternJelly, VentCrab

### Community 135 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (10): OxygenGeneratorBlock, GeneratorBlock, RigBlock, GantryBlock, RefineryBurnerBlock, AcidVentBlock, DustWebBlock, MagmaAltarBlock (+2 more)

### Community 137 - "Kind"
Cohesion: 0.14
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 138 - "VenusDensity.java"
Cohesion: 0.16
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 139 - "Shipyard.java"
Cohesion: 0.06
Nodes (16): AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ItemMixin, LevelExtractorMixin (+8 more)

### Community 144 - "MirrorBeetle"
Cohesion: 0.05
Nodes (6): CallistoMob, CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 147 - "PlumeColony"
Cohesion: 0.08
Nodes (3): PlumeColony, Swimmer, LookControl

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 152 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 153 - "JovianDensity.java"
Cohesion: 0.11
Nodes (8): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule, Rule, Rule, RuleEvaluator

### Community 156 - "CallistoDensity"
Cohesion: 0.20
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 158 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.11
Nodes (6): Sampler, Sampler, Sampler, Sampler, Sampler, Sampler

### Community 162 - "SuitSlot"
Cohesion: 0.11
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 163 - ".SpaceRSClient"
Cohesion: 0.06
Nodes (8): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>, SpokeFx, VenusSkyFx

### Community 171 - "ShipHud"
Cohesion: 0.10
Nodes (4): ModernGui, ShipHud, JumpCost, JumpTest

### Community 173 - "TitanSkyFx"
Cohesion: 0.10
Nodes (5): TitanSkyFx, LowGravity, TitanAir, LowGravityTest, TitanAirTest

### Community 175 - "Burrower"
Cohesion: 0.08
Nodes (4): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 181 - "org.jspecify.annotations.Nullable"
Cohesion: 0.06
Nodes (9): BatteryBlock, BatteryBlockEntity, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, HeatShieldBlock, JumpDriveBlock, JumpDriveBlockEntity (+1 more)

### Community 183 - "TitanDensity"
Cohesion: 0.15
Nodes (5): TitanDensity, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 188 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 198 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (11): Approach, Impulse, Thrust, LeapTest, ApproachTest, ImpulseTest, SphereMapTest, ThrustTest (+3 more)

### Community 200 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (7): SystemRenderer, Body, RingMap, SphereMap, MoonSkyTest, OrbitTest, RingMapTest

### Community 204 - "net.minecraft.resources.Identifier"
Cohesion: 0.06
Nodes (4): SpaceSuitItem, TankMenu, Open, Slot

### Community 209 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **558 isolated node(s):** `SOIL`, `SAND`, `PEBBLES`, `ROCK`, `FLOW` (+553 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1308 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **124 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Runner`, `net.minecraft.world.phys.Vec3`, `DungeonMob`, `net.minecraft.server.level.ServerLevel`, `.register`, `JupiterMob.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `SparkTrain`, `StormLeviathan`, `Worm`, `GantryBlockEntity`, `MagicIsland`, `RiftSpanner`, `KnobLurker`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Moth`, `net.minecraft.world.phys.AABB`, `VentKraken`, `Floater`, `NeedleWalker`, `Jelly`, `LightKite`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `GantryRenderer.java`, `DriftRockRenderer.java`, `net.minecraft.world.entity.EntitySpawnReason`, `net.minecraft.util.RandomSource`, `WinchCage`, `EmberStar`, `com.mojang.serialization.MapCodec`, `TippingSlab`, `CallistoBase.java`, `Strider`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `list`, `FilingSwarm`, `SpaceRS.java`, `DuneSkiff`, `net.minecraft.core.BlockPos`, `SpaceSuitItem.java`, `RigBlockEntity`, `net.minecraft.world.item.ItemStack`, `RiftEel`, `Eater`, `DeepEater`, `net.minecraft.core.Direction`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Air.java`, `GeneratorBlockEntity.java`, `ElectrolyzerMenu`, `Shard.java`, `hashmap`, `LanternJelly`, `net.minecraft.world.level.block.state.BlockState`, `Samara`, `Slinger`, `MirrorBeetle`, `PlumeColony`, `ServerTests.java`, `JupiterMob`, `JovianDensity.java`, `Lurker`, `Burrower`, `VenusMob`, `org.jspecify.annotations.Nullable`, `OxygenGeneratorBlockEntity`, `Weightless`, `net.minecraft.resources.Identifier`?**
  _High betweenness centrality (0.190) - this node is a cross-community bridge._
- **What connects `SOIL`, `SAND`, `PEBBLES` to the rest of the system?**
  _558 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `assertequals`, `CallistoBase.java`, `EuropaStationLayout`, `Kind`, `EuropaStationLayoutTest`, `Piece`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.06471631205673758 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `assertequals`, `CallistoBase.java`, `IoObservatoryLayout`, `ListeningPostLayoutTest`, `Kind`, `ListeningPostLayout`, `.state`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `Runner` be split into smaller, more focused modules?**
  _Cohesion score 0.125 - nodes in this community are weakly interconnected._