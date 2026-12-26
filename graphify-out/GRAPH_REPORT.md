# Graph Report - SpaceRS  (2026-12-26)

## Corpus Check
- 428 files · ~387,175 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8047 nodes · 27853 edges · 266 communities (110 shown, 156 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1734 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `57c010f0`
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
- net.minecraft.world.entity.Entity
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- net.minecraft.server.level.ServerPlayer
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- de.spacers.platform.BodyPart
- Organist
- LightGoal
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- ApproachTest
- org.jspecify.annotations.Nullable
- Stores
- .smooth
- CleopatraGuardian
- Floater
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- net.minecraft.world.entity.LivingEntity
- DungeonMob
- SaturnAir
- VenusTerrain
- RigBlockEntity
- EntityMixin.java
- .postProcess
- Hooks.java
- SpaceRSJei
- Plan
- Ship
- Piece
- .at
- FabricFluids.java
- net.minecraft.world.entity.player.Player
- .get
- SkeletonLayout
- WinchCage
- Rivetling
- NeoStores.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneSkyFx
- .register
- mth
- net.minecraft.resources.ResourceKey
- Eater
- net.minecraft.util.RandomSource
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- Registrar
- TankScreen.java
- SulfurMineLayout
- .toWorld
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRSNeoForge.java
- KnobLurker
- SpaceRSFabric.java
- SpaceRS.java
- HarbourLayout
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- RefineryBlockEntity
- .at
- DuneSkiff
- org.joml.Vector3d
- Piece
- SpaceRSFluid
- Samara
- FabricStores
- net.minecraft.world.phys.Vec3
- PhobosTerrain
- GantryScreen
- GeothermalBlockEntity
- .renderOxygen
- RefineryLayout
- GanymedeTerrain
- .hash
- Weightless
- RingTerrain
- net.minecraft.server.level.ServerPlayer
- ShipPhysics
- RiftEel
- GeneratorBlockEntity.java
- .of
- IoTerrain
- CanyonPiper
- Payloads
- net.minecraft.world.entity.Entity
- CelestialBody
- Toppler
- Arm
- .terrainSalts
- .fbm
- ClientShips.java
- net.minecraft.world.phys.AABB
- .postProcess
- Act
- EuropaStationLayout
- EmberStar
- IceMineLayout
- Slinger
- CraterLeaper
- DriftRockRenderer.java
- DiverLayout
- Hand
- .at
- org.spongepowered.asm.mixin.Mixin
- Ports
- Worm
- UranusBuildsTest
- Jelly
- .at
- MachinePayload
- Fog
- SpaceRSClient
- .height
- .postProcess
- .block
- net.minecraft.core.Direction
- Piece
- Arm
- JetpackLayer.java
- Part
- ShieldFx
- OxygenGeneratorBlockEntity
- Post
- TitanSkyFx
- Ball
- GantryRenderer.java
- DriftRock
- MercuryTerrain
- SulfurMineLayoutTest
- LivingEntityMixin
- LanternJelly
- org.spongepowered.asm.mixin.Shadow
- Piece
- MarsCaves
- .height
- Temperature
- .wind
- net.minecraft.world.level.Level
- OrganistArm
- HarbourLayoutTest
- Layer
- Tank
- LurkGoal
- Eater
- .azimuth
- Act
- CraneConsoleBlock
- CelestialBody.java
- com.geckolib.renderer.GeoArmorRenderer
- .bump
- ElectrolyzerScreen
- .axis
- .block
- Act
- Content
- .block
- Kind
- EuropaStationLayoutTest
- OrbitTest
- Menus
- net.minecraft.resources.Identifier
- Picture
- FilingSwarm
- Kind
- VentGoal
- net.minecraft.client.renderer.entity.state.EntityRenderState
- .speed
- EnergyStore
- LavaTubeLayoutTest
- Berg

## God Nodes (most connected - your core abstractions)
1. `Content` - 384 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 120 edges
4. `Kind` - 119 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `SpaceRS` - 90 edges
8. `Kind` - 88 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java

## Import Cycles
- None detected.

## Communities (266 total, 156 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.03
Nodes (10): EuropaMob, RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan (+2 more)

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
Nodes (51): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+43 more)

