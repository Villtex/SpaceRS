# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~149,376 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3677 nodes · 12148 edges · 131 communities (56 shown, 75 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 408 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `93da76c2`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- Art
- org.spongepowered.asm.mixin.Mixin
- GantryBlockEntity
- Override
- ShieldFx.java
- Kind
- net.minecraft.server.level.ServerPlayer
- GantryRenderer.java
- net.minecraft.util.RandomSource
- net.minecraft.sounds.SoundEvent
- Writer
- net.minecraft.world.level.levelgen.densityfunction.DensityFunction
- Core
- net.minecraft.nbt.CompoundTag
- VenusVolcanoes
- TankSlots.java
- net.minecraft.network.codec.StreamCodec
- org.junit.jupiter.api.Test
- net.minecraft.world.level.block.Block
- Override
- Art
- SpaceSuitItem.java
- Content.java
- .jump
- Kind
- RigidBody
- net.minecraft.resources.ResourceKey
- PhobosTerrain
- net.minecraft.core.BlockPos
- ShieldFx
- Kind
- .postProcess
- MarsTerrain
- CleopatraGuardian
- DustStormFx
- Art
- Override
- Shipyard.java
- Colossus
- ShipSync.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerTests
- net.minecraft.world.level.levelgen.structure.BoundingBox
- MercuryTerrain
- VenusTerrain
- Slinger
- RigBlockEntity
- NavScreen.java
- org.joml.Vector3d
- .piece
- net.minecraft.world.phys.shapes.VoxelShape
- net.neoforged.neoforge.network.handling.IPayloadContext
- SpaceRS.java
- RigBlock.java
- org.jspecify.annotations.Nullable
- net.minecraft.world.level.Level
- NoiseBasedChunkGeneratorMixin.java
- net.minecraft.server.level.ServerLevel
- at
- org.spongepowered.asm.mixin.injection.Inject
- net.minecraft.network.chat.Component
- FuelTankBlockEntity
- Pose
- .register
- AcidVentBlock
- Seat
- LowGravity.java
- Lurker
- net.minecraft.world.entity.EntitySpawnReason
- EnvironmentAttributeSystemMixin.java
- TankScreen.java
- com.mojang.serialization.MapCodec
- Override
- ShipRenderer.java
- FreighterWreckLayout
- org.spongepowered.asm.mixin.injection.callback.CallbackInfo
- .postProcess
- CloudStationLayout
- com.geckolib.animatable.instance.AnimatableInstanceCache
- .postProcess
- IceStationLayoutTest
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- net.minecraft.world.item.context.BlockPlaceContext
- VenusProbeLayout
- SulfurMineLayout
- .toSphere
- net.minecraft.world.level.block.state.properties.BooleanProperty
- .bump
- ClientShips.java
- IrisMixin.java
- OxygenGeneratorBlockEntity
- PilotPayload
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.item.ItemStack
- IceStationLayout
- Open
- .height
- .speed
- DustParticles.java
- BatteryBlock
- ModernGui
- .animateTick
- .axis
- VenusSkyFx
- SolarPanelBlock
- GantryBlockEntity.java
- MothTests
- .SpaceRS
- net.minecraft.world.level.block.state.BlockState
- .SpaceRSClient
- SulfurMineLayoutTest
- .tick
- EnginePayload.java
- Air.java
- RidePayload
- net.minecraft.world.phys.Vec3
- Temperature
- Ship

## God Nodes (most connected - your core abstractions)
1. `Content` - 190 edges
2. `Ship` - 75 edges
3. `NavScreen` - 64 edges
4. `Kind` - 55 edges
5. `CleopatraGuardian` - 55 edges
6. `GantryBlockEntity` - 52 edges
7. `Shipyard` - 51 edges
8. `Art` - 49 edges
9. `Colossus` - 47 edges
10. `Core` - 44 edges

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

## Communities (131 total, 75 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.12
Nodes (6): ItemMixin, LevelExtractorMixin, ServerGamePacketListenerAccessor, SkyRendererMixin, SteppedInterpolationDataAccessor, WorldBorderMixin

