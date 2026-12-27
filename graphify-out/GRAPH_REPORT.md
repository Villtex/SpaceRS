# Graph Report - SpaceRS  (2026-12-27)

## Corpus Check
- 457 files · ~430,243 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8828 nodes · 30921 edges · 279 communities (124 shown, 155 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1910 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `d57d3103`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Colossus
- Kind
- net.minecraft.world.entity.LivingEntity
- Kind
- JupiterArt
- .at
- Kind
- SpaceRSClient.java
- Writer
- Kind
- Core
- HullSitter
- net.minecraft.world.entity.Entity
- Content
- Kind
- MirrorImage
- RiftSpanner
- net.minecraft.server.level.ServerPlayer
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Kind
- GantryBlockEntity
- Kind
- Organist
- com.llamalad7.mixinextras.injector.wrapoperation.Operation
- Kind
- SystemRenderer.java
- CelestialBody
- net.minecraft.world.level.storage.ValueOutput
- Burrower
- MarsTerrain
- CleopatraGuardian
- Floater
- Art
- Kind
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- DungeonMob
- .smooth
- VenusTerrain
- Kind
- org.joml.Quaterniondc
- LightKite
- Payloads
- SpaceRSJei.java
- Plan
- .tick
- Piece
- .at
- FabricFluids.java
- net.minecraft.world.level.Level
- ShipyardData
- SkeletonLayout
- GhostShip.java
- ElectrolyzerMenu
- Siren
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneAir
- org.joml.Vector3d
- .SpaceRSNeoForge
- Kind
- net.minecraft.sounds.SoundEvent
- net.minecraft.util.RandomSource
- LivelyRenderer
- com.mojang.blaze3d.vertex.VertexConsumer
- TritonGeysers
- TankScreen.java
- .submit
- Ship
- net.minecraft.world.entity.EntityType
- ShipRenderer.java
- Eater
- RefineryItems
- SpaceRSNeoForgeClient.java
- com.mojang.serialization.MapCodec
- SphereMap
- HarbourLayout
- SaturnSkyFx
- RefineryBlockEntity
- JupiterAir
- move
- .get
- NeptuneSkyFx
- UranusDensity
- DuneSkiff
- Moth
- .hash
- SpaceRSFluid
- FoldCrane
- .get
- TippingSlab
- PhobosTerrain
- GantryScreen
- SulfurMineLayout
- net.minecraft.server.level.ServerLevel
- RefineryLayout
- GanymedeTerrain
- Hurled
- Weightless
- RingTerrain
- .amount
- ShipPhysics
- JumpDriveBlockEntity
- Jelly
- .of
- IoTerrain
- CanyonPiper
- GantryHologram.java
- MarsDensity
- UranusAir
- Toppler
- StationMachineBlockEntity
- net.minecraft.nbt.CompoundTag
- .fbm
- net.minecraft.network.chat.Component
- net.minecraft.world.phys.AABB
- ClientShips.java
- SaturnAir
- EuropaStationLayout
- BodyPart
- IceMineLayout
- org.spongepowered.asm.mixin.gen.Accessor
- KnobLurker
- ShieldFx
- DiverLayout
- Triton
- .at
- org.spongepowered.asm.mixin.Mixin
- RiftEel
- Worm
- UranusBuildsTest
- Part
- .at
- .postProcess
- Fog
- net.minecraft.resources.Identifier
- Shard.java
- fabric/mixin/LivingEntityMixin.java
- LowGravity
- Act
- Piece
- net.minecraft.core.BlockPos
- JetpackLayer.java
- .height
- NavScreen.java
- PlumeColony
- Hippocamp
- NoiseBasedChunkGeneratorMixin.java
- Ball
- GantryRenderer.java
- DriftRock
- MercuryTerrain
- net.minecraft.world.level.storage.ValueInput
- .terrainSalts
- fabric/mixin/LevelMixin.java
- EuropaDensity
- Piece
- .postProcess
- Piece
- IrisMixin.java
- SeaGod
- Temperature
- SpaceRS.java
- SparkTrain
- OrganistArm
- HarbourLayoutTest
- DriftRockRenderer.java
- Tank
- .postProcess
- net.minecraft.world.phys.Vec3
- CallistoDensity
- .height
- .height
- ApproachTest
- SuitSlot
- MachineScreen.java
- .axis
- .bump
- TitanDensity
- TritonDensity
- Content.java
- .block
- DriftStationLayout
- RingHazards.java
- net.minecraft.network.protocol.Packet
- EuropaStationLayoutTest
- .rings
- ShipHud
- CraterDensity
- PhobosDensity
- FilingSwarm
- Hand
- GanymedeMob
- VentGoal
- OrganPipeBlock
- CrustRaft
- org.jspecify.annotations.Nullable
- NEPTUNE
- .speed
- NeptuneIce
- Ground
- SulfurMineLayoutTest
- .loudest
- SATURN
- VoyagerLayout
- SkyRendererMixin.java
- Picture
- .Drifter

## God Nodes (most connected - your core abstractions)
1. `Content` - 412 edges
2. `JupiterArt` - 154 edges
3. `Ship` - 132 edges
4. `Kind` - 125 edges
5. `SeaGod` - 98 edges
6. `Kind` - 98 edges
7. `Kind` - 97 edges
8. `SpaceRS` - 96 edges
9. `Kind` - 94 edges
10. `Kind` - 91 edges

## Surprising Connections (you probably didn't know these)
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `FabricTests` --references--> `Registrar`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricTests.java → src/main/java/de/spacers/platform/Registrar.java
- `RefineryItems` --references--> `RefineryBlockEntity`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/RefineryItems.java → src/main/java/de/spacers/oil/RefineryBlockEntity.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java
- `Part` --inherits--> `BodyPart`  [EXTRACTED]
  src/main/java/de/spacers/mob/GanymedeMob.java → fabric/src/main/java/de/spacers/platform/BodyPart.java

## Import Cycles
- None detected.

## Communities (279 total, 155 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (40): CloudStationLayout, Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+32 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.05
Nodes (7): RingMob, Bolas, Drifter, Helmling, Pilot, SpokeFan, Breath

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.02
Nodes (99): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARREL_TITANIUM, BARS (+91 more)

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

### Community 16 - "HullSitter"
Cohesion: 0.10
Nodes (3): HullSitter, FrontRider, Rivetling

### Community 18 - "Content"
Cohesion: 0.05
Nodes (11): Content, CrudeOilBlock, Reg, Blocks, Components, Items, BlackIceBlock, DivingBell (+3 more)

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (22): Kind, ICE, ORE, SPAWNER, SUPPLY, TIDAL, Kind, AIR (+14 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.03
Nodes (29): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, SolarPanelBlock, BlockEntity (+21 more)

### Community 27 - "Kind"
Cohesion: 0.03
Nodes (61): Kind, AIR, ANVIL, AZALEA, BARREL, BATTERY, BED_FOOT, BED_HEAD (+53 more)

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 31 - "Organist"
Cohesion: 0.06
Nodes (9): Organist, Act, LIE, LIFT, LOST, OFF, REST, STRIKE (+1 more)

### Community 32 - "com.llamalad7.mixinextras.injector.wrapoperation.Operation"
Cohesion: 0.15
Nodes (4): ProjectileUtilMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (52): CallistoBaseLayout, Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY (+44 more)

### Community 34 - "SystemRenderer.java"
Cohesion: 0.04
Nodes (17): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+9 more)

### Community 35 - "CelestialBody"
Cohesion: 0.11
Nodes (4): SystemRenderer, Body, CelestialBody, Look

### Community 37 - "Burrower"
Cohesion: 0.05
Nodes (5): Burrower, WaterAvoidingRandomStrollGoal, Snail, Strider, LurkGoal

### Community 38 - "MarsTerrain"
Cohesion: 0.09
Nodes (6): MarsCaves, Sampler, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 40 - "Floater"
Cohesion: 0.03
Nodes (10): JupiterMob, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Floater, GasLeech, Hunter (+2 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Kind"
Cohesion: 0.04
Nodes (47): GhostShipLayout, Kind, AIR, BARREL, BED_FOOT, BED_HEAD, CARPET, CASE (+39 more)

### Community 43 - "FabricPlatform.java"
Cohesion: 0.04
Nodes (8): FabricPlatform, TankSlots, NeoFluids, Methane, NeoPlatform, FluidSpec, Platform, Holder

### Community 44 - "VentKraken"
Cohesion: 0.04
Nodes (19): KrakenArm, Pose, VentKraken, Act, GRAB, HOLD, LIE, LIFT (+11 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 47 - "NeedleWalker"
Cohesion: 0.07
Nodes (3): IoMob, EmberStar, NeedleWalker

### Community 48 - "DungeonMob"
Cohesion: 0.03
Nodes (16): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, DrinkGoal, NearestAttackableTargetGoal<> (+8 more)

### Community 49 - ".smooth"
Cohesion: 0.18
Nodes (10): TritonTerrain, Column, Ground, CLEAR, DUSTED, ICE, LAVA, NITROGEN (+2 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.17
Nodes (4): VenusTerrain, Spot, Vent, VenusTerrainTest

### Community 51 - "Kind"
Cohesion: 0.06
Nodes (21): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+13 more)

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.15
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.09
Nodes (4): Plan, LightningStationLayout, ObservatoryLayout, JupiterBuildsTest

### Community 57 - ".tick"
Cohesion: 0.13
Nodes (4): JupiterHazards, Reentry, RingHazards, UranusHazards

### Community 58 - "Piece"
Cohesion: 0.18
Nodes (5): CallistoBase, Piece, Site, BASE, OUTPOST

### Community 60 - ".at"
Cohesion: 0.38
Nodes (3): CallistoTerrain, Crater, Point

### Community 61 - "FabricFluids.java"
Cohesion: 0.15
Nodes (5): FabricFluids, Heavy, Heavy, Heavy, CrudeOil

### Community 62 - "net.minecraft.world.level.Level"
Cohesion: 0.04
Nodes (14): OxygenCandleItem, PortBlock, CleopatraAltarBlock, DirectionFinderBlock, Post, CALLISTO, EUROPA, GANYMEDE (+6 more)

### Community 63 - "ShipyardData"
Cohesion: 0.12
Nodes (3): GhostShip, ShipyardData, Control

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 66 - "ElectrolyzerMenu"
Cohesion: 0.07
Nodes (7): ElectrolyzerScreen, ElectrolyzerMenu, Slot, Slot, Slot, NavMenu, ContainerData

### Community 67 - "Siren"
Cohesion: 0.06
Nodes (4): NeptuneMob, Clinger, Shroud, Siren

### Community 69 - "NeptuneAir"
Cohesion: 0.15
Nodes (3): NeptuneAir, Spot, NeptuneAirTest

### Community 70 - "org.joml.Vector3d"
Cohesion: 0.06
Nodes (6): Approach, Autopilot, GasScoop, RingMap, Space, GasGiant

### Community 71 - ".SpaceRSNeoForge"
Cohesion: 0.11
Nodes (3): PartLevel, Content.Spawns, StoreTests

### Community 72 - "Kind"
Cohesion: 0.11
Nodes (12): CassiniLayout, Kind, CASSINI, CATCHER, DIVER, LIGHTNING, OBSERVATORY, PROBE (+4 more)

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (6): CraterLeaper, AuroraWraith, IceSwarmer, Drifter, Brood, Runner

### Community 74 - "net.minecraft.util.RandomSource"
Cohesion: 0.05
Nodes (20): OilField, CloudStation, DriftStation, Piece, EuropaStation, Piece, FreighterWreck, Harbour (+12 more)

### Community 75 - "LivelyRenderer"
Cohesion: 0.10
Nodes (7): LivelyRenderer, NeedleRenderer, SlingerRenderer, GeoEntityRenderer<T, EntityRenderState>, Renderers, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.08
Nodes (5): HarbourLightFx, RingSky, LiquidCapture, Submission, SpokeFx

### Community 77 - "TritonGeysers"
Cohesion: 0.16
Nodes (5): TritonGeysers, Fan, Vent, TritonGeysersTest, TritonTerrainTest

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (5): SuitPanel, SurveyScreen, TankScreen, Tab, AbstractContainerScreenAccessor

### Community 79 - ".submit"
Cohesion: 0.17
Nodes (3): Brush, TritonSkyFx, Knot

### Community 80 - "Ship"
Cohesion: 0.08
Nodes (6): Draw, Pose, Ship, Ride, Move, PoseTest

### Community 81 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.05
Nodes (7): Spawns, MarsMob, Weaver, PhobosMob, Hopper, Leaper, Roller

### Community 82 - "ShipRenderer.java"
Cohesion: 0.13
Nodes (3): ShipRenderer, Mesh, Quad

### Community 83 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 86 - "com.mojang.serialization.MapCodec"
Cohesion: 0.05
Nodes (24): MercuryMob, AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, GanymedeRule, IoRule (+16 more)

### Community 87 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.09
Nodes (7): DustStormFx, Devil, Howl, Glimmer, move(), Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.09
Nodes (7): ServerTests, Test, Parts, RuleEvaluator, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 95 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 97 - "Moth"
Cohesion: 0.10
Nodes (3): Moth, LightGoal, RestGoal

### Community 99 - "SpaceRSFluid"
Cohesion: 0.11
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 106 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.08
Nodes (7): Hull, UranusMob, Rivets, Seat, IoVolcanoes, Lump, VenusVolcanoes

### Community 108 - "GanymedeTerrain"
Cohesion: 0.20
Nodes (5): GanymedeTerrain, Band, Block, Column, Impacts

### Community 109 - "Hurled"
Cohesion: 0.09
Nodes (6): DefaultedEntityGeoModel<T>, SeaGodRenderer, Hurled, DefaultedEntityGeoModel<T>, Steed, Trident

### Community 110 - "Weightless"
Cohesion: 0.15
Nodes (3): Push, Weightless, PushTest

### Community 111 - "RingTerrain"
Cohesion: 0.12
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 112 - ".amount"
Cohesion: 0.06
Nodes (3): GeothermalBlockEntity, PumpjackBlockEntity, SeismicBlockEntity

### Community 113 - "ShipPhysics"
Cohesion: 0.10
Nodes (7): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, RigidBodyTest

### Community 115 - "Jelly"
Cohesion: 0.05
Nodes (5): VenusMob, Jelly, Ray, WaterAvoidingRandomFlyingGoal, Slinger

### Community 116 - ".of"
Cohesion: 0.08
Nodes (5): FabricTests, Air, JetpackItem, Container, Slot

### Community 117 - "IoTerrain"
Cohesion: 0.11
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 119 - "GantryHologram.java"
Cohesion: 0.12
Nodes (4): EngineSound, GantryHologram, Holo, Receivers

### Community 120 - "MarsDensity"
Cohesion: 0.18
Nodes (5): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION

### Community 121 - "UranusAir"
Cohesion: 0.11
Nodes (9): EnvironmentAttributeSystemMixin, UranusAir, Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE (+1 more)

### Community 122 - "Toppler"
Cohesion: 0.06
Nodes (13): Toppler, Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST (+5 more)

### Community 123 - "StationMachineBlockEntity"
Cohesion: 0.06
Nodes (8): FusionReactorBlock, CatcherConsoleBlock, CraneConsoleBlock, HarbourConsoleBlock, IceFurnaceBlock, SawConsoleBlock, StationConsoleBlock, StationMachineBlockEntity

### Community 124 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.04
Nodes (5): Piece, Piece, Piece, ThroneHall, Piece

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 126 - "net.minecraft.network.chat.Component"
Cohesion: 0.05
Nodes (5): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, GeneratorBlockEntity, BlueprintItem

### Community 127 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (7): BolasRenderer, IslandRenderer, KiteRenderer, KrakenRenderer, OrganistRenderer, TrainRenderer, WinchCageRenderer

### Community 128 - "ClientShips.java"
Cohesion: 0.09
Nodes (8): ItemEntityMixin, ServerPlayerMixin, ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

### Community 131 - "BodyPart"
Cohesion: 0.04
Nodes (5): BodyPart, CinderHoop, Part, Part, Multipart

### Community 134 - "KnobLurker"
Cohesion: 0.05
Nodes (7): FrostTick, KnobLurker, Folded, GoHome, MirrorBeetle, Aim, Flee

### Community 135 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 137 - "Triton"
Cohesion: 0.22
Nodes (3): Triton, Blow, Jet

### Community 138 - ".at"
Cohesion: 0.13
Nodes (4): UranusTerrain, Column, Span, UranusTerrainTest

### Community 139 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.04
Nodes (20): PlayerMixin, AbstractArrowMixin, BaseFireBlockMixin, BlockItemMixin, ChunkGeneratorMixin, ChunkMapMixin, ClientChunkCacheMixin, ContainerOpenersCounterMixin (+12 more)

### Community 140 - "RiftEel"
Cohesion: 0.07
Nodes (5): EuropaMob, EchoHunter, RiftEel, Swimmer, LookControl

### Community 146 - "Fog"
Cohesion: 0.09
Nodes (7): Fog, TitanSkyFx, UranusSkyFx, VenusSkyFx, FogRendererMixin, TitanAir, TitanAirTest

### Community 147 - "net.minecraft.resources.Identifier"
Cohesion: 0.09
Nodes (9): SpaceRSClient.HudLayers, SpaceRSClient.Receivers, SpaceRSClient, Extraction, Fluids, HudLayers, Menus, Particles (+1 more)

### Community 149 - "fabric/mixin/LivingEntityMixin.java"
Cohesion: 0.13
Nodes (3): HumanoidMobRendererMixin, LivingEntityMixin, EntityMixin

### Community 151 - "Act"
Cohesion: 0.15
Nodes (12): Act, AIM, CALL, HOME, QUAKE, REST, SLEEP, STRUCK (+4 more)

### Community 153 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (16): FabricStores, Cable, Move, CallistoMob, NeoStores, Stores, Holder, CableBlock (+8 more)

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 162 - "GantryRenderer.java"
Cohesion: 0.13
Nodes (4): ElectrolyzerRenderer, GantryRenderer, Frame, GeothermalRenderer

### Community 166 - ".terrainSalts"
Cohesion: 0.05
Nodes (15): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION, Sampler (+7 more)

### Community 168 - "EuropaDensity"
Cohesion: 0.14
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 173 - "SeaGod"
Cohesion: 0.05
Nodes (8): SeaGod, SeaTrident, State, FLIES, HELD, RETURNS, STICKS, THROWN

### Community 175 - "SpaceRS.java"
Cohesion: 0.04
Nodes (26): Heat, TankMenu, Open, SurveyPayload, Net, MachinePayload, Bar, AssistPayload (+18 more)

### Community 177 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 180 - "Tank"
Cohesion: 0.07
Nodes (6): Tank, JetpackTank, RefineryItems, Droplets, Held, DropletsTest

### Community 182 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.06
Nodes (3): IceBorer, ShepherdMoon, Methane

### Community 183 - "CallistoDensity"
Cohesion: 0.16
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 192 - "SuitSlot"
Cohesion: 0.13
Nodes (4): DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 200 - "TitanDensity"
Cohesion: 0.16
Nodes (5): TitanDensity, Sampler, TITAN_GROUND, TITAN_HEIGHT, TITAN_REGION

### Community 201 - "TritonDensity"
Cohesion: 0.16
Nodes (5): TritonDensity, Sampler, TRITON_GROUND, TRITON_HEIGHT, TRITON_REGION

### Community 204 - "Content.java"
Cohesion: 0.03
Nodes (4): SpaceRSFabric, MothTests, Hooks, Registrar

### Community 223 - "DriftStationLayout"
Cohesion: 0.13
Nodes (3): DriftStationLayout, Cell, MagmaChamberTest

### Community 230 - "CraterDensity"
Cohesion: 0.20
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 232 - "PhobosDensity"
Cohesion: 0.18
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 248 - "CrustRaft"
Cohesion: 0.05
Nodes (3): CrustRaft, Ride, WinchCage

### Community 249 - "org.jspecify.annotations.Nullable"
Cohesion: 0.03
Nodes (16): Energy, Ports, OxygenGeneratorBlockEntity, Cable, Energy, Ports, Tank, RigBlockEntity (+8 more)

### Community 255 - "NeptuneIce"
Cohesion: 0.15
Nodes (3): NeptuneIce, Berg, NeptuneIceTest

### Community 257 - "Ground"
Cohesion: 0.25
Nodes (8): Ground, BRIGHT, CLIFF, DARK, FROST, RIFT, SMOOTH, Point

### Community 277 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

## Knowledge Gaps
- **857 isolated node(s):** `TRITON_HEIGHT`, `TRITON_REGION`, `TRITON_GROUND`, `NITROGEN`, `CLEAR` (+852 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1855 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **155 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Colossus`, `net.minecraft.world.entity.LivingEntity`, `SpaceRSClient.java`, `Core`, `HullSitter`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `RiftSpanner`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.block.state.BlockState`, `GantryBlockEntity`, `.attributes`, `Organist`, `SystemRenderer.java`, `net.minecraft.world.level.storage.ValueOutput`, `Burrower`, `CleopatraGuardian`, `Floater`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `DungeonMob`, `LightKite`, `SpaceRSJei.java`, `FabricFluids.java`, `net.minecraft.world.level.Level`, `GhostShip.java`, `ElectrolyzerMenu`, `Siren`, `.SpaceRSNeoForge`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.util.RandomSource`, `TankScreen.java`, `net.minecraft.world.entity.EntityType`, `Eater`, `RefineryItems`, `com.mojang.serialization.MapCodec`, `RefineryBlockEntity`, `.get`, `DuneSkiff`, `Moth`, `FoldCrane`, `TippingSlab`, `.amount`, `JumpDriveBlockEntity`, `Jelly`, `.of`, `CanyonPiper`, `Toppler`, `StationMachineBlockEntity`, `net.minecraft.network.chat.Component`, `net.minecraft.world.phys.AABB`, `ClientShips.java`, `BodyPart`, `KnobLurker`, `org.spongepowered.asm.mixin.Mixin`, `RiftEel`, `Worm`, `net.minecraft.resources.Identifier`, `Shard.java`, `net.minecraft.core.BlockPos`, `PlumeColony`, `Hippocamp`, `GantryRenderer.java`, `DriftRock`, `net.minecraft.world.level.storage.ValueInput`, `SeaGod`, `SpaceRS.java`, `SparkTrain`, `DriftRockRenderer.java`, `Tank`, `net.minecraft.world.phys.Vec3`, `Content.java`, `RingHazards.java`, `FilingSwarm`, `Hand`, `OrganPipeBlock`, `CrustRaft`, `org.jspecify.annotations.Nullable`?**
  _High betweenness centrality (0.156) - this node is a cross-community bridge._
- **Are the 17 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 17 INFERRED edges - model-reasoned connections that need verification._
- **What connects `TRITON_HEIGHT`, `TRITON_REGION`, `TRITON_GROUND` to the rest of the system?**
  _857 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05454545454545454 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Kind`, `GhostShip.java`, `net.minecraft.util.RandomSource`, `IceMineLayout`, `.at`, `Piece`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.07928118393234672 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `org.junit.jupiter.api.Test`, `Kind`, `Plan`, `GhostShip.java`, `net.minecraft.util.RandomSource`, `net.minecraft.nbt.CompoundTag`?**
  _High betweenness centrality (0.029) - this node is a cross-community bridge._