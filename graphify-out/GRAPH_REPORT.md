# Graph Report - SpaceRS  (2026-12-26)

## Corpus Check
- 428 files · ~388,009 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 6 file(s) not represented in the graph (top: (none) 3, .classtweaker 1, .properties 1)

## Summary
- 8069 nodes · 27673 edges · 283 communities (110 shown, 173 thin omitted)
- Extraction: 94% EXTRACTED · 6% INFERRED · 0% AMBIGUOUS · INFERRED: 1723 edges (avg confidence: 0.84)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `12959de9`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- list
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
- RiftSpanner
- net.minecraft.server.level.ServerPlayer
- Kind
- org.junit.jupiter.api.Test
- Art
- net.minecraft.world.level.block.state.BlockState
- Reg
- GantryBlockEntity
- Kind
- net.minecraft.world.entity.Entity
- Organist
- com.mojang.serialization.MapCodec
- Kind
- net.minecraft.client.multiplayer.ClientLevel
- org.joml.Vector3d
- LanternJelly
- net.minecraft.world.level.Level
- .smooth
- CleopatraGuardian
- Floater
- Art
- LowGravity
- FabricPlatform.java
- VentKraken
- CatcherLayout
- MagicIsland
- NeedleWalker
- .registerGoals
- NeoStores
- VenusTerrain
- Part
- EntityMixin.java
- .postProcess
- Hooks.java
- SpaceRSJei
- Plan
- CallistoBaseLayout
- net.minecraft.resources.ResourceKey
- .postProcess
- .at
- FabricFluids.java
- net.minecraft.world.entity.player.Player
- .all
- SkeletonLayout
- WinchCage
- Rivetling
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- net.minecraft.client.gui.GuiGraphicsExtractor
- NeptuneSkyFx
- Ship
- LightKite
- net.minecraft.resources.ResourceKey
- net.minecraft.sounds.SoundEvent
- Moth
- com.mojang.blaze3d.vertex.VertexConsumer
- UranusDensity
- TankScreen.java
- SulfurMineLayout
- .toWorld
- net.minecraft.world.entity.EntitySpawnReason
- ShipRenderer.java
- Eater
- ShipyardData.java
- SpaceRSFabric.java
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- SpaceRSNeoForge.java
- HarbourLayout
- SaturnAir
- net.minecraft.world.level.material.Fluid
- JupiterAir
- move
- .get
- RefineryBlockEntity
- ListeningPostLayoutTest
- DuneSkiff
- SphereMap
- Piece
- CableBlock.java
- Samara
- Shipyard.java
- TippingSlab
- PhobosTerrain
- GantryScreen
- GeothermalBlockEntity
- VenusVolcanoes
- RefineryLayout
- GanymedeTerrain
- ListeningPostLayout
- Weightless
- RingTerrain
- ShipSync.java
- ShipPhysics
- CloudStationLayout
- Lurker
- .of
- IoTerrain
- CanyonPiper
- NeoPlatform.java
- ServerGamePacketListenerImplMixin.java
- CelestialBody
- Toppler
- .postProcess
- .terrainSalts
- .fbm
- PlumeColony
- net.minecraft.world.phys.AABB
- .postProcess
- Act
- EuropaStationLayout
- EmberStar
- IceMineLayout
- KnobLurker
- DriftRockRenderer.java
- DiverLayout
- IceStationLayout
- .at
- org.spongepowered.asm.mixin.injection.Inject
- EchoHunter
- Worm
- UranusBuildsTest
- VenusMob
- .at
- MachinePayload
- Fog
- SpaceRSClient
- FrostTick
- .postProcess
- RingDensity
- Part
- Piece
- CableBlock.java
- JetpackLayer.java
- net.minecraft.nbt.CompoundTag
- ShieldFx
- DungeonMob
- VentCrab
- TitanSkyFx
- fabric/mixin/LivingEntityMixin.java
- Ball
- SpaceRSClient
- DriftRock
- MercuryTerrain
- SulfurMineLayoutTest
- org.spongepowered.asm.mixin.gen.Accessor
- PlayerListMixin.java
- RiftEel
- org.spongepowered.asm.mixin.Mixin
- FluidSpec
- .postProcess
- GanymedeMob
- Arm
- Temperature
- ShipPhysics.java
- SparkTrain
- OrganistArm
- HarbourLayoutTest
- Layer
- Tank
- CinderHoop
- Burrower
- Nav
- FoldCrane
- .postProcess
- LightGoal
- SuitSlot
- .extractBackground
- IoObservatoryLayoutTest
- .axis
- .block
- .want
- Content
- .block
- .kind
- NoiseBasedChunkGeneratorMixin.java
- EuropaStationLayoutTest
- .SpaceRSNeoForge
- SpokeFx
- net.minecraft.resources.Identifier
- Part
- Picture
- FilingSwarm
- Aim
- Hand
- UranusSkyFx
- Runner
- net.minecraft.client.renderer.entity.state.EntityRenderState
- .amount
- net.minecraft.world.phys.Vec3
- EnergyStore
- .azimuth
- Berg
- .plating
- Act
- LurkGoal
- .bump
- Act
- NEPTUNE
- Glimmer
- Kind
- .LivelyRenderer

