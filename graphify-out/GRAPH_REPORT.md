# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 368 files · ~357,150 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 7160 nodes · 23893 edges · 230 communities (98 shown, 132 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 1004 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `fa33b788`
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
- ShipyardData
- Writer
- Kind
- Core
- net.minecraft.world.entity.Entity
- SaturnSkyFx
- Kind
- UranusAir
- TippingSlab
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.level.block.state.BlockState
- net.minecraft.world.level.Level
- net.minecraft.server.level.ServerPlayer
- Kind
- MagicIsland
- Organist
- KnobLurker
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.world.entity.player.Player
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- LanternJelly
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- CatcherLayout
- DriftRockRenderer.java
- NeedleWalker
- Post
- MercuryTerrain
- VenusTerrain
- LightKite
- Floater
- CrustRaft
- SpaceRSJei.java
- Plan
- com.mojang.serialization.MapCodec
- Ship
- net.minecraft.world.phys.AABB
- .height
- ClientShips.java
- .SpaceRS
- JumpDriveBlockEntity
- SkeletonLayout
- WinchCage
- EmberStar
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerGamePacketListenerImplMixin.java
- .register
- list
- org.spongepowered.asm.mixin.Mixin
- NoiseBasedChunkGeneratorMixin.java
- CallistoBase.java
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- Weightless
- EuropaStationLayout
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRS.java
- RiftSpanner
- FilingSwarm
- SpaceRS
- CinderHoop
- HarbourLayout
- Kind
- DuneSkiff
- JupiterAir
- Swirl
- ServerTests
- LowGravity
- net.neoforged.neoforge.transfer.fluid.FluidResource
- RigBlockEntity
- CallistoBaseLayout
- Piece
- .of
- org.spongepowered.asm.mixin.injection.Inject
- CableBlock.java
- net.minecraft.network.syncher.EntityDataAccessor
- .at
- NavScreen.java
- Eater
- VenusVolcanoes
- .crosses
- GanymedeTerrain
- IceStation
- RingTerrain
- Part
- ShipPhysics
- GeothermalBlockEntity
- TankSlots.java
- net.minecraft.core.BlockPos
- SystemRenderer.java
- ElectrolyzerBlockEntity
- OxygenGeneratorBlockEntity
- org.joml.Vector3d
- CanyonPiper
- UranusDensity
- CelestialBody
- .fbm
- Part
- SphereMap
- .postProcess
- TankerWreckLayout
- net.minecraft.nbt.CompoundTag
- Samara
- IceMineLayout
- PlumeColony
- RingSky
- PumpjackBlockEntity
- DiverLayout
- RefineryBlockEntity
- .at
- Shipyard.java
- EuropaStationLayoutTest
- FuelTankBlockEntity
- UranusBuildsTest
- Jelly
- .weightless
- .azimuth
- SpokeFx
- UranusSkyFx
- MothTests
- OrganistArm
- Act
- PlayerListMixin.java
- net.minecraft.util.RandomSource
- IoMob
- JetpackLayer.java
- net.minecraft.core.Direction
- Arm
- Lurker
- MarsCaves
- SeismicBlockEntity
- NavTest
- .SpaceRSClient
- TitanSkyFx
- GanymedeMob
- ApproachTest
- .bump
- .axis
- TankScreen.java
- .height
- net.neoforged.neoforge.entity.PartEntity
- ShipHud
- Kind
- Temperature
- .toSystem
- .block
- LavaTubeLayoutTest
- net.minecraft.world.phys.Vec3
- DriftRock
- Burrower
- .renderOxygen
- net.minecraft.server.level.ServerLevel
- .block
- .tick
- IrisMixin.java
- Content
- EngineSound
- CallistoBaseLayoutTest
- ElectrolyzerScreen
- HarbourLayoutTest
- Ball
- ElectrolyzerMenu
- Picture
- .LivelyRenderer
- com.geckolib.renderer.base.BoneSnapshots

## God Nodes (most connected - your core abstractions)
1. `Content` - 346 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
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

## Communities (230 total, 132 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.04
Nodes (42): SulfurMineLayout, Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG (+34 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 12 - "ShipyardData"
Cohesion: 0.07
Nodes (5): JupiterHazards, RamTest, Reentry, ShipyardData, UranusHazards

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 18 - "SaturnSkyFx"
Cohesion: 0.06
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "UranusAir"
Cohesion: 0.17
Nodes (8): UranusAir, Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (24): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+16 more)

