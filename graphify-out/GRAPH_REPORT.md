# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 377 files · ~367,083 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7377 nodes · 24545 edges · 255 communities (95 shown, 160 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 1026 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `49c582b3`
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
- Shipyard
- Writer
- Kind
- Core
- .register
- SaturnSkyFx
- Kind
- MirrorImage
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
- Moth
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- IoTerrain
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- LanternJelly
- VentKraken
- CatcherLayout
- DriftRock
- NeedleWalker
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- LightKite
- DeepEater
- net.minecraft.world.phys.Vec3
- SpaceRSClient.java
- SpaceRSJei.java
- Plan
- JupiterMob
- Ship
- ElectrolyzerBlockEntity
- .at
- Kind
- net.minecraft.world.entity.player.Player
- CraterLeaper
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- NavScreen
- Ship.java
- .register
- org.joml.Vector3d
- ShipSync.java
- SuitSlot
- com.mojang.serialization.MapCodec
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- SuitPanel.java
- SulfurMineLayout
- EuropaStationLayout
- DungeonMob
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- FilingSwarm
- SpaceRS.java
- CinderHoop
- HarbourLayout
- Part
- DuneSkiff
- JupiterAir
- DustStormFx
- ServerTests
- LowGravity
- PumpjackBlockEntity
- .day
- CallistoBaseLayout
- Piece
- Weightless
- SpaceSuitItem.java
- CableBlock
- RiftEel
- PhobosTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- Eater
- Post
- RefineryLayout
- GanymedeTerrain
- CloudStationLayout
- .tick
- RingTerrain
- Part
- net.minecraft.server.level.ServerLevel
- RigidBody
- GeothermalBlockEntity
- TankSlots.java
- Floater
- CanyonPiper
- net.neoforged.neoforge.transfer.fluid.FluidResource
- OxygenGeneratorBlockEntity.java
- SystemRenderer
- net.minecraft.world.entity.LivingEntity
- ServerTests.java
- CelestialBody
- .fbm
- GanymedeMob
- SphereMap
- EmberStar
- IceStationLayout
- .terrainSalts
- Samara
- IceMineLayout
- PlumeColony
- KnobLurker
- GeneratorBlockEntity.java
- DiverLayout
- RigBlockEntity
- .at
- Shipyard.java
- EuropaStationLayoutTest
- EchoHunter
- UranusBuildsTest
- Jelly
- .at
- .azimuth
- .register
- ListeningPostLayout
- .postProcess
- OrganistArm
- Act
- RefineryBlockEntity
- Piece
- Runner
- JetpackLayer.java
- Act
- NearTubeFilter
- MarsCaves
- JetpackItem
- SeismicBlockEntity
- GantryRenderer.java
- TitanSkyFx
- HarbourLight
- SulfurMineLayoutTest
- .want
- BlueprintItem.java
- Act
- net.minecraft.core.component.DataComponentGetter
- ShipHud
- .postProcess
- ElectrolyzerMenu
- Temperature
- .block
- .toSystem
- DriftRockRenderer.java
- HarbourLayoutTest
- Piece
- .of
- JumpDriveBlockEntity
- net.minecraft.world.entity.EntityDimensions
- Arm
- ListeningPostLayoutTest
- .postProcess
- .axis
- RingTerrainTest
- IoObservatoryLayoutTest
- .kind
- ShipyardData
- Piece
- Open
- Content
- NavMenu
- CallistoBaseLayoutTest
- Seat
- .speed
- JumpCost
- Ball
- Nav
- Picture
- LurkGoal
- .tick
- Layer
- Kind
- .orbit
- Piece
- SpaceRSFabric
- net.minecraft.world.phys.AABB

## God Nodes (most connected - your core abstractions)
1. `Content` - 356 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 117 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 83 edges
6. `VentKraken` - 75 edges
7. `Toppler` - 72 edges
8. `Organist` - 71 edges
9. `Kind` - 70 edges
10. `ServerTests` - 69 edges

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

