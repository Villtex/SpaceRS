# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 286 files · ~246,601 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 5413 nodes · 17619 edges · 187 communities (79 shown, 108 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 662 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `da340929`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.util.RandomSource
- Colossus
- Override
- JumpDriveBlockEntity
- Kind
- JupiterArt
- .at
- Kind
- DungeonMob
- Writer
- PhobosDensity
- Core
- JupiterMob.java
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- SystemRenderer.java
- net.minecraft.server.level.ServerLevel
- Kind
- Override
- Art
- Piece
- Content
- GantryBlockEntity
- Kind
- Pose
- Kind
- CraterLeaper
- Kind
- ShieldFx
- org.junit.jupiter.api.Test
- .fbm
- ElectrolyzerMenu.java
- .smooth
- CleopatraGuardian
- net.minecraft.core.particles.SimpleParticleType
- Art
- Override
- LivelyRenderer.java
- VentKraken
- ClientShips.java
- Eater
- net.minecraft.world.entity.LivingEntity
- net.minecraft.core.BlockPos
- MercuryTerrain
- VenusTerrain
- CableBlock.java
- ShipHud.java
- net.minecraft.world.phys.Vec3
- SpaceRSClient.java
- SpaceRSJei.java
- Plan
- VenusDensity
- EmberStar
- GeothermalBlockEntity
- .at
- net.minecraft.world.entity.EntityType
- .SpaceRS
- JupiterBuildsTest
- net.minecraft.world.entity.Entity
- net.minecraft.world.damagesource.DamageSource
- GanymedeTerrain
- net.minecraft.client.gui.GuiGraphicsExtractor
- RigidBody
- .register
- .bump
- org.spongepowered.asm.mixin.Mixin
- Burrower
- SphereMap
- PlumeColony
- com.mojang.blaze3d.vertex.VertexConsumer
- KnobLurker
- TankScreen.java
- EuropaStationLayout
- LanternJelly
- ShipRenderer.java
- SpaceRS.java
- ModernGui
- Arm
- EuropaDensity
- CinderHoop
- CloudStationLayout
- IceStationLayout
- AshClump
- JupiterAir
- DustStormFx
- Ship
- ShipPhysics.java
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- Override
- MarsDensity
- Piece
- net.minecraft.world.level.levelgen.densityfunction.DensitySampler
- PhobosTerrain
- GantryScreen
- Snail
- net.minecraft.sounds.SoundEvent
- RefineryLayout
- Roller
- CraterDensity
- Slinger
- Piece
- ShipSync.java
- net.minecraft.world.phys.AABB
- Shipyard.java
- EchoHunter
- SpaceSuitItem.java
- Temperature
- JupiterSkyFx
- net.minecraft.world.phys.shapes.VoxelShape
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- SulfurMineLayoutTest
- Strider
- Seat
- org.joml.Vector3d
- ApproachTest
- Hopper
- net.minecraft.world.level.material.Fluid
- Ship.java
- .hash
- FuelTankBlockEntity
- ServerGamePacketListenerAccessor.java
- Kind
- JupiterMob
- .height
- .postProcess
- net.neoforged.neoforge.network.handling.IPayloadContext
- EuropaDensity.java
- Nav
- org.spongepowered.asm.mixin.injection.Inject
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- EngineSound.java
- EuropaMob
- .azimuth
- JovianDensity
- LightGoal
- .height
- Act
- Ball
- RiftEel
- CallistoDensity
- .jump
- Open
- Kind
- RefineryBlockEntity
- SeismicBlockEntity
- Swimmer
- IoObservatoryLayoutTest
- net.minecraft.network.chat.Component
- .postProcess
- SulfurMineLayout
- OxygenTankItem
- LowGravity.java
- PumpjackBlockEntity
- Part
- .height
- ShipyardData
- net.minecraft.world.level.levelgen.densityfunction.SamplerContext
- IoTerrainTest
- Part
- .registerGoals
- .axis
- SeismographBlock
- ShipsPayload
- .tick
- LavaTubeLayoutTest

## God Nodes (most connected - your core abstractions)
1. `Content` - 251 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `VentKraken` - 75 edges
5. `Kind` - 73 edges
6. `Kind` - 68 edges
7. `Kind` - 64 edges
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

## Communities (187 total, 108 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (23): OilField, Piece, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, EuropaStation, Piece (+15 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray (+3 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.13
Nodes (15): EuropaTerrain, Bed, ROCK, SILT, VENT, Column, Ice, CLEAR (+7 more)

### Community 11 - "Kind"
Cohesion: 0.04
Nodes (50): IoObservatoryLayout, Kind, ACCENT, AIR, AIR_GENERATOR, ANVIL, BARS, BED_FOOT (+42 more)