### Community 27 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (7): AshClump, Ember, LookControl, LookControl, Shard, BlackIceBlock, DivingBell

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.07
Nodes (3): GantryBlockEntity, ShipSync, Control

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 31 - "Organist"
Cohesion: 0.05
Nodes (9): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+1 more)

### Community 32 - "KnobLurker"
Cohesion: 0.09
Nodes (4): FrostTick, KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (4): MoonSkyTest, FreighterWreckLayoutTest, MarsCavesTest, UranusAirTest

### Community 36 - "IoTerrain"
Cohesion: 0.08
Nodes (18): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+10 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.04
Nodes (10): OxygenCandleItem, PortBlock, FusionReactorBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, OrganPipeBlock, SawConsoleBlock (+2 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.08
Nodes (14): Cloud, Grain, Shred, Spoke, LavaParticles, Blob, Fountain, Gas (+6 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.06
Nodes (8): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, OrganistRenderer, SlingerRenderer, TrainRenderer

### Community 45 - "CatcherLayout"
Cohesion: 0.15
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "Post"
Cohesion: 0.06
Nodes (10): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>, VenusMob, Post, CALLISTO, EUROPA (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "Floater"
Cohesion: 0.03
Nodes (8): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, Hunter, LightningEel

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.11
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "com.mojang.serialization.MapCodec"
Cohesion: 0.05
Nodes (24): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Rule, JovianDensity, GANYMEDE_GROUND (+16 more)

### Community 58 - "Ship"
Cohesion: 0.08
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 59 - "net.minecraft.world.phys.AABB"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GantryRenderer, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 61 - "ClientShips.java"
Cohesion: 0.11
Nodes (6): ClientShips, Entry, ClientLevelMixin, LevelExtractorMixin, MinecraftMixin, ParticleMixin

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 69 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.13
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 71 - "list"
Cohesion: 0.06
Nodes (6): LightningCollectorBlock, AcidVentBlock, Jupiter, SaturnRings, Uranus, WinchBlock

### Community 72 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.09
Nodes (7): BaseFireBlockMixin, ContainerOpenersCounterMixin, LevelMixin, ServerGamePacketListenerAccessor, SoundEngineMixin, SteppedInterpolationDataAccessor, Titan

### Community 73 - "NoiseBasedChunkGeneratorMixin.java"
Cohesion: 0.11
Nodes (4): ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, NoiseBasedChunkGeneratorMixin

### Community 74 - "CallistoBase.java"
Cohesion: 0.07
Nodes (18): OilField, CallistoBase, CloudStation, EuropaStation, FreighterWreck, Harbour, HuygensProbe, IceMine (+10 more)

### Community 75 - "Moth"
Cohesion: 0.05
Nodes (6): Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (20): CraterLeaper, DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, IceSwarmer (+12 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.06
Nodes (5): MarsMob, Weaver, MercuryMob, Strider, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.04
Nodes (19): MachineScreen, SurveyScreen, Open, SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload (+11 more)

### Community 86 - "SpaceRS"
Cohesion: 0.03
Nodes (38): SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE (+30 more)

### Community 89 - "Kind"
Cohesion: 0.06
Nodes (21): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+13 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "Swirl"
Cohesion: 0.11
Nodes (6): Swirl, DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - "LowGravity"
Cohesion: 0.13
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 95 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.17
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 98 - "Piece"
Cohesion: 0.15
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.16
Nodes (4): ItemMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerLevelMixin

### Community 101 - "CableBlock.java"
Cohesion: 0.08
Nodes (4): BatteryBlockEntity, CableBlock, Face, Net

### Community 102 - "net.minecraft.network.syncher.EntityDataAccessor"
Cohesion: 0.07
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, Europa

### Community 103 - ".at"
Cohesion: 0.10
Nodes (7): CallistoTerrain, Crater, Point, Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "VenusVolcanoes"
Cohesion: 0.18
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 108 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 111 - "RingTerrain"
Cohesion: 0.14
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.08
Nodes (8): Jump, RigidBody, ShipPhysics, Body, Contact, Hull, Parts, RigidBodyTest

### Community 117 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (10): Multiblock, HeatShieldBlockEntity, CatcherConsoleBlock, CraneConsoleBlock, DustWebBlock, HarbourConsoleBlock, MagmaAltarBlock, StationConsoleBlock (+2 more)

### Community 121 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (6): SystemRenderer, Body, Push, SkyRendererMixin, Approach, PushTest

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, Autopilot, CelestialBody, Look

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 127 - "SphereMap"
Cohesion: 0.16
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 130 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.05
Nodes (3): Piece, Piece, Piece

### Community 137 - "RefineryBlockEntity"
Cohesion: 0.17
Nodes (3): RefineryBlockEntity, EngineBlock, Engine

### Community 138 - ".at"
Cohesion: 0.31
Nodes (3): UranusTerrain, Column, Span

### Community 139 - "Shipyard.java"
Cohesion: 0.09
Nodes (5): BlockItemMixin, PlayerChunkSenderMixin, ServerPlayerGameModeMixin, WorldBorderMixin, Shipyard

### Community 143 - "Jelly"
Cohesion: 0.06
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 144 - ".weightless"
Cohesion: 0.12
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 149 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 152 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (14): Piece, AcidGeyserFeature, CleopatraFeature, Frame, Piece, Piece, Piece, HoarfrostFeature (+6 more)

### Community 155 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (14): Piece, JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY (+6 more)

### Community 157 - "Lurker"
Cohesion: 0.09
Nodes (4): LurkGoal, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 162 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, LivelyRenderer<T>, VenusSkyFx

### Community 163 - "TitanSkyFx"
Cohesion: 0.13
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 168 - "TankScreen.java"
Cohesion: 0.11
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 171 - "ShipHud"
Cohesion: 0.12
Nodes (4): ShipHud, JumpCost, Nav, JumpTest

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 180 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.12
Nodes (4): Frame, AbstractInterpolationHandlerMixin, RidingInterpolation, RingHazards

### Community 182 - "Burrower"
Cohesion: 0.05
Nodes (6): MirrorBeetle, Aim, Flee, Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 199 - ".tick"
Cohesion: 0.14
Nodes (3): GasScoop, Space, GasGiant

### Community 204 - "Content"
Cohesion: 0.02
Nodes (12): Content, OxygenTankItem, SpaceSuitItem, TankMenu, CallistoMob, CrudeOilBlock, GeneratorBlockEntity, BlueprintItem (+4 more)

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 231 - "ElectrolyzerMenu"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **705 isolated node(s):** `NONE`, `AIR`, `HULL`, `FLOOR`, `GLASS` (+700 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1519 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **132 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `ServerTests.java`, `Colossus`, `Bolas`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `TippingSlab`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.Level`, `net.minecraft.server.level.ServerPlayer`, `MagicIsland`, `Organist`, `KnobLurker`, `IoTerrain`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `LanternJelly`, `VentKraken`, `DriftRockRenderer.java`, `NeedleWalker`, `Post`, `LightKite`, `Floater`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.phys.AABB`, `JumpDriveBlockEntity`, `WinchCage`, `EmberStar`, `SparkTrain`, `list`, `CallistoBase.java`, `Moth`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `net.minecraft.world.entity.EntitySpawnReason`, `SpaceRS.java`, `RiftSpanner`, `FilingSwarm`, `SpaceRS`, `CinderHoop`, `DuneSkiff`, `.of`, `CableBlock.java`, `net.minecraft.network.syncher.EntityDataAccessor`, `Eater`, `mth`, `GeothermalBlockEntity`, `TankSlots.java`, `net.minecraft.core.BlockPos`, `SystemRenderer.java`, `ElectrolyzerBlockEntity`, `OxygenGeneratorBlockEntity`, `CanyonPiper`, `Samara`, `PlumeColony`, `PumpjackBlockEntity`, `RefineryBlockEntity`, `FuelTankBlockEntity`, `Jelly`, `net.minecraft.util.RandomSource`, `Lurker`, `SeismicBlockEntity`, `TankScreen.java`, `DriftRock`, `Burrower`, `ElectrolyzerMenu`?**
  _High betweenness centrality (0.188) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `NONE`, `AIR`, `HULL` to the rest of the system?**
  _705 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `.crosses`, `.postProcess`, `TankerWreckLayout`, `net.minecraft.nbt.CompoundTag`, `DiverLayout`, `UranusBuildsTest`, `.block`?**
  _High betweenness centrality (0.054) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09759759759759759 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `CallistoBase.java`, `Kind`, `.crosses`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._