## God Nodes (most connected - your core abstractions)
1. `Content` - 372 edges
2. `JupiterArt` - 147 edges
3. `Ship` - 120 edges
4. `Kind` - 99 edges
5. `SpaceRS` - 90 edges
6. `ServerTests` - 80 edges
7. `VentKraken` - 76 edges
8. `Toppler` - 72 edges
9. `Organist` - 71 edges
10. `Kind` - 70 edges

## Surprising Connections (you probably didn't know these)
- `FabricPlatform` --implements--> `Platform`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricPlatform.java → src/main/java/de/spacers/platform/Platform.java
- `FabricStores` --implements--> `Stores`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/Stores.java
- `Energy` --references--> `EnergyStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/EnergyStore.java
- `Tank` --references--> `FluidStore`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/FabricStores.java → src/main/java/de/spacers/platform/FluidStore.java
- `SpaceRSFluid` --references--> `FluidSpec`  [EXTRACTED]
  fabric/src/main/java/de/spacers/fabric/SpaceRSFluid.java → src/main/java/de/spacers/platform/FluidSpec.java

## Import Cycles
- None detected.

## Communities (283 total, 173 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Kind"
Cohesion: 0.02
Nodes (83): Kind, AIR, AIR_GENERATOR, ANVIL, BAND, BARREL, BARS, BEAM (+75 more)

### Community 4 - "Bolas"
Cohesion: 0.05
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
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "Kind"
Cohesion: 0.04
Nodes (56): Kind, ACCENT, AIR, AIR_GENERATOR, BARREL, BARS, BATTERY, BED_FOOT (+48 more)

### Community 17 - "net.minecraft.world.entity.Entity"
Cohesion: 0.08
Nodes (4): Ride, Entity, JumpDriveBlockEntity, Entity

### Community 19 - "Kind"
Cohesion: 0.04
Nodes (48): Kind, ACCENT, AIR, ARM, BAG, BAG_HEAD, BARREL, BATTERY (+40 more)

### Community 22 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.06
Nodes (3): StormLeviathan, UranusMob, ShipSync

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "org.junit.jupiter.api.Test"
Cohesion: 0.04
Nodes (14): LeapTest, ApproachTest, JumpTest, MoonSkyTest, NavTest, OrbitTest, RingMapTest, CallistoBaseLayoutTest (+6 more)

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.02
Nodes (26): OxygenGeneratorBlock, GeneratorBlock, OilSlickBlock, RigBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, LightningCollectorBlock (+18 more)

### Community 27 - "Reg"
Cohesion: 0.07
Nodes (8): FabricTests, Content.Spawns, MothTests, Reg, Registrar, Blocks, Components, Items

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "net.minecraft.world.entity.Entity"
Cohesion: 0.09
Nodes (5): LevelMixin, ServerLevelMixin, PartLevel, BodyPart, Multipart

### Community 32 - "com.mojang.serialization.MapCodec"
Cohesion: 0.07
Nodes (16): AcidGeyserFeature, CleopatraFeature, Rule, HoarfrostFeature, HollowSnailFeature, GanymedeRule, IoRule, KrakenAltarFeature (+8 more)

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.04
Nodes (20): SpaceRSClient.Particles, DustParticles, Cloud, Grain, Shred, Spoke, Swirl, LavaParticles (+12 more)

### Community 35 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (4): SystemRenderer, Body, Approach, RingMap

### Community 37 - "net.minecraft.world.level.Level"
Cohesion: 0.03
Nodes (3): AshClump, LookControl, LookControl

### Community 38 - ".smooth"
Cohesion: 0.08
Nodes (6): MarsCaves, Sampler, MarsTerrain, Volcano, Spot, MarsTerrainTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "Floater"
Cohesion: 0.04
Nodes (11): JupiterMob, AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, GasLeech, Hull (+3 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 45 - "CatcherLayout"
Cohesion: 0.13
Nodes (4): CatcherLayout, Cell, Change, Cup

### Community 48 - ".registerGoals"
Cohesion: 0.04
Nodes (12): Guardian, Mite, Shade, Wraith, DrinkGoal, NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, LookAtPlayerGoal (+4 more)

### Community 49 - "NeoStores"
Cohesion: 0.06
Nodes (7): Cable, Energy, Ports, NeoStores, Cable, Energy, Ports

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "EntityMixin.java"
Cohesion: 0.17
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 54 - "Hooks.java"
Cohesion: 0.07
Nodes (17): Air, Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+9 more)

### Community 55 - "SpaceRSJei"
Cohesion: 0.14
Nodes (5): SpaceRSJei, Flow, Machine, AbstractRecipeCategory<>, Step

### Community 56 - "Plan"
Cohesion: 0.08
Nodes (6): Plan, JupiterProbeLayout, LightningStationLayout, ObservatoryLayout, TankerWreckLayout, JupiterBuildsTest

### Community 58 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.06
Nodes (18): OilField, CallistoBase, CloudStation, FreighterWreck, IceMine, IceStation, Kind, CASSINI (+10 more)

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 61 - "FabricFluids.java"
Cohesion: 0.09
Nodes (10): FabricFluids, Heavy, Heavy, Heavy, ItemEntityMixin, move(), NeoFluids, Methane (+2 more)

### Community 62 - "net.minecraft.world.entity.player.Player"
Cohesion: 0.03
Nodes (27): OxygenCandleItem, Stores, Holder, PortBlock, FusionReactorBlock, RefineryBurnerBlock, CatcherConsoleBlock, CleopatraAltarBlock (+19 more)

### Community 63 - ".all"
Cohesion: 0.06
Nodes (7): GasScoop, JupiterHazards, Reentry, RingHazards, Rivets, Seat, UranusHazards

### Community 64 - "SkeletonLayout"
Cohesion: 0.12
Nodes (3): SkeletonLayout, Cell, SkeletonLayoutTest

### Community 65 - "WinchCage"
Cohesion: 0.09
Nodes (3): WinchCageRenderer, DivingBell, WinchCage

### Community 67 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.10
Nodes (7): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, MultiPlayerGameModeMixin, ParticleMixin, ServerLevelMixin

### Community 70 - "Ship"
Cohesion: 0.08
Nodes (5): Jump, Ship, ShipCommands, ShipyardData, Control

### Community 72 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (3): Piece, JupiterBuild, Piece

### Community 73 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.02
Nodes (11): CallistoMob, CraterLeaper, MirrorBeetle, Wisp, Floater, Sinkling, Drifter, Newt (+3 more)

### Community 75 - "Moth"
Cohesion: 0.10
Nodes (3): Hopper, Leaper, Roller

### Community 76 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.12
Nodes (3): HarbourLightFx, RingSky, LiquidCapture

### Community 77 - "UranusDensity"
Cohesion: 0.12
Nodes (8): UranusDensity, Last, Rule, Sampler, URANUS_BLOCK, URANUS_HEIGHT, URANUS_REGION, URANUS_SOLID

### Community 78 - "TankScreen.java"
Cohesion: 0.13
Nodes (4): SuitPanel, TankScreen, Tab, AbstractContainerScreenAccessor

### Community 80 - ".toWorld"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 81 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.07
Nodes (5): Spawns, MarsMob, Weaver, Strider, PhobosMob

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "Eater"
Cohesion: 0.09
Nodes (3): Eater, FeedGoal, FrostEater

### Community 84 - "ShipyardData.java"
Cohesion: 0.13
Nodes (3): EngineSound, HarbourLight, Payload

### Community 85 - "SpaceRSFabric.java"
Cohesion: 0.06
Nodes (6): SpaceRSFabric, Hooks.Payloads, Hooks, Breath, Payloads, Titan

### Community 86 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.03
Nodes (46): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+38 more)

### Community 89 - "SaturnAir"
Cohesion: 0.11
Nodes (3): SATURN, SaturnAir, SaturnAirTest

### Community 90 - "net.minecraft.world.level.material.Fluid"
Cohesion: 0.06
Nodes (5): FabricStores, Move, FluidStore, ElectrolyzerBlockEntity, FuelTankBlockEntity

### Community 91 - "JupiterAir"
Cohesion: 0.07
Nodes (10): JupiterSkyFx, JUPITER, JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE (+2 more)

### Community 92 - "move"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - ".get"
Cohesion: 0.07
Nodes (6): ServerTests, Test, Parts, RuleEvaluator, RuleEvaluator, RuleEvaluator

### Community 94 - "RefineryBlockEntity"
Cohesion: 0.06
Nodes (5): RefineryItems, JetpackTank, Tank, RefineryItems, RefineryBlockEntity

### Community 98 - "Piece"
Cohesion: 0.12
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 99 - "CableBlock.java"
Cohesion: 0.10
Nodes (3): SpaceRSFluid, Flowing, Source

### Community 101 - "Shipyard.java"
Cohesion: 0.12
Nodes (3): BlockItemMixin, ItemMixin, Shipyard

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 106 - "VenusVolcanoes"
Cohesion: 0.16
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 108 - "GanymedeTerrain"
Cohesion: 0.13
Nodes (13): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+5 more)

### Community 111 - "RingTerrain"
Cohesion: 0.13
Nodes (4): RingTerrain, Body, Moon, Rock

### Community 113 - "ShipPhysics"
Cohesion: 0.08
Nodes (8): Autopilot, RigidBody, ShipPhysics, Body, Contact, Engine, Hull, RigidBodyTest

### Community 117 - "IoTerrain"
Cohesion: 0.08
Nodes (17): IoMob, IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST (+9 more)

### Community 120 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.12
Nodes (6): ProjectileUtilMixin, AbstractArrowMixin, ClientPacketListenerMixin, LivingEntityMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 121 - "CelestialBody"
Cohesion: 0.10
Nodes (4): EnvironmentAttributeSystemMixin, CelestialBody, Look, Space

### Community 125 - ".fbm"
Cohesion: 0.10
Nodes (11): TitanMob, TitanTerrain, Column, Ground, FLOW, PEBBLES, ROCK, SAND (+3 more)

### Community 129 - "Act"
Cohesion: 0.14
Nodes (12): Act, CHARGE, CRATER, DROP, FALLEN, LEAP, REST, RISE (+4 more)

### Community 134 - "KnobLurker"
Cohesion: 0.11
Nodes (3): KnobLurker, Folded, GoHome

### Community 138 - ".at"
Cohesion: 0.12
Nodes (13): UranusTerrain, Column, Kind, AIR, BAND, BLACK_ICE, CRYSTAL, GRIT (+5 more)

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (7): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, LevelMixin, PlayerChunkSenderMixin, PlayerMixin, ServerPlayerGameModeMixin

### Community 143 - "VenusMob"
Cohesion: 0.07
Nodes (4): VenusMob, Brood, Ray, Slinger

### Community 145 - "MachinePayload"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 146 - "Fog"
Cohesion: 0.20
Nodes (3): Fog, VenusSkyFx, FogRendererMixin

### Community 147 - "SpaceRSClient"
Cohesion: 0.08
Nodes (10): SpaceRSClient.Receivers, GantryHologram, Holo, SpaceRSClient, Extraction, Fluids, Menus, Particles (+2 more)

### Community 149 - ".postProcess"
Cohesion: 0.12
Nodes (3): SulfurMine, Piece, Piece

### Community 150 - "RingDensity"
Cohesion: 0.15
Nodes (6): RingDensity, DRIFT_ICE_BLOCK, DRIFT_ICE_SOLID, RINGS_BLOCK, RINGS_SOLID, Sampler

### Community 153 - "CableBlock.java"
Cohesion: 0.18
Nodes (3): CableBlock, Face, Taker

### Community 155 - "net.minecraft.nbt.CompoundTag"
Cohesion: 0.06
Nodes (4): Piece, Piece, ListeningPost, Piece

### Community 156 - "ShieldFx"
Cohesion: 0.25
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 157 - "DungeonMob"
Cohesion: 0.11
Nodes (3): DungeonMob, Crawler, Spitter

### Community 161 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 162 - "SpaceRSClient"
Cohesion: 0.10
Nodes (5): ElectrolyzerRenderer, GeoEntityRenderer<T, EntityRenderState>, Renderers, GeoBlockRenderer<T, BlockEntityRenderState>, LivelyRenderer<T>

### Community 164 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 169 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (8): PlayerMixin, ServerPlayerMixin, BaseFireBlockMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, SoundEngineMixin, WorldBorderMixin, BodyPart

### Community 175 - "ShipPhysics.java"
Cohesion: 0.11
Nodes (5): GasGiant, Neptune, NeptuneAir, Uranus, UranusAir

### Community 177 - "OrganistArm"
Cohesion: 0.27
Nodes (3): OrganistArm, Pose, OrganistArmTest

### Community 179 - "Layer"
Cohesion: 0.29
Nodes (7): Layer, CORE, DIAMONDS, HAZE, METHANE, SULFIDE, WATER

### Community 180 - "Tank"
Cohesion: 0.09
Nodes (5): Tank, JetpackTank, Droplets, Held, DropletsTest

### Community 192 - "SuitSlot"
Cohesion: 0.11
Nodes (5): GeoRenderProvider, DefaultedGeoModel<>, SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 204 - "Content"
Cohesion: 0.02
Nodes (19): Content, OxygenTankItem, SpaceSuitItem, TankMenu, Slot, CrudeOilBlock, BlueprintItem, ElectrolyzerMenu (+11 more)

### Community 227 - ".SpaceRSNeoForge"
Cohesion: 0.19
Nodes (3): StoreTests, Platform, Holder

### Community 229 - "net.minecraft.resources.Identifier"
Cohesion: 0.09
Nodes (5): SpaceRSClient.HudLayers, ShipHud, HudLayers, Heat, JumpCost

### Community 232 - "Picture"
Cohesion: 0.50
Nodes (4): Picture, BENT, FLOWER, NET

### Community 243 - "net.minecraft.client.renderer.entity.state.EntityRenderState"
Cohesion: 0.07
Nodes (8): BolasRenderer, IslandRenderer, KrakenRenderer, LivelyRenderer, NeedleRenderer, OrganistRenderer, SlingerRenderer, TrainRenderer

### Community 249 - "EnergyStore"
Cohesion: 0.04
Nodes (8): OxygenGeneratorBlockEntity, GeneratorBlockEntity, RigBlockEntity, EnergyStore, Ports, BatteryBlockEntity, Multiblock, HeatShieldBlockEntity

### Community 250 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 258 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 276 - "Act"
Cohesion: 0.29
Nodes (7): Act, LIE, LIFT, LOST, OFF, REST, STRIKE

### Community 280 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **718 isolated node(s):** `CALLISTO_HEIGHT`, `CALLISTO_REGION`, `REST`, `LIFT`, `STRIKE` (+713 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 1656 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **173 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `list`, `Colossus`, `Bolas`, `SpaceRSFabricClient.java`, `Core`, `.attributes`, `net.minecraft.world.entity.Entity`, `MirrorImage`, `RiftSpanner`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.level.block.state.BlockState`, `Reg`, `GantryBlockEntity`, `Organist`, `com.mojang.serialization.MapCodec`, `net.minecraft.client.multiplayer.ClientLevel`, `LanternJelly`, `net.minecraft.world.level.Level`, `CleopatraGuardian`, `Floater`, `FabricPlatform.java`, `VentKraken`, `MagicIsland`, `NeedleWalker`, `.registerGoals`, `Hooks.java`, `SpaceRSJei`, `net.minecraft.resources.ResourceKey`, `FabricFluids.java`, `net.minecraft.world.entity.player.Player`, `WinchCage`, `Rivetling`, `LightKite`, `net.minecraft.sounds.SoundEvent`, `JupiterBuild.java`, `Moth`, `TankScreen.java`, `net.minecraft.world.entity.EntitySpawnReason`, `Eater`, `ShipyardData.java`, `SpaceRSFabric.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `SpaceRSNeoForge.java`, `net.minecraft.world.level.material.Fluid`, `.get`, `RefineryBlockEntity`, `DuneSkiff`, `Samara`, `TippingSlab`, `GeothermalBlockEntity`, `Lurker`, `.of`, `CanyonPiper`, `NeoPlatform.java`, `Toppler`, `PlumeColony`, `net.minecraft.world.phys.AABB`, `EmberStar`, `KnobLurker`, `DriftRockRenderer.java`, `EchoHunter`, `Worm`, `VenusMob`, `FrostTick`, `CableBlock.java`, `DungeonMob`, `VentCrab`, `DriftRock`, `RiftEel`, `FluidSpec`, `ShipPhysics.java`, `SparkTrain`, `Tank`, `CinderHoop`, `Burrower`, `FoldCrane`, `FilingSwarm`, `Hand`, `Runner`, `.amount`, `net.minecraft.world.phys.Vec3`, `EnergyStore`?**
  _High betweenness centrality (0.153) - this node is a cross-community bridge._
- **Are the 7 inferred relationships involving `Content` (e.g. with `.flowing()` and `.source()`) actually correct?**
  _`Content` has 7 INFERRED edges - model-reasoned connections that need verification._
- **What connects `CALLISTO_HEIGHT`, `CALLISTO_REGION`, `REST` to the rest of the system?**
  _718 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `list`, `Kind`, `CatcherLayout`, `Plan`, `net.minecraft.resources.ResourceKey`, `SkeletonLayout`, `net.minecraft.resources.ResourceKey`, `RefineryLayout`, `DiverLayout`, `UranusBuildsTest`, `net.minecraft.nbt.CompoundTag`, `.block`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `list` be split into smaller, more focused modules?**
  _Cohesion score 0.1393939393939394 - nodes in this community are weakly interconnected._
- **Why does `VentKraken` connect `VentKraken` to `net.minecraft.world.entity.Entity`, `net.minecraft.world.entity.Entity`, `Part`, `Hooks.java`, `net.minecraft.world.entity.player.Player`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.phys.AABB`, `Arm`, `Content`, `net.minecraft.client.renderer.entity.state.EntityRenderState`, `net.minecraft.network.protocol.game.ClientboundAddEntityPacket`, `Act`, `.isMultipartEntity`, `Kind`, `.registerControllers`?**
  _High betweenness centrality (0.023) - this node is a cross-community bridge._