### Community 3 - "Override"
Cohesion: 0.05
Nodes (7): Brood, FrostEater, Jelly, WaterAvoidingRandomStrollGoal, Runner, VentGoal, WaterAvoidingRandomStrollGoal

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 6 - "net.minecraft.server.level.ServerPlayer"
Cohesion: 0.17
Nodes (3): ShipSync, Ride, Move

### Community 10 - "GantryRenderer.java"
Cohesion: 0.09
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): ChunkGeneratorMixin, Piece, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.07
Nodes (7): Guardian, Mite, Shade, Wisp, Wraith, MeleeAttackGoal, WaterAvoidingRandomFlyingGoal

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "net.minecraft.world.level.levelgen.densityfunction.DensityFunction"
Cohesion: 0.06
Nodes (24): CraterDensity, INSTANCE, Sampler, Craters, MarsDensity, CAVES, HEIGHT, NEAR_TUBE (+16 more)

### Community 19 - "TankSlots.java"
Cohesion: 0.07
Nodes (3): Container, TankSlots, GeneratorBlockEntity

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.16
Nodes (5): SurveyPayload, GantryPreviewPayload, HeatShieldPayload, SteerPayload, TransitionPayload

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.07
Nodes (9): Approach, ApproachTest, JumpTest, NavTest, TemperatureTest, CratersTest, FreighterWreckLayoutTest, LavaTubeLayoutTest (+1 more)

### Community 23 - "net.minecraft.world.level.block.Block"
Cohesion: 0.12
Nodes (3): HeatShieldBlock, Emitter, SealBlock

### Community 24 - "Override"
Cohesion: 0.06
Nodes (4): Crawler, Drifter, Newt, Worm

### Community 25 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS, DISH (+10 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.07
Nodes (5): OxygenTankItem, SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, BlueprintItem

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "net.minecraft.resources.ResourceKey"
Cohesion: 0.11
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 33 - "net.minecraft.core.BlockPos"
Cohesion: 0.08
Nodes (6): ContainerOpenersCounterMixin, CableBlock, Net, Multiblock, DustWebBlock, MagmaAltarBlock

### Community 34 - "ShieldFx"
Cohesion: 0.23
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.15
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 39 - "CleopatraGuardian"
Cohesion: 0.07
Nodes (3): CleopatraGuardian, Fissure, Shard

### Community 40 - "DustStormFx"
Cohesion: 0.13
Nodes (5): DustStormFx, Devil, Howl, Wind, WindTest

### Community 41 - "Art"
Cohesion: 0.11
Nodes (18): Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO, DEBRIS_BARREL (+10 more)

### Community 42 - "Override"
Cohesion: 0.06
Nodes (7): EngineSound, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller

### Community 49 - "MercuryTerrain"
Cohesion: 0.18
Nodes (3): MercuryTerrain, Spots, MercuryTerrainTest

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 52 - "RigBlockEntity"
Cohesion: 0.05
Nodes (6): PumpjackBlockEntity, RefineryBlockEntity, RigBlockEntity, FluidStacksResourceHandler, SeismicBlockEntity, ElectrolyzerBlockEntity

### Community 53 - "NavScreen.java"
Cohesion: 0.07
Nodes (5): ElectrolyzerScreen, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 54 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (4): ShipHud, CelestialBody, JumpCost, Nav

### Community 56 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.09
Nodes (7): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, NavComputerBlock, BustBlock, CoreTrophyBlock

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 60 - "org.jspecify.annotations.Nullable"
Cohesion: 0.10
Nodes (5): OxygenGeneratorBlock, BlockEntity, FuelTankBlock, JumpDriveBlock, NavComputerBlockEntity

### Community 63 - "net.minecraft.server.level.ServerLevel"
Cohesion: 0.12
Nodes (7): Autopilot, ShipPhysics, Body, Contact, Engine, Hull, Parts

### Community 65 - "at"
Cohesion: 0.20
Nodes (4): AbstractArrowMixin, GeoArmorRendererMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.15
Nodes (3): ChunkMapMixin, ClientChunkCacheMixin, PlayerChunkSenderMixin

### Community 75 - "Lurker"
Cohesion: 0.15
Nodes (3): Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>

### Community 76 - "net.minecraft.world.entity.EntitySpawnReason"
Cohesion: 0.08
Nodes (3): PhobosMob, VenusMob, Ray

### Community 78 - "TankScreen.java"
Cohesion: 0.07
Nodes (5): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab, SuitSlot