### Community 13 - "Writer"
Cohesion: 0.11
Nodes (5): Writer, Fill, LavaTubeLayout, Room, Tube

### Community 14 - "Kind"
Cohesion: 0.03
Nodes (58): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+50 more)

### Community 17 - "net.minecraft.world.entity.Entity"
Cohesion: 0.09
Nodes (3): DungeonMob, Multipart, Ride

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 21 - "TippingSlab"
Cohesion: 0.05
Nodes (5): GanymedeMob, Part, Parted, RiftSpanner, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (12): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, MoonSkyTest, NavTest (+4 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (35): Ports, OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock (+27 more)

### Community 27 - "Reg"
Cohesion: 0.16
Nodes (3): Reg, Blocks, Items

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (52): CallistoBaseLayout, Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY (+44 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (15): SpaceRSClient.Particles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+7 more)

### Community 36 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (5): Entity, JumpDriveBlockEntity, NavComputerBlockEntity, Seat, Entity

### Community 37 - "Stores"
Cohesion: 0.15
Nodes (5): Stores, Holder, CatcherConsoleBlock, HarbourConsoleBlock, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "Floater"
Cohesion: 0.02
Nodes (15): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, GasLeech (+7 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.05
Nodes (8): FabricPlatform, NeoFluids, Methane, NeoPlatform, StoreTests, FluidSpec, Platform, Holder

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.04
Nodes (6): Air, IoMob, CinderHoop, NeedleWalker, Part, Breath

### Community 48 - "DungeonMob"
Cohesion: 0.02
Nodes (20): FrostTick, Guardian, Mite, Shade, Wisp, Wraith, Crawler, Drifter (+12 more)

### Community 49 - "SaturnAir"
Cohesion: 0.11
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "RigBlockEntity"
Cohesion: 0.07
Nodes (3): PumpjackBlockEntity, RigBlockEntity, SeismicBlockEntity

### Community 52 - "EntityMixin.java"
Cohesion: 0.14
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 54 - "Hooks.java"
Cohesion: 0.09
Nodes (15): SurveyPayload, Hooks, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+7 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.10
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 58 - "Ship"
Cohesion: 0.07
Nodes (8): Pose, Ship, ShipSync, Ride, Shipyard, ShipyardData, Control, Move

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "FabricFluids.java"
Cohesion: 0.18
Nodes (4): FabricFluids, Heavy, Heavy, Heavy

### Community 62 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.04
Nodes (13): SuitSlot, Slot, TankSlots, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock (+5 more)

### Community 63 - ".get"
Cohesion: 0.06
Nodes (8): GasScoop, JupiterHazards, RamTest, Reentry, Rivets, Seat, UranusHazards, GasGiant

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.08
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 67 - "NeoStores.java"
Cohesion: 0.09
Nodes (4): JetpackTank, NeoStores, Tank, RefineryItems

### Community 69 - "NeptuneSkyFx"
Cohesion: 0.07
Nodes (6): NeptuneSkyFx, Glimmer, NEPTUNE, NeptuneAir, Spot, NeptuneAirTest

### Community 71 - "mth"
Cohesion: 0.07
Nodes (6): DustParticles, GantryHologram, Mars, Neptune, SaturnRings, Titan

### Community 72 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.03
Nodes (28): OilField, CallistoBase, CloudStation, EuropaStation, Piece, FreighterWreck, Harbour, HuygensProbe (+20 more)

### Community 73 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.07
Nodes (12): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, Piece, KrakenAltarFeature, Piece, Piece (+4 more)

### Community 75 - "Moth"
Cohesion: 0.12
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.07
Nodes (6): HarbourLightFx, RingSky, LiquidCapture, Submission, SystemRenderer, SkyRendererMixin

### Community 77 - "Registrar"
Cohesion: 0.11
Nodes (4): SpaceRSFabric, Content.Spawns, Registrar, Components

### Community 78 - "TankScreen.java"
Cohesion: 0.10
Nodes (5): SuitPanel, Tab, Open, AbstractContainerScreenAccessor, SteppedInterpolationDataAccessor

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.05
Nodes (7): Spawns, MarsMob, Newt, Weaver, PhobosMob, Moth, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 86 - "SpaceRS.java"
Cohesion: 0.02
Nodes (67): SpaceRS, CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE (+59 more)

### Community 90 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.08
Nodes (3): FluidStore, ElectrolyzerBlockEntity, FuelTankBlockEntity

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.10
Nodes (3): FabricTests, ServerTests, Test

### Community 95 - ".at"
Cohesion: 0.13
Nodes (9): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point (+1 more)

### Community 97 - "org.joml.Vector3d"
Cohesion: 0.07
Nodes (7): EngineSound, Push, Approach, RingMap, SphereMap, PushTest, SphereMapTest

### Community 98 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "SpaceRSFluid"
Cohesion: 0.09
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 101 - "FabricStores"
Cohesion: 0.18
Nodes (3): FabricStores, Cable, Move

### Community 102 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (3): LightKite, CrustRaft, CrudeOil

### Community 103 - "PhobosTerrain"
Cohesion: 0.19
Nodes (3): Sampler, PhobosTerrain, PhobosTerrainTest

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.05
Nodes (5): ItemMixin, Net, Europa, Uranus, UranusAir

### Community 113 - "ShipPhysics"
Cohesion: 0.07
Nodes (10): Autopilot, RigidBody, RingHazards, ShipPhysics, Body, Contact, Engine, Hull (+2 more)

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 120 - "net.minecraft.world.entity.Entity"
Cohesion: 0.05
Nodes (19): HumanoidMobRendererMixin, ItemEntityMixin, PlayerMixin, ProjectileUtilMixin, ServerLevelMixin, ServerPlayerMixin, AbstractArrowMixin, BlockItemMixin (+11 more)

### Community 121 - "CelestialBody"
Cohesion: 0.10
Nodes (5): Body, EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "ClientShips.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 127 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (8): BolasRenderer, KiteRenderer, KrakenRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer, SpannerRenderer, TrainRenderer

### Community 129 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 133 - "Slinger"
Cohesion: 0.09
Nodes (5): Slinger, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 134 - "CraterLeaper"
Cohesion: 0.07
Nodes (5): CallistoMob, CraterLeaper, MirrorBeetle, Aim, Flee

### Community 138 - ".at"
Cohesion: 0.10
Nodes (15): Last, Sampler, UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE (+7 more)

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.05
Nodes (11): LevelMixin, BaseFireBlockMixin, ChunkMapMixin, ClientChunkCacheMixin, InventoryMenuMixin, IrisMixin, LevelMixin, NoiseBasedChunkGeneratorMixin (+3 more)

### Community 144 - ".at"
Cohesion: 0.16
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 145 - "MachinePayload"
Cohesion: 0.18
Nodes (3): MachineScreen, ModernGui, MachinePayload

### Community 146 - "Fog"
Cohesion: 0.10
Nodes (5): Fog, SpokeFx, UranusSkyFx, VenusSkyFx, FogRendererMixin

### Community 147 - "SpaceRSClient"
Cohesion: 0.08
Nodes (8): SpaceRSClient.Receivers, SpaceRSClient, Extraction, Fluids, HudLayers, Particles, Receivers, SurveyScreen

### Community 151 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (8): Holo, CableBlock, Face, Taker, Multiblock, HeatShieldBlockEntity, Piece, OrganPipeBlock

### Community 156 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 158 - "Post"
Cohesion: 0.20
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 159 - "TitanSkyFx"
Cohesion: 0.13
Nodes (5): TitanSkyFx, Drop, move(), TitanAir, TitanAirTest

### Community 161 - "Ball"
Cohesion: 0.22
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 162 - "GantryRenderer.java"
Cohesion: 0.12
Nodes (4): ElectrolyzerRenderer, GantryRenderer, Frame, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 168 - "LanternJelly"
Cohesion: 0.04
Nodes (4): EchoHunter, LanternJelly, PlumeColony, VentCrab

### Community 169 - "org.spongepowered.asm.mixin.Shadow"
Cohesion: 0.11
Nodes (4): BodyPart, ClientLevelMixin, ParticleMixin, PlayerListMixin

### Community 172 - "MarsCaves"
Cohesion: 0.25
Nodes (3): MarsCaves, Sampler, MarsCavesTest

### Community 177 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.10
Nodes (5): Tank, JetpackTank, Droplets, Held, DropletsTest

### Community 182 - "Eater"
Cohesion: 0.07
Nodes (5): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider

### Community 183 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 185 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 201 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 204 - "Content"
Cohesion: 0.02
Nodes (14): Content, OxygenCandleItem, OxygenTankItem, SpaceSuitItem, TankMenu, AshClump, Ember, Shard (+6 more)

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.13
Nodes (4): ShipHud, JumpCost, Nav, JumpTest

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 241 - "Kind"
Cohesion: 0.09
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 243 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.08
Nodes (6): IslandRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, GeoEntityRenderer<T, EntityRenderState>, Renderers, LivelyRenderer<T>

### Community 249 - "EnergyStore"
Cohesion: 0.06
Nodes (6): Energy, Cable, Energy, Ports, EnergyStore, BatteryBlockEntity

## Knowledge Gaps
- **718 isolated node(s):** `RINGS_SOLID`, `RINGS_BLOCK`, `DRIFT_ICE_SOLID`, `DRIFT_ICE_BLOCK`, `REST` (+713 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1649 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **156 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `SpaceRSFabricClient.java`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `Organist`, `net.minecraft.client.multiplayer.ClientLevel`, `org.jspecify.annotations.Nullable`, `Stores`, `CleopatraGuardian`, `Floater`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `net.minecraft.world.entity.LivingEntity`, `DungeonMob`, `RigBlockEntity`, `Hooks.java`, `SpaceRSJei`, `FabricTests.java`, `FabricFluids.java`, `net.minecraft.world.entity.player.Player`, `.get`, `WinchCage`, `Rivetling`, `NeoStores.java`, `mth`, `net.minecraft.resources.ResourceKey`, `Eater`, `net.minecraft.util.RandomSource`, `Moth`, `Registrar`, `TankScreen.java`, `net.minecraft.world.entity.EntitySpawnReason`, `KnobLurker`, `SpaceRSFabric.java`, `SpaceRS.java`, `SpaceRSNeoForge.java`, `net.minecraft.world.level.material.Fluid`, `.get`, `RefineryBlockEntity`, `DuneSkiff`, `Samara`, `net.minecraft.world.phys.Vec3`, `GeothermalBlockEntity`, `net.minecraft.server.level.ServerPlayer`, `RiftEel`, `GeneratorBlockEntity.java`, `.of`, `CanyonPiper`, `net.minecraft.world.entity.Entity`, `Toppler`, `.terrainSalts`, `net.minecraft.world.phys.AABB`, `EmberStar`, `Slinger`, `CraterLeaper`, `DriftRockRenderer.java`, `Hand`, `Worm`, `Jelly`, `net.minecraft.core.Direction`, `OxygenGeneratorBlockEntity`, `GantryRenderer.java`, `DriftRock`, `LanternJelly`, `net.minecraft.world.level.Level`, `Tank`, `Eater`, `CraneConsoleBlock`, `FilingSwarm`, `EnergyStore`?**
  _High betweenness centrality (0.196) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `RINGS_SOLID`, `RINGS_BLOCK`, `DRIFT_ICE_SOLID` to the rest of the system?**
  _718 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `CatcherLayout`, `Plan`, `SkeletonLayout`, `net.minecraft.resources.ResourceKey`, `RefineryLayout`, `.hash`, `.terrainSalts`, `DiverLayout`, `UranusBuildsTest`, `.block`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.10420168067226891 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `net.minecraft.util.RandomSource`, `IceMineLayout`, `.at`, `net.minecraft.core.Direction`, `Kind`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._