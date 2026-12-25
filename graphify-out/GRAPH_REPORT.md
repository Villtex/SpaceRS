# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 356 files · ~337,129 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6873 nodes · 22748 edges · 235 communities (98 shown, 137 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 939 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `9eaec19f`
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
- net.minecraft.world.entity.LivingEntity
- .SpaceRSClient
- Kind
- org.junit.jupiter.api.Test
- TippingSlab
- StormLeviathan
- Kind
- Worm
- Art
- net.minecraft.world.phys.shapes.VoxelShape
- net.minecraft.world.entity.EntityType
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
- mth
- Art
- LanternJelly
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- Content.java
- DriftRockRenderer.java
- net.minecraft.world.entity.LivingEntity
- Jelly
- MercuryTerrain
- VenusTerrain
- LightKite
- net.minecraft.world.phys.AABB
- net.minecraft.world.phys.Vec3
- SpaceRSClient.java
- SpaceRSJei.java
- Plan
- JovianDensity
- Ship
- ElectrolyzerBlockEntity
- .at
- Piece
- org.jspecify.annotations.Nullable
- Layer
- WinchCage
- StationConsoleBlock
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- PumpjackBlockEntity
- .register
- org.spongepowered.asm.mixin.Mixin
- SaturnAir
- org.spongepowered.asm.mixin.Mixin
- net.minecraft.util.RandomSource
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- net.minecraft.world.entity.Entity
- EuropaStationLayout
- net.minecraft.server.level.ServerLevel
- ShipRenderer.java
- SpaceRS.java
- ShipyardData
- FilingSwarm
- SpaceRS.java
- Multiblock
- HarbourLayout
- .kind
- DuneSkiff
- JupiterSkyFx
- DustStormFx
- net.minecraft.world.entity.LivingEntity
- net.neoforged.neoforge.transfer.fluid.FluidResource
- net.minecraft.world.level.storage.ValueInput
- CallistoBaseLayout
- UranusAir
- .of
- net.minecraft.core.BlockPos
- RiftEel
- PhobosTerrain
- GantryScreen
- FrostEater
- Floater
- RefineryLayout
- GanymedeMob
- IoObservatoryLayout
- GeneratorBlockEntity.java
- RingTerrain
- Part
- ShipPhysics
- ServerTests
- GeothermalBlockEntity
- TankSlots.java
- StationConsoleBlock
- net.minecraft.world.item.Item
- ListeningPostLayout
- OxygenGeneratorBlockEntity
- .weightless
- CloudStationLayout
- UranusDensity
- CelestialBody
- .fbm
- set
- Piece
- Weightless
- .hash
- .renderOxygen
- IceMineLayout
- VentCrab
- IceStationLayout
- SpaceSuitItem.java
- RigBlockEntity
- UranusTerrain
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- UranusSkyFx
- Samara
- DungeonMob
- NoiseBasedChunkGeneratorMixin.java
- .azimuth
- .weightless
- ListeningPostLayoutTest
- MothTests
- JumpCost
- Act
- OxygenGeneratorBlockEntity
- .postProcess
- .height
- JetpackLayer.java
- .postProcess
- Arm
- Lurker
- MarsCaves
- .inside
- .kind
- JupiterAirTest
- VenusSkyFx
- TitanSkyFx
- Piece
- SulfurMineLayoutTest.java
- .bump
- .axis
- CraterLeaper
- JUPITER
- JupiterAir
- ShipHud
- Kind
- LowGravity
- Temperature
- Burrower
- .hash
- Runner
- .block
- Piece
- .SpaceRS
- MirrorBeetle
- ListeningPostLayoutTest
- .temperature
- GantryHologram
- FusionReactorBlock
- RingTerrainTest
- .want
- .at
- .block
- .berm
- Content
- net.minecraft.client.renderer.entity.state.EntityRenderState
- EngineSound
- Piece
- Layer
- .unit
- com.geckolib.animatable.instance.AnimatableInstanceCache
- .unit
- net.minecraft.resources.Identifier
- Picture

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

## Communities (235 total, 137 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (8): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan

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
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - ".get"
Cohesion: 0.08
Nodes (5): JupiterHazards, RamTest, Reentry, RingHazards, UranusHazards

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (8): LeapTest, ApproachTest, NavTest, OrbitTest, RingMapTest, IceStationLayoutTest, LavaTubeLayoutTest, UranusAirTest

### Community 21 - "TippingSlab"
Cohesion: 0.06
Nodes (3): Part, Parted, TippingSlab

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Worm"
Cohesion: 0.07
Nodes (3): MarsMob, Newt, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.03
Nodes (21): GeneratorBlock, OilSlickBlock, RigBlock, CasingBlock, SolarPanelBlock, CockpitBlock, GantryRailBlock, Emitter (+13 more)

