# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 347 files · ~326,969 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6716 nodes · 22362 edges · 234 communities (101 shown, 133 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 898 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `ebf98cd8`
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
- ApproachTest
- SparkTrain
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.level.Level
- GantryBlockEntity
- Kind
- MagicIsland
- RiftSpanner
- CraterLeaper
- Kind
- .SpaceRSClient
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- LanternJelly
- net.minecraft.world.phys.AABB
- VentKraken
- net.minecraft.resources.ResourceKey
- ShipPhysics.java
- NeedleWalker
- Jelly
- MercuryTerrain
- VenusTerrain
- LightKite
- Floater
- CrustRaft
- SpaceRSJei.java
- Plan
- JovianDensity
- Ship
- GantryRenderer.java
- .at
- Piece
- ServerTests
- net.minecraft.world.entity.EntitySpawnReason
- net.minecraft.world.level.levelgen.structure.BoundingBox
- WinchCage
- EmberStar
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- net.neoforged.neoforge.network.handling.IPayloadContext
- .register
- org.spongepowered.asm.mixin.Mixin
- TippingSlab
- SuitSlot
- CallistoBase.java
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- net.minecraft.world.entity.Entity
- EuropaStationLayout
- VenusVolcanoes
- ShipRenderer.java
- net.minecraft.server.level.ServerPlayer
- FilingSwarm
- SpaceRS.java
- CinderHoop
- HarbourLayout
- HarbourLayoutTest
- DuneSkiff
- JupiterAir
- DustStormFx
- Piece
- IceMineLayout
- net.neoforged.neoforge.transfer.fluid.FluidResource
- PumpjackBlockEntity
- CallistoBaseLayout
- Slinger
- .of
- .postProcess
- net.minecraft.core.Direction
- .SpaceRS
- PhobosTerrain
- GantryScreen
- Eater
- DeepEater
- RefineryLayout
- GanymedeMob
- CableBlock
- IoObservatoryLayout
- RingTerrain
- Part
- ShipPhysics
- DriftRock
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- JetpackLayer.java
- GeneratorBlockEntity.java
- ContainerData
- net.minecraft.world.level.material.Fluid
- ElectrolyzerBlockEntity
- org.joml.Vector3d
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- CelestialBody
- .fbm
- Kind
- .hash
- Weightless
- TankerWreckLayout
- .postProcess
- CanyonPiper
- RigBlockEntity
- VentCrab
- .toSystem
- ElectrolyzerBlockEntity.java
- JovianDensity.java
- RefineryBlockEntity
- .block
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- Samara
- .registerGoals
- ClientShips.java
- .azimuth
- EchoHunter
- PlumeColony
- net.neoforged.neoforge.entity.PartEntity
- Act
- Shipyard.java
- net.minecraft.world.damagesource.DamageSource
- EuropaDensity
- RingDensity
- Lurker
- MarsCaves
- Nav
- Kind
- TitanDensity
- VenusSkyFx
- TitanSkyFx
- Arm
- .block
- ModernGui
- .bump
- .axis
- IoObservatoryLayoutTest
- CallistoDensity
- ShipHud
- Kind
- LowGravity
- Temperature
- Burrower
- HarbourLight
- VenusProbe
- Moth
- org.joml.Quaterniondc
- NoiseBasedChunkGeneratorMixin.java
- Aim
- .postProcess
- Picture
- FuelTankBlockEntity
- PlayerListMixin.java
- .want
- .at
- SphereMap
- org.spongepowered.asm.mixin.gen.Accessor
- Content
- net.minecraft.client.renderer.entity.state.EntityRenderState
- IrisMixin.java
- EntityMixin
- .sampleVolume
- .height
- MirrorBeetle
- LurkGoal
- Ball
- ElectrolyzerScreen
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 334 edges
2. `Kind` - 118 edges
3. `Ship` - 99 edges
4. `Kind` - 91 edges
5. `Kind` - 90 edges
6. `Kind` - 87 edges
7. `JupiterArt` - 87 edges
8. `Kind` - 82 edges
9. `Kind` - 81 edges
10. `SpaceRS` - 79 edges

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