### Community 80 - "com.mojang.serialization.MapCodec"
Cohesion: 0.20
Nodes (3): MonolithFeature, NearTubeFilter, PolarFilter

### Community 81 - "Override"
Cohesion: 0.06
Nodes (6): Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter

### Community 82 - "ShipRenderer.java"
Cohesion: 0.07
Nodes (6): GantryRenderer, Frame, ShipRenderer, Draw, Mesh, Quad

### Community 84 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfo"
Cohesion: 0.13
Nodes (4): ClientLevelMixin, InventoryMenuMixin, ParticleMixin, PlayerListMixin

### Community 87 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.11
Nodes (7): DungeonMob, MarsMob, Weaver, MercuryMob, Strider, Entity, Entity

### Community 91 - "org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable"
Cohesion: 0.16
Nodes (3): EntityMixin, MultiPlayerGameModeMixin, PlayerMixin

### Community 95 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "ClientShips.java"
Cohesion: 0.10
Nodes (5): ClientShips, Entry, ClientPacketListenerMixin, MinecraftMixin, SoundEngineMixin

### Community 102 - "com.mojang.blaze3d.vertex.VertexConsumer"
Cohesion: 0.18
Nodes (3): LiquidCapture, SystemRenderer, Body

### Community 103 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.09
Nodes (4): OxygenCandleItem, ServerPlayerGameModeMixin, PortBlock, CleopatraAltarBlock

### Community 105 - "Open"
Cohesion: 0.27
Nodes (3): TankMenu, Open, Slot

### Community 108 - "DustParticles.java"
Cohesion: 0.10
Nodes (9): DustParticles, Cloud, Grain, Swirl, LavaParticles, Blob, Fountain, Plume (+1 more)

### Community 116 - "GantryBlockEntity.java"
Cohesion: 0.08
Nodes (3): BatteryBlockEntity, HeatShieldBlockEntity, JumpDriveBlockEntity

### Community 120 - ".SpaceRSClient"
Cohesion: 0.13
Nodes (4): ElectrolyzerRenderer, SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 131 - "Ship"
Cohesion: 0.11
Nodes (3): Reentry, Ship, ShipyardData

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 535 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **75 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `GantryBlockEntity`, `Override`, `ShieldFx.java`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `net.minecraft.world.level.levelgen.densityfunction.DensityFunction`, `Core`, `MercuryMob.java`, `TankSlots.java`, `ServerTests.java`, `net.minecraft.world.level.block.Block`, `Override`, `SpaceSuitItem.java`, `.jump`, `net.minecraft.resources.ResourceKey`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `Slinger`, `NavScreen.java`, `org.joml.Vector3d`, `net.minecraft.world.phys.shapes.VoxelShape`, `SpaceRS.java`, `RigBlock.java`, `org.jspecify.annotations.Nullable`, `net.minecraft.world.level.Level`, `SpaceRSClient.java`, `AcidVentBlock`, `SulfurMine.java`, `Lurker`, `net.minecraft.world.entity.EntitySpawnReason`, `com.mojang.serialization.MapCodec`, `Override`, `com.geckolib.animatable.instance.AnimatableInstanceCache`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.item.context.BlockPlaceContext`, `net.minecraft.world.item.ItemStack`, `Open`, `DustParticles.java`, `.animateTick`, `GantryBlockEntity.java`, `MothTests`, `net.neoforged.neoforge.registries.DeferredItem`?**
  _High betweenness centrality (0.133) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Ship` connect `Ship` to `net.minecraft.world.phys.Vec3`, `at`, `ClientShips.java`, `net.minecraft.core.BlockPos`, `GantryBlockEntity`, `Pose`, `net.minecraft.server.level.ServerPlayer`, `net.minecraft.world.item.ItemStack`, `Seat`, `.register`, `Shipyard.java`, `ShipSync.java`, `SpaceRS.java`, `org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable`, `.jump`, `net.minecraft.server.level.ServerLevel`?**
  _High betweenness centrality (0.037) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.1168091168091168 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `SulfurMine.java`, `.postProcess`, `CloudStationLayout`, `org.junit.jupiter.api.Test`?**
  _High betweenness centrality (0.025) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.10040816326530612 - nodes in this community are weakly interconnected._