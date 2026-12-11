# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 186 files · ~120,034 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3073 nodes · 10106 edges · 99 communities (45 shown, 54 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 334 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `9a78f7c1`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Override
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- GantryRenderer.java
- com.mojang.serialization.MapCodec
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.server.level.ServerLevel
- net.minecraft.world.entity.LivingEntity
- MercuryMob.java
- VenusVolcanoes
- TankSlots.java
- SpaceRS.java
- MothTests.java
- org.junit.jupiter.api.Test
- SolarPanelBlock
- Override
- PolarFilter.java
- SpaceSuitItem.java
- Content.java
- Pose
- Kind
- Kind
- HeatShieldBlock
- BatteryBlockEntity.java
- org.joml.Vector3d
- Ship
- NavScreen
- net.minecraft.world.item.ItemStack
- MarsTerrain
- .useItemOn
- net.minecraft.world.phys.Vec3
- Art
- Override
- ShipSync.java
- Colossus
- EngineSound
- Body
- CoreSummonerBlock.java
- GeneratorBlock
- MercuryTerrain
- Lurker
- CockpitBlock
- net.minecraft.world.level.block.Block
- ShipHud.java
- GantryBlock
- org.spongepowered.asm.mixin.injection.Inject
- Piece
- Nav
- net.minecraft.world.level.Level
- GantryBlockEntity.java
- Mars.java
- net.minecraft.resources.ResourceKey
- .axis
- .SpaceRSClient
- TankScreen.java
- ShipPhysics.java
- RigBlockEntity
- net.minecraft.core.Direction
- Slinger
- net.minecraft.client.gui.GuiGraphicsExtractor
- LowGravity
- SurveyScreen
- .tick
- net.minecraft.world.damagesource.DamageSource
- Override
- ShipRenderer.java
- net.minecraft.util.RandomSource
- SystemRenderer
- CelestialBody
- Shipyard.java
- net.minecraft.world.phys.shapes.VoxelShape
- Piece
- com.geckolib.animatable.instance.AnimatableInstanceCache
- NavMenu.java
- Seat
- .SpaceRS
- ApproachTest
- CrudeOilBlock.java
- Piece
- VenusTerrain
- VenusSkyFx
- ClientShips.java

## God Nodes (most connected - your core abstractions)
1. `Content` - 181 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `GantryBlockEntity` - 52 edges
5. `Colossus` - 47 edges
6. `Core` - 46 edges
7. `Kind` - 43 edges
8. `Shipyard` - 39 edges
9. `Pose` - 38 edges
10. `MarsTerrain` - 36 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `Content` --references--> `TankMenu`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankMenu.java
- `Content` --references--> `TankSlots`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/life/TankSlots.java
- `Content` --references--> `Satellite`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/Core.java
- `Content` --references--> `Guardian`  [EXTRACTED]
  src/main/java/de/spacers/Content.java → src/main/java/de/spacers/mob/DungeonMob.java

## Import Cycles
- None detected.

## Communities (99 total, 54 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (6): RigBlock, NavComputerBlockEntity, AcidVentBlock, CoreTrophyBlock, DustWebBlock, SealBlock

### Community 2 - "GantryBlockEntity"
Cohesion: 0.08
Nodes (3): GantryRenderer, Frame, GantryBlockEntity

### Community 3 - "Override"
Cohesion: 0.04
Nodes (8): Brood, FrostEater, Jelly, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomFlyingGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.06
Nodes (14): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+6 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "com.mojang.serialization.MapCodec"
Cohesion: 0.16
Nodes (4): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.08
Nodes (6): Guardian, Mite, Shade, Wisp, Wraith, WaterAvoidingRandomStrollGoal

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 16 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.10
Nodes (3): AshClump, Ember, Shard

### Community 20 - "SpaceRS.java"
Cohesion: 0.07
Nodes (12): Open, SurveyPayload, AssistPayload, EnginePayload, GantryPreviewPayload, GantryStartPayload, HeatShieldPayload, PilotPayload (+4 more)

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.08
Nodes (7): Temperature, TemperatureTest, CratersTest, IceStationLayoutTest, LavaTubeLayoutTest, MarsCavesTest, MarsTerrainTest

### Community 23 - "SolarPanelBlock"
Cohesion: 0.17
Nodes (3): SolarPanelBlock, BlockEntity, Mars

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (34): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+26 more)

