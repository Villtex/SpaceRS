# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 356 files · ~336,819 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6870 nodes · 22752 edges · 234 communities (88 shown, 146 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 939 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `7fae0d9d`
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
- .get
- Writer
- Kind
- Core
- .SpaceRSClient
- Kind
- org.junit.jupiter.api.Test
- SparkTrain
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.phys.shapes.VoxelShape
- Content
- GantryBlockEntity
- Kind
- MagicIsland
- RiftSpanner
- KnobLurker
- Kind
- ShieldFx
- assertequals
- IoTerrain
- net.minecraft.world.entity.player.Player
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- LanternJelly
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- com.mojang.serialization.MapCodec
- org.jspecify.annotations.Nullable
- NeedleWalker
- net.minecraft.world.level.Level
- MercuryTerrain
- VenusTerrain
- LightKite
- net.minecraft.world.phys.AABB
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
- .spacers$space
- WinchCage
- StationConsoleBlock
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- PumpjackBlockEntity
- .register
- org.spongepowered.asm.mixin.injection.Inject
- TippingSlab
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.util.RandomSource
- KnobLurker
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- net.minecraft.world.entity.Entity
- EuropaStationLayout
- net.minecraft.server.level.ServerLevel
- ShipRenderer.java
- GasGiant
- FilingSwarm
- SpaceRS.java
- Multiblock
- HarbourLayout
- HarbourLayoutTest
- DuneSkiff
- JupiterSkyFx
- DustStormFx
- .kind
- net.minecraft.world.entity.LivingEntity
- net.neoforged.neoforge.transfer.fluid.FluidResource
- EntityMixin.java
- CallistoBaseLayout
- UranusAir
- .of
- net.minecraft.core.Direction
- RiftEel
- PhobosTerrain
- GantryScreen
- FrostEater
- Floater
- RefineryLayout
- GanymedeMob
- CableBlock.java
- GeneratorBlockEntity.java
- RingTerrain
- Part
- ShipPhysics
- GeothermalBlockEntity
- TankSlots.java
- StationConsoleBlock
- net.minecraft.world.item.Item
- OxygenGeneratorBlockEntity
- .weightless
- CloudStationLayout
- .sampleVolume
- CelestialBody
- .fbm
- set
- org.spongepowered.asm.mixin.Mixin
- Weightless
- .hash
- .renderOxygen
- RigBlockEntity
- IceStationLayout
- IceStationLayout
- com.geckolib.animatable.instance.AnimatableInstanceCache
- SulfurMineLayout
- UranusTerrain
- UranusTerrain
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- EuropaStationLayoutTest
- Samara
- .registerGoals
- NoiseBasedChunkGeneratorMixin.java
- .azimuth
- EchoHunter
- ListeningPostLayoutTest
- DriftRockRenderer.java
- ServerGamePacketListenerAccessor.java
- Act
- OxygenGeneratorBlockEntity
- Post
- .height
- TankScreen
- .height
- JupiterAirTest
- Lurker
- MarsCaves
- .kind
- Swimmer
- VenusSkyFx
- .SpaceRSClient
- SulfurMineLayoutTest.java
- ModernGui
- Open
- FrostTick
- DrinkGoal
- Seat
- ShipHud
- Kind
- LowGravity
- Temperature
- Burrower
- TitanAir
- VentGoal
- Moth
- Piece
- .SpaceRS
- CraterLeaper
- ListeningPostLayoutTest
- EuropaMob
- SulfurMineLayoutTest
- .want
- .at
- .toSphere
- .berm
- Content
- .LivelyRenderer
- Ball
- .unit
- ElectrolyzerScreen
- .unit
- net.minecraft.resources.Identifier
- LavaTubeLayoutTest.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 338 edges
2. `Ship` - 106 edges
3. `Kind` - 99 edges
4. `JupiterArt` - 87 edges
5. `SpaceRS` - 81 edges
6. `VentKraken` - 75 edges
7. `Kind` - 70 edges
8. `Kind` - 68 edges
9. `GantryBlockEntity` - 65 edges
10. `NavScreen` - 64 edges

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

