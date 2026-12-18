# Graph Report - SpaceRS  (2026-12-18)

## Corpus Check
- 252 files · ~193,850 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 4400 nodes · 14406 edges · 154 communities (65 shown, 89 thin omitted)
- Extraction: 96% EXTRACTED · 4% INFERRED · 0% AMBIGUOUS · INFERRED: 532 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `3e16178a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- Mars.java
- Colossus
- Override
- ElectrolyzerBlockEntity.java
- Kind
- JupiterArt
- net.minecraft.world.level.storage.ValueInput
- .SpaceRSClient
- Override
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- Temperature
- VenusVolcanoes
- TankSlots.java
- net.minecraft.util.RandomSource
- SystemRenderer.java
- StormLeviathan
- ApproachTest
- Override
- Art
- ServerTests.java
- Content
- GantryBlockEntity
- Kind
- Pose
- Kind
- PhobosTerrain
- Kind
- ShieldFx
- Strider
- .postProcess
- RigBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- ShieldFx.java
- Art
- Override
- SpaceRSClient.java
- net.minecraft.world.entity.LivingEntity
- ClientShips.java
- Kind
- SpaceSuitItem.java
- net.minecraft.world.level.block.state.BlockState
- MercuryTerrain
- VenusTerrain
- net.minecraft.core.BlockPos
- SphereMap
- Eater
- org.joml.Vector3d
- SpaceRSJei.java
- .block
- MachinePayload
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .at
- net.minecraft.world.entity.EntityType
- ServerTests
- org.jspecify.annotations.Nullable
- .block
- net.minecraft.world.entity.Entity
- Shipyard.java
- ModernGui
- net.minecraft.resources.Identifier
- Ship
- .register
- net.minecraft.world.item.Item
- ShipyardData
- org.junit.jupiter.api.Test
- .of
- net.minecraft.server.level.ServerLevel
- CableBlock.java
- TankScreen.java
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- Burrower
- ShipRenderer.java
- net.minecraft.network.codec.StreamCodec
- JupiterSkyFx
- GeneratorBlockEntity.java
- .postProcess
- net.minecraft.sounds.SoundEvent
- CloudStationLayout
- IceStationLayout
- .hash
- JupiterAir
- DustStormFx
- SuitSlot
- .postProcess
- RigidBody
- CallistoBaseLayout
- Override
- IrisMixin.java
- .postProcess
- net.minecraft.core.Direction
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.network.chat.Component
- ShipHud.java
- JupiterMob
- RefineryLayout
- BatteryBlockEntity
- SulfurMineLayout
- net.minecraft.world.level.block.Block
- .bump
- ShipPhysics.java
- NoiseBasedChunkGeneratorMixin.java
- OxygenGeneratorBlockEntity
- SpaceRS.java
- .get
- Plan
- net.minecraft.world.level.Level
- SolarPanelBlock
- SulfurMineLayoutTest
- Nav
- Seat
- .SpaceRS
- NavMenu.java
- LowGravity
- Snail
- net.minecraft.world.phys.Vec3
- TankerWreckLayout
- Body
- ShipSync.java
- SeismicBlockEntity
- net.neoforged.neoforge.network.handling.IPayloadContext
- .piece
- .height
- SurveyScreen.java
- .axis
- ElectrolyzerScreen.java
- MagmaAltarBlock
- EngineSound.java
- CallistoBaseLayoutTest
- TankMenu
- SoundEngineMixin.java
- EnginePayload.java
- net.minecraft.world.level.material.Fluid
- .tick
- net.minecraft.world.level.block.LiquidBlock
- .registerGoals
- net.minecraft.resources.ResourceKey

## God Nodes (most connected - your core abstractions)
1. `Content` - 207 edges
2. `JupiterArt` - 86 edges
3. `Ship` - 77 edges
4. `Kind` - 72 edges
5. `NavScreen` - 64 edges
6. `Kind` - 58 edges
7. `GantryBlockEntity` - 57 edges
8. `StormLeviathan` - 57 edges
9. `CleopatraGuardian` - 55 edges
10. `Shipyard` - 50 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `CleopatraGuardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/CleopatraGuardian.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java

## Import Cycles
- None detected.

## Communities (154 total, 89 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 3 - "Override"
Cohesion: 0.03
Nodes (11): Brood, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal, Ray, Runner (+3 more)

### Community 4 - "ElectrolyzerBlockEntity.java"
Cohesion: 0.05
Nodes (4): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, ElectrolyzerBlockEntity

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "JupiterArt"
Cohesion: 0.03
Nodes (59): JupiterArt, ACCENT, AIR, ALTAR, BAND, BARREL, BARS, BATTERY_NEG (+51 more)

