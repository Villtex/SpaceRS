# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 284 files · ~235,412 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5207 nodes · 16950 edges · 174 communities (79 shown, 95 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 648 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b273e8cc`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.util.RandomSource
- Colossus
- Override
- com.geckolib.animatable.instance.AnimatableInstanceCache
- Kind
- JupiterArt
- EuropaTerrain
- Kind
- DungeonMob
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- Core
- .register
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- CelestialBody.java
- SystemRenderer.java
- net.minecraft.server.level.ServerPlayer
- Kind
- Override
- Art
- IoObservatoryLayout
- Content
- GantryBlockEntity
- Kind
- Pose
- Kind
- MirrorBeetle
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- .fbm
- ElectrolyzerBlockEntity.java
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- Override
- GantryRenderer.java
- VentKraken
- ClientShips.java
- Burrower
- SuitPanel.java
- net.minecraft.world.level.block.state.BlockState
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.BlockPos
- org.joml.Vector3d
- Eater
- SpaceRSClient.java
- SpaceRSJei.java
- .block
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Override
- GeothermalBlockEntity
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- net.minecraft.world.level.levelgen.densityfunction.SamplerContext
- Plan
- ServerGamePacketListenerImplMixin.java
- VentCrab
- Snail
- net.minecraft.client.gui.GuiGraphicsExtractor
- ShipSync.java
- .register
- .bump
- .piece
- Leaper
- SphereMap
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- KnobLurker
- TankScreen.java
- EuropaStationLayout
- net.minecraft.world.level.storage.ValueInput
- ShipRenderer.java
- SpaceRS.java
- ModernGui
- Arm
- EuropaDensity
- EchoHunter
- CloudStationLayout
- IceStationLayout
- Shard.java
- JupiterAir
- DustStormFx
- Ship
- SulfurMineLayout
- .postProcess
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- net.minecraft.world.item.Item
- MarsDensity
- net.minecraft.core.Direction
- MercuryDensity
- PhobosTerrain
- net.minecraft.network.chat.Component
- ShipHud.java
- DeepEater
- RefineryLayout
- Roller
- net.minecraft.util.Interval
- AcidVentBlock
- .postProcess
- Shipyard.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- .of
- SpaceSuitItem.java
- Temperature
- ApproachTest
- net.minecraft.world.level.block.Block
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SulfurMineLayoutTest
- Seat
- LowGravity.java
- .targets
- Hopper
- net.minecraft.world.level.material.Fluid
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- FuelTankBlockEntity
- org.spongepowered.asm.mixin.Mixin
- AssistPayload
- Strider
- .SpaceRS
- net.minecraft.world.entity.EquipmentSlot
- net.neoforged.neoforge.network.handling.IPayloadContext
- Rule
- FeedGoal
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- net.neoforged.neoforge.registries.DeferredHolder
- EngineSound
- EuropaMob
- .azimuth
- JovianDensity
- LightGoal
- Swimmer
- Act
- Ball
- RiftEel
- CallistoDensity
- .velocity
- net.minecraft.resources.Identifier
- IrisMixin.java
- Kind
- RefineryBlockEntity
- PumpjackBlockEntity
- IoObservatoryLayoutTest
- ElectrolyzerScreen
- SeismicBlockEntity
- OxygenTankItem
- .jumpStrength
- EnginePayload
- ShipsPayload

## God Nodes (most connected - your core abstractions)
1. `Content` - 245 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 75 edges
5. `VentKraken` - 75 edges
6. `Kind` - 68 edges
7. `Kind` - 66 edges
8. `NavScreen` - 64 edges
9. `Kind` - 58 edges
10. `GantryBlockEntity` - 57 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CraterLeaper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java
- `Content` --references--> `FrostTick`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java

## Import Cycles
- None detected.

## Communities (174 total, 95 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (24): OilField, Piece, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece (+16 more)

