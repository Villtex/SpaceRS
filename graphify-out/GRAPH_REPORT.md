# Graph Report - SpaceRS  (2026-12-11)

## Corpus Check
- 189 files · ~123,307 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3137 nodes · 10389 edges · 114 communities (47 shown, 67 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 341 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `6636af43`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- net.minecraft.core.BlockPos
- GantryBlockEntity
- Override
- DustParticles.java
- PhobosTerrain
- net.minecraft.world.entity.EntityType
- SpaceRSClient.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- LavaTubeLayout
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- net.minecraft.world.damagesource.DamageSource
- net.minecraft.world.entity.LivingEntity
- net.minecraft.server.level.ServerLevel
- TankSlots.java
- SpaceRS
- MothTests.java
- org.junit.jupiter.api.Test
- SolarPanelBlock
- Override
- com.mojang.serialization.MapCodec
- SpaceSuitItem.java
- Content
- Pose
- Kind
- GantryRenderer.java
- Kind
- HeatShieldBlock
- net.minecraft.core.Direction
- ShieldFx
- Ship
- GeneratorBlockEntity.java
- MarsTerrain
- CleopatraGuardian
- net.minecraft.world.phys.Vec3
- Art
- Override
- BlockItemMixin.java
- Colossus
- Core
- Body
- net.minecraft.world.level.block.RenderShape
- GeneratorBlock
- MercuryTerrain
- Lurker
- DustStormFx.java
- net.minecraft.world.level.block.Block
- ShipHud.java
- GantryBlock
- org.spongepowered.asm.mixin.injection.Inject
- Eater
- Nav
- net.minecraft.world.level.Level
- GantryBlockEntity.java
- Mars.java
- Piece
- RigidBody
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- TankScreen.java
- ShipPhysics.java
- RigBlockEntity
- PlayerListMixin.java
- .get
- Slinger
- net.minecraft.client.gui.GuiGraphicsExtractor
- LowGravity.java
- IceStation.java
- FrostEater
- Brood
- NavScreen
- SurveyScreen.java
- .toSphere
- AssistPayload
- Override
- ShipRenderer.java
- WaterAvoidingRandomStrollGoal
- FuelTankBlockEntity
- .postProcess
- .SpaceRSClient
- OxygenGeneratorBlockEntity
- .height
- Shard
- org.joml.Vector3d
- Shipyard.java
- net.minecraft.world.phys.shapes.VoxelShape
- net.minecraft.nbt.CompoundTag
- com.geckolib.animatable.instance.AnimatableInstanceCache
- net.neoforged.neoforge.network.handling.IPayloadContext
- ShipSync
- Seat
- .SpaceRS
- .place
- CrudeOilBlock.java
- EnginePayload
- GantryStartPayload
- HeatShieldPayload
- VenusTerrain
- PilotPayload
- VenusSkyFx
- net.minecraft.client.multiplayer.ClientLevel

## God Nodes (most connected - your core abstractions)
1. `Content` - 186 edges
2. `Ship` - 69 edges
3. `NavScreen` - 64 edges
4. `CleopatraGuardian` - 55 edges
5. `GantryBlockEntity` - 52 edges
6. `Colossus` - 47 edges
7. `Core` - 46 edges
8. `Kind` - 43 edges
9. `Shipyard` - 39 edges
10. `Pose` - 38 edges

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

## Communities (114 total, 67 thin omitted)

### Community 1 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (6): RigBlock, NavComputerBlockEntity, AcidVentBlock, DustWebBlock, MagmaAltarBlock, SealBlock

### Community 3 - "Override"
Cohesion: 0.05
Nodes (5): Jelly, Ray, WaterAvoidingRandomFlyingGoal, Runner, VentGoal

### Community 4 - "DustParticles.java"
Cohesion: 0.05
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 5 - "PhobosTerrain"
Cohesion: 0.15
Nodes (3): Craters, PhobosTerrain, PhobosTerrainTest

### Community 10 - "SpaceRSClient.java"
Cohesion: 0.05
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.14
Nodes (3): AcidGeyserFeature, HollowSnailFeature, MagmaChamberFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (6): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith

### Community 13 - "LavaTubeLayout"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 20 - "SpaceRS"
Cohesion: 0.36
Nodes (5): SurveyPayload, GantryPreviewPayload, ShipsPayload, TransitionPayload, SpaceRS

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (9): Temperature, Thrust, ApproachTest, JumpTest, TemperatureTest, ThrustTest, CratersTest, LavaTubeLayoutTest (+1 more)

### Community 24 - "Override"
Cohesion: 0.06
Nodes (6): MarsMob, Crawler, Drifter, Newt, Weaver, Worm

### Community 25 - "com.mojang.serialization.MapCodec"
Cohesion: 0.20
Nodes (3): MonolithFeature, NearTubeFilter, PolarFilter

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.10
Nodes (3): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>

### Community 28 - "Pose"
Cohesion: 0.12
Nodes (3): Pose, Move, PoseTest

### Community 29 - "Kind"
Cohesion: 0.05
Nodes (35): IceStationLayout, Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD (+27 more)

### Community 31 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 33 - "net.minecraft.core.Direction"
Cohesion: 0.12
Nodes (3): CableBlock, Net, Multiblock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Ship"
Cohesion: 0.11
Nodes (3): Reentry, Ship, ShipyardData

### Community 37 - "GeneratorBlockEntity.java"
Cohesion: 0.08
Nodes (3): GeneratorBlockEntity, NavMenu, ContainerData

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 40 - "net.minecraft.world.phys.Vec3"
Cohesion: 0.16
Nodes (3): EntityMixin, EnvironmentAttributeSystemMixin, PlayerMixin

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 46 - "Body"
Cohesion: 0.13
Nodes (4): ShipPhysics, Body, Engine, Parts

### Community 49 - "MercuryTerrain"
Cohesion: 0.19
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 52 - "net.minecraft.world.level.block.Block"
Cohesion: 0.09
Nodes (5): OxygenGeneratorBlock, BatteryBlock, ElectrolyzerBlock, JumpDriveBlock, SeleniteBlock

### Community 56 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.12
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, MultiPlayerGameModeMixin, ServerGamePacketListenerImplMixin

### Community 59 - "net.minecraft.world.level.Level"
Cohesion: 0.13
Nodes (4): OxygenCandleItem, PortBlock, FuelTankBlock, CleopatraAltarBlock

### Community 60 - "GantryBlockEntity.java"
Cohesion: 0.07
Nodes (4): BatteryBlockEntity, ElectrolyzerBlockEntity, FluidStacksResourceHandler, HeatShieldBlockEntity

### Community 64 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.20
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 68 - "RigBlockEntity"
Cohesion: 0.06
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, EngineBlock

### Community 74 - "IceStation.java"
Cohesion: 0.08
Nodes (4): OilField, FreighterWreck, IceStation, LavaTube

### Community 76 - "Brood"
Cohesion: 0.14
Nodes (3): Brood, WaterAvoidingRandomStrollGoal, WaterAvoidingRandomStrollGoal

### Community 79 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 81 - "Override"
Cohesion: 0.07
Nodes (3): Burrower, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.16
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 83 - "WaterAvoidingRandomStrollGoal"
Cohesion: 0.23
Nodes (4): WaterAvoidingRandomStrollGoal, LookAtPlayerGoal, MeleeAttackGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 86 - ".SpaceRSClient"
Cohesion: 0.12
Nodes (4): GantryHologram, Holo, SystemRenderer, Body

### Community 90 - "org.joml.Vector3d"
Cohesion: 0.10
Nodes (5): Approach, Autopilot, CelestialBody, JumpCost, Space

### Community 91 - "Shipyard.java"
Cohesion: 0.11
Nodes (7): ContainerOpenersCounterMixin, LevelExtractorMixin, ServerLevelMixin, ServerPlayerGameModeMixin, SoundEngineMixin, WorldBorderMixin, Shipyard

### Community 92 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.08
Nodes (6): OilSlickBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 94 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.09
Nodes (5): MercuryMob, Strider, Entity, JumpDriveBlockEntity, Entity

### Community 95 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.18
Nodes (3): TankMenu, Open, Slot

### Community 106 - "VenusTerrain"
Cohesion: 0.17
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 113 - "net.minecraft.client.multiplayer.ClientLevel"
Cohesion: 0.13
Nodes (5): ClientShips, Entry, ClientLevelMixin, MinecraftMixin, ParticleMixin

## Knowledge Gaps
- **75 isolated node(s):** `ICE`, `ORE`, `SPAWNER`, `SUPPLY`, `TIDAL` (+70 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 421 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **67 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content` to `VenusVolcanoes.java`, `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Override`, `DustParticles.java`, `net.minecraft.world.entity.EntityType`, `SpaceRSClient.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `net.minecraft.world.damagesource.DamageSource`, `net.minecraft.world.entity.LivingEntity`, `MercuryMob.java`, `TankSlots.java`, `SpaceRS`, `MothTests.java`, `Override`, `com.mojang.serialization.MapCodec`, `SpaceSuitItem.java`, `GantryRenderer.java`, `HeatShieldBlock`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `Lurker`, `DustStormFx.java`, `net.minecraft.world.level.block.Block`, `ShipHud.java`, `GantryBlock`, `Eater`, `net.minecraft.world.level.Level`, `GantryBlockEntity.java`, `Mars.java`, `RigBlockEntity`, `PlayerListMixin.java`, `Slinger`, `IceStation.java`, `FrostEater`, `Brood`, `Override`, `Shard`, `net.minecraft.world.phys.shapes.VoxelShape`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.neoforged.neoforge.network.handling.IPayloadContext`, `.SpaceRS`, `CrudeOilBlock.java`, `de.spacers.life.SpaceSuitItem`, `SeismicBlockEntity.java`?**
  _High betweenness centrality (0.122) - this node is a cross-community bridge._
- **What connects `ICE`, `ORE`, `SPAWNER` to the rest of the system?**
  _75 weakly-connected nodes found - possible missing edges._
- **Should `VenusVolcanoes.java` be split into smaller, more focused modules?**
  _Cohesion score 0.12105263157894737 - nodes in this community are weakly interconnected._
- **Why does `Kind` connect `Kind` to `IceStation.java`, `Piece`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.033) - this node is a cross-community bridge._
- **Should `net.minecraft.core.BlockPos` be split into smaller, more focused modules?**
  _Cohesion score 0.05672926447574335 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `IceStation.java`, `net.minecraft.nbt.CompoundTag`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.027) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1111111111111111 - nodes in this community are weakly interconnected._