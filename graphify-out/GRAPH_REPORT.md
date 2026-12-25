# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 415 files · ~376,842 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7848 nodes · 26915 edges · 259 communities (111 shown, 148 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1696 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `90c253b5`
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
- assertequals
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- de.spacers.platform.BodyPart
- Organist
- Moth
- Kind
- net.minecraft.world.level.storage.ValueOutput
- org.junit.jupiter.api.Test
- IoObservatoryLayoutTest
- StationMachineBlockEntity
- .smooth
- CleopatraGuardian
- DungeonMob
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- net.minecraft.world.entity.LivingEntity
- net.minecraft.sounds.SoundEvent
- SaturnAir
- VenusTerrain
- org.joml.Vector3d
- org.joml.Quaterniondc
- net.minecraft.util.RandomSource
- SpaceRS.java
- SpaceRSJei
- Plan
- net.minecraft.server.level.ServerLevel
- Pose
- Piece
- .at
- Kind
- net.minecraft.world.level.Level
- move
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.resources.Identifier
- .extractBackground
- .register
- mth
- ServerGamePacketListenerImplMixin.java
- EngineSound
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- SuitPanel.java
- SulfurMineLayout
- EuropaStationLayout
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- RiftSpanner
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- CableBlock.java
- HarbourLayout
- .onInitialize
- OxygenGeneratorBlockEntity.java
- JupiterAir
- DustStormFx
- .get
- Floater
- .get
- DuneSkiff
- CallistoBaseLayout
- Piece
- Weightless
- net.minecraft.world.entity.LivingEntity
- com.mojang.serialization.MapCodec
- net.minecraft.world.phys.Vec3
- PhobosTerrain
- GantryScreen
- Eater
- .postProcess
- RefineryLayout
- GanymedeTerrain
- Shipyard
- .tick
- RingTerrain
- ShipHud
- ShipyardData
- RiftEel
- ListeningPostLayout
- .of
- IoTerrain
- CanyonPiper
- Jelly
- org.spongepowered.asm.mixin.Mixin
- CelestialBody
- Toppler
- LightKite
- JovianDensity
- .fbm
- ClientShips.java
- KnobLurker
- UranusDensity
- CloudStationLayout
- EmberStar
- IceMineLayout
- Floater
- CraterLeaper
- DiverLayout
- VentGoal
- Kind
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- Worm
- UranusBuildsTest
- IceStationLayout
- .at
- PlumeColony
- .register
- .SpaceRSNeoForge
- RigBlockEntity
- net.minecraft.tags.TagKey
- FoldCrane
- EnergyStore
- Piece
- Slinger
- JetpackLayer.java
- Part
- ShieldFx
- ListeningPostLayoutTest
- Act
- .postProcess
- ChunkMapMixin.java
- .height
- GantryRenderer.java
- MercuryTerrain
- SulfurMineLayoutTest
- ServerGamePacketListenerAccessor.java
- LivingEntityMixin
- PlumeColony
- BodyPart
- PolarFilter.java
- .submit
- MarsDensity
- .height
- Temperature
- VenusSkyFx
- OrganistArm
- NoiseBasedChunkGeneratorMixin.java
- HarbourLayoutTest
- Layer
- net.minecraft.world.level.material.Fluid
- .want
- Burrower
- .azimuth
- Act
- .postProcess
- RingDensity
- Hand
- NeoFluids.java
- .toSystem
- LurkGoal
- SATURN
- Piece
- Content
- .block
- Kind
- CallistoBaseLayoutTest
- net.minecraft.nbt.CompoundTag
- SeismicBlockEntity
- .axis
- .light
- .bump
- Ball
- Picture
- net.minecraft.world.entity.item.ItemEntity
- Arm
- IrisMixin.java
- .kind
- net.minecraft.world.phys.AABB
- DriftRockRenderer.java
- .tryApply
- .tryApply
- .tryApply
- .block

## God Nodes (most connected - your core abstractions)
1. `Content` - 383 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 117 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 90 edges
6. `ServerTests` - 78 edges
7. `VentKraken` - 76 edges
8. `Toppler` - 72 edges
9. `Organist` - 71 edges
10. `Kind` - 70 edges

