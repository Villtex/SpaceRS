# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 390 files · ~370,780 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7558 nodes · 25539 edges · 262 communities (111 shown, 151 thin omitted)
- Extraction: 95% EXTRACTED · 5% INFERRED · 0% AMBIGUOUS · INFERRED: 1200 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `137f3d36`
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
- Ship
- Writer
- Kind
- Core
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.level.block.Block
- DeepEater
- GantryBlockEntity
- Kind
- MagicIsland
- Organist
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- IoTerrain
- StationMachineBlockEntity
- .smooth
- net.minecraft.server.level.ServerLevel
- mth
- Art
- LanternJelly
- net.minecraft.server.level.ServerPlayer
- VentKraken
- CatcherLayout
- net.minecraft.world.level.storage.ValueInput
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- LightningEel
- net.minecraft.world.phys.Vec3
- SpaceRS.java
- SpaceRSJei
- Plan
- JupiterMob
- Pose
- JovianDensity
- .at
- Kind
- net.minecraft.world.level.Level
- CraterLeaper
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- NavScreen
- .register
- SystemRenderer.java
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- com.mojang.serialization.MapCodec
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- DungeonMob
- TankScreen.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- ServerTests.java
- RiftSpanner
- FilingSwarm
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- CinderHoop
- HarbourLayout
- DuneSkiff
- JupiterAir
- DustStormFx
- net.minecraft.gametest.framework.GameTestHelper
- LowGravity.java
- org.joml.Quaterniondc
- UranusAir
- CallistoBaseLayout
- Piece
- Weightless
- net.minecraft.world.entity.LivingEntity
- CallistoBase.java
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- Post
- RefineryLayout
- GanymedeTerrain
- CloudStationLayout
- .rivetlings
- RingTerrain
- Part
- net.minecraft.world.phys.AABB
- .weightless
- net.minecraft.core.BlockPos
- .of
- Floater
- CanyonPiper
- net.neoforged.neoforge.transfer.fluid.FluidResource
- OxygenGeneratorBlockEntity
- org.joml.Vector3d
- Toppler
- UranusDensity
- CelestialBody
- .fbm
- ClientShips
- SphereMap
- EmberStar
- IceStationLayout
- net.minecraft.nbt.CompoundTag
- Samara
- IceMineLayout
- VentCrab
- KnobLurker
- GeneratorBlockEntity.java
- DiverLayout
- EnergyStore
- .at
- Shipyard.java
- EuropaStationLayoutTest
- EchoHunter
- UranusBuildsTest
- Jelly
- IceMineLayoutTest
- .azimuth
- .register
- ListeningPostLayout
- ShepherdMoon
- OrganistArm
- Act
- FluidStore
- Piece
- Runner
- JetpackLayer.java
- Kind
- Act
- PolarFilter.java
- MarsCaves
- .hash
- SeismicBlockEntity
- ClientLevelMixin.java
- SpaceRSClient.java
- TitanAir
- HarbourLight
- SulfurMineLayoutTest
- ShipSync.java
- PlumeColony
- Act
- EuropaDensity
- net.neoforged.neoforge.network.handling.IPayloadContext
- net.minecraft.util.RandomSource
- IoObservatoryLayout
- Temperature
- RingDensity
- .toSystem
- Tank
- HarbourLayoutTest
- Tank
- net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
- net.minecraft.world.level.block.state.BlockState
- Burrower
- Slinger
- ListeningPostLayoutTest
- net.minecraft.world.level.levelgen.structure.BoundingBox
- Hand
- RefineryItems
- IoObservatoryLayoutTest
- .kind
- Reentry
- Content
- Piece
- PhobosDensity
- CallistoBaseLayoutTest
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.level.storage.ValueOutput
- net.minecraft.client.renderer.rendertype.RenderType
- net.minecraft.client.gui.GuiGraphicsExtractor
- Arm
- Ball
- Nav
- Picture
- MarsDensity
- LurkGoal
- RefineryItems
- IrisMixin.java
- Hoist
- Wraith
- Part
- MagmaAltarBlock
- net.minecraft.client.renderer.entity.state.EntityRenderState
- fabric/RefineryItems.java
- Body
- EngineSound
- IoMob
- .block
- .Drifter

## God Nodes (most connected - your core abstractions)
1. `Content` - 364 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `Kind` - 88 edges
8. `SpaceRS` - 84 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java

## Import Cycles
- None detected.

## Communities (262 total, 151 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.08
Nodes (6): RingMob, Bolas, Drifter, Helmling, Pilot, SpokeFan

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

### Community 12 - "Ship"
Cohesion: 0.08
Nodes (4): Jump, Ship, ShipyardData, Move

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (6): Writer, Fill, LavaTubeLayout, Room, Tube, LavaTubeLayoutTest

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
Nodes (21): Piece, VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE (+13 more)

### Community 26 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (14): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, Entity, FuelTankBlock (+6 more)

### Community 27 - "DeepEater"
Cohesion: 0.05
Nodes (5): Wisp, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal

