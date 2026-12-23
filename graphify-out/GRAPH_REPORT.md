# Graph Report - SpaceRS  (2026-12-23)

## Corpus Check
- 267 files · ~210,662 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4737 nodes · 15420 edges · 154 communities (68 shown, 86 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 592 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `44e969a0`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- net.minecraft.util.RandomSource
- Colossus
- Override
- DeepEater
- Kind
- JupiterArt
- .at
- .SpaceRSClient
- net.minecraft.sounds.SoundEvent
- Writer
- identifier
- Core
- VenusVolcanoes
- TankSlots.java
- NearTubeFilter.java
- net.minecraft.server.level.ServerLevel
- Kind
- Override
- Art
- Content
- GantryBlockEntity
- Kind
- .toWorld
- Plan
- PhobosDensity
- Kind
- ShieldFx
- net.minecraft.network.chat.Component
- GeneratorBlockEntity.java
- .smooth
- CleopatraGuardian
- net.minecraft.client.multiplayer.ClientLevel
- Art
- Override
- GantryRenderer.java
- AshClump.java
- ClientShips.java
- Kind
- KnobLurker
- MercuryTerrain
- .fbm
- net.minecraft.core.BlockPos
- SphereMap
- Override
- .tick
- SpaceRSJei.java
- .block
- CallistoDensity
- org.spongepowered.asm.mixin.Mixin
- .postProcess
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- FuelTankBlockEntity
- .block
- ServerGamePacketListenerImplMixin.java
- org.spongepowered.asm.mixin.injection.Inject
- MarsDensity
- net.minecraft.client.gui.GuiGraphicsExtractor
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .register
- .bump
- ShipyardData
- ShipPhysics.java
- SphereMap
- ApproachTest
- CraterLeaper
- TankScreen.java
- EuropaStationLayout
- identifier
- ShipRenderer.java
- net.minecraft.network.codec.StreamCodec
- ModernGui
- Eater
- ShipSync.java
- net.minecraft.world.damagesource.DamageSource
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- DustStormFx
- Ship
- SulfurMineLayout
- Slinger
- ElectrolyzerBlockEntity
- CallistoBaseLayout
- RigBlockEntity
- Burrower
- StationConsoleBlock
- Piece
- RefineryBlockEntity.java
- .height
- GantryScreen
- ApproachTest
- JupiterMob
- RefineryLayout
- Roller
- net.minecraft.world.phys.shapes.VoxelShape
- .findGenerationPoint
- Shipyard.java
- net.minecraft.world.phys.AABB
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.world.level.Level
- SpaceSuitItem.java
- Hopper
- FrostEater
- net.minecraft.world.level.block.Block
- SulfurMineLayoutTest
- Nav
- Seat
- LowGravity
- NavMenu.java
- Hopper
- IrisMixin.java
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- EntityMixin.java
- ShipSync.java
- PumpjackBlockEntity
- Temperature
- .SpaceRS
- org.junit.jupiter.api.Test
- net.neoforged.neoforge.network.handling.IPayloadContext
- CoreSummonerBlock.java
- .axis
- .height
- EuropaStationLayoutTest
- CallistoBaseLayoutTest
- net.neoforged.neoforge.registries.DeferredHolder
- Layer
- LookAtPlayerGoal
- HeatShieldBlockEntity
- LurkGoal
- LightGoal
- Ball
- Europa

## God Nodes (most connected - your core abstractions)
1. `Content` - 222 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 75 edges
5. `Kind` - 68 edges
6. `NavScreen` - 64 edges
7. `Kind` - 58 edges
8. `GantryBlockEntity` - 57 edges
9. `StormLeviathan` - 57 edges
10. `CleopatraGuardian` - 55 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `OxygenGeneratorBlockEntity`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/OxygenGeneratorBlockEntity.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CraterLeaper`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CallistoMob.java

## Import Cycles
- None detected.

## Communities (154 total, 86 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "net.minecraft.util.RandomSource"
Cohesion: 0.03
Nodes (23): OilField, Piece, AcidGeyserFeature, CallistoBase, CleopatraFeature, CloudStation, Piece, EuropaStation (+15 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (10): Brood, Jelly, Lurker, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner, VentGoal (+2 more)

### Community 4 - "DeepEater"
Cohesion: 0.06
Nodes (7): DeepEater, WaterAvoidingRandomFlyingGoal, Flier, WaterAvoidingRandomFlyingGoal, Hull, Hunter, LightningEel

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 10 - ".at"
Cohesion: 0.08
Nodes (21): EuropaDensity, EUROPA_HEIGHT, EUROPA_REGION, EUROPA_SOLID, EUROPA_SURFACE, Sampler, EuropaTerrain, Bed (+13 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (6): GantryHologram, Holo, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>, VenusSkyFx

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.05
Nodes (8): Guardian, Mite, Shade, Wisp, Wraith, IceSwarmer, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.10
Nodes (10): Rule, RuleEvaluator, JovianDensity, GANYMEDE_HEIGHT, GANYMEDE_REGION, Sampler, MercuryDensity, MERCURY_HEIGHT (+2 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.06
Nodes (6): Air, OxygenTankItem, SuitSlot, Container, TankSlots, GeoArmorRendererMixin

### Community 23 - "Kind"
Cohesion: 0.04
Nodes (52): Kind, ACCENT, AIR, BARREL, BARS, BARS_WET, BATTERY, BED_FOOT (+44 more)

### Community 24 - "Override"
Cohesion: 0.08
Nodes (4): Crawler, Drifter, Newt, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - ".toWorld"
Cohesion: 0.11
Nodes (4): Pose, Ride, Move, PoseTest

### Community 31 - "Plan"
Cohesion: 0.14
Nodes (7): Plan, Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK

### Community 32 - "PhobosDensity"
Cohesion: 0.12
Nodes (8): PhobosDensity, DEIMOS_HEIGHT, DEIMOS_REGION, PHOBOS_HEIGHT, PHOBOS_REGION, Sampler, PhobosTerrain, PhobosTerrainTest

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.12
Nodes (5): ShieldFx, Draw, Shade, Surface, LiquidCapture

### Community 38 - ".smooth"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.11
Nodes (19): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+11 more)

### Community 43 - "GantryRenderer.java"
Cohesion: 0.05
Nodes (5): ElectrolyzerRenderer, GantryRenderer, LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 44 - "AshClump.java"
Cohesion: 0.12
Nodes (3): AshClump, Ember, Shard

### Community 45 - "ClientShips.java"
Cohesion: 0.12
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

### Community 46 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 48 - "KnobLurker"
Cohesion: 0.12
Nodes (3): KnobLurker, Folded, GoHome

### Community 50 - ".fbm"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.BlockPos"
Cohesion: 0.04
Nodes (9): BatteryBlockEntity, CableBlock, Face, Net, LightningCollectorBlock, Multiblock, DustWebBlock, MagmaAltarBlock (+1 more)

### Community 52 - "SphereMap"
Cohesion: 0.09
Nodes (7): SystemRenderer, Body, EnvironmentAttributeSystemMixin, Autopilot, CelestialBody, Look, Space

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "CallistoDensity"
Cohesion: 0.11
Nodes (8): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, VenusDensity, Sampler, VENUS_HEIGHT, VENUS_REGION

### Community 58 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (6): ChunkGeneratorMixin, InventoryMenuMixin, LevelExtractorMixin, MultiPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin

### Community 60 - ".at"
Cohesion: 0.19
Nodes (6): CallistoTerrain, Crater, Point, GanymedeTerrain, Point, Ray

### Community 61 - "net.minecraft.world.entity.EntityType"
Cohesion: 0.08
Nodes (5): DungeonMob, MarsMob, Weaver, PhobosMob, VenusMob

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (5): ItemMixin, PlayerMixin, ServerLevelMixin, ServerPlayerGameModeMixin, WorldBorderMixin

### Community 67 - "MarsDensity"
Cohesion: 0.10
Nodes (7): MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION, Sampler, MarsTerrainTest

### Community 72 - "ShipyardData"
Cohesion: 0.14
Nodes (3): GasScoop, Jump, ShipSync

### Community 73 - "ShipPhysics.java"
Cohesion: 0.10
Nodes (3): EngineBlock, AcidVentBlock, Jupiter

### Community 74 - "SphereMap"
Cohesion: 0.14
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 76 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 77 - "CraterLeaper"
Cohesion: 0.05
Nodes (6): CallistoMob, CraterLeaper, FrostTick, MirrorBeetle, Aim, Flee

### Community 78 - "TankScreen.java"
Cohesion: 0.09
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 82 - "ShipRenderer.java"
Cohesion: 0.09
Nodes (5): Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.06
Nodes (14): SurveyPayload, MachinePayload, Bar, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload (+6 more)

### Community 87 - "net.minecraft.world.damagesource.DamageSource"
Cohesion: 0.05
Nodes (3): AuroraWraith, Floater, Sinkling

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (3): JupiterSkyFx, JupiterAir, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.14
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "Ship"
Cohesion: 0.09
Nodes (3): Ship, Shipyard, ShipyardData

### Community 101 - "Piece"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 103 - ".height"
Cohesion: 0.14
Nodes (6): CraterDensity, INSTANCE, POLE, Sampler, Craters, CratersTest

### Community 106 - "JupiterMob"
Cohesion: 0.09
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 110 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.05
Nodes (9): OilSlickBlock, CasingBlock, CockpitBlock, Entity, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 112 - "Shipyard.java"
Cohesion: 0.11
Nodes (3): ContainerOpenersCounterMixin, PlayerChunkSenderMixin, PlayerListMixin

### Community 113 - "net.minecraft.world.phys.AABB"
Cohesion: 0.08
Nodes (8): RigidBody, ShipPhysics, Body, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 116 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (5): OxygenCandleItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem

### Community 119 - "net.minecraft.world.level.block.Block"
Cohesion: 0.04
Nodes (20): OxygenGeneratorBlock, GeneratorBlock, RigBlock, BatteryBlock, ElectrolyzerBlock, PortBlock, SolarPanelBlock, BlockEntity (+12 more)

### Community 125 - "NavMenu.java"
Cohesion: 0.08
Nodes (5): ElectrolyzerMenu, Slot, NavComputerBlockEntity, NavMenu, ContainerData

### Community 126 - "Hopper"
Cohesion: 0.14
Nodes (3): Leap, Hopper, Leaper

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.15
Nodes (3): Heat, AbstractInterpolationHandlerMixin, RidingInterpolation

### Community 134 - ".SpaceRS"
Cohesion: 0.09
Nodes (4): TankMenu, Open, Slot, Mars

### Community 135 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (7): LeapTest, CallistoTerrainTest, FreighterWreckLayoutTest, GanymedeTerrainTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest

### Community 136 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.13
Nodes (3): EngineSound, MachineScreen, SurveyScreen

### Community 143 - "Layer"
Cohesion: 0.25
Nodes (6): Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER

### Community 151 - "Ball"
Cohesion: 0.33
Nodes (6): Ball, CREW, DOME, LOCK, POD, WRECK

## Knowledge Gaps
- **359 isolated node(s):** `EUROPA_HEIGHT`, `EUROPA_REGION`, `EUROPA_SOLID`, `EUROPA_SURFACE`, `NONE` (+354 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 828 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **86 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `net.minecraft.util.RandomSource`, `Override`, `DeepEater`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `.register`, `JupiterMob.java`, `TankSlots.java`, `SystemRenderer.java`, `net.minecraft.server.level.ServerLevel`, `Override`, `GantryBlockEntity`, `net.minecraft.network.chat.Component`, `CleopatraGuardian`, `net.minecraft.client.multiplayer.ClientLevel`, `Override`, `GantryRenderer.java`, `AshClump.java`, `VenusVolcanoes.java`, `KnobLurker`, `net.minecraft.core.BlockPos`, `Override`, `net.minecraft.world.entity.EntityType`, `ShipPhysics.java`, `CraterLeaper`, `identifier`, `net.minecraft.network.codec.StreamCodec`, `Eater`, `ShipSync.java`, `net.minecraft.world.damagesource.DamageSource`, `Burrower`, `StationConsoleBlock`, `JupiterMob`, `Roller`, `net.minecraft.world.phys.shapes.VoxelShape`, `net.minecraft.world.level.Level`, `SpaceSuitItem.java`, `FrostEater`, `net.minecraft.world.level.block.Block`, `NavMenu.java`, `Hopper`, `.SpaceRS`, `CoreSummonerBlock.java`, `net.neoforged.neoforge.registries.DeferredHolder`?**
  _High betweenness centrality (0.129) - this node is a cross-community bridge._
- **What connects `EUROPA_HEIGHT`, `EUROPA_REGION`, `EUROPA_SOLID` to the rest of the system?**
  _359 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `net.minecraft.util.RandomSource`, `Plan`, `.block`, `.block`, `.hash`, `JupiterAir`, `RefineryLayout`, `TankerWreckLayout`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `net.minecraft.util.RandomSource` be split into smaller, more focused modules?**
  _Cohesion score 0.03187803187803188 - nodes in this community are weakly interconnected._
- **Why does `MirrorBeetle` connect `CraterLeaper` to `.register`, `JupiterMob.java`, `Content`, `net.minecraft.world.phys.Vec3`, `.day`?**
  _High betweenness centrality (0.031) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.11219512195121951 - nodes in this community are weakly interconnected._