## Communities (234 total, 133 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (8): Frame, RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.04
Nodes (42): SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG (+34 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "com.mojang.serialization.MapCodec"
Cohesion: 0.09
Nodes (10): Piece, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature (+2 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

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

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (23): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity (+15 more)

### Community 27 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (7): AshClump, Ember, LookControl, LookControl, Shard, Seat, DustWebBlock

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 32 - "CraterLeaper"
Cohesion: 0.05
Nodes (5): CraterLeaper, FrostTick, KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (6): GantryHologram, Holo, ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (9): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, FreighterWreckLayoutTest, IoTerrainTest (+1 more)

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (18): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+10 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (13): OxygenCandleItem, LightningCollectorBlock, PortBlock, FusionReactorBlock, RefineryBurnerBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock (+5 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.07
Nodes (21): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+13 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (5): BolasRenderer, KiteRenderer, KrakenRenderer, NeedleRenderer, SlingerRenderer

### Community 45 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.05
Nodes (12): Air, OilField, CloudStation, FreighterWreck, IceMine, IceStation, IoObservatory, Jupiter (+4 more)

### Community 46 - "ShipPhysics.java"
Cohesion: 0.05
Nodes (3): OxygenGeneratorBlockEntity, ServerGamePacketListenerAccessor, SawConsoleBlock

### Community 48 - "Jelly"
Cohesion: 0.07
Nodes (3): VenusMob, Jelly, Ray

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
Cohesion: 0.13
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 58 - "Ship"
Cohesion: 0.05
Nodes (8): JupiterHazards, Pose, Reentry, RingHazards, Ship, Ride, Move, PoseTest

### Community 59 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (6): GantryRenderer, GeothermalRenderer, SpaceRSClient, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>, GeothermalBlockEntity

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 62 - "ServerTests"
Cohesion: 0.08
Nodes (3): MothTests, ServerTests, Test

### Community 63 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.07
Nodes (4): MarsMob, Weaver, MercuryMob, Strider

### Community 64 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.07
Nodes (4): Piece, Piece, Piece, Piece

### Community 65 - "WinchCage"
Cohesion: 0.08
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 67 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (4): EngineSound, MachineScreen, SurveyScreen, MachinePayload

### Community 71 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.09
Nodes (11): BaseFireBlockMixin, ChunkGeneratorMixin, ContainerOpenersCounterMixin, InventoryMenuMixin, LevelExtractorMixin, LevelMixin, ServerLevelMixin, SoundEngineMixin (+3 more)

### Community 73 - "SuitSlot"
Cohesion: 0.12
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, Slot, GeoArmorRendererMixin

### Community 75 - "Roller"
Cohesion: 0.09
Nodes (4): PhobosMob, Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.11
Nodes (3): HarbourLightFx, LiquidCapture, SpokeFx

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (10): DungeonMob, Guardian, Shade, Wisp, Wraith, Crawler, Drifter, Spitter (+2 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - "net.minecraft.world.entity.Entity"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 81 - "VenusVolcanoes"
Cohesion: 0.17
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): DriftRockRenderer, State, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.07
Nodes (5): GasScoop, RamTest, ShipSync, ShipyardData, Control

### Community 86 - "SpaceRS.java"
Cohesion: 0.07
Nodes (14): Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+6 more)

### Community 91 - "JupiterAir"
Cohesion: 0.08
Nodes (4): JupiterSkyFx, JUPITER, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.17
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 99 - ".of"
Cohesion: 0.06
Nodes (5): Heat, JetpackItem, Container, TankSlots, GasGiant

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.10
Nodes (6): CallistoBase, Piece, Site, BASE, OUTPOST, Piece

### Community 102 - ".SpaceRS"
Cohesion: 0.09
Nodes (8): EuropaMob, RiftEel, Post, CALLISTO, EUROPA, GANYMEDE, IO, Europa

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.08
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "DeepEater"
Cohesion: 0.04
Nodes (11): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, Hull (+3 more)

### Community 108 - "GanymedeMob"
Cohesion: 0.13
Nodes (10): GanymedeMob, Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH (+2 more)

### Community 109 - "CableBlock"
Cohesion: 0.09
Nodes (4): BatteryBlockEntity, CableBlock, Face, Net

### Community 111 - "RingTerrain"
Cohesion: 0.14
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.07
Nodes (10): Autopilot, Jump, RigidBody, ShipPhysics, Body, Contact, Engine, Hull (+2 more)

### Community 115 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.07
Nodes (14): CraterDensity, INSTANCE, POLE, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+6 more)

### Community 117 - "GeneratorBlockEntity.java"
Cohesion: 0.07
Nodes (4): GeneratorBlockEntity, CraneConsoleBlock, HarbourConsoleBlock, StationMachineBlockEntity

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (4): RingSky, SystemRenderer, Body, SkyRendererMixin

### Community 122 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.09
Nodes (10): Sampler, Sampler, Sampler, PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION (+2 more)

### Community 124 - "CelestialBody"
Cohesion: 0.14
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "Kind"
Cohesion: 0.12
Nodes (8): JupiterBuild, Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 130 - ".postProcess"
Cohesion: 0.07
Nodes (4): Harbour, Piece, HuygensProbe, Piece

### Community 135 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.06
Nodes (3): Multiblock, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 136 - "JovianDensity.java"
Cohesion: 0.11
Nodes (8): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule, Rule, Rule, RuleEvaluator

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, MultiPlayerGameModeMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 143 - ".registerGoals"
Cohesion: 0.06
Nodes (9): Mite, DrinkGoal, NearestAttackableTargetGoal<>, LookAtPlayerGoal, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, VentGoal (+1 more)

### Community 144 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Shipyard.java"
Cohesion: 0.13
Nodes (3): BlockItemMixin, ServerPlayerGameModeMixin, Shipyard

### Community 152 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.07
Nodes (3): Satellite, Part, Parted

### Community 154 - "EuropaDensity"
Cohesion: 0.13
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 155 - "RingDensity"
Cohesion: 0.17
Nodes (4): RingDensity, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 160 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 161 - "TitanDensity"
Cohesion: 0.15
Nodes (5): TitanDensity, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 163 - "TitanSkyFx"
Cohesion: 0.14
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 170 - "CallistoDensity"
Cohesion: 0.16
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 171 - "ShipHud"
Cohesion: 0.14
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 173 - "LowGravity"
Cohesion: 0.13
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 175 - "Burrower"
Cohesion: 0.09
Nodes (3): Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 178 - "Moth"
Cohesion: 0.08
Nodes (3): Moth, LightGoal, RestGoal

### Community 188 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 198 - ".at"
Cohesion: 0.15
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 200 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 204 - "Content"
Cohesion: 0.02
Nodes (13): Content, OxygenTankItem, SpaceSuitItem, TankMenu, CrudeOilBlock, BlueprintItem, ElectrolyzerMenu, Slot (+5 more)

### Community 209 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.09
Nodes (5): IslandRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, GeoEntityRenderer<T, EntityRenderState>, TrainRenderer

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

## Knowledge Gaps
- **640 isolated node(s):** `HAZE`, `AMMONIA`, `BROWN`, `WATER`, `FLOOR` (+635 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1416 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **133 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `com.mojang.serialization.MapCodec`, `net.minecraft.server.level.ServerLevel`, `.register`, `net.minecraft.world.entity.LivingEntity`, `SparkTrain`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.Level`, `GantryBlockEntity`, `MagicIsland`, `RiftSpanner`, `CraterLeaper`, `IoTerrain`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `LanternJelly`, `net.minecraft.world.phys.AABB`, `VentKraken`, `net.minecraft.resources.ResourceKey`, `ShipPhysics.java`, `NeedleWalker`, `Jelly`, `LightKite`, `Floater`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `GantryRenderer.java`, `net.minecraft.world.entity.EntitySpawnReason`, `WinchCage`, `EmberStar`, `TippingSlab`, `CallistoBase.java`, `Roller`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `ShipRenderer.java`, `mth`, `FilingSwarm`, `SpaceRS.java`, `CinderHoop`, `DuneSkiff`, `PumpjackBlockEntity`, `Slinger`, `.of`, `.SpaceRS`, `Eater`, `DeepEater`, `CableBlock`, `DriftRock`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `GeneratorBlockEntity.java`, `net.minecraft.world.level.material.Fluid`, `ElectrolyzerBlockEntity`, `CanyonPiper`, `VentCrab`, `ElectrolyzerBlockEntity.java`, `JovianDensity.java`, `RefineryBlockEntity`, `Samara`, `.registerGoals`, `EchoHunter`, `PlumeColony`, `ServerTests.java`, `net.minecraft.world.damagesource.DamageSource`, `Lurker`, `Burrower`, `Moth`, `FuelTankBlockEntity`, `MirrorBeetle`?**
  _High betweenness centrality (0.172) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `HAZE`, `AMMONIA`, `BROWN` to the rest of the system?**
  _640 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `CallistoBase.java`, `IceMineLayout`, `net.minecraft.core.Direction`, `Kind`, `.at`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.08658536585365853 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `CallistoBase.java`, `IoObservatoryLayout`, `Kind`, `.postProcess`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._