### Community 28 - "GantryBlockEntity"
Cohesion: 0.09
Nodes (3): GantryRenderer, Frame, GantryBlockEntity

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.04
Nodes (5): SpaceSuitItem, Newt, Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (7): Approach, Impulse, Thrust, ApproachTest, ImpulseTest, ThrustTest, MarsCavesTest

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "StationMachineBlockEntity"
Cohesion: 0.08
Nodes (7): FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, SawConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 39 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Hull

### Community 40 - "mth"
Cohesion: 0.05
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.12
Nodes (4): GasScoop, ShipSync, Ride, Control

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (6): AuroraWraith, IceSwarmer, Crawler, Drifter, Spitter, Brood

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "LightningEel"
Cohesion: 0.06
Nodes (3): Hunter, LightningEel, Sinkling

### Community 54 - "SpaceRS.java"
Cohesion: 0.06
Nodes (15): Heat, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload (+7 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.13
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 59 - "JovianDensity"
Cohesion: 0.11
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Quake

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.10
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (8): OxygenCandleItem, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, OrganPipeBlock, SonarBlock, StormAltarBlock, TopplerAltarBlock

### Community 63 - "CraterLeaper"
Cohesion: 0.04
Nodes (6): CallistoMob, CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 71 - "SystemRenderer.java"
Cohesion: 0.09
Nodes (5): GasGiant, Mars, Saturn, Titan, Uranus

### Community 72 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.11
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, ClientPacketListenerMixin, GeoArmorRendererMixin, ServerGamePacketListenerImplMixin

### Community 73 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.11
Nodes (6): BaseFireBlockMixin, ChunkMapMixin, ClientChunkCacheMixin, InventoryMenuMixin, LevelExtractorMixin, ServerLevelMixin

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.04
Nodes (14): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, HuygensProbe, IceMine (+6 more)

### Community 75 - "Roller"
Cohesion: 0.06
Nodes (5): Leap, Hopper, Leaper, Roller, LeapTest

### Community 77 - "DungeonMob"
Cohesion: 0.04
Nodes (11): DungeonMob, Guardian, Mite, Shade, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<> (+3 more)

### Community 78 - "TankScreen.java"
Cohesion: 0.04
Nodes (12): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, SuitSlot, TankMenu, Open, Slot (+4 more)

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.07
Nodes (4): MarsMob, Weaver, Strider, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): DriftRockRenderer, State, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "ServerTests.java"
Cohesion: 0.06
Nodes (6): MothTests, SpaceRSNeoForge, SpaceRSNeoForgeClient, StoreTests, GantryStartPayload, RidePayload

### Community 84 - "RiftSpanner"
Cohesion: 0.08
Nodes (3): Part, Parted, RiftSpanner

### Community 86 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.04
Nodes (29): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+21 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "org.joml.Quaterniondc"
Cohesion: 0.15
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 96 - "UranusAir"
Cohesion: 0.12
Nodes (9): UranusAir, Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER (+1 more)

### Community 98 - "Piece"
Cohesion: 0.15
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "Weightless"
Cohesion: 0.11
Nodes (4): Push, Weightless, PlayerMixin, PushTest

### Community 100 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.10
Nodes (3): AshClump, Ember, Shard

### Community 101 - "CallistoBase.java"
Cohesion: 0.12
Nodes (15): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, Kind, AIR (+7 more)

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.08
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "Post"
Cohesion: 0.11
Nodes (9): Post, CALLISTO, EUROPA, GANYMEDE, IO, IoVolcanoes, Lump, Vent (+1 more)

### Community 108 - "GanymedeTerrain"
Cohesion: 0.08
Nodes (16): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+8 more)

### Community 110 - ".rivetlings"
Cohesion: 0.11
Nodes (4): JupiterHazards, RamTest, RingHazards, UranusHazards

### Community 111 - "RingTerrain"
Cohesion: 0.15
Nodes (3): RingTerrain, Rock, RingTerrainTest

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (9): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 114 - ".weightless"
Cohesion: 0.13
Nodes (3): SpokeFx, Spokes, SpokesTest

### Community 115 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (14): FabricStores, Move, SpaceRSFabric, NeoStores, GeothermalBlockEntity, RigBlock, Stores, Holder (+6 more)

### Community 116 - ".of"
Cohesion: 0.08
Nodes (3): JetpackItem, Container, TankSlots

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (3): RingSky, SystemRenderer, SkyRendererMixin

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (7): UranusDensity, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (4): Body, EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "ClientShips"
Cohesion: 0.16
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 127 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 130 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (6): Piece, Piece, Piece, Piece, Piece, Piece

### Community 133 - "VentCrab"
Cohesion: 0.08
Nodes (3): Swimmer, LookControl, VentCrab

### Community 134 - "KnobLurker"
Cohesion: 0.13
Nodes (3): KnobLurker, Folded, GoHome

