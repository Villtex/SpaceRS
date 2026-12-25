# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 422 files · ~378,317 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7941 nodes · 27225 edges · 268 communities (112 shown, 156 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1695 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `6c100e90`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- Bolas
- Kind
- JupiterArt
- .at
- Kind
- SpaceRSFabricClient.java
- Writer
- Kind
- Core
- com.geckolib.animatable.instance.AnimatableInstanceCache
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- StormLeviathan
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- de.spacers.platform.BodyPart
- Organist
- Moth
- Kind
- LanternJelly
- ApproachTest
- JumpDriveBlockEntity
- StationMachineBlockEntity
- .smooth
- CleopatraGuardian
- net.minecraft.sounds.SoundEvent
- Art
- LowGravity
- net.minecraft.server.level.ServerPlayer
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- DungeonMob
- SaturnAir
- VenusTerrain
- org.joml.Vector3d
- EntityMixin.java
- .postProcess
- SpaceRS.java
- SpaceRSJei.java
- Plan
- net.minecraft.world.entity.EntitySpawnReason
- Ship
- Piece
- .at
- DustParticles.java
- net.minecraft.world.level.Level
- net.minecraft.client.particle.SpriteSet
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.resources.Identifier
- org.jspecify.annotations.Nullable
- .get
- list
- .amount
- CallistoBaseLayout
- net.minecraft.util.RandomSource
- Roller
- Payload
- JupiterMob
- TankScreen.java
- MirrorBeetle
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- SpaceRSFabric.java
- com.mojang.serialization.MapCodec
- FabricStores
- HarbourLayout
- .SpaceRSNeoForge
- FluidStore
- JupiterAir
- DustStormFx
- .get
- Floater
- .tick
- DuneSkiff
- SphereMap
- Piece
- net.minecraft.world.level.material.Fluid
- Shard
- Content
- net.minecraft.world.phys.Vec3
- PhobosTerrain
- GantryScreen
- Eater
- RefineryLayout
- GanymedeTerrain
- .hash
- CinderHoop
- RingTerrain
- Body
- ShipPhysics
- RiftEel
- GeneratorBlockEntity.java
- .of
- IoTerrain
- CanyonPiper
- Lurker
- net.minecraft.world.entity.Entity
- CelestialBody
- net.minecraft.server.level.ServerLevel
- LightKite
- .terrainSalts
- .fbm
- net.minecraft.client.multiplayer.ClientLevel
- net.minecraft.world.phys.AABB
- GanymedeMob
- Arm
- EuropaStationLayout
- EmberStar
- IceMineLayout
- DeepEater
- KnobLurker
- SeismicBlockEntity
- DiverLayout
- IceStationLayout
- .at
- org.spongepowered.asm.mixin.injection.Inject
- ElectrolyzerBlockEntity
- Worm
- UranusBuildsTest
- Piece
- IceMineLayoutTest
- PlumeColony
- Fog
- SpaceRSClient
- RefineryItems
- RigidBody
- RigBlockEntity
- net.minecraft.core.BlockPos
- Piece
- Slinger
- JetpackLayer.java
- Part
- ShieldFx
- Nav
- Act
- IoObservatoryLayout
- .at
- SpaceRSClient.java
- DriftRock
- MercuryTerrain
- SulfurMineLayoutTest
- ShipSync.java
- SuitSlot
- VentCrab
- BodyPart
- ListeningPostLayout
- MarsCaves
- ShipRenderer
- Temperature
- GeothermalBlockEntity
- Shard.java
- .tick
- HarbourLayoutTest
- Layer
- Tank
- CloudStationLayout
- Burrower
- .azimuth
- Act
- IceStation
- RefineryBlockEntity.java
- ListeningPostLayoutTest
- net.minecraft.client.particle.ParticleProvider
- .toSystem
- LivingEntityMixin
- CallistoBaseLayoutTest
- move
- net.minecraft.network.chat.Component
- RingTerrainTest
- Kind
- fabric/mixin/ServerLevelMixin.java
- NoiseBasedChunkGeneratorMixin.java
- EuropaStationLayoutTest
- ShipyardData
- IoObservatoryLayoutTest
- JumpCost
- .block
- Picture
- SulfurMineLayout
- FilingSwarm
- .tick
- .frontBlocks
- LurkGoal
- .kind
- VentGoal
- net.minecraft.client.renderer.entity.state.EntityRenderState
- SurveyScreen
- Ball
- EnergyStore
- TransitionPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 383 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 117 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 89 edges
6. `ServerTests` - 79 edges
7. `VentKraken` - 76 edges
8. `Toppler` - 72 edges
9. `Organist` - 71 edges
10. `Kind` - 70 edges