## Surprising Connections (you probably didn't know these)
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java
- `FabricPlatform` --implements--> `Platform`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/platform/Platform.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java

## Import Cycles
- None detected.

## Communities (259 total, 148 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (11): Colossus, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE (+3 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.05
Nodes (9): RingMob, Bolas, Drifter, LookControl, Helmling, Pilot, ShepherdMoon, SpokeFan (+1 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (96): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+88 more)

### Community 10 - ".at"
Cohesion: 0.10
Nodes (16): Sampler, EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice (+8 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 12 - "net.minecraft.core.Direction"
Cohesion: 0.08
Nodes (4): Multiblock, HeatShieldBlockEntity, Seat, Control

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "assertequals"
Cohesion: 0.08
Nodes (10): Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE, REFINERY (+2 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (26): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+18 more)

### Community 27 - "Reg"
Cohesion: 0.10
Nodes (7): FabricTests, BlockItemMixin, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "de.spacers.platform.BodyPart"
Cohesion: 0.13
Nodes (3): LevelMixin, ServerLevelMixin, PartLevel

### Community 31 - "Organist"
Cohesion: 0.06
Nodes (9): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+1 more)

### Community 32 - "Moth"
Cohesion: 0.09
Nodes (3): Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (9): ApproachTest, JumpTest, MoonSkyTest, NavTest, OrbitTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest (+1 more)

### Community 37 - "StationMachineBlockEntity"
Cohesion: 0.03
Nodes (13): LightningCollectorBlock, FusionReactorBlock, AcidVentBlock, BlackIceBlock, CatcherConsoleBlock, CoreSummonerBlock, CraneConsoleBlock, DustWebBlock (+5 more)

### Community 38 - ".smooth"
Cohesion: 0.13
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "DungeonMob"
Cohesion: 0.04
Nodes (10): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, MeleeAttackGoal (+2 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "LowGravity"
Cohesion: 0.10
Nodes (5): Leap, TitanAir, LeapTest, LowGravityTest, TitanAirTest

### Community 43 - "FabricPlatform.java"
Cohesion: 0.05
Nodes (6): FabricPlatform, TankSlots, NeoPlatform, FluidSpec, Platform, Holder

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (3): CinderHoop, NeedleWalker, Part

### Community 48 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (7): Satellite, AuroraWraith, IceSwarmer, Drifter, Spitter, Brood, Runner

### Community 51 - "org.joml.Vector3d"
Cohesion: 0.08
Nodes (5): SystemRenderer, Body, SkyRendererMixin, SphereMap, SphereMapTest

### Community 52 - "org.joml.Quaterniondc"
Cohesion: 0.14
Nodes (4): AbstractInterpolationHandlerMixin, ClientLevelMixin, EntityMixin, RidingInterpolation

### Community 53 - "net.minecraft.util.RandomSource"
Cohesion: 0.10
Nodes (9): ChunkGeneratorMixin, AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, KrakenAltarFeature, MagmaChamberFeature, MonolithFeature (+1 more)

### Community 54 - "SpaceRS.java"
Cohesion: 0.05
Nodes (22): MachineScreen, Air, TankMenu, Open, Net, MachinePayload, Bar, AssistPayload (+14 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.08
Nodes (6): Plan, JupiterProbeLayout, LightningStationLayout, ObservatoryLayout, TankerWreckLayout, JupiterBuildsTest

### Community 57 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.09
Nodes (6): VenusMob, IoVolcanoes, Lump, Quake, Vent, VenusVolcanoes

### Community 58 - "Pose"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 59 - "Piece"
Cohesion: 0.06
Nodes (4): Piece, Piece, Piece, Piece

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.05
Nodes (18): Stores, Holder, PortBlock, RefineryBurnerBlock, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO (+10 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.09
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 70 - ".register"
Cohesion: 0.12
Nodes (3): Autopilot, Jump, ShipCommands

### Community 71 - "mth"
Cohesion: 0.04
Nodes (24): DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles, Blob (+16 more)

### Community 72 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.15
Nodes (4): ClientPacketListenerMixin, LivingEntityMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 75 - "Roller"
Cohesion: 0.08
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.06
Nodes (6): DrinkGoal, NearestAttackableTargetGoal<>, Newt, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 78 - "SuitPanel.java"
Cohesion: 0.10
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.06
Nodes (6): Spawns, MarsMob, Weaver, MercuryMob, Strider, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.08
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "RiftSpanner"
Cohesion: 0.06
Nodes (4): GanymedeMob, Part, Parted, RiftSpanner

### Community 86 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.03
Nodes (33): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+25 more)

### Community 87 - "CableBlock.java"
Cohesion: 0.07
Nodes (6): SpaceRSFluid, Flowing, Source, CableBlock, Face, Taker

### Community 89 - ".onInitialize"
Cohesion: 0.09
Nodes (5): Hooks.Payloads, Payloads, Rivets, Seat, ShipSync

### Community 91 - "JupiterAir"
Cohesion: 0.08
Nodes (4): JupiterSkyFx, JUPITER, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.13
Nodes (4): DustStormFx, Devil, Howl, WindTest

### Community 95 - ".get"
Cohesion: 0.09
Nodes (5): JupiterHazards, RamTest, Reentry, RingHazards, UranusHazards

### Community 98 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 100 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.06
Nodes (7): AshClump, Ember, Shard, Hooks, Breath, CrudeOil, Methane

### Community 101 - "com.mojang.serialization.MapCodec"
Cohesion: 0.05
Nodes (19): OilField, CallistoBase, CloudStation, Rule, EuropaStation, FreighterWreck, Harbour, HuygensProbe (+11 more)

### Community 105 - "Eater"
Cohesion: 0.08
Nodes (3): Eater, FeedGoal, FrostEater

### Community 108 - "GanymedeTerrain"
Cohesion: 0.10
Nodes (14): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+6 more)

### Community 109 - "Shipyard"
Cohesion: 0.10
Nodes (3): Ship, Shipyard, ShipyardData

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - "ShipHud"
Cohesion: 0.12
Nodes (3): ShipHud, JumpCost, Nav

### Community 113 - "ShipyardData"
Cohesion: 0.09
Nodes (7): RigidBody, ShipPhysics, Body, Contact, Hull, Parts, RigidBodyTest

### Community 114 - "RiftEel"
Cohesion: 0.07
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl

### Community 116 - ".of"
Cohesion: 0.09
Nodes (3): Heat, Container, Slot

### Community 117 - "IoTerrain"
Cohesion: 0.08
Nodes (17): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+9 more)