### Community 2 - "Colossus"
Cohesion: 0.06
Nodes (12): Colossus, Ember, MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA (+4 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (15): NearestAttackableTargetGoal<>, Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<> (+7 more)

### Community 4 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.05
Nodes (5): Floater, Sinkling, Entity, JumpDriveBlockEntity, Entity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - "EuropaTerrain"
Cohesion: 0.13
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (49): Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT, BED_HEAD (+41 more)

### Community 12 - "DungeonMob"
Cohesion: 0.05
Nodes (7): CraterLeaper, DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "Writer"
Cohesion: 0.09
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.17
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 16 - ".register"
Cohesion: 0.04
Nodes (5): JupiterMob, AuroraWraith, GasLeech, DrinkGoal, IceSwarmer

### Community 18 - "VenusVolcanoes"
Cohesion: 0.11
Nodes (4): SeismographBlock, Quake, Vent, VenusVolcanoes

### Community 21 - "SystemRenderer.java"
Cohesion: 0.08
Nodes (3): DustParticles, GantryHologram, Holo

### Community 22 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.06
Nodes (3): StormLeviathan, GasScoop, ShipSync

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 27 - "Content"
Cohesion: 0.03
Nodes (4): Content, CrudeOilBlock, LightningCollectorBlock, CoreSummonerBlock

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "MirrorBeetle"
Cohesion: 0.11
Nodes (3): MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.16
Nodes (5): ShieldFx, Draw, Shade, Surface, HeatShieldPayload

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.05
Nodes (8): Thrust, LeapTest, NavTest, ThrustTest, FreighterWreckLayoutTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 36 - ".fbm"
Cohesion: 0.10
Nodes (16): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+8 more)

### Community 37 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.03
Nodes (7): OxygenGeneratorBlockEntity, GeneratorBlockEntity, FluidStacksResourceHandler, ElectrolyzerMenu, Slot, HeatShieldBlockEntity, NavMenu

