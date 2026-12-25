# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 400 files · ~373,592 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7731 nodes · 26657 edges · 242 communities (104 shown, 138 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1647 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `4aed0794`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- net.minecraft.server.level.ServerLevel
- Kind
- JupiterArt
- .at
- Kind
- ShipyardData
- Writer
- Kind
- Core
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- StormLeviathan
- Kind
- net.minecraft.world.entity.EntityDimensions
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- MagicIsland
- Organist
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Kind
- net.minecraft.world.level.storage.ValueInput
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Jelly
- .SpaceRSNeoForge
- VentKraken
- CatcherLayout
- GantryRenderer.java
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- org.joml.Quaterniondc
- net.minecraft.world.phys.Vec3
- SpaceRS.java
- SpaceRSJei.java
- Plan
- VenusVolcanoes
- Pose
- JovianDensity
- .at
- Kind
- net.minecraft.world.level.Level
- FilingSwarm
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- NavScreen.java
- .register
- SystemRenderer.java
- AbstractArrowMixin.java
- ShipHud
- com.mojang.serialization.MapCodec
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- TankScreen.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- RiftSpanner
- ServerTests.java
- CableBlock.java
- HarbourLayout
- OxygenGeneratorBlockEntity.java
- JupiterAir
- .wind
- .get
- LowGravity
- .get
- DuneSkiff
- CallistoBaseLayout
- Piece
- Weightless
- Shard
- identifier
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- .postProcess
- RefineryLayout
- GanymedeTerrain
- net.minecraft.server.level.ServerPlayer
- Ship
- RingTerrain
- ShipPhysics
- FluidSpec
- ListeningPostLayout
- .of
- Floater
- CanyonPiper
- Tank
- NeoFluids.java
- org.joml.Vector3d
- net.minecraft.world.entity.LivingEntity
- UranusDensity
- Body
- .fbm
- ClientShips.java
- SuitSlot
- IoObservatoryLayout
- Energy
- net.minecraft.nbt.CompoundTag
- RefineryItems
- IceMineLayout
- DeepEater
- KnobLurker
- GeneratorBlockEntity.java
- DiverLayout
- EnergyStore
- .at
- Shipyard.java
- EuropaStationLayoutTest
- .postProcess
- UranusBuildsTest
- Slinger
- .at
- .azimuth
- .register
- .registerContent
- Tank
- ListeningPostLayoutTest
- Act
- FluidStore
- Piece
- net.minecraft.client.renderer.entity.state.EntityRenderState
- JetpackLayer.java
- Kind
- net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext
- net.minecraft.util.RandomSource
- MarsCaves
- .hash
- CraneConsoleBlock
- IoObservatoryLayoutTest
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- OrganPipeBlock
- SulfurMineLayoutTest
- ShipSync.java
- VentGoal
- PlumeColony
- MagmaAltarBlock
- RefineryBurnerBlock
- .piece
- .postProcess
- Temperature
- .tryApply
- HarbourLayoutTest
- .tryApply
- net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
- .tryApply
- Burrower
- .postProcess
- RefineryItems
- .bump
- .axis
- .height
- Content
- .block
- CallistoBaseLayoutTest
- Arm
- Seat
- Ball
- Picture
- MarsDensity
- LurkGoal
- IrisMixin.java
- Kind
- net.minecraft.world.phys.AABB
- DriftRock
- .block

## God Nodes (most connected - your core abstractions)
1. `Content` - 380 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `SpaceRS` - 88 edges
8. `Kind` - 88 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java

## Import Cycles
- None detected.

## Communities (242 total, 138 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.04
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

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

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "SaturnSkyFx"
Cohesion: 0.07
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "MirrorImage"
Cohesion: 0.08
Nodes (3): UranusMob, FoldCrane, MirrorImage

### Community 21 - "TippingSlab"
Cohesion: 0.07
Nodes (4): GanymedeMob, Part, Parted, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (27): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+19 more)

### Community 27 - "Reg"
Cohesion: 0.07
Nodes (6): MothTests, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 31 - "Organist"
Cohesion: 0.04
Nodes (13): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+5 more)

### Community 32 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.04
Nodes (8): CraterLeaper, DungeonMob, MarsMob, Newt, Weaver, Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (16): Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT, IRON, LAVA (+8 more)