### Community 11 - ".SpaceRSClient"
Cohesion: 0.11
Nodes (4): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 12 - "Override"
Cohesion: 0.06
Nodes (8): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.05
Nodes (28): CallistoDensity, CALLISTO_HEIGHT, CALLISTO_REGION, Sampler, CraterDensity, INSTANCE, POLE, Sampler (+20 more)

### Community 20 - "net.minecraft.util.RandomSource"
Cohesion: 0.09
Nodes (8): AcidGeyserFeature, CleopatraFeature, HoarfrostFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature, NearTubeFilter, PolarFilter

### Community 23 - "ApproachTest"
Cohesion: 0.12
Nodes (4): Approach, JumpCost, ApproachTest, JumpTest

### Community 24 - "Override"
Cohesion: 0.07
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.08
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 30 - "Pose"
Cohesion: 0.10
Nodes (4): Pose, Ride, Move, PoseTest

### Community 31 - "Kind"
Cohesion: 0.16
Nodes (7): Kind, LIGHTNING, OBSERVATORY, PROBE, REFINERY, WRECK, Piece

### Community 32 - "PhobosTerrain"
Cohesion: 0.12
Nodes (4): Craters, PhobosTerrain, CratersTest, PhobosTerrainTest

### Community 33 - "Kind"
Cohesion: 0.04
Nodes (50): Kind, ACCENT, AIR, BARREL, BARREL_HELIUM, BARS, BATTERY, BED_FOOT (+42 more)

### Community 34 - "ShieldFx"
Cohesion: 0.22
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 37 - "RigBlockEntity.java"
Cohesion: 0.07
Nodes (5): FluidStacksResourceHandler, ElectrolyzerBlock, FuelTankBlockEntity, FluidStacksResourceHandler, SeleniteBlock

### Community 38 - "MarsTerrain"
Cohesion: 0.14
Nodes (4): MarsCaves, MarsTerrain, Volcano, MarsCavesTest

### Community 40 - "ShieldFx.java"
Cohesion: 0.09
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (7): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 43 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (3): LivelyRenderer, DefaultedEntityGeoModel<T>, SlingerRenderer

### Community 44 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.08
Nodes (4): AshClump, Ember, Shard, Jupiter

### Community 45 - "ClientShips.java"
Cohesion: 0.10
Nodes (6): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, MultiPlayerGameModeMixin, ParticleMixin

### Community 46 - "Kind"
Cohesion: 0.14
Nodes (10): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+2 more)

### Community 47 - "SpaceSuitItem.java"
Cohesion: 0.12
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 48 - "net.minecraft.world.level.block.state.BlockState"
Cohesion: 0.05
Nodes (6): GeneratorBlock, RigBlock, FusionReactorBlock, HeatShieldBlock, RefineryBurnerBlock, AcidVentBlock

### Community 49 - "MercuryTerrain"
Cohesion: 0.21
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 51 - "net.minecraft.core.BlockPos"
Cohesion: 0.07
Nodes (5): LightningCollectorBlock, Multiblock, HeatShieldBlockEntity, CoreSummonerBlock, DustWebBlock

### Community 52 - "SphereMap"
Cohesion: 0.15
Nodes (4): SphereMap, MoonSkyTest, OrbitTest, SphereMapTest

### Community 54 - "org.joml.Vector3d"
Cohesion: 0.18
Nodes (4): SystemRenderer, Body, CelestialBody, Look

### Community 55 - "SpaceRSJei.java"
Cohesion: 0.14
Nodes (4): SpaceRSJei, Machine, AbstractRecipeCategory<>, Step

### Community 57 - "MachinePayload"
Cohesion: 0.27
Nodes (3): MachineScreen, MachinePayload, Bar

### Community 58 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 59 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.15
Nodes (3): Piece, Piece, Piece

### Community 60 - ".at"
Cohesion: 0.20
Nodes (4): CallistoTerrain, Crater, Point, CallistoTerrainTest

### Community 63 - "org.jspecify.annotations.Nullable"
Cohesion: 0.08
Nodes (5): OxygenGeneratorBlock, Entity, GantryBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 65 - "net.minecraft.world.entity.Entity"
Cohesion: 0.15
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "Shipyard.java"
Cohesion: 0.08
Nodes (10): BlockItemMixin, ChunkGeneratorMixin, ContainerOpenersCounterMixin, ItemMixin, LevelExtractorMixin, PlayerMixin, ServerPlayerGameModeMixin, SkyRendererMixin (+2 more)

### Community 69 - "Ship"
Cohesion: 0.11
Nodes (3): JupiterHazards, Reentry, Ship

### Community 73 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (4): LeapTest, IceStationLayoutTest, LavaTubeLayoutTest, MagmaChamberTest

### Community 75 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (4): Flier, Hull, LightningEel, Space