### Community 27 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.06
Nodes (5): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>, PhobosMob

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
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - "IoTerrain"
Cohesion: 0.09
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.06
Nodes (7): OxygenCandleItem, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, KrakenAltarBlock, SonarBlock, StormAltarBlock

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "mth"
Cohesion: 0.03
Nodes (25): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+17 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 45 - "Content.java"
Cohesion: 0.06
Nodes (4): MercuryMob, CrudeOilBlock, NearTubeFilter, PolarFilter

### Community 46 - "DriftRockRenderer.java"
Cohesion: 0.13
Nodes (3): DriftRockRenderer, State, DriftRock

### Community 47 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (3): IoMob, NeedleWalker, Part

### Community 48 - "Jelly"
Cohesion: 0.04
Nodes (4): VenusMob, Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 53 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (3): Frame, EchoHunter, CrustRaft

### Community 54 - "SpaceRSClient.java"
Cohesion: 0.06
Nodes (4): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (3): SpaceRSJei, Machine, AbstractRecipeCategory<>

### Community 56 - "Plan"
Cohesion: 0.13
Nodes (4): Plan, Piece, LightningStationLayout, JupiterBuildsTest

### Community 58 - "Ship"
Cohesion: 0.09
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 60 - ".at"
Cohesion: 0.19
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 63 - "org.jspecify.annotations.Nullable"
Cohesion: 0.05
Nodes (13): Step, OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, BlockEntity, Entity, GantryBlock, HeatShieldBlock (+5 more)

### Community 64 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 69 - "PumpjackBlockEntity"
Cohesion: 0.13
Nodes (4): MachineScreen, ModernGui, SurveyScreen, SurveyPayload

### Community 71 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.14
Nodes (6): BaseFireBlockMixin, ChunkGeneratorMixin, ClientLevelMixin, ParticleMixin, PlayerListMixin, ServerLevelMixin

### Community 72 - "SaturnAir"
Cohesion: 0.12
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 73 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.04
Nodes (30): OilField, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece, FreighterWreck (+22 more)

### Community 75 - "Moth"
Cohesion: 0.04
Nodes (7): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (8): Satellite, AuroraWraith, Hunter, IceSwarmer, Crawler, Drifter, Spitter, Brood

### Community 78 - "SuitPanel.java"
Cohesion: 0.08
Nodes (6): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, TankMenu, Open

### Community 79 - "net.minecraft.world.entity.Entity"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 81 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.18
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (5): GantryRenderer, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.05
Nodes (17): Air, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+9 more)

### Community 84 - "ShipyardData"
Cohesion: 0.10
Nodes (3): GasScoop, ShipSync, ShipyardData

### Community 86 - "SpaceRS.java"
Cohesion: 0.02
Nodes (53): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+45 more)

### Community 92 - "DustStormFx"
Cohesion: 0.11
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 94 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.09
Nodes (3): AshClump, Ember, Shard

### Community 95 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.15
Nodes (3): Tank, FluidStacksResourceHandler, FluidStacksResourceHandler

### Community 96 - "net.minecraft.world.level.storage.ValueInput"
Cohesion: 0.04
Nodes (5): SeismicBlockEntity, BatteryBlockEntity, FuelTankBlockEntity, Seat, Control

### Community 101 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (8): CableBlock, Face, Net, LightningCollectorBlock, Multiblock, HeatShieldBlockEntity, DustWebBlock, MagmaAltarBlock

### Community 102 - "RiftEel"
Cohesion: 0.10
Nodes (7): EuropaMob, RiftEel, Post, CALLISTO, EUROPA, GANYMEDE, IO

### Community 105 - "FrostEater"
Cohesion: 0.08
Nodes (3): Eater, FeedGoal, FrostEater

### Community 106 - "Floater"
Cohesion: 0.06
Nodes (6): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, LightningEel

### Community 108 - "GanymedeMob"
Cohesion: 0.08
Nodes (15): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+7 more)

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.09
Nodes (8): Autopilot, RigidBody, ShipPhysics, Body, Contact, Hull, Parts, RigidBodyTest

### Community 117 - "StationConsoleBlock"
Cohesion: 0.08
Nodes (7): CraneConsoleBlock, HarbourConsoleBlock, SawConsoleBlock, StationConsoleBlock, StationMachineBlockEntity, WinchBlock, Hoist

### Community 121 - ".weightless"
Cohesion: 0.07
Nodes (6): SystemRenderer, Body, SkyRendererMixin, RingMap, SphereMap, SphereMapTest

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 124 - "CelestialBody"
Cohesion: 0.12
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "set"
Cohesion: 0.09
Nodes (8): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, CallistoBaseLayoutTest, IoObservatoryLayoutTest

### Community 127 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 133 - "VentCrab"
Cohesion: 0.09
Nodes (3): Swimmer, LookControl, VentCrab

### Community 137 - "RigBlockEntity"
Cohesion: 0.05
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, EngineBlock, Engine