### Community 36 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.05
Nodes (14): FabricStores, Move, NeoStores, Stores, Holder, LightningCollectorBlock, Multiblock, FusionReactorBlock (+6 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.05
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - ".SpaceRSNeoForge"
Cohesion: 0.04
Nodes (4): FabricPlatform, NeoPlatform, Platform, Holder

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 46 - "GantryRenderer.java"
Cohesion: 0.14
Nodes (4): DriftRockRenderer, State, GantryRenderer, Frame

### Community 47 - "NeedleWalker"
Cohesion: 0.04
Nodes (5): IoMob, CinderHoop, EmberStar, NeedleWalker, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (7): Satellite, Wisp, Drifter, Spitter, Brood, FrostEater, Runner

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "org.joml.Quaterniondc"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 54 - "SpaceRS.java"
Cohesion: 0.04
Nodes (25): Hooks.Payloads, Air, Heat, Slot, TankSlots, SurveyPayload, Hooks, Payloads (+17 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.09
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "VenusVolcanoes"
Cohesion: 0.17
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 59 - "JovianDensity"
Cohesion: 0.12
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Quake

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.07
Nodes (14): Piece, Piece, JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING (+6 more)

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (10): OxygenCandleItem, CallistoMob, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, Mars, SonarBlock (+2 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 68 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.09
Nodes (3): ModernGui, NavScreen, MagmaChamberTest

### Community 69 - "NavScreen.java"
Cohesion: 0.07
Nodes (6): ElectrolyzerScreen, ElectrolyzerMenu, Slot, Nav, NavMenu, ContainerData

### Community 71 - "SystemRenderer.java"
Cohesion: 0.06
Nodes (16): EnvironmentAttributeSystemMixin, GasGiant, SaturnRings, Titan, TitanAir, Uranus, UranusAir, Layer (+8 more)

### Community 72 - "AbstractArrowMixin.java"
Cohesion: 0.13
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 73 - "ShipHud"
Cohesion: 0.09
Nodes (4): EngineSound, MachineScreen, ShipHud, SurveyScreen

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.05
Nodes (19): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, HuygensProbe, IceMine (+11 more)

### Community 75 - "Roller"
Cohesion: 0.09
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.08
Nodes (7): HarbourLightFx, RingSky, ShieldFx, Draw, Shade, Surface, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.03
Nodes (15): Guardian, Mite, Shade, DrinkGoal, NearestAttackableTargetGoal<>, Crawler, WaterAvoidingRandomStrollGoal, net.minecraft.world.entity.ai.goal.MeleeAttackGoal (+7 more)

### Community 78 - "TankScreen.java"
Cohesion: 0.06
Nodes (11): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, TankMenu, Open, Post, CALLISTO (+3 more)

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.12
Nodes (3): Spawns, PhobosMob, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 86 - "ServerTests.java"
Cohesion: 0.03
Nodes (39): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+31 more)

### Community 87 - "CableBlock.java"
Cohesion: 0.08
Nodes (6): SpaceRSFluid, Flowing, Source, CableBlock, Face, Taker

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - ".wind"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - "LowGravity"
Cohesion: 0.13
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 98 - "Piece"
Cohesion: 0.17
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "Weightless"
Cohesion: 0.15
Nodes (3): Push, Weightless, PushTest

### Community 100 - "Shard"
Cohesion: 0.10
Nodes (3): AshClump, Ember, Shard

### Community 101 - "identifier"
Cohesion: 0.14
Nodes (6): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL

### Community 102 - "RiftEel"
Cohesion: 0.06
Nodes (6): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl, Europa

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 108 - "GanymedeTerrain"
Cohesion: 0.09
Nodes (15): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+7 more)

### Community 110 - "Ship"
Cohesion: 0.08
Nodes (9): JupiterHazards, Reentry, RingHazards, Rivets, Seat, Ship, Ride, Move (+1 more)

### Community 111 - "RingTerrain"
Cohesion: 0.14
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Contact, Hull, Parts, RigidBodyTest

### Community 118 - "CanyonPiper"
Cohesion: 0.08
Nodes (3): TitanMob, CanyonPiper, Samara

### Community 119 - "Tank"
Cohesion: 0.13
Nodes (3): JetpackTank, Tank, Held

### Community 120 - "NeoFluids.java"
Cohesion: 0.17
Nodes (3): NeoFluids, Methane, StoreTests

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.04
Nodes (13): SystemRenderer, Body, SkyRendererMixin, Approach, CelestialBody, Look, JumpCost, RingMap (+5 more)

### Community 122 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.06
Nodes (13): Toppler, Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST (+5 more)

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (7): UranusDensity, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "Body"
Cohesion: 0.17
Nodes (3): Autopilot, Jump, Body

### Community 125 - ".fbm"
Cohesion: 0.12
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "ClientShips.java"
Cohesion: 0.11
Nodes (6): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

### Community 127 - "SuitSlot"
Cohesion: 0.17
Nodes (3): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot

### Community 130 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (5): Piece, Piece, Piece, Piece, Piece

### Community 133 - "DeepEater"
Cohesion: 0.03
Nodes (12): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, Hull (+4 more)

### Community 134 - "KnobLurker"
Cohesion: 0.05
Nodes (7): FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 137 - "EnergyStore"
Cohesion: 0.03
Nodes (11): Cable, Ports, Cable, Ports, GeothermalBlockEntity, PumpjackBlockEntity, EnergyStore, Ports (+3 more)

### Community 138 - ".at"
Cohesion: 0.18
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "Shipyard.java"
Cohesion: 0.04
Nodes (20): BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ContainerOpenersCounterMixin, GeoArmorRendererMixin, InventoryMenuMixin (+12 more)

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - ".register"
Cohesion: 0.06
Nodes (6): GantryHologram, Holo, SpokeFx, TitanSkyFx, UranusSkyFx, VenusSkyFx

### Community 147 - ".registerContent"
Cohesion: 0.12
Nodes (4): SpaceRSFabric, Content.Spawns, SpaceRSNeoForge, SpaceRSNeoForgeClient

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "FluidStore"
Cohesion: 0.04
Nodes (5): RefineryBlockEntity, RigBlockEntity, FluidStore, ElectrolyzerBlockEntity, FuelTankBlockEntity

### Community 153 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.09
Nodes (5): IslandRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, OrganistRenderer

### Community 155 - "Kind"
Cohesion: 0.16
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 157 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (11): Piece, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature (+3 more)

### Community 158 - "MarsCaves"
Cohesion: 0.25
Nodes (3): MarsCaves, Sampler, MarsCavesTest

### Community 162 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.09
Nodes (6): ElectrolyzerRenderer, GeothermalRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 182 - "Burrower"
Cohesion: 0.09
Nodes (3): MercuryMob, Burrower, Snail

### Community 204 - "Content"
Cohesion: 0.03
Nodes (13): Content, OxygenTankItem, SpaceSuitItem, CrudeOilBlock, SeismicBlockEntity, BlueprintItem, EngineBlock, Engine (+5 more)

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 233 - "MarsDensity"
Cohesion: 0.18
Nodes (5): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION

### Community 241 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.11
Nodes (6): BolasRenderer, KiteRenderer, NeedleRenderer, SlingerRenderer, TrainRenderer, WinchCageRenderer

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1601 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **138 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.server.level.ServerLevel`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `net.minecraft.world.entity.EntityDimensions`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `MagicIsland`, `Organist`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.world.level.storage.ValueInput`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Jelly`, `.SpaceRSNeoForge`, `VentKraken`, `GantryRenderer.java`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `net.minecraft.world.phys.Vec3`, `SpaceRS.java`, `SpaceRSJei.java`, `net.minecraft.world.level.Level`, `FilingSwarm`, `WinchCage`, `Rivetling`, `SparkTrain`, `NavScreen.java`, `SystemRenderer.java`, `com.mojang.serialization.MapCodec`, `Roller`, `Lurker`, `TankScreen.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSClient.java`, `ServerTests.java`, `CableBlock.java`, `OxygenGeneratorBlockEntity.java`, `.get`, `DuneSkiff`, `Shard`, `identifier`, `RiftEel`, `Eater`, `FluidSpec`, `.of`, `Floater`, `CanyonPiper`, `Tank`, `net.minecraft.world.entity.LivingEntity`, `DeepEater`, `KnobLurker`, `GeneratorBlockEntity.java`, `EnergyStore`, `Slinger`, `.registerContent`, `FluidStore`, `net.minecraft.util.RandomSource`, `CraneConsoleBlock`, `OrganPipeBlock`, `PlumeColony`, `MagmaAltarBlock`, `RefineryBurnerBlock`, `.piece`, `net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant`, `Burrower`, `RefineryItems`, `Seat`, `net.minecraft.world.phys.AABB`, `DriftRock`?**
  _High betweenness centrality (0.177) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `RingTerrain.java`, `CatcherLayout`, `Plan`, `Kind`, `SkeletonLayout`, `com.mojang.serialization.MapCodec`, `RefineryLayout`, `net.minecraft.nbt.CompoundTag`, `DiverLayout`, `UranusBuildsTest`, `.hash`, `.block`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09176788124156546 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Kind`, `HarbourLayout`, `identifier`, `HarbourLayoutTest`, `.tower`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._