### Community 119 - "Jelly"
Cohesion: 0.06
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 120 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (9): PlayerMixin, ServerPlayerMixin, BaseFireBlockMixin, ContainerOpenersCounterMixin, InventoryMenuMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin (+1 more)

### Community 121 - "CelestialBody"
Cohesion: 0.09
Nodes (5): EnvironmentAttributeSystemMixin, Approach, CelestialBody, Look, Space

### Community 124 - "JovianDensity"
Cohesion: 0.12
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (10): TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND, SOIL (+2 more)

### Community 126 - "ClientShips.java"
Cohesion: 0.14
Nodes (4): ClientShips, Entry, MinecraftMixin, ParticleMixin

### Community 127 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 128 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 133 - "Floater"
Cohesion: 0.03
Nodes (10): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, Hull, Hunter (+2 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.04
Nodes (5): CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 138 - "Kind"
Cohesion: 0.12
Nodes (13): UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT (+5 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.06
Nodes (8): AbstractArrowMixin, ClientChunkCacheMixin, LevelMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, Europa

### Community 146 - ".register"
Cohesion: 0.07
Nodes (5): GantryHologram, Holo, SpokeFx, TitanSkyFx, UranusSkyFx

### Community 147 - ".SpaceRSNeoForge"
Cohesion: 0.08
Nodes (5): SpaceRSFabric, Content.Spawns, MothTests, SpaceRSNeoForge, SpaceRSNeoForgeClient

### Community 148 - "RigBlockEntity"
Cohesion: 0.08
Nodes (3): RigBlockEntity, Ports, ElectrolyzerBlockEntity

### Community 149 - "net.minecraft.tags.TagKey"
Cohesion: 0.19
Nodes (4): FabricFluids, Heavy, Heavy, Heavy

### Community 151 - "EnergyStore"
Cohesion: 0.04
Nodes (11): FabricStores, Cable, Energy, Move, Ports, Cable, Energy, Ports (+3 more)

### Community 156 - "ShieldFx"
Cohesion: 0.24
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 158 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 160 - "ChunkMapMixin.java"
Cohesion: 0.24
Nodes (3): ChunkMapMixin, PlayerChunkSenderMixin, PlayerListMixin

### Community 162 - "GantryRenderer.java"
Cohesion: 0.08
Nodes (6): ElectrolyzerRenderer, GeothermalRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 172 - "MarsDensity"
Cohesion: 0.13
Nodes (7): MarsCaves, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 176 - "OrganistArm"
Cohesion: 0.31
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.13
Nodes (13): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER, Layer, CORE (+5 more)

### Community 180 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.03
Nodes (15): Tank, JetpackTank, RefineryItems, JetpackTank, NeoStores, Tank, RefineryItems, PumpjackBlockEntity (+7 more)

### Community 182 - "Burrower"
Cohesion: 0.10
Nodes (3): Burrower, WaterAvoidingRandomStrollGoal, Snail

### Community 183 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 185 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 191 - "RingDensity"
Cohesion: 0.19
Nodes (4): RingDensity, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 193 - "NeoFluids.java"
Cohesion: 0.21
Nodes (3): NeoFluids, Methane, StoreTests

### Community 204 - "Content"
Cohesion: 0.02
Nodes (20): Content, OxygenCandleItem, OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin (+12 more)

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 225 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.06
Nodes (4): Piece, Piece, Piece, Piece

### Community 226 - "SeismicBlockEntity"
Cohesion: 0.19
Nodes (3): SurveyScreen, SeismicBlockEntity, SurveyPayload

### Community 230 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.06
Nodes (11): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, OrganistRenderer (+3 more)

### Community 248 - "DriftRockRenderer.java"
Cohesion: 0.13
Nodes (3): DriftRockRenderer, State, DriftRock

## Knowledge Gaps
- **716 isolated node(s):** `RISE`, `REST`, `SCRAPE`, `CHARGE`, `STUCK` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1609 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **148 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.phys.Vec3`, `net.minecraft.core.Direction`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `TippingSlab`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `Organist`, `Moth`, `net.minecraft.world.level.storage.ValueOutput`, `StationMachineBlockEntity`, `CleopatraGuardian`, `DungeonMob`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `SpaceRS.java`, `SpaceRSJei`, `net.minecraft.world.level.Level`, `WinchCage`, `Rivetling`, `SparkTrain`, `mth`, `JupiterBuild.java`, `Roller`, `Lurker`, `SuitPanel.java`, `net.minecraft.world.entity.EntitySpawnReason`, `SpaceRSNeoForge.java`, `RiftSpanner`, `SpaceRSClient.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `CableBlock.java`, `OxygenGeneratorBlockEntity.java`, `.get`, `Floater`, `DuneSkiff`, `Weightless`, `net.minecraft.world.entity.LivingEntity`, `com.mojang.serialization.MapCodec`, `net.minecraft.world.phys.Vec3`, `Eater`, `RiftEel`, `CanyonPiper`, `Jelly`, `Toppler`, `LightKite`, `KnobLurker`, `EmberStar`, `Floater`, `CraterLeaper`, `Worm`, `PlumeColony`, `.SpaceRSNeoForge`, `RigBlockEntity`, `net.minecraft.tags.TagKey`, `FoldCrane`, `EnergyStore`, `Slinger`, `GantryRenderer.java`, `Platform`, `PlumeColony`, `net.minecraft.world.level.material.Fluid`, `Burrower`, `Hand`, `SeismicBlockEntity`, `net.minecraft.world.phys.AABB`, `DriftRockRenderer.java`?**
  _High betweenness centrality (0.166) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `RISE`, `REST`, `SCRAPE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `HarbourLayout` connect `HarbourLayout` to `Kind`, `Piece`, `HarbourLayoutTest`, `.tower`?**
  _High betweenness centrality (0.032) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.0593990216631726 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `HarbourLayout`, `.tower`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._