### Community 31 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 33 - "BatteryBlockEntity.java"
Cohesion: 0.10
Nodes (3): BatteryBlockEntity, CableBlock, Net

### Community 34 - "org.joml.Vector3d"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Ship"
Cohesion: 0.08
Nodes (5): Reentry, Ship, ShipCommands, ShipyardData, Move

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.08
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 46 - "Body"
Cohesion: 0.11
Nodes (6): RigidBody, ShipPhysics, Body, Engine, Parts, RigidBodyTest

### Community 49 - "MercuryTerrain"
Cohesion: 0.18
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "Lurker"
Cohesion: 0.12
Nodes (4): Lurker, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 52 - "net.minecraft.world.level.block.Block"
Cohesion: 0.10
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, JumpDriveBlock, SeleniteBlock

### Community 53 - "ShipHud.java"
Cohesion: 0.10
Nodes (4): ShipHud, Heat, JumpCost, JumpTest

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.07
Nodes (6): ChunkMapMixin, ClientChunkCacheMixin, IrisMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin, ServerPlayerGameModeMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.15
Nodes (3): OxygenCandleItem, PortBlock, FuelTankBlock

### Community 60 - "GantryBlockEntity.java"
Cohesion: 0.06
Nodes (4): OxygenGeneratorBlockEntity, FluidStacksResourceHandler, FuelTankBlockEntity, FluidStacksResourceHandler

### Community 62 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.12
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 64 - ".SpaceRSClient"
Cohesion: 0.24
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 68 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 69 - "net.minecraft.core.Direction"
Cohesion: 0.11
Nodes (3): ElectrolyzerBlockEntity, Multiblock, HeatShieldBlockEntity

### Community 79 - ".tick"
Cohesion: 0.19
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.05
Nodes (5): Burrower, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.12
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 90 - "CelestialBody"
Cohesion: 0.24
Nodes (3): Autopilot, CelestialBody, Space

### Community 91 - "Shipyard.java"
Cohesion: 0.09
Nodes (9): BlockItemMixin, ContainerOpenersCounterMixin, LevelExtractorMixin, PlayerListMixin, PlayerMixin, ServerLevelMixin, SkyRendererMixin, WorldBorderMixin (+1 more)

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.10
Nodes (4): OilSlickBlock, GantryRailBlock, NavComputerBlock, BustBlock

### Community 94 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.09
Nodes (5): MercuryMob, Strider, Entity, JumpDriveBlockEntity, Entity

### Community 95 - "NavMenu.java"
Cohesion: 0.11
Nodes (4): TankMenu, Slot, NavMenu, ContainerData

### Community 106 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "ClientShips.java"
Cohesion: 0.11
Nodes (6): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin, SoundEngineMixin

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 418 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **54 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `VenusVolcanoes.java`, `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `GantryRenderer.java`, `com.mojang.serialization.MapCodec`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.server.level.ServerLevel`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS.java`, `MothTests.java`, `Override`, `SpaceSuitItem.java`, `SpaceRSClient.java`, `HeatShieldBlock`, `BatteryBlockEntity.java`, `net.minecraft.world.item.ItemStack`, `Override`, `CoreSummonerBlock.java`, `Lurker`, `net.minecraft.world.level.block.Block`, `ShipHud.java`, `GantryBlock`, `net.minecraft.world.level.Level`, `GantryBlockEntity.java`, `Mars.java`, `net.minecraft.resources.ResourceKey`, `ShipPhysics.java`, `RigBlockEntity`, `Slinger`, `net.minecraft.client.gui.GuiGraphicsExtractor`, `net.minecraft.world.damagesource.DamageSource`, `Override`, `net.minecraft.world.phys.shapes.VoxelShape`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `NavMenu.java`, `.SpaceRS`, `CrudeOilBlock.java`?**
  _High betweenness centrality (0.129) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `VenusVolcanoes.java` be split into smaller, more focused modules?**
  _Cohesion score 0.10144927536231885 - nodes in this community are weakly interconnected._
- **Why does `MarsTerrain` connect `MarsTerrain` to `MarsCaves.java`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.062004662004662 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `Seat`, `net.minecraft.core.BlockPos`, `net.minecraft.world.phys.Vec3`, `Body`, `ClientShips.java`, `ShipRenderer.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.Inject`, `CelestialBody`, `Shipyard.java`, `Pose`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.08106473079249849 - nodes in this community are weakly interconnected._