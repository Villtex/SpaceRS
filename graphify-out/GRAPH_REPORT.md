# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 413 files · ~376,313 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7817 nodes · 27054 edges · 241 communities (108 shown, 133 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1674 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `0b8254b5`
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
- net.minecraft.core.Direction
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
- Worm
- Art
- net.minecraft.core.BlockPos
- FabricTests.java
- GantryBlockEntity
- Kind
- org.spongepowered.asm.mixin.Mixin
- Organist
- Moth
- Kind
- net.minecraft.world.level.storage.ValueOutput
- org.junit.jupiter.api.Test
- IoTerrain
- StationMachineBlockEntity
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Jelly
- MagicIsland
- VentKraken
- CatcherLayout
- DriftRockRenderer.java
- net.minecraft.world.entity.LivingEntity
- net.minecraft.sounds.SoundEvent
- MercuryTerrain
- VenusTerrain
- org.joml.Vector3d
- org.joml.Quaterniondc
- CrustRaft
- SpaceRS.java
- SpaceRSJei
- Plan
- net.minecraft.server.level.ServerLevel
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
- net.minecraft.resources.Identifier
- TankScreen.java
- .register
- list
- ServerGamePacketListenerImplMixin.java
- net.neoforged.neoforge.network.handling.IPayloadContext
- .postProcess
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- SuitPanel.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- NeoPlatform.java
- HarbourLayout
- Samara
- net.minecraft.world.level.block.Block
- JupiterAir
- DustStormFx
- .get
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .plating
- DuneSkiff
- CallistoBaseLayout
- Piece
- Weightless
- Shard.java
- net.minecraft.resources.ResourceKey
- EchoHunter
- PhobosTerrain
- GantryScreen
- Eater
- .postProcess
- RefineryLayout
- GanymedeTerrain
- .get
- Ship
- RingTerrain
- ShipHud
- ShipyardData
- RiftEel
- ListeningPostLayout
- .of
- SphereMap
- CanyonPiper
- Tank
- ItemEntityMixin.java
- CelestialBody
- Toppler
- UranusDensity
- .postProcess
- .fbm
- ClientShips
- SuitSlot
- IoObservatoryLayout
- BodyPart
- net.minecraft.nbt.CompoundTag
- RigidBody
- IceMineLayout
- Floater
- CraterLeaper
- GeneratorBlockEntity.java
- DiverLayout
- .amount
- Kind
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- IceStation
- UranusBuildsTest
- Slinger
- .at
- TitanSkyFx
- .register
- .SpaceRSNeoForge
- RefineryBlockEntity
- .postProcess
- SpaceSuitItem.java
- net.minecraft.world.level.material.Fluid
- Piece
- .LivelyRenderer
- JetpackLayer.java
- ShieldFx
- com.mojang.serialization.MapCodec
- Shipyard.java
- .hash
- .extractBackground
- ApproachTest
- GantryRenderer.java
- PlayerListMixin.java
- OrganPipeBlock
- SulfurMineLayoutTest
- ServerGamePacketListenerAccessor.java
- VentGoal
- PlumeColony
- .day
- Nav
- LivingEntityMixin
- .toSystem
- NoiseBasedChunkGeneratorMixin.java
- Temperature
- VenusSkyFx
- OrganistArm
- OilField
- HarbourLayoutTest
- Layer
- Tank
- Burrower
- .useWithoutItem
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .bump
- .axis
- Content
- .block
- CallistoBaseLayoutTest
- SeismicBlockEntity
- Seat
- Ball
- Picture
- net.minecraft.world.phys.AABB
- DriftRock
- .block

## God Nodes (most connected - your core abstractions)
1. `Content` - 383 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `SpaceRS` - 90 edges
8. `Kind` - 88 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java
- `Part` --inherits--> `BodyPart`  [EXTRACTED]
  src/main/java/de/spacers/mob/GanymedeMob.java → fabric/src/main/java/de/spacers/platform/BodyPart.java
- `Part` --inherits--> `BodyPart`  [EXTRACTED]
  src/main/java/de/spacers/mob/IoMob.java → fabric/src/main/java/de/spacers/platform/BodyPart.java
- `Part` --inherits--> `BodyPart`  [EXTRACTED]
  src/main/java/de/spacers/mob/VentKraken.java → fabric/src/main/java/de/spacers/platform/BodyPart.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java

## Import Cycles
- None detected.

## Communities (241 total, 133 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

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
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.12
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "net.minecraft.core.Direction"
Cohesion: 0.07
Nodes (6): FabricStores, Move, CableBlock, Face, Taker, Multiblock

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

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 25 - "Art"
Cohesion: 0.06
Nodes (22): VenusProbe, Piece, VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST (+14 more)

### Community 26 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (17): OilSlickBlock, RigBlock, CasingBlock, LightningCollectorBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock (+9 more)

