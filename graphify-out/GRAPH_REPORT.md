# Graph Report - SpaceRS  (2026-12-24)

## Corpus Check
- 331 files · ~300,555 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 6375 nodes · 20990 edges · 229 communities (100 shown, 129 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 820 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `6277812a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Override
- net.minecraft.world.phys.Vec3
- Kind
- JupiterArt
- .at
- Kind
- Override
- Writer
- Kind
- Core
- VenusVolcanoes
- Kind
- org.junit.jupiter.api.Test
- SphereMap
- net.minecraft.server.level.ServerLevel
- Kind
- Override
- Art
- Piece
- Content
- GantryBlockEntity
- Kind
- VenusSkyFx
- Kind
- KnobLurker
- Kind
- ShieldFx
- .at
- net.minecraft.world.entity.player.Player
- .smooth
- CleopatraGuardian
- net.minecraft.client.particle.SpriteSet
- Art
- Override
- net.minecraft.client.renderer.entity.state.EntityRenderState
- VentKraken
- ClientShips
- Override
- NeedleWalker
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- MercuryTerrain
- VenusTerrain
- LightKite
- IrisMixin.java
- CrustRaft
- SpaceRSJei.java
- Plan
- JovianDensity
- EmberStar
- GeothermalBlockEntity
- .at
- net.minecraft.world.level.Level
- ServerTests
- net.minecraft.world.entity.Entity
- IoObservatoryLayout
- Shipyard.java
- Floater
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.Mixin
- .get
- .registerGoals
- RiftSpanner
- net.minecraft.util.RandomSource
- net.minecraft.resources.ResourceKey
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.sounds.SoundEvent
- SuitPanel.java
- ServerGamePacketListenerImplMixin.java
- EuropaStationLayout
- TippingSlab
- ShipRenderer.java
- list
- .SpaceRS
- FilingSwarm
- net.minecraft.resources.Identifier
- CinderHoop
- CloudStationLayout
- IceStationLayout
- net.minecraft.world.item.Item
- JupiterAir
- DustStormFx
- Seat
- SpaceSuitItem.java
- RigBlockEntity
- CallistoBaseLayout
- .postProcess
- .of
- .postProcess
- Piece
- RiftEel
- PhobosTerrain
- GantryScreen
- Eater
- DeepEater
- RefineryLayout
- EuropaDensity
- net.minecraft.core.Direction
- Part
- RingTerrain
- Ship
- net.minecraft.world.phys.AABB
- DriftRock
- GantryRenderer.java
- PlayerListMixin.java
- net.minecraft.network.chat.Component
- ListeningPostLayoutTest
- IceMineLayout
- SulfurMineLayoutTest
- Pose
- com.geckolib.animatable.instance.AnimatableInstanceCache
- CelestialBody
- .fbm
- Kind
- .hash
- AbstractInterpolationHandlerMixin.java
- TankerWreckLayout
- net.neoforged.neoforge.transfer.fluid.FluidResource
- RingDensity
- LanternJelly
- ListeningPostLayout
- net.minecraft.core.BlockPos
- DriftRockRenderer.java
- VenusMob
- FrostEater
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- DustParticles.java
- Slinger
- MirrorBeetle
- .azimuth
- EchoHunter
- VentCrab
- Part
- Act
- Ball
- net.minecraft.world.entity.EntitySpawnReason
- com.mojang.serialization.MapCodec
- NoiseBasedChunkGeneratorMixin.java
- net.neoforged.bus.api.IEventBus
- ApproachTest
- Lurker
- CallistoDensity
- MachinePayload
- .of
- IoObservatoryLayoutTest
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .SpaceRSClient
- SulfurMineLayout
- Ray
- LowGravity
- StationMachineBlockEntity
- org.joml.Vector3d
- .block
- ShipHud
- .at
- net.minecraft.client.multiplayer.ClientLevel
- Temperature
- Burrower
- .renderOxygen
- .axis
- JetpackItem
- LookAtPlayerGoal
- Arm
- net.minecraft.world.level.block.Block
- ModernGui
- TitanDensity
- EnvironmentAttributeSystemMixin.java
- IoMob
- com.geckolib.renderer.base.GeoRenderState
- Picture
- .bump
- Ground
- OxygenGeneratorBlockEntity
- .want
- EntityMixin.java
- Strider
- .at
- .block
- SystemRenderer
- Weightless
- LurkGoal
- Nav
- CraterDensity
- MercuryDensity
- TitanTerrainTest
- VenusDensity
- Kind
- RingSky
- .useItemOn
- TitanAir
- Layer
- AcidVentBlock
- Piece
- BlockItemMixin.java
- HeatShieldBlockEntity
- CrudeOilBlock.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 295 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 80 edges
4. `Kind` - 74 edges
5. `Kind` - 73 edges
6. `VentKraken` - 71 edges
7. `Kind` - 68 edges
8. `Kind` - 67 edges
9. `Kind` - 64 edges
10. `NavScreen` - 64 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `JetpackItem`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/JetpackItem.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CraterLeaper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java

## Import Cycles
- None detected.

## Communities (229 total, 129 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.08
Nodes (4): Brood, Jelly, Runner, VentGoal

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (8): Frame, RingMob, Bolas, Drifter, Helmling, Pilot, ShepherdMoon, SpokeFan

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.11
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "Override"
Cohesion: 0.08
Nodes (5): Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 18 - "VenusVolcanoes"
Cohesion: 0.12
Nodes (6): IoVolcanoes, Lump, SeismographBlock, Quake, Vent, VenusVolcanoes

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 20 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (6): RingMapTest, FreighterWreckLayoutTest, IceStationLayoutTest, IoTerrainTest, LavaTubeLayoutTest, MercuryTerrainTest

### Community 21 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (4): Crawler, Drifter, Newt, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 27 - "Content"
Cohesion: 0.03
Nodes (4): Content, CleopatraAltarBlock, KrakenAltarBlock, StormAltarBlock

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 36 - ".at"
Cohesion: 0.12
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.05
Nodes (14): OxygenCandleItem, Slot, MultiPlayerGameModeMixin, ServerPlayerGameModeMixin, Slot, PortBlock, FuelTankBlock, DirectionFinderBlock (+6 more)

### Community 38 - ".smooth"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - "net.minecraft.client.particle.SpriteSet"
Cohesion: 0.11
Nodes (7): LavaParticles, Blob, Fountain, Gas, Plume, Puff, Umbrella

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): EngineSound, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.08
Nodes (8): BolasRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, SlingerRenderer, SpannerRenderer, WinchCageRenderer

### Community 45 - "ClientShips"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 48 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.11
Nodes (12): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler, PhobosDensity, DEIMOS_HEIGHT (+4 more)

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
Cohesion: 0.10
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Sampler

### Community 60 - ".at"
Cohesion: 0.21
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 67 - "GanymedeTerrain"
Cohesion: 0.22
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 69 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (6): ContainerOpenersCounterMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 71 - ".registerGoals"
Cohesion: 0.13
Nodes (5): MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomStrollGoal

### Community 72 - "RiftSpanner"
Cohesion: 0.06
Nodes (3): Part, Parted, RiftSpanner

### Community 73 - "net.minecraft.util.RandomSource"
Cohesion: 0.06
Nodes (12): Piece, AcidGeyserFeature, CleopatraFeature, Frame, Piece, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature (+4 more)

### Community 74 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.04
Nodes (14): OilField, CallistoBase, CloudStation, EuropaStation, Piece, FreighterWreck, IceMine, IceStation (+6 more)

### Community 77 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (5): JupiterMob, AuroraWraith, GasLeech, IceSwarmer, Sinkling

### Community 78 - "SuitPanel.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 79 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.17
Nodes (3): ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "list"
Cohesion: 0.05
Nodes (3): Mars, SaturnRings, Spokes

### Community 86 - "net.minecraft.resources.Identifier"
Cohesion: 0.05
Nodes (16): TankMenu, Open, SurveyPayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload (+8 more)

### Community 90 - "net.minecraft.world.item.Item"
Cohesion: 0.08
Nodes (6): OxygenTankItem, ItemMixin, AshClump, Ember, Shard, BlueprintItem

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 95 - "SpaceSuitItem.java"
Cohesion: 0.08
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin

### Community 96 - "RigBlockEntity"
Cohesion: 0.04
Nodes (7): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, SimpleEnergyHandler, SeismicBlockEntity, BatteryBlockEntity, ElectrolyzerBlockEntity

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 102 - "RiftEel"
Cohesion: 0.11
Nodes (4): EuropaMob, RiftEel, Swimmer, Europa

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "DeepEater"
Cohesion: 0.06
Nodes (7): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel

### Community 108 - "EuropaDensity"
Cohesion: 0.16
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 109 - "net.minecraft.core.Direction"
Cohesion: 0.07
Nodes (5): CableBlock, Face, Net, Multiblock, Piece

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "Ship"
Cohesion: 0.08
Nodes (3): Ship, Shipyard, ShipyardData

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (6): RigidBody, ShipPhysics, Contact, Hull, Parts, RigidBodyTest

### Community 114 - "DriftRock"
Cohesion: 0.13
Nodes (3): JupiterHazards, RingHazards, DriftRock

### Community 118 - "net.minecraft.network.chat.Component"
Cohesion: 0.04
Nodes (7): ElectrolyzerScreen, TankSlots, GeneratorBlockEntity, ElectrolyzerMenu, NavComputerBlockEntity, NavMenu, ContainerData

### Community 122 - "Pose"
Cohesion: 0.09
Nodes (4): Pose, Ride, Move, PoseTest

### Community 123 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.08
Nodes (4): CraterLeaper, DungeonMob, Entity, JumpDriveBlockEntity

### Community 124 - "CelestialBody"
Cohesion: 0.14
Nodes (3): EnvironmentAttributeSystemMixin, CelestialBody, Look

### Community 125 - ".fbm"
Cohesion: 0.18
Nodes (9): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+1 more)

### Community 126 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 130 - "net.neoforged.neoforge.transfer.fluid.FluidResource"
Cohesion: 0.08
Nodes (5): Tank, FluidStacksResourceHandler, EngineBlock, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 132 - "RingDensity"
Cohesion: 0.19
Nodes (4): RingDensity, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 135 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (17): OilSlickBlock, RigBlock, CasingBlock, LightningCollectorBlock, SolarPanelBlock, BlockEntity, CockpitBlock, FusionReactorBlock (+9 more)

### Community 136 - "DriftRockRenderer.java"
Cohesion: 0.11
Nodes (3): DriftRockRenderer, State, JetpackLayer

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, LevelMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 142 - "DustParticles.java"
Cohesion: 0.17
Nodes (5): DustParticles, Cloud, Grain, Spoke, Swirl

### Community 144 - "MirrorBeetle"
Cohesion: 0.07
Nodes (5): CallistoMob, FrostTick, MirrorBeetle, Aim, Flee

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 152 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.11
Nodes (3): MarsMob, Weaver, PhobosMob

### Community 153 - "com.mojang.serialization.MapCodec"
Cohesion: 0.09
Nodes (10): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule, NearTubeFilter, PolarFilter, Rule (+2 more)

### Community 156 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 158 - "CallistoDensity"
Cohesion: 0.16
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 159 - "MachinePayload"
Cohesion: 0.17
Nodes (3): MachineScreen, SurveyScreen, MachinePayload

### Community 162 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.17
Nodes (3): BaseFireBlockMixin, InventoryMenuMixin, ServerLevelMixin

### Community 163 - ".SpaceRSClient"
Cohesion: 0.08
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, SpokeFx

### Community 166 - "LowGravity"
Cohesion: 0.12
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 168 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (6): Autopilot, Jump, RingMap, Body, Engine, Space

### Community 179 - "LookAtPlayerGoal"
Cohesion: 0.18
Nodes (3): DrinkGoal, NearestAttackableTargetGoal<>, LookAtPlayerGoal

### Community 181 - "net.minecraft.world.level.block.Block"
Cohesion: 0.04
Nodes (15): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, GantryBlock, HeatShieldBlock, Emitter, JumpDriveBlock (+7 more)

### Community 183 - "TitanDensity"
Cohesion: 0.16
Nodes (5): TitanDensity, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 188 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 190 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 200 - "SystemRenderer"
Cohesion: 0.15
Nodes (3): SystemRenderer, Body, SkyRendererMixin

### Community 205 - "CraterDensity"
Cohesion: 0.29
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 206 - "MercuryDensity"
Cohesion: 0.29
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 208 - "VenusDensity"
Cohesion: 0.20
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 209 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 217 - "Layer"
Cohesion: 0.22
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

## Knowledge Gaps
- **558 isolated node(s):** `TITAN_HEIGHT`, `TITAN_REGION`, `TITAN_GROUND`, `SOIL`, `SAND` (+553 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1219 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **129 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `CallistoBase.java`, `Override`, `net.minecraft.world.phys.Vec3`, `Override`, `Core`, `.register`, `net.minecraft.world.entity.LivingEntity`, `VenusVolcanoes`, `net.minecraft.server.level.ServerLevel`, `Override`, `GantryBlockEntity`, `KnobLurker`, `net.minecraft.world.entity.player.Player`, `CleopatraGuardian`, `Override`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `VentKraken`, `Override`, `NeedleWalker`, `LightKite`, `CrustRaft`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.level.Level`, `net.minecraft.world.entity.Entity`, `Floater`, `RiftSpanner`, `net.minecraft.util.RandomSource`, `net.minecraft.resources.ResourceKey`, `PlumeColony`, `net.minecraft.sounds.SoundEvent`, `SuitPanel.java`, `TippingSlab`, `list`, `FilingSwarm`, `net.minecraft.resources.Identifier`, `CinderHoop`, `net.minecraft.world.item.Item`, `RigBlockEntity`, `RiftEel`, `Eater`, `DeepEater`, `DriftRock`, `SpaceRS.java`, `GantryRenderer.java`, `net.minecraft.network.chat.Component`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.neoforged.neoforge.transfer.fluid.FluidResource`, `LanternJelly`, `net.minecraft.core.BlockPos`, `DriftRockRenderer.java`, `FrostEater`, `DustParticles.java`, `Slinger`, `MirrorBeetle`, `EchoHunter`, `VentCrab`, `ServerTests.java`, `net.minecraft.world.entity.EntitySpawnReason`, `com.mojang.serialization.MapCodec`, `Lurker`, `Ray`, `StationMachineBlockEntity`, `Burrower`, `JetpackItem`, `net.minecraft.world.level.block.Block`, `EnvironmentAttributeSystemMixin.java`, `Strider`, `AcidVentBlock`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.131) - this node is a cross-community bridge._
- **What connects `TITAN_HEIGHT`, `TITAN_REGION`, `TITAN_GROUND` to the rest of the system?**
  _558 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `CallistoBase.java`, `assertequals`, `net.minecraft.core.Direction`, `IceMineLayout`, `.at`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `CallistoBase.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11859649122807017 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Piece`, `Kind`, `Plan`, `IoObservatoryLayout`, `RefineryLayout`, `.hash`, `TankerWreckLayout`, `.block`?**
  _High betweenness centrality (0.022) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11666666666666667 - nodes in this community are weakly interconnected._