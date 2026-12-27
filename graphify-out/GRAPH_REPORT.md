# Graph Report - SpaceRS  (2026-12-27)

## Corpus Check
- 458 files · ~430,740 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8837 nodes · 30942 edges · 280 communities (128 shown, 152 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1923 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `a51abc3a`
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
- Content.java
- Reg
- Kind
- MirrorImage
- RiftSpanner
- net.minecraft.server.level.ServerLevel
- Kind
- org.junit.jupiter.api.Test
- Art
- Content
- Kind
- net.minecraft.server.level.ServerPlayer
- Kind
- ShepherdMoon
- Organist
- net.minecraft.world.level.levelgen.densityfunction.SamplerContext
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- CelestialBody
- LanternJelly
- Eater
- MarsTerrain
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
- .smooth
- VenusTerrain
- ThroneHallLayout
- SeaTrident
- LightKite
- FluidStore
- SpaceRSJei.java
- Plan
- .tick
- CelestialBody.java
- RefineryBlockEntity
- .at
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.level.Level
- NeoPlatform.java
- SkeletonLayout
- CallistoBaseLayout
- NavScreen.java
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneSkyFx
- org.joml.Vector3d
- .SpaceRSNeoForge
- Kind
- net.minecraft.sounds.SoundEvent
- GhostShip.java
- SpaceRSClient.java
- com.mojang.blaze3d.vertex.VertexConsumer
- TritonGeysers
- SuitPanel.java
- TritonSkyFx
- Ship
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- CrustRaft
- RefineryItems
- SpaceRSNeoForgeClient.java
- com.mojang.serialization.MapCodec
- SphereMap
- EmberStar
- SaturnSkyFx
- ElectrolyzerBlockEntity
- JupiterAir
- move
- .get
- FuelTankBlockEntity
- UranusDensity
- TitanSkyFx
- Moth
- .hash
- SpaceRSFluid
- JovianDensity
- .register
- TippingSlab
- PhobosTerrain
- GantryScreen
- GeneratorBlockEntity.java
- JupiterMob
- RefineryLayout
- GanymedeTerrain
- Hurled
- Weightless
- RingTerrain
- GeothermalBlockEntity
- net.minecraft.world.phys.AABB
- RigBlockEntity
- Jelly
- .of
- IoTerrain
- DuneSkiff
- EngineSound
- MarsDensity
- Layer
- Toppler
- StationMachineBlockEntity
- net.minecraft.nbt.CompoundTag
- .fbm
- SpaceSuitItem.java
- net.minecraft.client.renderer.entity.state.EntityRenderState
- FluidSpec
- EuropaStationLayout
- net.minecraft.world.entity.EntityDimensions
- IceMineLayout
- PlumeColony
- CraterLeaper
- ShieldFx
- DiverLayout
- Triton
- .at
- org.spongepowered.asm.mixin.Mixin
- RiftEel
- Part
- UranusBuildsTest
- Part
- .at
- net.minecraft.resources.ResourceKey
- Fog
- SpaceRSClient
- net.minecraft.world.entity.LivingEntity
- Act
- LowGravity
- Act
- .postProcess
- net.minecraft.core.BlockPos
- JetpackLayer.java
- .height
- Nav
- VentCrab
- Hippocamp
- NoiseBasedChunkGeneratorMixin.java
- Ball
- Slinger
- DriftRock
- MercuryTerrain
- com.geckolib.animatable.instance.AnimatableInstanceCache
- RingDensity
- VenusDensity
- EuropaDensity
- OxygenGeneratorBlockEntity.java
- .postProcess
- .postProcess
- SeaGod
- Temperature
- SpaceRS.java
- SparkTrain
- OrganistArm
- net.minecraft.world.item.Item
- .azimuth
- net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
- Samara
- net.minecraft.world.phys.Vec3
- CallistoDensity
- .toSystem
- .postProcess
- .top
- SuitSlot
- .extractBackground
- MachinePayload
- Hoist
- TitanDensity
- TritonDensity
- SpaceRSNeoForge.java
- .block
- DriftStationLayout
- mth
- BodyPart
- EuropaStationLayoutTest
- .rings
- net.minecraft.resources.Identifier
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- PhobosDensity
- FilingSwarm
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- Part
- GanymedeMob
- VentGoal
- Piece
- LurkGoal
- WinchCage
- net.minecraft.network.chat.Component
- SeismicBlockEntity
- Seat
- NeptuneIce
- CallistoBaseLayoutTest
- ThroneHallLayoutTest
- RefineryBurnerBlock
- IoMob
- GasGiant
- VoyagerLayout
- .block
- Picture
- .LivelyRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 414 edges
2. `JupiterArt` - 154 edges
3. `Ship` - 132 edges
4. `Kind` - 125 edges
5. `SeaGod` - 98 edges
6. `Kind` - 98 edges
7. `Kind` - 97 edges
8. `SpaceRS` - 96 edges
9. `Kind` - 94 edges
10. `Kind` - 91 edges

## Surprising Connections (you probably didn't know these)
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java

## Import Cycles
- None detected.

## Communities (280 total, 152 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (85): HarbourLayout, Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS (+77 more)

### Community 4 - ".middle"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.04
Nodes (42): SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG (+34 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (99): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+91 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 16 - "HullSitter"
Cohesion: 0.10
Nodes (3): HullSitter, FrontRider, Rivetling

### Community 17 - "Content.java"
Cohesion: 0.06
Nodes (3): CrudeOilBlock, Multipart, Ride

### Community 18 - "Reg"
Cohesion: 0.08
Nodes (6): MothTests, Reg, Registrar, Blocks, Components, Items

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 22 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.04
Nodes (8): StormLeviathan, UranusMob, GasScoop, Rivets, Seat, IoVolcanoes, Lump, VenusVolcanoes

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (12): Impulse, Thrust, ApproachTest, ImpulseTest, JumpTest, MoonSkyTest, ThrustTest, CallistoTerrainTest (+4 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "Content"
Cohesion: 0.02
Nodes (34): Content, OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, EnergyStore, Ports, BatteryBlock (+26 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.08
Nodes (3): GantryBlockEntity, ShipSync, Control

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 31 - "Organist"
Cohesion: 0.04
Nodes (11): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+3 more)

### Community 32 - "net.minecraft.world.level.levelgen.densityfunction.SamplerContext"
Cohesion: 0.15
Nodes (4): RuleEvaluator, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (17): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+9 more)

### Community 35 - "CelestialBody"
Cohesion: 0.11
Nodes (3): EnvironmentAttributeSystemMixin, CelestialBody, Space

### Community 37 - "Eater"
Cohesion: 0.05
Nodes (7): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Strider

### Community 38 - "MarsTerrain"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - ".attributes"
Cohesion: 0.02
Nodes (5): DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Floater, Hunter

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.06
Nodes (4): FabricPlatform, TankSlots, Platform, Holder

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "DungeonMob"
Cohesion: 0.04
Nodes (13): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Spitter, Lurker (+5 more)

### Community 49 - ".smooth"
Cohesion: 0.19
Nodes (10): TritonTerrain, Column, Ground, CLEAR, DUSTED, ICE, LAVA, NITROGEN (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (4): VenusTerrain, Spot, Vent, VenusTerrainTest

### Community 52 - "SeaTrident"
Cohesion: 0.09
Nodes (7): SeaTrident, State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 54 - "FluidStore"
Cohesion: 0.13
Nodes (4): Tank, Tank, FluidStore, Held

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - ".tick"
Cohesion: 0.17
Nodes (3): JupiterHazards, Reentry, UranusHazards

### Community 58 - "CelestialBody.java"
Cohesion: 0.16
Nodes (3): Site, BASE, OUTPOST

### Community 60 - ".at"
Cohesion: 0.38
Nodes (3): CallistoTerrain, Crater, Point

### Community 61 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.15
Nodes (4): FabricFluids, Heavy, Heavy, Heavy

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (16): OxygenCandleItem, OxygenTankItem, Stores, Holder, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, Post (+8 more)

### Community 63 - "NeoPlatform.java"
Cohesion: 0.10
Nodes (4): NeoFluids, Methane, NeoPlatform, CrudeOil

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 66 - "NavScreen.java"
Cohesion: 0.07
Nodes (6): ElectrolyzerMenu, Slot, Slot, Slot, NavMenu, ContainerData

### Community 67 - "Siren"
Cohesion: 0.06
Nodes (3): Clinger, Shroud, Siren

### Community 69 - "NeptuneSkyFx"
Cohesion: 0.06
Nodes (6): HarbourLightFx, NeptuneSkyFx, Submission, NeptuneMob, NEPTUNE, Spot

### Community 70 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (5): RingSky, SystemRenderer, Body, SkyRendererMixin, Approach

### Community 72 - "Kind"
Cohesion: 0.06
Nodes (30): Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE, REFINERY (+22 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (8): Satellite, IceSwarmer, MarsMob, Crawler, Drifter, Brood, FrostEater, Runner

### Community 74 - "GhostShip.java"
Cohesion: 0.11
Nodes (14): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, Kind, AIR (+6 more)

### Community 75 - "SpaceRSClient.java"
Cohesion: 0.06
Nodes (6): SpaceRSClient.Renderers, ElectrolyzerRenderer, GeoEntityRenderer<T, EntityRenderState>, Renderers, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 77 - "TritonGeysers"
Cohesion: 0.15
Nodes (5): TritonGeysers, Fan, Vent, TritonGeysersTest, TritonTerrainTest

### Community 78 - "SuitPanel.java"
Cohesion: 0.13
Nodes (4): SuitPanel, TankScreen, Tab, AbstractContainerScreenAccessor

### Community 79 - "TritonSkyFx"
Cohesion: 0.17
Nodes (3): TritonSkyFx, Knot, Roar

### Community 80 - "Ship"
Cohesion: 0.06
Nodes (7): GhostShip, Pose, RamTest, Ship, Ride, Move, PoseTest

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.06
Nodes (6): Content.Spawns, Spawns, PhobosMob, Leaper, Roller, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.06
Nodes (8): DriftRockRenderer, State, GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 86 - "com.mojang.serialization.MapCodec"
Cohesion: 0.05
Nodes (21): ChunkGeneratorMixin, Piece, Look, AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature (+13 more)

### Community 87 - "SphereMap"
Cohesion: 0.17
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 89 - "SaturnSkyFx"
Cohesion: 0.08
Nodes (4): SaturnSkyFx, Brush, SaturnAir, SaturnAirTest

### Community 91 - "JupiterAir"
Cohesion: 0.06
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.09
Nodes (7): DustStormFx, Devil, Howl, Glimmer, move(), Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.08
Nodes (3): FabricTests, ServerTests, Test

### Community 95 - "UranusDensity"
Cohesion: 0.11
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 96 - "TitanSkyFx"
Cohesion: 0.19
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 97 - "Moth"
Cohesion: 0.09
Nodes (3): Moth, LightGoal, RestGoal

### Community 99 - "SpaceRSFluid"
Cohesion: 0.10
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 100 - "JovianDensity"
Cohesion: 0.12
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Sampler

### Community 106 - "JupiterMob"
Cohesion: 0.05
Nodes (8): JupiterMob, AuroraWraith, Flier, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>, Hull, LightningEel

### Community 108 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 109 - "Hurled"
Cohesion: 0.12
Nodes (4): Hurled, DefaultedEntityGeoModel<T>, Steed, Trident

### Community 110 - "Weightless"
Cohesion: 0.14
Nodes (3): Push, Weightless, PushTest

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (11): Autopilot, RigidBody, RingHazards, ShipPhysics, Body, Contact, Engine, Hull (+3 more)

### Community 115 - "Jelly"
Cohesion: 0.06
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 116 - ".of"
Cohesion: 0.11
Nodes (3): Air, JetpackItem, Container

### Community 117 - "IoTerrain"
Cohesion: 0.09
Nodes (17): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+9 more)

### Community 120 - "MarsDensity"
Cohesion: 0.15
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 121 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 122 - "Toppler"
Cohesion: 0.06
Nodes (13): Toppler, Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST (+5 more)

### Community 123 - "StationMachineBlockEntity"
Cohesion: 0.05
Nodes (10): FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, HydrophoneBlock, IceFurnaceBlock, SawConsoleBlock, SonarBlock (+2 more)

### Community 124 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (8): DriftStation, Piece, Piece, Piece, Piece, Piece, ListeningPost, Piece

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.07
Nodes (11): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SeaGodRenderer (+3 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.04
Nodes (9): CallistoMob, CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim (+1 more)

### Community 135 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 137 - "Triton"
Cohesion: 0.20
Nodes (3): Triton, Blow, Jet

### Community 138 - ".at"
Cohesion: 0.31
Nodes (3): UranusTerrain, Column, Span

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.03
Nodes (36): LevelMixin, PlayerMixin, ProjectileUtilMixin, ServerLevelMixin, ServerPlayerMixin, ClientShips, Entry, AbstractArrowMixin (+28 more)

### Community 140 - "RiftEel"
Cohesion: 0.07
Nodes (6): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl, Europa

### Community 145 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.04
Nodes (14): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, IceMine, IceStation, IoObservatory (+6 more)

### Community 146 - "Fog"
Cohesion: 0.15
Nodes (4): Fog, UranusSkyFx, VenusSkyFx, FogRendererMixin

### Community 147 - "SpaceRSClient"
Cohesion: 0.07
Nodes (10): SpaceRSClient.Receivers, GantryHologram, Holo, SpaceRSClient, Extraction, Fluids, Menus, Particles (+2 more)

### Community 148 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (8): HumanoidMobRendererMixin, LivingEntityMixin, AshClump, Ember, Hopper, Shard, Hooks, Breath

### Community 149 - "Act"
Cohesion: 0.13
Nodes (14): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+6 more)

### Community 150 - "LowGravity"
Cohesion: 0.15
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 152 - ".postProcess"
Cohesion: 0.14
Nodes (3): Frame, Piece, Piece

### Community 153 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (15): FabricStores, Ports, NeoStores, Cable, Ports, PumpjackBlockEntity, CableBlock, Face (+7 more)

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 164 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 165 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.03
Nodes (7): Sinkling, Newt, Weaver, SeaSteed, Entity, JumpDriveBlockEntity, Entity

### Community 166 - "RingDensity"
Cohesion: 0.14
Nodes (6): RingDensity, DRIFT_ICE_BLOCK, DRIFT_ICE_SOLID, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 167 - "VenusDensity"
Cohesion: 0.20
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 168 - "EuropaDensity"
Cohesion: 0.13
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 171 - ".postProcess"
Cohesion: 0.08
Nodes (5): Harbour, Piece, HuygensProbe, Piece, Piece

### Community 175 - "SpaceRS.java"
Cohesion: 0.04
Nodes (25): Hooks.Payloads, Heat, TankMenu, Open, Slot, SurveyPayload, Payloads, Net (+17 more)

### Community 177 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 180 - "net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant"
Cohesion: 0.13
Nodes (4): Move, JetpackTank, Droplets, DropletsTest

### Community 182 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (5): AbstractInterpolationHandlerMixin, ServerGamePacketListenerAccessor, SteppedInterpolationDataAccessor, IceBorer, RidingInterpolation

### Community 183 - "CallistoDensity"
Cohesion: 0.17
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 192 - "SuitSlot"
Cohesion: 0.15
Nodes (4): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin

### Community 200 - "TitanDensity"
Cohesion: 0.15
Nodes (5): TitanDensity, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 201 - "TritonDensity"
Cohesion: 0.15
Nodes (5): TritonDensity, Sampler, TRITON_GROUND, TRITON_HEIGHT, TRITON_REGION

### Community 223 - "DriftStationLayout"
Cohesion: 0.12
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 224 - "mth"
Cohesion: 0.06
Nodes (8): Mars, Neptune, NeptuneAir, SaturnRings, Spokes, Titan, Uranus, UranusAir

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.09
Nodes (5): SpaceRSClient.HudLayers, ShipHud, HudLayers, JumpCost, NavComputerBlockEntity

### Community 230 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.14
Nodes (6): CraterDensity, INSTANCE, POLE, MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION

### Community 232 - "PhobosDensity"
Cohesion: 0.15
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 237 - "FilingSwarm"
Cohesion: 0.08
Nodes (3): ItemEntityMixin, FilingSwarm, Methane

### Community 248 - "WinchCage"
Cohesion: 0.08
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 249 - "net.minecraft.network.chat.Component"
Cohesion: 0.07
Nodes (3): Cable, Energy, Energy

### Community 277 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **857 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+852 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1858 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **152 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `.middle`, `Core`, `HullSitter`, `Content.java`, `Reg`, `MirrorImage`, `RiftSpanner`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.server.level.ServerPlayer`, `ShepherdMoon`, `Organist`, `net.minecraft.world.level.levelgen.densityfunction.SamplerContext`, `net.minecraft.client.multiplayer.ClientLevel`, `LanternJelly`, `Eater`, `CleopatraGuardian`, `.attributes`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `SeaTrident`, `LightKite`, `SpaceRSJei.java`, `RefineryBlockEntity`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.Level`, `NavScreen.java`, `Siren`, `.SpaceRSNeoForge`, `net.minecraft.sounds.SoundEvent`, `GhostShip.java`, `SpaceRSClient.java`, `SuitPanel.java`, `Ship`, `net.minecraft.world.entity.EntityType`, `ShipRenderer.java`, `CrustRaft`, `RefineryItems`, `com.mojang.serialization.MapCodec`, `EmberStar`, `ElectrolyzerBlockEntity`, `.get`, `FuelTankBlockEntity`, `Moth`, `TippingSlab`, `GeneratorBlockEntity.java`, `JupiterMob`, `GeothermalBlockEntity`, `Jelly`, `.of`, `DuneSkiff`, `Toppler`, `StationMachineBlockEntity`, `SpaceSuitItem.java`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `FluidSpec`, `net.minecraft.world.entity.EntityDimensions`, `PlumeColony`, `CraterLeaper`, `org.spongepowered.asm.mixin.Mixin`, `RiftEel`, `net.minecraft.resources.ResourceKey`, `SpaceRSClient`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.core.BlockPos`, `VentCrab`, `Hippocamp`, `Slinger`, `DriftRock`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `OxygenGeneratorBlockEntity.java`, `SeaGod`, `SpaceRS.java`, `SparkTrain`, `net.minecraft.world.item.Item`, `net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant`, `Samara`, `net.minecraft.world.phys.Vec3`, `Hoist`, `SpaceRSNeoForge.java`, `mth`, `net.minecraft.resources.Identifier`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `FilingSwarm`, `WinchCage`, `SeismicBlockEntity`, `Seat`, `RefineryBurnerBlock`?**
  _High betweenness centrality (0.180) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _857 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `Content.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `.hash`, `RefineryLayout`, `net.minecraft.nbt.CompoundTag`, `DiverLayout`, `UranusBuildsTest`, `net.minecraft.resources.ResourceKey`, `.postProcess`, `VoyagerLayout`, `.block`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.0990990990990991 - nodes in this community are weakly interconnected._
- **Why does `MarsTerrain` connect `MarsTerrain` to `ServerTests.java`, `Content.java`, `CatcherLayout`, `.smooth`, `.fbm`, `mth`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._