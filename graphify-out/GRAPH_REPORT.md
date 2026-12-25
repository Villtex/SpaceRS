# Graph Report - SpaceRS  (2026-12-25)

## Corpus Check
- 422 files · ~378,119 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 7929 nodes · 27387 edges · 273 communities (106 shown, 167 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1679 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8e992251`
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
- SpaceRSClient.java
- Writer
- Kind
- Core
- com.geckolib.animatable.instance.AnimatableInstanceCache
- SaturnSkyFx
- Kind
- MirrorImage
- TippingSlab
- StormLeviathan
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- net.minecraft.server.level.ServerPlayer
- Kind
- de.spacers.platform.BodyPart
- Organist
- Moth
- Kind
- LanternJelly
- ApproachTest
- OxygenGeneratorBlockEntity
- net.minecraft.core.BlockPos
- .smooth
- CleopatraGuardian
- net.minecraft.sounds.SoundEvent
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- net.minecraft.world.level.Level
- SaturnAir
- VenusTerrain
- SystemRenderer
- net.minecraft.world.phys.Vec3
- net.minecraft.util.RandomSource
- SpaceRS.java
- SpaceRSJei.java
- Plan
- net.minecraft.server.level.ServerLevel
- Ship
- Harbour
- .at
- Kind
- net.minecraft.world.entity.player.Player
- net.minecraft.client.particle.SpriteSet
- SkeletonLayout
- WinchCage
- Rivetling
- SparkTrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- ModernGui
- .register
- mth
- RefineryItems
- EngineSound
- net.minecraft.resources.ResourceKey
- Roller
- com.mojang.blaze3d.vertex.VertexConsumer
- Lurker
- net.minecraft.resources.Identifier
- MirrorBeetle
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- SpaceRSNeoForge.java
- RiftSpanner
- SpaceRSNeoForgeClient.java
- ServerTests.java
- ShipPhysics.java
- HarbourLayout
- Payloads
- net.minecraft.world.level.material.Fluid
- JupiterAir
- DustStormFx
- .get
- net.minecraft.world.damagesource.DamageSource
- ShipyardData
- DuneSkiff
- org.joml.Quaterniond
- Piece
- SpaceRSFluid
- Shard
- com.mojang.serialization.MapCodec
- CrustRaft
- MercuryTerrain
- GantryScreen
- Eater
- .postProcess
- RefineryLayout
- GanymedeTerrain
- .hash
- CinderHoop
- RingTerrain
- ShipHud
- org.joml.Vector3d
- RiftEel
- Fog
- .of
- IoTerrain
- CanyonPiper
- Jelly
- org.spongepowered.asm.mixin.Mixin
- CelestialBody
- net.minecraft.world.entity.LivingEntity
- LightKite
- JovianDensity
- .fbm
- net.minecraft.client.multiplayer.ClientLevel
- UranusDensity
- HuygensProbe.java
- EmberStar
- IceMineLayout
- DeepEater
- CraterLeaper
- PumpjackBlockEntity
- DiverLayout
- Piece
- .at
- org.spongepowered.asm.mixin.injection.Inject
- Part
- Worm
- UranusBuildsTest
- IoObservatory
- .at
- PlumeColony
- Submission
- SpaceRSClient
- JupiterSkyFx
- net.minecraft.tags.TagKey
- Samara
- net.minecraft.core.Direction
- Piece
- Slinger
- JetpackLayer.java
- Part
- ShieldFx
- Nav
- Act
- MarsDensity
- SpokeFx
- GantryRenderer.java
- DriftRock
- .height
- SulfurMineLayoutTest
- ShipSync.java
- com.geckolib.renderer.GeoArmorRenderer
- VentCrab
- PlayerListMixin.java
- Act
- MarsCaves
- ElectrolyzerScreen
- Temperature
- VenusSkyFx
- OrganistArm
- .orbit
- HarbourLayoutTest
- Layer
- Tank
- .want
- Burrower
- .azimuth
- Act
- .postProcess
- .LivelyRenderer
- Hand
- LavaTubeLayoutTest
- .toSystem
- Content
- .block
- Kind
- net.minecraft.nbt.CompoundTag
- .axis
- .bump
- Picture
- SulfurMineLayout
- FilingSwarm
- Arm
- Kind
- net.minecraft.world.phys.AABB
- DriftRockRenderer.java
- .amount
- .block

## God Nodes (most connected - your core abstractions)
1. `Content` - 370 edges
2. `JupiterArt` - 147 edges
3. `Kind` - 119 edges
4. `Ship` - 117 edges
5. `Kind` - 92 edges
6. `Kind` - 91 edges
7. `SpaceRS` - 89 edges
8. `Kind` - 88 edges
9. `Kind` - 83 edges
10. `Kind` - 82 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --references--> `TankSlots`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/life/TankSlots.java
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `Tank` --references--> `Held`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java

## Import Cycles
- None detected.

## Communities (273 total, 167 thin omitted)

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

### Community 17 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.08
Nodes (4): Multipart, Ride, Entity, Entity

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.03
Nodes (60): EuropaStationLayout, Ball, CREW, DOME, LOCK, POD, WRECK, Kind (+52 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.06
Nodes (13): Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT, IRON, LAVA (+5 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (23): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock (+15 more)

### Community 27 - "Reg"
Cohesion: 0.07
Nodes (7): SpaceRSFabric, Content.Spawns, Reg, Registrar, Blocks, Components, Items

### Community 28 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.08
Nodes (3): GantryBlockEntity, ShipSync, Control

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 32 - "Moth"
Cohesion: 0.09
Nodes (3): Moth, LightGoal, RestGoal

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (52): CallistoBaseLayout, Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY (+44 more)

### Community 37 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (11): CallistoMob, AcidVentBlock, CatcherConsoleBlock, CraneConsoleBlock, DustWebBlock, HarbourConsoleBlock, MagmaAltarBlock, StationConsoleBlock (+3 more)

### Community 38 - ".smooth"
Cohesion: 0.12
Nodes (3): MarsTerrain, Volcano, MarsTerrainTest

### Community 40 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (13): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Crawler, Drifter (+5 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 42 - "LowGravity"
Cohesion: 0.15
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 43 - "FabricPlatform.java"
Cohesion: 0.04
Nodes (8): FabricPlatform, NeoFluids, Methane, NeoPlatform, StoreTests, FluidSpec, Platform, Holder

### Community 45 - "CatcherLayout"
Cohesion: 0.14
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "NeedleWalker"
Cohesion: 0.10
Nodes (3): IoMob, NeedleWalker, Part

### Community 49 - "SaturnAir"
Cohesion: 0.10
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "SystemRenderer"
Cohesion: 0.12
Nodes (3): Extraction, SystemRenderer, Body

### Community 52 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.08
Nodes (5): Frame, Weightless, AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 54 - "SpaceRS.java"
Cohesion: 0.07
Nodes (19): Heat, SurveyPayload, Net, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload (+11 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.09
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.07
Nodes (7): JupiterMob, UranusMob, LightningCollectorBlock, IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 58 - "Ship"
Cohesion: 0.06
Nodes (7): Pose, RamTest, Ship, Ride, Shipyard, Move, PoseTest

### Community 59 - "Harbour"
Cohesion: 0.07
Nodes (4): Harbour, Piece, Piece, Piece

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "Kind"
Cohesion: 0.10
Nodes (12): JupiterBuild, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 62 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.04
Nodes (20): OxygenCandleItem, Stores, Holder, PortBlock, FuelTankBlock, FusionReactorBlock, RefineryBurnerBlock, CleopatraAltarBlock (+12 more)

### Community 63 - "net.minecraft.client.particle.SpriteSet"
Cohesion: 0.05
Nodes (18): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+10 more)

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.09
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 71 - "mth"
Cohesion: 0.06
Nodes (13): GantryHologram, Holo, SkyRendererMixin, MercuryMob, Europa, GasGiant, Saturn, SaturnRings (+5 more)

### Community 74 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (14): OilField, CallistoBase, CloudStation, FreighterWreck, IceMine, LavaTube, Kind, ICE (+6 more)

### Community 75 - "Roller"
Cohesion: 0.09
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "Lurker"
Cohesion: 0.06
Nodes (7): GasLeech, DrinkGoal, NearestAttackableTargetGoal<>, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal

### Community 78 - "net.minecraft.resources.Identifier"
Cohesion: 0.05
Nodes (10): MachineScreen, SuitPanel, SurveyScreen, TankScreen, Tab, SuitSlot, TankMenu, Open (+2 more)

### Community 80 - "MirrorBeetle"
Cohesion: 0.10
Nodes (3): MirrorBeetle, Aim, Flee

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.09
Nodes (4): Spawns, MarsMob, Weaver, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRSNeoForge.java"
Cohesion: 0.03
Nodes (6): Air, TankSlots, MothTests, Hooks, Breath, Jupiter

### Community 86 - "ServerTests.java"
Cohesion: 0.03
Nodes (39): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+31 more)

### Community 87 - "ShipPhysics.java"
Cohesion: 0.09
Nodes (4): CableBlock, Face, Taker, Mars

### Community 90 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.06
Nodes (6): Tank, RefineryBlockEntity, FluidStore, Held, ElectrolyzerBlockEntity, FuelTankBlockEntity

### Community 91 - "JupiterAir"
Cohesion: 0.09
Nodes (9): JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER (+1 more)

### Community 92 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.07
Nodes (7): FabricTests, ServerTests, Test, Parts, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 95 - "ShipyardData"
Cohesion: 0.06
Nodes (8): GasScoop, JupiterHazards, Reentry, RingHazards, Rivets, Seat, ShipyardData, UranusHazards

### Community 97 - "org.joml.Quaterniond"
Cohesion: 0.15
Nodes (3): SphereMap, MoonSkyTest, SphereMapTest

### Community 98 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "SpaceRSFluid"
Cohesion: 0.15
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 101 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (15): VenusMob, AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, GanymedeRule, IoRule (+7 more)

### Community 103 - "MercuryTerrain"
Cohesion: 0.09
Nodes (6): Craters, MercuryTerrain, Spots, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 105 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 108 - "GanymedeTerrain"
Cohesion: 0.08
Nodes (15): GanymedeMob, GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF (+7 more)

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (11): Approach, Autopilot, Jump, JumpCost, RigidBody, ShipPhysics, Body, Contact (+3 more)

### Community 114 - "RiftEel"
Cohesion: 0.10
Nodes (3): EuropaMob, EchoHunter, RiftEel

### Community 115 - "Fog"
Cohesion: 0.18
Nodes (3): Fog, UranusSkyFx, FogRendererMixin

### Community 117 - "IoTerrain"
Cohesion: 0.08
Nodes (18): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+10 more)

### Community 119 - "Jelly"
Cohesion: 0.07
Nodes (3): Jelly, Ray, WaterAvoidingRandomFlyingGoal

### Community 120 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.05
Nodes (19): HumanoidMobRendererMixin, ItemEntityMixin, LivingEntityMixin, PlayerMixin, ProjectileUtilMixin, ServerLevelMixin, ServerPlayerMixin, AbstractArrowMixin (+11 more)

### Community 121 - "CelestialBody"
Cohesion: 0.10
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 124 - "JovianDensity"
Cohesion: 0.12
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 125 - ".fbm"
Cohesion: 0.15
Nodes (10): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+2 more)

### Community 126 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.09
Nodes (6): ClientShips, Entry, ClientLevelMixin, ClientPacketListenerMixin, MinecraftMixin, ParticleMixin

### Community 128 - "UranusDensity"
Cohesion: 0.14
Nodes (6): UranusDensity, Rule, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 133 - "DeepEater"
Cohesion: 0.04
Nodes (9): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, IceSwarmer (+1 more)

### Community 134 - "CraterLeaper"
Cohesion: 0.05
Nodes (5): CraterLeaper, FrostTick, KnobLurker, Folded, GoHome

### Community 138 - ".at"
Cohesion: 0.13
Nodes (6): Last, Sampler, UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.04
Nodes (13): BaseFireBlockMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, InventoryMenuMixin, IrisMixin, MultiPlayerGameModeMixin, NoiseBasedChunkGeneratorMixin (+5 more)

### Community 146 - "Submission"
Cohesion: 0.17
Nodes (3): Submission, TitanSkyFx, TitanAirTest

### Community 147 - "SpaceRSClient"
Cohesion: 0.08
Nodes (10): SpaceRSClient.Receivers, SpaceRSClient, Fluids, GeoEntityRenderer<T, EntityRenderState>, HudLayers, Menus, Particles, Receivers (+2 more)

### Community 149 - "net.minecraft.tags.TagKey"
Cohesion: 0.18
Nodes (4): FabricFluids, Heavy, Heavy, Heavy

### Community 151 - "net.minecraft.core.Direction"
Cohesion: 0.04
Nodes (12): FabricStores, Cable, Ports, NeoStores, Ports, GeothermalBlockEntity, RigBlockEntity, EnergyStore (+4 more)

### Community 153 - "Slinger"
Cohesion: 0.08
Nodes (3): Swimmer, Slinger, WaterAvoidingRandomStrollGoal

### Community 156 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 158 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 159 - "MarsDensity"
Cohesion: 0.18
Nodes (5): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION

### Community 162 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (4): ElectrolyzerRenderer, GantryRenderer, GeothermalRenderer, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 171 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 176 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.06
Nodes (6): Move, Tank, JetpackTank, RefineryItems, Droplets, DropletsTest

### Community 182 - "Burrower"
Cohesion: 0.06
Nodes (5): Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 183 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 185 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 204 - "Content"
Cohesion: 0.02
Nodes (16): Content, OxygenTankItem, SpaceSuitItem, AshClump, Ember, CrudeOilBlock, GeneratorBlockEntity, BlueprintItem (+8 more)

### Community 223 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 241 - "Kind"
Cohesion: 0.11
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 243 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (10): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer (+2 more)

### Community 249 - ".amount"
Cohesion: 0.07
Nodes (3): Energy, Cable, Energy

## Knowledge Gaps
- **716 isolated node(s):** `REST`, `LIFT`, `STRIKE`, `LIE`, `OFF` (+711 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1631 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **167 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `Bolas`, `SpaceRSClient.java`, `Core`, `.attributes`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `MirrorImage`, `TippingSlab`, `StormLeviathan`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `net.minecraft.server.level.ServerPlayer`, `Organist`, `Moth`, `LanternJelly`, `OxygenGeneratorBlockEntity`, `net.minecraft.core.BlockPos`, `CleopatraGuardian`, `net.minecraft.sounds.SoundEvent`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `net.minecraft.world.level.Level`, `net.minecraft.util.RandomSource`, `SpaceRS.java`, `SpaceRSJei.java`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.player.Player`, `net.minecraft.client.particle.SpriteSet`, `WinchCage`, `Rivetling`, `SparkTrain`, `mth`, `RefineryItems`, `net.minecraft.resources.ResourceKey`, `Roller`, `Lurker`, `net.minecraft.resources.Identifier`, `MirrorBeetle`, `net.minecraft.world.entity.EntitySpawnReason`, `SpaceRSNeoForge.java`, `RiftSpanner`, `ServerTests.java`, `ShipPhysics.java`, `net.minecraft.world.level.material.Fluid`, `.get`, `net.minecraft.world.damagesource.DamageSource`, `DuneSkiff`, `Shard`, `com.mojang.serialization.MapCodec`, `CrustRaft`, `Eater`, `CinderHoop`, `RiftEel`, `.of`, `IoTerrain`, `CanyonPiper`, `Jelly`, `org.spongepowered.asm.mixin.Mixin`, `net.minecraft.world.entity.LivingEntity`, `LightKite`, `HuygensProbe.java`, `EmberStar`, `DeepEater`, `CraterLeaper`, `PumpjackBlockEntity`, `Worm`, `PlumeColony`, `net.minecraft.tags.TagKey`, `Samara`, `net.minecraft.core.Direction`, `Slinger`, `GantryRenderer.java`, `DriftRock`, `VentCrab`, `Tank`, `Burrower`, `Hand`, `FilingSwarm`, `net.minecraft.world.phys.AABB`, `DriftRockRenderer.java`?**
  _High betweenness centrality (0.209) - this node is a cross-community bridge._
- **Are the 7 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 7 INFERRED edges - model-reasoned connections that need verification._
- **What connects `REST`, `LIFT`, `STRIKE` to the rest of the system?**
  _716 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `RingTerrain.java`, `CatcherLayout`, `Plan`, `Harbour`, `Kind`, `SkeletonLayout`, `RefineryLayout`, `.hash`, `DiverLayout`, `UranusBuildsTest`, `.block`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09759759759759759 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `net.minecraft.resources.ResourceKey`, `Piece`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._