## Communities (255 total, 160 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.06
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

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
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (12): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+4 more)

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
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (26): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, BatteryBlockEntity, CasingBlock, ElectrolyzerBlock (+18 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Organist"
Cohesion: 0.05
Nodes (3): Organist, Arm, Hand

### Community 32 - "Moth"
Cohesion: 0.04
Nodes (8): MirrorBeetle, Aim, Flee, Newt, Snail, Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.19
Nodes (5): ShieldFx, Draw, Shade, Surface, HeatShieldPayload

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (6): Approach, Impulse, ApproachTest, ImpulseTest, MoonSkyTest, FreighterWreckLayoutTest

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (17): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+9 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (17): Holo, LightningCollectorBlock, Multiblock, FusionReactorBlock, HeatShieldBlockEntity, AcidVentBlock, BlackIceBlock, CatcherConsoleBlock (+9 more)

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (9): Guardian, Shade, Wisp, Wraith, IceSwarmer, Crawler, Drifter, Spitter (+1 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "DeepEater"
Cohesion: 0.04
Nodes (9): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel (+1 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.08
Nodes (6): Plan, JupiterProbeLayout, LightningStationLayout, ObservatoryLayout, TankerWreckLayout, JupiterBuildsTest

### Community 57 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 58 - "Ship"
Cohesion: 0.07
Nodes (7): AbstractInterpolationHandlerMixin, Pose, RidingInterpolation, Ship, Ride, Move, PoseTest

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.10
Nodes (11): CassiniLayout, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+3 more)

### Community 62 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.06
Nodes (9): OxygenCandleItem, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, SawConsoleBlock, StormAltarBlock (+1 more)

### Community 63 - "CraterLeaper"
Cohesion: 0.09
Nodes (3): CallistoMob, CraterLeaper, FrostTick

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 71 - "org.joml.Vector3d"
Cohesion: 0.05
Nodes (8): Heat, GasGiant, Saturn, SaturnRings, Spokes, Titan, Uranus, UranusAir

### Community 72 - "ShipSync.java"
Cohesion: 0.10
Nodes (4): ClientPacketListenerMixin, ServerGamePacketListenerAccessor, ServerGamePacketListenerImplMixin, SteppedInterpolationDataAccessor

### Community 73 - "SuitSlot"
Cohesion: 0.12
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 74 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (28): OilField, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece, FreighterWreck (+20 more)

### Community 75 - "Roller"
Cohesion: 0.09
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.06
Nodes (9): WaterAvoidingRandomStrollGoal, net.minecraft.world.entity.ai.goal.MeleeAttackGoal, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal (+1 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "DungeonMob"
Cohesion: 0.09
Nodes (4): DungeonMob, MarsMob, Weaver, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.08
Nodes (3): Air, SpaceRSNeoForge, SpaceRSNeoForgeClient

### Community 86 - "SpaceRS.java"
Cohesion: 0.02
Nodes (62): SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, RidePayload (+54 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.09
Nodes (7): DustStormFx, Devil, Howl, EngineSound, Mars, Wind, WindTest

### Community 93 - "ServerTests"
Cohesion: 0.09
Nodes (3): MothTests, ServerTests, Test

### Community 98 - "Piece"
Cohesion: 0.18
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "SpaceSuitItem.java"
Cohesion: 0.06
Nodes (5): OxygenTankItem, SpaceSuitItem, ItemMixin, AshClump, Ember

### Community 101 - "CableBlock"
Cohesion: 0.15
Nodes (3): CableBlock, Face, Net

### Community 102 - "RiftEel"
Cohesion: 0.11
Nodes (4): EuropaMob, RiftEel, Swimmer, Europa

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 104 - "net.minecraft.client.gui.GuiGraphicsExtractor"
Cohesion: 0.11
Nodes (5): GantryScreen, Cube, MachineScreen, ModernGui, SurveyScreen

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "Post"
Cohesion: 0.11
Nodes (9): Post, CALLISTO, EUROPA, GANYMEDE, IO, IoVolcanoes, Lump, Vent (+1 more)

### Community 108 - "GanymedeTerrain"
Cohesion: 0.09
Nodes (14): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+6 more)

### Community 110 - ".tick"
Cohesion: 0.08
Nodes (4): JupiterHazards, Reentry, RingHazards, UranusHazards

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.08
Nodes (9): Autopilot, GasScoop, Jump, ShipPhysics, Body, Contact, Engine, Hull (+1 more)

### Community 119 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.17
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 123 - "ServerTests.java"
Cohesion: 0.09
Nodes (6): UranusDensity, Rule, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.11
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 134 - "KnobLurker"
Cohesion: 0.14
Nodes (3): KnobLurker, Folded, GoHome

### Community 138 - ".at"
Cohesion: 0.09
Nodes (15): Last, Sampler, UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE (+7 more)

### Community 139 - "Shipyard.java"
Cohesion: 0.04
Nodes (24): ClientShips, Entry, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ClientLevelMixin (+16 more)

### Community 143 - "Jelly"
Cohesion: 0.05
Nodes (4): VenusMob, Jelly, Ray, Slinger

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - ".register"
Cohesion: 0.07
Nodes (4): GantryHologram, SpokeFx, UranusSkyFx, VenusSkyFx

### Community 149 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 156 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 158 - "MarsCaves"
Cohesion: 0.25
Nodes (3): MarsCaves, Sampler, MarsCavesTest

### Community 162 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (6): ElectrolyzerRenderer, GantryRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 163 - "TitanSkyFx"
Cohesion: 0.15
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 169 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 173 - "ElectrolyzerMenu"
Cohesion: 0.11
Nodes (3): ElectrolyzerScreen, ElectrolyzerMenu, Slot

### Community 181 - "JumpDriveBlockEntity"
Cohesion: 0.11
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 182 - "net.minecraft.world.entity.EntityDimensions"
Cohesion: 0.09
Nodes (3): MercuryMob, Burrower, Strider

### Community 199 - "ShipyardData"
Cohesion: 0.11
Nodes (5): Rivets, Seat, ShipsPayload, ShipSync, ShipyardData

### Community 201 - "Open"
Cohesion: 0.22
Nodes (3): TankMenu, Open, Slot

### Community 204 - "Content"
Cohesion: 0.03
Nodes (8): Content, CrudeOilBlock, NavComputerBlockEntity, CoreSummonerBlock, DivingBell, SealBlock, WinchBlock, Hoist

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 236 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 238 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.07
Nodes (12): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, OrganistRenderer (+4 more)

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1555 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **160 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `Core`, `.register`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `Worm`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.world.level.Level`, `net.minecraft.server.level.ServerPlayer`, `MagicIsland`, `Organist`, `Moth`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `LanternJelly`, `VentKraken`, `DriftRock`, `NeedleWalker`, `net.minecraft.sounds.SoundEvent`, `LightKite`, `DeepEater`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `SpaceRSJei.java`, `JupiterMob`, `ElectrolyzerBlockEntity`, `net.minecraft.world.entity.player.Player`, `CraterLeaper`, `WinchCage`, `Rivetling`, `SparkTrain`, `org.joml.Vector3d`, `com.mojang.serialization.MapCodec`, `Roller`, `Lurker`, `SuitPanel.java`, `DungeonMob`, `SpaceRSNeoForge.java`, `RiftSpanner`, `FilingSwarm`, `SpaceRS.java`, `CinderHoop`, `DuneSkiff`, `PumpjackBlockEntity`, `SpaceSuitItem.java`, `CableBlock`, `RiftEel`, `Eater`, `GeothermalBlockEntity`, `TankSlots.java`, `Floater`, `CanyonPiper`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.entity.LivingEntity`, `ServerTests.java`, `EmberStar`, `.terrainSalts`, `Samara`, `PlumeColony`, `KnobLurker`, `GeneratorBlockEntity.java`, `EchoHunter`, `Jelly`, `RefineryBlockEntity`, `Runner`, `RefineryBlockEntity.java`, `JetpackItem`, `SeismicBlockEntity`, `GantryRenderer.java`, `BlueprintItem.java`, `net.minecraft.core.component.DataComponentGetter`, `ElectrolyzerMenu`, `DriftRockRenderer.java`, `JumpDriveBlockEntity`, `net.minecraft.world.entity.EntityDimensions`, `Open`, `NavMenu`, `Seat`, `net.minecraft.world.phys.AABB`?**
  _High betweenness centrality (0.161) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Kind`, `org.junit.jupiter.api.Test`, `net.minecraft.core.BlockPos`, `CatcherLayout`, `Plan`, `Kind`, `SkeletonLayout`, `RefineryLayout`, `.terrainSalts`, `DiverLayout`, `UranusBuildsTest`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.059932659932659935 - nodes in this community are weakly interconnected._
- **Why does `VentKraken` connect `VentKraken` to `net.minecraft.world.entity.Entity`, `net.minecraft.core.BlockPos`, `net.minecraft.world.entity.player.Player`, `Part`, `Part`, `Act`, `net.neoforged.neoforge.entity.PartEntity`, `Arm`, `Content`, `.toWorld`, `Kind`, `net.minecraft.world.phys.AABB`, `.registerControllers`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._