### Community 12 - "DungeonMob"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.08
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "PhobosDensity"
Cohesion: 0.18
Nodes (6): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler

### Community 18 - "VenusVolcanoes"
Cohesion: 0.16
Nodes (4): IoVolcanoes, Lump, Vent, VenusVolcanoes

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (5): Air, OxygenCandleItem, SuitSlot, Container, TankSlots

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "Kind"
Cohesion: 0.13
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "CraterLeaper"
Cohesion: 0.05
Nodes (6): CallistoMob, CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.18
Nodes (5): ShieldFx, Draw, Shade, Surface, HeatShieldPayload

### Community 35 - "org.junit.jupiter.api.Test"
Cohesion: 0.09
Nodes (3): FreighterWreckLayoutTest, IceStationLayoutTest, MarsCavesTest

### Community 36 - ".fbm"
Cohesion: 0.12
Nodes (15): IoTerrain, Column, Ground, BASALT, CLIFF, CRUST, FROST, HOT (+7 more)

### Community 37 - "ElectrolyzerMenu.java"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 38 - ".smooth"
Cohesion: 0.14
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "net.minecraft.core.particles.SimpleParticleType"
Cohesion: 0.08
Nodes (16): Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Gas, Plume (+8 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "LivelyRenderer.java"
Cohesion: 0.09
Nodes (5): KrakenRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, NeedleRenderer, SlingerRenderer

### Community 45 - "ClientShips.java"
Cohesion: 0.09
Nodes (4): ClientShips, ClientChunkCacheMixin, MinecraftMixin, MultiPlayerGameModeMixin

### Community 48 - "net.minecraft.core.BlockPos"
Cohesion: 0.03
Nodes (26): OxygenGeneratorBlock, GeneratorBlock, RigBlock, BatteryBlock, ElectrolyzerBlock, LightningCollectorBlock, PortBlock, SolarPanelBlock (+18 more)

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "CableBlock.java"
Cohesion: 0.13
Nodes (3): CableBlock, Face, Net

### Community 54 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, AssistPayload

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "VenusDensity"
Cohesion: 0.16
Nodes (4): VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 59 - "GeothermalBlockEntity"
Cohesion: 0.12
Nodes (3): ElectrolyzerRenderer, GeothermalRenderer, GeothermalBlockEntity

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 62 - ".SpaceRS"
Cohesion: 0.07
Nodes (4): MothTests, ServerTests, Test, RidePayload

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.06
Nodes (3): Floater, Sinkling, Entity

### Community 67 - "GanymedeTerrain"
Cohesion: 0.11
Nodes (14): GanymedeTerrain, Band, Block, Column, Ground, BRIGHT, CLIFF, DARK (+6 more)

### Community 72 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.15
Nodes (5): ContainerOpenersCounterMixin, EnvironmentAttributeSystemMixin, LevelExtractorMixin, SkyRendererMixin, SoundEngineMixin

### Community 74 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 77 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (7): Entry, GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "SpaceRS.java"
Cohesion: 0.06
Nodes (11): SurveyPayload, Bar, EnginePayload, GantryPreviewPayload, NavComputerBlockEntity, PilotPayload, SteerPayload, TransitionPayload (+3 more)

### Community 86 - "EuropaDensity"
Cohesion: 0.11
Nodes (6): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler

### Community 92 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.07
Nodes (5): JupiterHazards, Reentry, Ship, Ride, Move

### Community 95 - "ShipPhysics.java"
Cohesion: 0.03
Nodes (6): OxygenGeneratorBlockEntity, BatteryBlockEntity, Multiblock, HeatShieldBlockEntity, CraneConsoleBlock, StationMachineBlockEntity

### Community 100 - "MarsDensity"
Cohesion: 0.23
Nodes (6): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 102 - "net.minecraft.world.level.levelgen.densityfunction.DensitySampler"
Cohesion: 0.31
Nodes (4): MercuryDensity, MERCURY_HEIGHT, MERCURY_REGION, Sampler

### Community 106 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.04
Nodes (9): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, IceSwarmer (+1 more)

### Community 109 - "CraterDensity"
Cohesion: 0.29
Nodes (4): CraterDensity, INSTANCE, POLE, Sampler

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.12
Nodes (7): Autopilot, ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 114 - "Shipyard.java"
Cohesion: 0.11
Nodes (3): ChunkGeneratorMixin, NoiseBasedChunkGeneratorMixin, Shipyard

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.08
Nodes (5): Heat, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, GeoArmorRendererMixin

### Community 119 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.06
Nodes (9): OilSlickBlock, CasingBlock, CockpitBlock, Entity, GantryRailBlock, Emitter, NavComputerBlock, BustBlock (+1 more)

### Community 120 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.13
Nodes (4): ClientLevelMixin, InventoryMenuMixin, ParticleMixin, PlayerListMixin

### Community 124 - "org.joml.Vector3d"
Cohesion: 0.11
Nodes (5): SystemRenderer, Body, CelestialBody, Look, Space

### Community 128 - "Ship.java"
Cohesion: 0.15
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 132 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 133 - "JupiterMob"
Cohesion: 0.10
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.13
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, GantryStartPayload

### Community 137 - "EuropaDensity.java"
Cohesion: 0.15
Nodes (5): Rule, RuleEvaluator, GanymedeRule, RuleEvaluator, IoRule

### Community 139 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.09
Nodes (7): ChunkMapMixin, IrisMixin, ItemMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 145 - ".azimuth"
Cohesion: 0.33
Nodes (3): KrakenArm, Pose, KrakenArmTest

### Community 146 - "JovianDensity"
Cohesion: 0.17
Nodes (7): JovianDensity, GANYMEDE_GROUND, GANYMEDE_HEIGHT, GANYMEDE_REGION, IO_GROUND, IO_HEIGHT, IO_REGION

### Community 150 - "Act"
Cohesion: 0.22
Nodes (9): Act, GRAB, HOLD, LIE, LIFT, LURE, OFF, REST (+1 more)

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

### Community 153 - "CallistoDensity"
Cohesion: 0.14
Nodes (4): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler

### Community 154 - ".jump"
Cohesion: 0.15
Nodes (3): Jump, JumpCost, JumpTest

### Community 156 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 157 - "Kind"
Cohesion: 0.40
Nodes (5): Kind, CLAW, CLUB, LURE, SHOVEL

### Community 162 - "net.minecraft.network.chat.Component"
Cohesion: 0.07
Nodes (3): ElectrolyzerScreen, GeneratorBlockEntity, BlueprintItem

### Community 166 - "LowGravity.java"
Cohesion: 0.12
Nodes (4): Leap, LowGravity, LeapTest, LowGravityTest

### Community 171 - "ShipyardData"
Cohesion: 0.11
Nodes (3): GasScoop, ShipSync, ShipyardData

## Knowledge Gaps
- **439 isolated node(s):** `DARK`, `BRIGHT`, `FROST`, `SMOOTH`, `RIFT` (+434 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 997 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **108 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.util.RandomSource`, `Override`, `DungeonMob`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `SystemRenderer.java`, `net.minecraft.server.level.ServerLevel`, `Override`, `GantryBlockEntity`, `CraterLeaper`, `ElectrolyzerMenu.java`, `CleopatraGuardian`, `net.minecraft.core.particles.SimpleParticleType`, `Override`, `LivelyRenderer.java`, `VentKraken`, `Eater`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `SpaceRSClient.java`, `EmberStar`, `net.minecraft.world.entity.EntityType`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.world.damagesource.DamageSource`, `Burrower`, `PlumeColony`, `KnobLurker`, `LanternJelly`, `ShipRenderer.java`, `SpaceRS.java`, `CinderHoop`, `ShipPhysics.java`, `Override`, `Snail`, `net.minecraft.sounds.SoundEvent`, `Roller`, `Slinger`, `EchoHunter`, `net.minecraft.world.phys.shapes.VoxelShape`, `Strider`, `Hopper`, `net.minecraft.world.level.material.Fluid`, `JupiterMob`, `EuropaDensity.java`, `RiftEel`, `Open`, `net.minecraft.network.chat.Component`, `SeismographBlock`?**
  _High betweenness centrality (0.131) - this node is a cross-community bridge._
- **What connects `DARK`, `BRIGHT`, `FROST` to the rest of the system?**
  _439 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Kind`, `Piece`, `Kind`, `Plan`, `JupiterBuildsTest`, `RefineryLayout`, `.hash`?**
  _High betweenness centrality (0.034) - this node is a cross-community bridge._
- **Should `net.minecraft.util.RandomSource` be split into smaller, more focused modules?**
  _Cohesion score 0.033194219027745574 - nodes in this community are weakly interconnected._
- **Why does `VentKraken` connect `VentKraken` to `JupiterMob.java`, `Content`, `LivelyRenderer.java`, `net.minecraft.core.BlockPos`, `net.minecraft.world.damagesource.DamageSource`, `SpaceRS.java`, `Arm`, `Act`, `Kind`, `Part`, `Part`, `.toolWay`, `net.minecraft.network.protocol.game.ClientboundAddEntityPacket`, `.registerControllers`?**
  _High betweenness centrality (0.024) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.09435707678075855 - nodes in this community are weakly interconnected._