### Community 76 - "CableBlock.java"
Cohesion: 0.14
Nodes (3): CableBlock, Face, Net

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 80 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.12
Nodes (3): EnvironmentAttributeSystemMixin, PlayerListMixin, ServerLevelMixin

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 83 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.10
Nodes (8): SurveyPayload, AssistPayload, GantryPreviewPayload, HeatShieldPayload, PilotPayload, ShipsPayload, SteerPayload, TransitionPayload

### Community 87 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.03
Nodes (9): AuroraWraith, DeepEater, WaterAvoidingRandomFlyingGoal, WaterAvoidingRandomFlyingGoal, Floater, Hunter, IceSwarmer, Sinkling (+1 more)

### Community 91 - "JupiterAir"
Cohesion: 0.10
Nodes (8): JupiterAir, Layer, AMMONIA, BROWN, FLOOR, HAZE, WATER, JupiterAirTest

### Community 92 - "DustStormFx"
Cohesion: 0.15
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 93 - "SuitSlot"
Cohesion: 0.26
Nodes (3): SuitSlot, GeoArmorRendererMixin, InventoryMenuMixin

### Community 101 - "net.minecraft.core.Direction"
Cohesion: 0.16
Nodes (4): Piece, Site, BASE, OUTPOST

### Community 106 - "JupiterMob"
Cohesion: 0.09
Nodes (4): JupiterMob, GasLeech, DrinkGoal, NearestAttackableTargetGoal<>

### Community 110 - "net.minecraft.world.level.block.Block"
Cohesion: 0.07
Nodes (9): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, NavComputerBlock, BustBlock, CoreTrophyBlock (+1 more)

### Community 113 - "ShipPhysics.java"
Cohesion: 0.12
Nodes (4): ShipPhysics, Contact, Hull, Parts

### Community 119 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (5): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock, StormAltarBlock

### Community 120 - "SolarPanelBlock"
Cohesion: 0.19
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 125 - "NavMenu.java"
Cohesion: 0.10
Nodes (4): ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 128 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.16
Nodes (3): AbstractInterpolationHandlerMixin, EntityMixin, RidingInterpolation

### Community 130 - "Body"
Cohesion: 0.17
Nodes (3): Autopilot, Body, Engine

### Community 154 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.07
Nodes (9): OilField, CallistoBase, CloudStation, FreighterWreck, IceStation, JupiterBuild, LavaTube, SulfurMine (+1 more)

## Knowledge Gaps
- **290 isolated node(s):** `BASE`, `OUTPOST`, `NONE`, `AIR`, `HULL` (+285 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 727 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **89 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `Mars.java`, `Override`, `Override`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `JupiterMob.java`, `TankSlots.java`, `net.minecraft.util.RandomSource`, `SystemRenderer.java`, `StormLeviathan`, `Override`, `ServerTests.java`, `GantryBlockEntity`, `Strider`, `RigBlockEntity.java`, `CleopatraGuardian`, `ShieldFx.java`, `Override`, `SpaceRSClient.java`, `net.minecraft.world.entity.LivingEntity`, `net.minecraft.world.level.block.state.BlockState`, `net.minecraft.core.BlockPos`, `Eater`, `net.minecraft.world.entity.EntityType`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.item.Item`, `net.minecraft.server.level.ServerLevel`, `Burrower`, `net.minecraft.network.codec.StreamCodec`, `net.minecraft.sounds.SoundEvent`, `Override`, `net.minecraft.network.chat.Component`, `JupiterMob`, `net.minecraft.world.level.block.Block`, `SulfurMine.java`, `ShipPhysics.java`, `net.minecraft.world.level.Level`, `SolarPanelBlock`, `NavMenu.java`, `Snail`, `ElectrolyzerScreen.java`, `TankMenu`, `net.minecraft.world.level.material.Fluid`, `net.minecraft.world.level.block.LiquidBlock`, `net.minecraft.resources.ResourceKey`?**
  _High betweenness centrality (0.096) - this node is a cross-community bridge._
- **What connects `BASE`, `OUTPOST`, `NONE` to the rest of the system?**
  _290 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `JupiterArt` connect `JupiterArt` to `Kind`, `.block`, `.block`, `.hash`, `JupiterAir`, `RefineryLayout`, `Plan`, `TankerWreckLayout`?**
  _High betweenness centrality (0.049) - this node is a cross-community bridge._
- **Should `Mars.java` be split into smaller, more focused modules?**
  _Cohesion score 0.125 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `net.minecraft.world.level.levelgen.structure.BoundingBox`, `org.junit.jupiter.api.Test`, `IceStationLayout`, `SulfurMine.java`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `Colossus` be split into smaller, more focused modules?**
  _Cohesion score 0.12762762762762764 - nodes in this community are weakly interconnected._