## Surprising Connections (you probably didn't know these)
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java

## Import Cycles
- None detected.

## Communities (268 total, 156 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.05
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.05
Nodes (9): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.07
Nodes (21): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler, EuropaTerrain, Bed (+13 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "TippingSlab"
Cohesion: 0.08
Nodes (3): Part, Parted, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (16): Impulse, Thrust, CassiniLayout, Kind, CASSINI, CATCHER, DIVER, LIGHTNING (+8 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (29): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+21 more)

### Community 27 - "Reg"
Cohesion: 0.09
Nodes (6): FabricTests, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Organist"
Cohesion: 0.04
Nodes (14): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+6 more)

### Community 32 - "Moth"
Cohesion: 0.09
Nodes (3): Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 36 - "JumpDriveBlockEntity"
Cohesion: 0.07
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 37 - "StationMachineBlockEntity"
Cohesion: 0.07
Nodes (8): CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, JupiterBuild, Piece, SawConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (11): CraterLeaper, Wisp, AuroraWraith, IceSwarmer, MarsMob, Crawler, Drifter, Newt (+3 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "LowGravity"
Cohesion: 0.13
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 43 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.05
Nodes (7): FabricPlatform, TankSlots, NeoPlatform, Platform, Holder, RidePayload, ShipSync

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "NeedleWalker"
Cohesion: 0.07
Nodes (3): IoMob, NeedleWalker, Part

### Community 48 - "DungeonMob"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wraith, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomStrollGoal

### Community 49 - "SaturnAir"
Cohesion: 0.11
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (7): RingSky, LiquidCapture, SystemRenderer, Body, Push, SkyRendererMixin, PushTest

### Community 52 - "EntityMixin.java"
Cohesion: 0.11
Nodes (5): ItemEntityMixin, AbstractInterpolationHandlerMixin, EntityMixin, PlayerListMixin, RidingInterpolation

### Community 54 - "SpaceRS.java"
Cohesion: 0.10
Nodes (11): SurveyPayload, Net, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+3 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.11
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.08
Nodes (3): Weaver, MercuryMob, Strider

### Community 58 - "Ship"
Cohesion: 0.07
Nodes (6): Pose, Ship, Ride, Shipyard, Move, PoseTest

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "DustParticles.java"
Cohesion: 0.11
Nodes (5): DustParticles, Cloud, Grain, Spoke, Swirl

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (18): OxygenCandleItem, Stores, Holder, PortBlock, FusionReactorBlock, CleopatraAltarBlock, DirectionFinderBlock, Post (+10 more)

### Community 63 - "net.minecraft.client.particle.SpriteSet"
Cohesion: 0.11
Nodes (7): LavaParticles, Blob, Fountain, Gas, Plume, Puff, Umbrella

### Community 64 - "SkeletonLayout"
Cohesion: 0.11
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.08
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 70 - ".get"
Cohesion: 0.11
Nodes (3): RamTest, ShipCommands, Control

### Community 71 - "list"
Cohesion: 0.06
Nodes (8): GasGiant, Mars, Saturn, SaturnRings, Spokes, Titan, Uranus, UranusAir

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (26): AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece, FreighterWreck, Piece (+18 more)

### Community 75 - "Roller"
Cohesion: 0.08
Nodes (3): Hopper, Leaper, Roller

### Community 77 - "JupiterMob"
Cohesion: 0.11
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 78 - "TankScreen.java"
Cohesion: 0.07
Nodes (8): MachineScreen, SuitPanel, TankScreen, Tab, TankMenu, Open, Slot, AbstractContainerScreenAccessor

### Community 80 - "MirrorBeetle"
Cohesion: 0.10
Nodes (3): MirrorBeetle, Aim, Flee

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.14
Nodes (3): Spawns, PhobosMob, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (3): DriftRockRenderer, State, GantryRenderer

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.03
Nodes (3): MothTests, SpaceRSNeoForge, SpaceRSNeoForgeClient

### Community 86 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (52): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+44 more)

### Community 87 - "FabricStores"
Cohesion: 0.14
Nodes (4): FabricStores, Cable, Energy, Move

### Community 89 - ".SpaceRSNeoForge"
Cohesion: 0.09
Nodes (5): Hooks.Payloads, NeoFluids, Methane, StoreTests, Payloads

### Community 90 - "FluidStore"
Cohesion: 0.08
Nodes (4): JetpackTank, Tank, RefineryBlockEntity, FluidStore

### Community 91 - "JupiterAir"
Cohesion: 0.08
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - ".tick"
Cohesion: 0.17
Nodes (3): JupiterHazards, RingHazards, UranusHazards

### Community 97 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 98 - "Piece"
Cohesion: 0.18
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.07
Nodes (7): FabricFluids, Heavy, Heavy, Heavy, SpaceRSFluid, Flowing, Source

### Community 101 - "Content"
Cohesion: 0.04
Nodes (10): Content, OxygenTankItem, CrudeOilBlock, FluidSpec, FuelTankBlockEntity, DustWebBlock, NearTubeFilter, PolarFilter (+2 more)

### Community 102 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (9): Frame, Air, Heat, CrustRaft, Hooks, Breath, CrudeOil, Jupiter (+1 more)

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 108 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "Body"
Cohesion: 0.16
Nodes (3): Autopilot, Jump, Body

### Community 113 - "ShipPhysics"
Cohesion: 0.14
Nodes (4): ShipPhysics, Contact, Hull, Parts

### Community 114 - "RiftEel"
Cohesion: 0.06
Nodes (6): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl, Europa

### Community 117 - "IoTerrain"
Cohesion: 0.10
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 118 - "CanyonPiper"
Cohesion: 0.07
Nodes (3): TitanMob, CanyonPiper, Samara

### Community 119 - "Lurker"
Cohesion: 0.04
Nodes (6): Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, Ray, WaterAvoidingRandomFlyingGoal

### Community 120 - "net.minecraft.world.entity.Entity"
Cohesion: 0.06
Nodes (14): PlayerMixin, ProjectileUtilMixin, ServerPlayerMixin, AbstractArrowMixin, BlockItemMixin, ClientPacketListenerMixin, ContainerOpenersCounterMixin, ItemMixin (+6 more)

### Community 121 - "CelestialBody"
Cohesion: 0.09
Nodes (5): ShipHud, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 122 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.05
Nodes (5): Toppler, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 125 - ".fbm"
Cohesion: 0.12
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.08
Nodes (9): ClientShips, Entry, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin, ParticleMixin, SoundEngineMixin (+1 more)

### Community 128 - "GanymedeMob"
Cohesion: 0.08
Nodes (10): GanymedeMob, UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION (+2 more)

### Community 133 - "DeepEater"
Cohesion: 0.04
Nodes (8): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel, Sinkling

### Community 134 - "KnobLurker"
Cohesion: 0.08
Nodes (5): CallistoMob, FrostTick, KnobLurker, Folded, GoHome

### Community 138 - ".at"
Cohesion: 0.09
Nodes (13): UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT (+5 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.06
Nodes (10): LevelMixin, BaseFireBlockMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, LevelMixin, PlayerChunkSenderMixin (+2 more)

### Community 146 - "Fog"
Cohesion: 0.08
Nodes (8): Fog, Submission, TitanSkyFx, UranusSkyFx, VenusSkyFx, FogRendererMixin, TitanAir, TitanAirTest

### Community 147 - "SpaceRSClient"
Cohesion: 0.06
Nodes (12): SpaceRSClient.Receivers, EngineSound, GantryHologram, Holo, SpaceRSClient, Extraction, Fluids, HudLayers (+4 more)

### Community 151 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (10): Ports, OxygenGeneratorBlockEntity, NeoStores, BatteryBlockEntity, CableBlock, Face, Taker, Multiblock (+2 more)

### Community 156 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 158 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 161 - ".at"
Cohesion: 0.14
Nodes (3): SpokeFx, LightningCollectorBlock, SpokesTest

### Community 162 - "SpaceRSClient.java"
Cohesion: 0.06
Nodes (6): SpaceRSClient.Renderers, ElectrolyzerRenderer, GeoEntityRenderer<T, EntityRenderState>, Renderers, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 164 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 167 - "SuitSlot"
Cohesion: 0.12
Nodes (4): DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 172 - "MarsCaves"
Cohesion: 0.25
Nodes (3): MarsCaves, Sampler, MarsCavesTest

### Community 173 - "ShipRenderer"
Cohesion: 0.25
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.09
Nodes (5): Tank, JetpackTank, Droplets, Held, DropletsTest

### Community 182 - "Burrower"
Cohesion: 0.09
Nodes (3): Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 183 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 185 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 193 - "net.minecraft.client.particle.ParticleProvider"
Cohesion: 0.19
Nodes (3): SpaceRSClient.Particles, Drop, Gem

### Community 201 - "move"
Cohesion: 0.22
Nodes (3): Shred, Drop, move()

### Community 204 - "net.minecraft.network.chat.Component"
Cohesion: 0.04
Nodes (10): ElectrolyzerScreen, ModernGui, SpaceSuitItem, GeoRenderProvider, BlueprintItem, ElectrolyzerMenu, Slot, NavComputerBlockEntity (+2 more)

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 243 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.06
Nodes (8): BolasRenderer, IslandRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, OrganistRenderer, SlingerRenderer, TrainRenderer

### Community 248 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 249 - "EnergyStore"
Cohesion: 0.07
Nodes (5): Cable, Energy, Ports, RefineryItems, EnergyStore

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1628 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **156 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `Core`, `.attributes`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `org.junit.jupiter.api.Test`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `Organist`, `Moth`, `LanternJelly`, `JumpDriveBlockEntity`, `StationMachineBlockEntity`, `CleopatraGuardian`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.server.level.ServerPlayer`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `SpaceRS.java`, `SpaceRSJei.java`, `net.minecraft.world.entity.EntitySpawnReason`, `DustParticles.java`, `net.minecraft.world.level.Level`, `net.minecraft.client.particle.SpriteSet`, `WinchCage`, `Rivetling`, `SparkTrain`, `org.jspecify.annotations.Nullable`, `list`, `.amount`, `net.minecraft.util.RandomSource`, `Roller`, `JupiterMob`, `TankScreen.java`, `MirrorBeetle`, `net.minecraft.world.entity.EntityType`, `ShipRenderer.java`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSFabric.java`, `com.mojang.serialization.MapCodec`, `.SpaceRSNeoForge`, `FluidStore`, `.get`, `Floater`, `DuneSkiff`, `net.minecraft.world.level.material.Fluid`, `Shard`, `net.minecraft.world.phys.Vec3`, `Eater`, `CinderHoop`, `RiftEel`, `GeneratorBlockEntity.java`, `.of`, `CanyonPiper`, `Lurker`, `net.minecraft.world.entity.Entity`, `net.minecraft.server.level.ServerLevel`, `LightKite`, `.terrainSalts`, `net.minecraft.world.phys.AABB`, `EmberStar`, `DeepEater`, `KnobLurker`, `SeismicBlockEntity`, `ElectrolyzerBlockEntity`, `Worm`, `PlumeColony`, `RefineryItems`, `net.minecraft.core.BlockPos`, `Slinger`, `.at`, `SpaceRSClient.java`, `DriftRock`, `VentCrab`, `GeothermalBlockEntity`, `Shard.java`, `Tank`, `Burrower`, `RefineryBlockEntity.java`, `net.minecraft.client.particle.ParticleProvider`, `net.minecraft.network.chat.Component`, `FilingSwarm`, `EnergyStore`?**
  _High betweenness centrality (0.144) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Burrower` connect `Burrower` to `.attributes`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `DungeonMob`, `net.minecraft.world.entity.EntitySpawnReason`, `DuneSkiff`, `Content`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.05182443151771549 - nodes in this community are weakly interconnected._
- **Why does `HarbourLayout` connect `HarbourLayout` to `Kind`, `Piece`, `HarbourLayoutTest`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._