### Community 138 - "UranusTerrain"
Cohesion: 0.13
Nodes (13): UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT (+5 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.10
Nodes (6): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, LevelMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 143 - "DungeonMob"
Cohesion: 0.04
Nodes (9): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomStrollGoal (+1 more)

### Community 144 - "NoiseBasedChunkGeneratorMixin.java"
Cohesion: 0.11
Nodes (6): ClientShips, Entry, LevelExtractorMixin, MinecraftMixin, MultiPlayerGameModeMixin, SoundEngineMixin

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 149 - "JumpCost"
Cohesion: 0.15
Nodes (3): Approach, JumpCost, JumpTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "OxygenGeneratorBlockEntity"
Cohesion: 0.09
Nodes (5): BlockItemMixin, ContainerOpenersCounterMixin, ServerPlayerGameModeMixin, WorldBorderMixin, Shipyard

### Community 157 - "Lurker"
Cohesion: 0.13
Nodes (3): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 158 - "MarsCaves"
Cohesion: 0.25
Nodes (3): MarsCaves, Sampler, MarsCavesTest

### Community 160 - ".kind"
Cohesion: 0.16
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 168 - "CraterLeaper"
Cohesion: 0.09
Nodes (3): CallistoMob, CraterLeaper, FrostTick

### Community 172 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 175 - "Burrower"
Cohesion: 0.10
Nodes (3): Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 180 - "Piece"
Cohesion: 0.18
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 182 - "MirrorBeetle"
Cohesion: 0.10
Nodes (3): MirrorBeetle, Aim, Flee

### Community 204 - "Content"
Cohesion: 0.05
Nodes (4): Content, OxygenTankItem, FuelTankBlock, SealBlock

### Community 209 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.06
Nodes (9): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer, SpannerRenderer (+1 more)

### Community 225 - "Layer"
Cohesion: 0.33
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 228 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (4): Sinkling, Weaver, Strider, LurkGoal

### Community 230 - ".unit"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 231 - "net.minecraft.resources.Identifier"
Cohesion: 0.07
Nodes (6): ElectrolyzerScreen, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **658 isolated node(s):** `CLAW`, `CLUB`, `SHOVEL`, `LURE`, `REST` (+653 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1444 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **137 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `ServerTests.java`, `Colossus`, `net.minecraft.world.phys.Vec3`, `Core`, `.register`, `net.minecraft.world.entity.LivingEntity`, `TippingSlab`, `StormLeviathan`, `Worm`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.entity.EntityType`, `GantryBlockEntity`, `MagicIsland`, `RiftSpanner`, `KnobLurker`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `mth`, `LanternJelly`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `VentKraken`, `Content.java`, `DriftRockRenderer.java`, `net.minecraft.world.entity.LivingEntity`, `Jelly`, `LightKite`, `net.minecraft.world.phys.AABB`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `SpaceRSJei.java`, `ElectrolyzerBlockEntity`, `org.jspecify.annotations.Nullable`, `WinchCage`, `StationConsoleBlock`, `SparkTrain`, `net.minecraft.util.RandomSource`, `Moth`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `SpaceRS.java`, `FilingSwarm`, `SpaceRS.java`, `Multiblock`, `DuneSkiff`, `net.minecraft.world.entity.LivingEntity`, `net.neoforged.neoforge.transfer.fluid.FluidResource`, `net.minecraft.world.level.storage.ValueInput`, `UranusAir`, `.of`, `net.minecraft.core.BlockPos`, `RiftEel`, `FrostEater`, `Floater`, `GeneratorBlockEntity.java`, `GeothermalBlockEntity`, `TankSlots.java`, `StationConsoleBlock`, `net.minecraft.world.item.Item`, `OxygenGeneratorBlockEntity`, `.renderOxygen`, `VentCrab`, `SpaceSuitItem.java`, `RigBlockEntity`, `Samara`, `DungeonMob`, `ListeningPostLayoutTest`, `MothTests`, `OxygenGeneratorBlockEntity`, `Lurker`, `CraterLeaper`, `Burrower`, `Runner`, `MirrorBeetle`, `.temperature`, `FusionReactorBlock`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.minecraft.resources.Identifier`?**
  _High betweenness centrality (0.180) - this node is a cross-community bridge._
- **Are the 2 inferred relationships involving `Content` (e.g. with `.newTicker()` and `.bell()`) actually correct?**
  _`Content` has 2 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CLAW`, `CLUB`, `SHOVEL` to the rest of the system?**
  _658 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `HarbourLayout` connect `HarbourLayout` to `Kind`, `net.minecraft.util.RandomSource`, `.kind`, `.tower`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `ServerTests.java` be split into smaller, more focused modules?**
  _Cohesion score 0.08333333333333333 - nodes in this community are weakly interconnected._
- **Why does `ShepherdMoon` connect `net.minecraft.world.phys.Vec3` to `net.minecraft.world.entity.LivingEntity`, `net.minecraft.world.entity.player.Player`, `net.minecraft.world.phys.Vec3`, `Content`, `com.geckolib.animatable.instance.AnimatableInstanceCache`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._