### Community 27 - "FabricTests.java"
Cohesion: 0.05
Nodes (7): FabricTests, MothTests, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 30 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.08
Nodes (13): LevelMixin, PlayerMixin, ServerLevelMixin, ServerPlayerMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ContainerOpenersCounterMixin (+5 more)

### Community 31 - "Organist"
Cohesion: 0.06
Nodes (9): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+1 more)

### Community 32 - "Moth"
Cohesion: 0.10
Nodes (3): Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (20): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, MagmaChamber, Kind (+12 more)

### Community 36 - "IoTerrain"
Cohesion: 0.08
Nodes (17): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+9 more)

### Community 37 - "StationMachineBlockEntity"
Cohesion: 0.07
Nodes (7): FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, SawConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 38 - ".smooth"
Cohesion: 0.10
Nodes (5): MarsCaves, Sampler, MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.06
Nodes (16): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+8 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Jelly"
Cohesion: 0.06
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 43 - "MagicIsland"
Cohesion: 0.05
Nodes (4): FabricPlatform, MagicIsland, Platform, Holder

### Community 44 - "VentKraken"
Cohesion: 0.04
Nodes (19): KrakenArm, Pose, VentKraken, Act, GRAB, HOLD, LIE, LIFT (+11 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.04
Nodes (6): IoMob, CinderHoop, EmberStar, NeedleWalker, Part, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (17): Satellite, DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler (+9 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.20
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (5): SystemRenderer, Body, Push, SkyRendererMixin, PushTest

### Community 54 - "SpaceRS.java"
Cohesion: 0.06
Nodes (19): Air, SurveyPayload, Net, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload (+11 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.13
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.11
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.06
Nodes (6): EuropaMob, UranusMob, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 58 - "Pose"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 59 - "JovianDensity"
Cohesion: 0.12
Nodes (8): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Quake

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.08
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.06
Nodes (12): Stores, Holder, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA, GANYMEDE (+4 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 69 - "TankScreen.java"
Cohesion: 0.07
Nodes (7): TankMenu, Open, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 71 - "list"
Cohesion: 0.06
Nodes (8): GasGiant, Mars, Saturn, SaturnRings, Spokes, Titan, Uranus, UranusAir

### Community 72 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 73 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.12
Nodes (3): EngineSound, MachineScreen, SurveyScreen

### Community 74 - ".postProcess"
Cohesion: 0.10
Nodes (4): Harbour, Piece, HuygensProbe, Piece

### Community 75 - "Roller"
Cohesion: 0.09
Nodes (4): Leap, Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.09
Nodes (5): DrinkGoal, NearestAttackableTargetGoal<>, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.06
Nodes (6): Spawns, MarsMob, Newt, Weaver, PhobosMob, VenusMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (5): Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.03
Nodes (5): Hooks.Payloads, TankSlots, Hooks, Breath, Payloads

### Community 84 - "RiftSpanner"
Cohesion: 0.06
Nodes (4): SpannerRenderer, Part, Parted, RiftSpanner

### Community 86 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.03
Nodes (43): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+35 more)

### Community 87 - "NeoPlatform.java"
Cohesion: 0.05
Nodes (7): SpaceRSFluid, Flowing, Source, NeoFluids, Methane, NeoPlatform, FluidSpec

### Community 90 - "net.minecraft.world.level.block.Block"
Cohesion: 0.05
Nodes (15): OxygenGeneratorBlock, GeneratorBlock, BatteryBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, Entity, FuelTankBlock (+7 more)

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "DustStormFx"
Cohesion: 0.12
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.06
Nodes (5): ServerTests, Test, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 94 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.14
Nodes (4): ClientLevelMixin, EntityMixin, ParticleMixin, ServerLevelMixin

### Community 98 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "Shard.java"
Cohesion: 0.10
Nodes (3): AshClump, Ember, Shard

### Community 101 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (8): CallistoBase, CloudStation, EuropaStation, FreighterWreck, IceMine, IoObservatory, LavaTube, ListeningPost

### Community 102 - "EchoHunter"
Cohesion: 0.13
Nodes (3): EchoHunter, Swimmer, LookControl

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 108 - "GanymedeTerrain"
Cohesion: 0.06
Nodes (16): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+8 more)

### Community 110 - "Ship"
Cohesion: 0.09
Nodes (7): JupiterHazards, Reentry, RingHazards, Rivets, Seat, Ship, UranusHazards

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "ShipHud"
Cohesion: 0.15
Nodes (3): ShipHud, JumpCost, JumpTest

### Community 113 - "ShipyardData"
Cohesion: 0.08
Nodes (9): Autopilot, Jump, ShipPhysics, Body, Contact, Engine, Hull, Parts (+1 more)

### Community 116 - ".of"
Cohesion: 0.09
Nodes (3): JetpackItem, Container, DivingBell

### Community 117 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 119 - "Tank"
Cohesion: 0.06
Nodes (5): JetpackTank, Energy, Tank, RefineryItems, Held

### Community 121 - "CelestialBody"
Cohesion: 0.08
Nodes (6): Heat, EnvironmentAttributeSystemMixin, CelestialBody, Look, GasScoop, Space

### Community 122 - "Toppler"
Cohesion: 0.06
Nodes (13): Toppler, Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST (+5 more)

### Community 123 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "ClientShips"
Cohesion: 0.15
Nodes (4): ClientShips, Entry, MinecraftMixin, MultiPlayerGameModeMixin

### Community 127 - "SuitSlot"
Cohesion: 0.12
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 129 - "BodyPart"
Cohesion: 0.13
Nodes (3): PartLevel, BodyPart, Multipart

### Community 133 - "Floater"
Cohesion: 0.03
Nodes (13): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, GasLeech (+5 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.03
Nodes (8): CraterLeaper, FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 137 - ".amount"
Cohesion: 0.05
Nodes (4): OxygenGeneratorBlockEntity, GeothermalBlockEntity, BatteryBlockEntity, HeatShieldBlockEntity

### Community 138 - "Kind"
Cohesion: 0.13
Nodes (13): UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT (+5 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (5): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, PlayerChunkSenderMixin, PlayerMixin

### Community 145 - "TitanSkyFx"
Cohesion: 0.16
Nodes (3): TitanSkyFx, TitanAir, TitanAirTest

### Community 146 - ".register"
Cohesion: 0.08
Nodes (4): GantryHologram, Holo, SpokeFx, UranusSkyFx

### Community 147 - ".SpaceRSNeoForge"
Cohesion: 0.07
Nodes (7): SpaceRSFabric, Content.Spawns, SpaceRSNeoForge, SpaceRSNeoForgeClient, StoreTests, LowGravity, LowGravityTest

### Community 151 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.03
Nodes (14): FabricFluids, FluidBehavior, Cable, Ports, NeoStores, Cable, Ports, RigBlockEntity (+6 more)

### Community 156 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 157 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (16): Piece, AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, GanymedeRule, IoRule (+8 more)

### Community 162 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (7): ElectrolyzerRenderer, GantryRenderer, GeothermalRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 176 - "OrganistArm"
Cohesion: 0.36
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.07
Nodes (6): Energy, Tank, JetpackTank, RefineryItems, Droplets, DropletsTest

### Community 182 - "Burrower"
Cohesion: 0.05
Nodes (6): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 188 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.12
Nodes (3): Piece, Piece, Piece

### Community 204 - "Content"
Cohesion: 0.03
Nodes (13): Content, OxygenCandleItem, OxygenTankItem, CallistoMob, CrudeOilBlock, PumpjackBlockEntity, BlueprintItem, PortBlock (+5 more)

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (10): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+2 more)

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1606 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **133 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `net.minecraft.core.Direction`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `Worm`, `net.minecraft.core.BlockPos`, `FabricTests.java`, `GantryBlockEntity`, `Organist`, `Moth`, `net.minecraft.world.level.storage.ValueOutput`, `StationMachineBlockEntity`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Jelly`, `MagicIsland`, `VentKraken`, `DriftRockRenderer.java`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.sounds.SoundEvent`, `CrustRaft`, `SpaceRS.java`, `net.minecraft.world.level.Level`, `FilingSwarm`, `WinchCage`, `Rivetling`, `SparkTrain`, `TankScreen.java`, `list`, `Roller`, `Lurker`, `SuitPanel.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSClient.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `NeoPlatform.java`, `Samara`, `net.minecraft.world.level.block.Block`, `.get`, `DuneSkiff`, `Shard.java`, `net.minecraft.resources.ResourceKey`, `EchoHunter`, `Eater`, `RiftEel`, `.of`, `CanyonPiper`, `Tank`, `ItemEntityMixin.java`, `Toppler`, `Floater`, `CraterLeaper`, `GeneratorBlockEntity.java`, `.amount`, `Slinger`, `.SpaceRSNeoForge`, `RefineryBlockEntity`, `SpaceSuitItem.java`, `net.minecraft.world.level.material.Fluid`, `com.mojang.serialization.MapCodec`, `GantryRenderer.java`, `OrganPipeBlock`, `PlumeColony`, `Tank`, `Burrower`, `.useWithoutItem`, `SeismicBlockEntity`, `Seat`, `net.minecraft.world.phys.AABB`, `DriftRock`?**
  _High betweenness centrality (0.214) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `ServerTests.java`, `CatcherLayout`, `Plan`, `Kind`, `SkeletonLayout`, `.postProcess`, `RefineryLayout`, `DiverLayout`, `UranusBuildsTest`, `.hash`, `.block`?**
  _High betweenness centrality (0.046) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.0931174089068826 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Plan`, `SkeletonLayout`, `net.minecraft.resources.ResourceKey`, `DiverLayout`, `UranusBuildsTest`, `.block`?**
  _High betweenness centrality (0.026) - this node is a cross-community bridge._