### Community 38 - ".smooth"
Cohesion: 0.10
Nodes (5): MarsCaves, MarsTerrain, Volcano, MarsCavesTest, MarsTerrainTest

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.08
Nodes (16): Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas, Plume (+8 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.06
Nodes (7): ElectrolyzerRenderer, GantryRenderer, Frame, KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 45 - "ClientShips.java"
Cohesion: 0.11
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 48 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.04
Nodes (11): GeneratorBlock, RigBlock, PortBlock, GantryBlock, RefineryBurnerBlock, CleopatraAltarBlock, DustWebBlock, KrakenAltarBlock (+3 more)

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (10): BatteryBlockEntity, CableBlock, Face, Net, Multiblock, NavComputerBlockEntity, CraneConsoleBlock, SealBlock (+2 more)

### Community 52 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (6): SystemRenderer, Body, EnvironmentAttributeSystemMixin, SkyRendererMixin, CelestialBody, Look

### Community 54 - "SpaceRSClient.java"
Cohesion: 0.07
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.13
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.18
Nodes (3): VenusDensity, VENUS_HEIGHT, VENUS_REGION

### Community 60 - ".at"
Cohesion: 0.11
Nodes (8): CallistoTerrain, Crater, Point, GanymedeTerrain, Point, Ray, CallistoTerrainTest, GanymedeTerrainTest

### Community 63 - "net.minecraft.world.level.levelgen.densityfunction.SamplerContext"
Cohesion: 0.26
Nodes (3): Sampler, Sampler, Sampler

### Community 64 - "Plan"
Cohesion: 0.16
Nodes (3): Plan, LightningStationLayout, JupiterBuildsTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.12
Nodes (5): AbstractArrowMixin, ClientPacketListenerMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 74 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 77 - "KnobLurker"
Cohesion: 0.07
Nodes (5): CallistoMob, FrostTick, KnobLurker, Folded, GoHome

### Community 82 - "ShipRenderer.java"
Cohesion: 0.11
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.05
Nodes (10): TankMenu, Open, SurveyPayload, Bar, TransitionPayload, SpaceRS, Europa, IoVolcanoes (+2 more)

### Community 86 - "EuropaDensity"
Cohesion: 0.15
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 91 - "JupiterAir"
Cohesion: 0.09
Nodes (4): JupiterSkyFx, VenusSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.07
Nodes (5): Jump, JupiterHazards, Reentry, Ship, ShipyardData

### Community 100 - "MarsDensity"
Cohesion: 0.23
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 102 - "MercuryDensity"
Cohesion: 0.22
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 103 - "PhobosTerrain"
Cohesion: 0.13
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 104 - "net.minecraft.network.chat.Component"
Cohesion: 0.10
Nodes (3): GantryScreen, Cube, GantryPreviewPayload

### Community 105 - "ShipHud.java"
Cohesion: 0.10
Nodes (3): ShipHud, Heat, JumpCost

### Community 106 - "DeepEater"
Cohesion: 0.05
Nodes (7): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel

### Community 109 - "net.minecraft.util.Interval"
Cohesion: 0.24
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.09
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 114 - "NoiseBasedChunkGeneratorMixin.java"
Cohesion: 0.19
Nodes (3): ChunkGeneratorMixin, ChunkMapMixin, NoiseBasedChunkGeneratorMixin

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 118 - "ApproachTest"
Cohesion: 0.16
Nodes (3): Approach, ApproachTest, JumpTest

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.03
Nodes (19): OxygenGeneratorBlock, OilSlickBlock, BatteryBlock, CasingBlock, ElectrolyzerBlock, SolarPanelBlock, BlockEntity, CockpitBlock (+11 more)

### Community 120 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.12
Nodes (4): InventoryMenuMixin, LevelExtractorMixin, PlayerListMixin, ServerLevelMixin

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.11
Nodes (4): AbstractInterpolationHandlerMixin, RidingInterpolation, Ride, Move

### Community 131 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.13
Nodes (5): ContainerOpenersCounterMixin, ServerGamePacketListenerAccessor, SoundEngineMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.13
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, GantryStartPayload

### Community 137 - "Rule"
Cohesion: 0.22
Nodes (3): Rule, RuleEvaluator, IoRule

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (5): EntityMixin, ItemMixin, MultiPlayerGameModeMixin, PlayerMixin, ServerPlayerGameModeMixin

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - "JovianDensity"
Cohesion: 0.17
Nodes (6): JovianDensity, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 153 - "CallistoDensity"
Cohesion: 0.18
Nodes (3): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION

### Community 157 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

## Knowledge Gaps
- **432 isolated node(s):** `CALLISTO_HEIGHT`, `CALLISTO_REGION`, `EUROPA_HEIGHT`, `EUROPA_REGION`, `EUROPA_SOLID` (+427 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 968 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **95 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.util.RandomSource`, `Override`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `DungeonMob`, `Core`, `.register`, `JupiterMob.java`, `VenusVolcanoes`, `TankSlots.java`, `SystemRenderer.java`, `net.minecraft.server.level.ServerPlayer`, `Override`, `GantryBlockEntity`, `MirrorBeetle`, `ElectrolyzerBlockEntity.java`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `Override`, `GantryRenderer.java`, `VentKraken`, `Burrower`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.BlockPos`, `Eater`, `SpaceRSClient.java`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Override`, `GeothermalBlockEntity`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.levelgen.densityfunction.SamplerContext`, `VentCrab`, `Snail`, `PlumeColony`, `KnobLurker`, `net.minecraft.world.level.storage.ValueInput`, `SpaceRS.java`, `EchoHunter`, `Shard.java`, `net.minecraft.world.item.Item`, `DeepEater`, `Roller`, `AcidVentBlock`, `net.minecraft.world.level.block.Block`, `.targets`, `Hopper`, `net.minecraft.world.level.material.Fluid`, `Strider`, `net.neoforged.neoforge.registries.DeferredHolder`, `RiftEel`, `ElectrolyzerScreen`?**
  _High betweenness centrality (0.143) - this node is a cross-community bridge._
- **What connects `CALLISTO_HEIGHT`, `CALLISTO_REGION`, `EUROPA_HEIGHT` to the rest of the system?**
  _432 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.util.RandomSource`, `IoObservatoryLayout`, `org.junit.jupiter.api.Test`, `IoObservatoryLayoutTest`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `net.minecraft.util.RandomSource` be split into smaller, more focused modules?**
  _Cohesion score 0.030556472616558455 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.util.RandomSource`, `org.junit.jupiter.api.Test`, `EuropaStationLayout`, `EuropaStationLayoutTest`?**
  _High betweenness centrality (0.036) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.06057692307692308 - nodes in this community are weakly interconnected._