### Community 137 - "EnergyStore"
Cohesion: 0.04
Nodes (9): Cable, Energy, Ports, Cable, Energy, Ports, EnergyStore, Ports (+1 more)

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "Shipyard.java"
Cohesion: 0.07
Nodes (12): AbstractArrowMixin, BlockItemMixin, ChunkGeneratorMixin, ContainerOpenersCounterMixin, ItemMixin, LevelMixin, PlayerChunkSenderMixin, PlayerListMixin (+4 more)

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - ".register"
Cohesion: 0.09
Nodes (3): TitanSkyFx, UranusSkyFx, VenusSkyFx

### Community 149 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.13
Nodes (14): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+6 more)

### Community 151 - "FluidStore"
Cohesion: 0.04
Nodes (8): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStore, ElectrolyzerBlockEntity, EngineBlock, FuelTankBlockEntity, JumpDriveBlockEntity

### Community 155 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 156 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 161 - "ClientLevelMixin.java"
Cohesion: 0.18
Nodes (3): ClientLevelMixin, ParticleMixin, SoundEngineMixin

### Community 162 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (6): ElectrolyzerRenderer, GeothermalRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 169 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 170 - "EuropaDensity"
Cohesion: 0.14
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 171 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.06
Nodes (7): MachineScreen, ShipHud, SurveyScreen, Air, SurveyPayload, MachinePayload, DivingBell

### Community 172 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (10): VenusMob, Piece, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature (+2 more)

### Community 175 - "RingDensity"
Cohesion: 0.16
Nodes (5): RingDensity, RINGS_BLOCK, RINGS_SOLID, Rule, Sampler

### Community 181 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (15): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, RefineryBurnerBlock, AcidVentBlock (+7 more)

### Community 182 - "Burrower"
Cohesion: 0.08
Nodes (4): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 188 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.14
Nodes (3): Piece, Piece, Piece

### Community 199 - "Reentry"
Cohesion: 0.16
Nodes (3): Reentry, Rivets, Seat

### Community 204 - "Content"
Cohesion: 0.03
Nodes (8): Content, OxygenTankItem, CrudeOilBlock, BlueprintItem, PortBlock, NavComputerBlockEntity, SealBlock, Methane

### Community 223 - "PhobosDensity"
Cohesion: 0.18
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 228 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.11
Nodes (4): ElectrolyzerScreen, ModernGui, JumpCost, JumpTest

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 233 - "MarsDensity"
Cohesion: 0.18
Nodes (5): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION

### Community 243 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.07
Nodes (12): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, OrganistRenderer (+4 more)

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1569 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **151 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.Block`, `DeepEater`, `GantryBlockEntity`, `MagicIsland`, `Organist`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `org.junit.jupiter.api.Test`, `StationMachineBlockEntity`, `net.minecraft.server.level.ServerLevel`, `mth`, `LanternJelly`, `VentKraken`, `net.minecraft.world.level.storage.ValueInput`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `LightningEel`, `net.minecraft.world.phys.Vec3`, `SpaceRS.java`, `JupiterMob`, `net.minecraft.world.level.Level`, `CraterLeaper`, `WinchCage`, `Rivetling`, `SparkTrain`, `list`, `SystemRenderer.java`, `com.mojang.serialization.MapCodec`, `Roller`, `DungeonMob`, `TankScreen.java`, `net.minecraft.world.entity.EntityType`, `ShipRenderer.java`, `ServerTests.java`, `RiftSpanner`, `FilingSwarm`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `CinderHoop`, `DuneSkiff`, `net.minecraft.world.entity.LivingEntity`, `CallistoBase.java`, `RiftEel`, `Eater`, `net.minecraft.core.BlockPos`, `.of`, `Floater`, `CanyonPiper`, `net.neoforged.neoforge.transfer.fluid.FluidResource`, `OxygenGeneratorBlockEntity`, `Toppler`, `EmberStar`, `Samara`, `VentCrab`, `KnobLurker`, `GeneratorBlockEntity.java`, `EnergyStore`, `EchoHunter`, `Jelly`, `ShepherdMoon`, `FluidStore`, `Runner`, `SeismicBlockEntity`, `SpaceRSClient.java`, `PlumeColony`, `net.neoforged.neoforge.network.handling.IPayloadContext`, `net.minecraft.util.RandomSource`, `net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant`, `net.minecraft.world.level.block.state.BlockState`, `Burrower`, `Slinger`, `Hand`, `net.minecraft.world.level.storage.ValueOutput`, `net.minecraft.client.gui.GuiGraphicsExtractor`, `Hoist`, `Wraith`, `MagmaAltarBlock`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `fabric/RefineryItems.java`?**
  _High betweenness centrality (0.190) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `HarbourLayout`, `CallistoBase.java`, `net.minecraft.nbt.CompoundTag`, `Kind`, `HarbourLayoutTest`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.08846153846153847 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `CatcherLayout`, `Plan`, `Kind`, `SkeletonLayout`, `list`, `com.mojang.serialization.MapCodec`, `RefineryLayout`, `net.minecraft.nbt.CompoundTag`, `DiverLayout`, `UranusBuildsTest`, `.hash`, `.block`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._