## Communities (234 total, 146 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.10
Nodes (16): Sampler, EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice (+8 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 12 - ".get"
Cohesion: 0.09
Nodes (5): JupiterHazards, RamTest, Reentry, RingHazards, UranusHazards

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (57): ListeningPostLayout, Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY (+49 more)

### Community 18 - ".SpaceRSClient"
Cohesion: 0.07
Nodes (5): SaturnSkyFx, Brush, SATURN, SaturnAir, SaturnAirTest

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (53): IceMineLayout, Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL (+45 more)

### Community 20 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (13): Impulse, Thrust, LeapTest, ApproachTest, ImpulseTest, MoonSkyTest, NavTest, OrbitTest (+5 more)

### Community 21 - "SparkTrain"
Cohesion: 0.05
Nodes (3): Part, Parted, SparkTrain

### Community 22 - "StormLeviathan"
Cohesion: 0.05
Nodes (3): StormLeviathan, Jump, ShipSync

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.02
Nodes (30): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, LightningCollectorBlock (+22 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 32 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.05
Nodes (10): Step, OxygenCandleItem, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, SawConsoleBlock, SonarBlock (+2 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.07
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.09
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.09
Nodes (8): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, SlingerRenderer, TrainRenderer, WinchCageRenderer

### Community 45 - "com.mojang.serialization.MapCodec"
Cohesion: 0.03
Nodes (35): OilField, CallistoBase, CleopatraFeature, CloudStation, EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID (+27 more)

### Community 46 - "org.jspecify.annotations.Nullable"
Cohesion: 0.06
Nodes (7): Air, DriftRock, Europa, Jupiter, Saturn, SaturnRings, Uranus

### Community 48 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (4): VenusMob, FrostEater, Jelly, Ray

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (3): SpaceRSJei, Machine, AbstractRecipeCategory<>

### Community 56 - "Plan"
Cohesion: 0.13
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 58 - "Ship"
Cohesion: 0.08
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 59 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (6): ElectrolyzerRenderer, GantryRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 60 - ".at"
Cohesion: 0.19
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 64 - ".spacers$space"
Cohesion: 0.09
Nodes (10): EnvironmentAttributeSystemMixin, SkyRendererMixin, UranusAir, Layer, CORE, DIAMONDS, HAZE, METHANE (+2 more)

### Community 67 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "PumpjackBlockEntity"
Cohesion: 0.12
Nodes (4): EngineSound, MachineScreen, SurveyScreen, SurveyPayload

### Community 71 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (7): BaseFireBlockMixin, ChunkGeneratorMixin, InventoryMenuMixin, ParticleMixin, ServerLevelMixin, WorldBorderMixin, Titan

### Community 73 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (4): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (15): Piece, AcidGeyserFeature, Piece, Piece, Piece, HoarfrostFeature, HollowSnailFeature, Piece (+7 more)

### Community 75 - "KnobLurker"
Cohesion: 0.09
Nodes (4): Leap, Hopper, Leaper, Roller

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (14): Satellite, Guardian, Mite, Shade, Wisp, Wraith, AuroraWraith, IceSwarmer (+6 more)

### Community 78 - "SuitPanel.java"
Cohesion: 0.12
Nodes (3): SuitPanel, AvatarRenderStateModifier, Tab

### Community 79 - "net.minecraft.world.entity.Entity"
Cohesion: 0.13
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 81 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.18
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 82 - "ShipRenderer.java"
Cohesion: 0.06
Nodes (7): DriftRockRenderer, State, JetpackLayer, ShipRenderer, Draw, Mesh, Quad

### Community 86 - "SpaceRS.java"
Cohesion: 0.02
Nodes (58): AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, RidePayload, ShipsPayload, SteerPayload (+50 more)

### Community 91 - "JupiterSkyFx"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.12
Nodes (3): AshClump, Ember, Shard

### Community 95 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.16
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.05
Nodes (12): Holo, MachinePayload, Bar, Multiblock, HeatShieldBlockEntity, Piece, Site, BASE (+4 more)

### Community 106 - "Floater"
Cohesion: 0.04
Nodes (10): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, Hull, Hunter (+2 more)

### Community 108 - "GanymedeMob"
Cohesion: 0.13
Nodes (10): GanymedeMob, Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH (+2 more)

### Community 109 - "CableBlock.java"
Cohesion: 0.13
Nodes (3): CableBlock, Face, Net

### Community 111 - "RingTerrain"
Cohesion: 0.09
Nodes (5): RingTerrain, Body, Moon, Rock, RingTerrainTest

### Community 113 - "ShipPhysics"
Cohesion: 0.07
Nodes (9): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, ShipyardData (+1 more)

### Community 117 - "StationConsoleBlock"
Cohesion: 0.11
Nodes (5): CraneConsoleBlock, HarbourConsoleBlock, Piece, StationConsoleBlock, StationMachineBlockEntity

### Community 121 - ".weightless"
Cohesion: 0.10
Nodes (4): RingSky, SystemRenderer, Body, RingMap

### Community 123 - ".sampleVolume"
Cohesion: 0.21
Nodes (3): Last, Sampler, UranusTerrainTest

### Community 124 - "CelestialBody"
Cohesion: 0.09
Nodes (6): Heat, Approach, Autopilot, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.15
Nodes (10): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+2 more)

### Community 126 - "set"
Cohesion: 0.07
Nodes (17): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Kind, AIR (+9 more)

### Community 127 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.19
Nodes (4): ContainerOpenersCounterMixin, ItemMixin, LevelMixin, SoundEngineMixin

### Community 128 - "Weightless"
Cohesion: 0.10
Nodes (4): Frame, Weightless, PlayerMixin, Methane

### Community 135 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (7): SpaceSuitItem, DungeonMob, Weaver, Moth, Entity, JumpDriveBlockEntity, Entity

### Community 138 - "UranusTerrain"
Cohesion: 0.31
Nodes (3): UranusTerrain, Column, Span

### Community 139 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.18
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 143 - ".registerGoals"
Cohesion: 0.13
Nodes (5): LookAtPlayerGoal, MeleeAttackGoal, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 144 - "NoiseBasedChunkGeneratorMixin.java"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "OxygenGeneratorBlockEntity"
Cohesion: 0.10
Nodes (4): BlockItemMixin, LevelExtractorMixin, ServerPlayerGameModeMixin, Shipyard

### Community 152 - "Post"
Cohesion: 0.15
Nodes (5): Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 160 - ".kind"
Cohesion: 0.15
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 163 - ".SpaceRSClient"
Cohesion: 0.07
Nodes (4): GantryHologram, SpokeFx, TitanSkyFx, UranusSkyFx

### Community 167 - "Open"
Cohesion: 0.24
Nodes (3): TankMenu, Open, Slot

### Community 171 - "ShipHud"
Cohesion: 0.10
Nodes (4): ShipHud, JumpCost, Nav, PilotPayload

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 175 - "Burrower"
Cohesion: 0.09
Nodes (4): MercuryMob, Burrower, Snail, Strider

### Community 180 - "Piece"
Cohesion: 0.17
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 182 - "CraterLeaper"
Cohesion: 0.05
Nodes (5): CallistoMob, CraterLeaper, MirrorBeetle, Aim, Flee

### Community 198 - ".at"
Cohesion: 0.13
Nodes (3): Spokes, IceMineLayoutTest, SpokesTest

### Community 204 - "Content"
Cohesion: 0.03
Nodes (8): Content, CrudeOilBlock, BatteryBlockEntity, EngineBlock, FuelTankBlockEntity, DustWebBlock, Mars, SealBlock

### Community 230 - ".unit"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 231 - "net.minecraft.resources.Identifier"
Cohesion: 0.06
Nodes (6): ElectrolyzerScreen, ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

## Knowledge Gaps
- **658 isolated node(s):** `HAZE`, `METHANE`, `SULFIDE`, `WATER`, `DIAMONDS` (+653 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1445 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **146 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `Core`, `.register`, `net.minecraft.world.entity.LivingEntity`, `SparkTrain`, `StormLeviathan`, `Worm`, `net.minecraft.world.phys.shapes.VoxelShape`, `Content`, `GantryBlockEntity`, `MagicIsland`, `RiftSpanner`, `KnobLurker`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `LanternJelly`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `VentKraken`, `com.mojang.serialization.MapCodec`, `org.jspecify.annotations.Nullable`, `NeedleWalker`, `net.minecraft.world.level.Level`, `LightKite`, `net.minecraft.world.phys.AABB`, `CrustRaft`, `SpaceRSClient.java`, `SpaceRSJei.java`, `JovianDensity`, `GantryRenderer.java`, `WinchCage`, `StationConsoleBlock`, `TippingSlab`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.util.RandomSource`, `KnobLurker`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `ShipRenderer.java`, `TitanSkyFx.java`, `FilingSwarm`, `SpaceRS.java`, `Multiblock`, `DuneSkiff`, `net.minecraft.world.entity.LivingEntity`, `net.neoforged.neoforge.transfer.fluid.FluidResource`, `EntityMixin.java`, `UranusAir`, `.of`, `net.minecraft.core.Direction`, `RiftEel`, `FrostEater`, `Floater`, `CableBlock.java`, `GeneratorBlockEntity.java`, `GeothermalBlockEntity`, `TankSlots.java`, `StationConsoleBlock`, `net.minecraft.world.item.Item`, `OxygenGeneratorBlockEntity`, `Weightless`, `.renderOxygen`, `IceStationLayout`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `UranusTerrain`, `Samara`, `EchoHunter`, `ListeningPostLayoutTest`, `DriftRockRenderer.java`, `OxygenGeneratorBlockEntity`, `Lurker`, `Open`, `FrostTick`, `Seat`, `Burrower`, `CraterLeaper`, `net.minecraft.resources.Identifier`?**
  _High betweenness centrality (0.157) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `HAZE`, `METHANE`, `SULFIDE` to the rest of the system?**
  _658 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `HarbourLayout` connect `HarbourLayout` to `Kind`, `net.minecraft.util.RandomSource`, `HarbourLayoutTest`, `.kind`, `.tower`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.10160427807486631 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `HarbourLayout`, `.tower`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._