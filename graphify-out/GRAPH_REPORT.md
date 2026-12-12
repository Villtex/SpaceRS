# Graph Report - SpaceRS  (2026-12-12)

## Corpus Check
- 224 files · ~150,138 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 5 file(s) not represented in the graph (top: (none) 3, .properties 1, .bat 1)

## Summary
- 3686 nodes · 12169 edges · 131 communities (49 shown, 82 thin omitted)
- Extraction: 97% EXTRACTED · 3% INFERRED · 0% AMBIGUOUS · INFERRED: 411 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `260b3da1`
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
- identifier
- Core
- net.minecraft.world.level.WorldGenLevel
- VenusVolcanoes
- net.minecraft.world.item.ItemStack
- net.minecraft.network.codec.StreamCodec
- org.junit.jupiter.api.Test
- .useItemOn
- Override
- Art
- SpaceSuitItem.java
- Content.java
- org.joml.Vector3d
- Kind
- SpaceRS.java
- com.mojang.serialization.MapCodec
- .fbm
- CableBlock.java
- ShieldFx
- Kind
- .postProcess
- MarsTerrain
- CleopatraGuardian
- EngineSound.java
- Art
- Override
- Shipyard.java
- Colossus
- AcidVentBlock.java
- net.minecraft.client.gui.GuiGraphicsExtractor
- ServerTests
- net.minecraft.world.level.levelgen.structure.BoundingBox
- .smooth
- VenusTerrain
- PolarFilter.java
- ElectrolyzerBlockEntity
- net.minecraft.world.entity.player.Inventory
- ShipHud.java
- net.minecraft.resources.Identifier
- net.minecraft.world.phys.shapes.VoxelShape
- net.neoforged.neoforge.network.handling.IPayloadContext
- SystemRenderer
- ElectrolyzerScreen
- ServerGamePacketListenerAccessor.java
- net.minecraft.world.level.Level
- PilotPayload
- net.minecraft.world.phys.AABB
- ServerGamePacketListenerImplMixin.java
- ClientChunkCacheMixin.java
- net.minecraft.network.chat.Component
- ElectrolyzerBlockEntity.java
- Ship
- .register
- net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState
- Seat
- LowGravity
- BatteryBlock
- net.minecraft.world.entity.EntityType
- EnvironmentAttributeSystemMixin.java
- TankScreen.java
- GeneratorBlockEntity
- Override
- ShipRenderer.java
- GantryBlock
- org.spongepowered.asm.mixin.injection.Inject
- .postProcess
- CloudStationLayout
- RefineryBlockEntity
- .postProcess
- SeismicBlockEntity
- net.neoforged.neoforge.registries.DeferredHolder
- org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
- net.minecraft.world.level.material.Fluid
- assertequals
- SulfurMineLayout
- .toSphere
- Temperature
- .bump
- ClientShips.java
- IrisMixin.java
- .axis
- .height
- com.mojang.blaze3d.vertex.VertexConsumer
- net.minecraft.world.level.block.Block
- IceStationLayout
- RigBlockEntity
- .height
- DustParticles.java
- PumpjackBlockEntity
- HeatShieldBlock
- CrudeOilBlock.java
- Reentry
- VenusSkyFx
- org.jspecify.annotations.Nullable
- OxygenGeneratorBlockEntity.java
- .profile
- .SpaceRS
- com.geckolib.animatable.instance.AnimatableInstanceCache
- .SpaceRSClient
- SulfurMineLayoutTest
- net.minecraft.world.entity.LivingEntity
- Override
- EnginePayload.java
- GantryStartPayload.java
- net.minecraft.core.BlockPos
- net.minecraft.world.phys.Vec3
- RidePayload.java
- net.minecraft.server.level.ServerLevel

## God Nodes (most connected - your core abstractions)
1. `Content` - 194 edges
2. `Ship` - 74 edges
3. `NavScreen` - 64 edges
4. `CleopatraGuardian` - 55 edges
5. `Kind` - 53 edges
6. `GantryBlockEntity` - 52 edges
7. `Shipyard` - 50 edges
8. `Colossus` - 47 edges
9. `Art` - 46 edges
10. `Core` - 44 edges

## Surprising Connections (you probably didn't know these)
- `Move` --calls--> `TransitionPayload`  [INFERRED]
  src/main/java/de/spacers/ship/Space.java → src/main/java/de/spacers/ship/TransitionPayload.java
- `ShipyardData` --references--> `Pose`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Pose.java
- `ShipyardData` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipyardData.java → src/main/java/de/spacers/ship/Ship.java
- `Body` --references--> `RigidBody`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/RigidBody.java
- `Body` --references--> `Ship`  [EXTRACTED]
  src/main/java/de/spacers/ship/ShipPhysics.java → src/main/java/de/spacers/ship/Ship.java

## Import Cycles
- None detected.

## Communities (131 total, 82 thin omitted)

### Community 0 - "Art"
Cohesion: 0.05
Nodes (38): Art, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BELT (+30 more)

### Community 1 - "org.spongepowered.asm.mixin.Mixin"
Cohesion: 0.11
Nodes (7): ContainerOpenersCounterMixin, GeoArmorRendererMixin, InventoryMenuMixin, MultiPlayerGameModeMixin, SkyRendererMixin, SoundEngineMixin, WorldBorderMixin

### Community 3 - "Override"
Cohesion: 0.03
Nodes (13): VenusMob, Brood, FrostEater, Jelly, Lurker, LookAtPlayerGoal, net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal<>, WaterAvoidingRandomStrollGoal (+5 more)

### Community 5 - "Kind"
Cohesion: 0.05
Nodes (40): Kind, ACCENT, AIR, BARREL, BARS, BRICK, BUTTON_NEG, BUTTON_POS (+32 more)

### Community 10 - "GantryRenderer.java"
Cohesion: 0.10
Nodes (4): LivelyRenderer, MothRenderer, DefaultedEntityGeoModel<PhobosMob.Moth>, SlingerRenderer

### Community 11 - "net.minecraft.util.RandomSource"
Cohesion: 0.11
Nodes (6): ChunkGeneratorMixin, AcidGeyserFeature, CleopatraFeature, HollowSnailFeature, MagmaChamberFeature, MonolithFeature

### Community 12 - "net.minecraft.sounds.SoundEvent"
Cohesion: 0.06
Nodes (9): DungeonMob, Guardian, Mite, Shade, Wisp, Wraith, Drifter, MeleeAttackGoal (+1 more)

### Community 13 - "Writer"
Cohesion: 0.10
Nodes (11): Writer, Fill, LavaTubeLayout, Kind, ICE, ORE, SPAWNER, SUPPLY (+3 more)

### Community 14 - "identifier"
Cohesion: 0.07
Nodes (23): CraterDensity, INSTANCE, Sampler, MarsDensity, CAVES, HEIGHT, NEAR_TUBE, REGION (+15 more)

### Community 19 - "net.minecraft.world.item.ItemStack"
Cohesion: 0.08
Nodes (4): OxygenTankItem, SuitSlot, Container, TankSlots

### Community 20 - "net.minecraft.network.codec.StreamCodec"
Cohesion: 0.15
Nodes (5): SurveyPayload, GantryPreviewPayload, HeatShieldPayload, SteerPayload, TransitionPayload

### Community 22 - "org.junit.jupiter.api.Test"
Cohesion: 0.10
Nodes (6): Approach, ApproachTest, NavTest, CratersTest, IceStationLayoutTest, MarsCavesTest

### Community 24 - "Override"
Cohesion: 0.06
Nodes (5): MarsMob, Crawler, Newt, Weaver, Worm

### Community 25 - "Art"
Cohesion: 0.07
Nodes (20): VenusProbeLayout, Art, AIR, BAND, BASALT, CHEST, CHUTE, DEBRIS (+12 more)

### Community 26 - "SpaceSuitItem.java"
Cohesion: 0.08
Nodes (5): SpaceSuitItem, GeoRenderProvider, DefaultedGeoModel<>, ItemMixin, BlueprintItem

### Community 28 - "org.joml.Vector3d"
Cohesion: 0.09
Nodes (4): Autopilot, JumpCost, Body, Space

### Community 29 - "Kind"
Cohesion: 0.06
Nodes (33): Kind, ACCENT, AIR, BARREL, BARS, BED_FOOT, BED_HEAD, BUTTON_NEG (+25 more)

### Community 31 - "com.mojang.serialization.MapCodec"
Cohesion: 0.12
Nodes (7): OilField, CloudStation, FreighterWreck, IceStation, LavaTube, SulfurMine, VenusProbe

### Community 34 - "ShieldFx"
Cohesion: 0.20
Nodes (4): ShieldFx, Draw, Shade, Surface

### Community 35 - "Kind"
Cohesion: 0.10
Nodes (11): MagmaChamber, Kind, AIR, ALTAR, FLOOR, LAVA, NONE, PILLAR (+3 more)

### Community 38 - "MarsTerrain"
Cohesion: 0.16
Nodes (3): MarsCaves, MarsTerrain, Volcano

### Community 41 - "Art"
Cohesion: 0.10
Nodes (20): FreighterWreckLayout, Art, AIR, BARREL, BARS, CHAIN, CHEST_CAPTAIN, CHEST_CARGO (+12 more)

### Community 42 - "Override"
Cohesion: 0.05
Nodes (8): Leap, Hopper, Leaper, Moth, LightGoal, RestGoal, Roller, LeapTest

### Community 48 - "net.minecraft.world.level.levelgen.structure.BoundingBox"
Cohesion: 0.10
Nodes (3): Piece, Piece, Piece

### Community 50 - "VenusTerrain"
Cohesion: 0.18
Nodes (3): VenusTerrain, Spot, VenusTerrainTest

### Community 53 - "net.minecraft.world.entity.player.Inventory"
Cohesion: 0.08
Nodes (6): TankMenu, Slot, ElectrolyzerMenu, Slot, NavMenu, ContainerData

### Community 55 - "net.minecraft.resources.Identifier"
Cohesion: 0.13
Nodes (3): Air, Heat, CelestialBody

### Community 56 - "net.minecraft.world.phys.shapes.VoxelShape"
Cohesion: 0.07
Nodes (7): OilSlickBlock, CasingBlock, CockpitBlock, GantryRailBlock, Emitter, BustBlock, CoreTrophyBlock

### Community 57 - "net.neoforged.neoforge.network.handling.IPayloadContext"
Cohesion: 0.14
Nodes (4): MachineScreen, SurveyScreen, MachinePayload, Bar

### Community 61 - "net.minecraft.world.level.Level"
Cohesion: 0.10
Nodes (3): ElectrolyzerBlock, Multiblock, HeatShieldBlockEntity

### Community 63 - "net.minecraft.world.phys.AABB"
Cohesion: 0.10
Nodes (7): RigidBody, ShipPhysics, Contact, Engine, Hull, Parts, RigidBodyTest

### Community 65 - "ServerGamePacketListenerImplMixin.java"
Cohesion: 0.14
Nodes (4): AbstractArrowMixin, ClientPacketListenerMixin, ProjectileUtilMixin, ServerGamePacketListenerImplMixin

### Community 66 - "ClientChunkCacheMixin.java"
Cohesion: 0.11
Nodes (4): ChunkMapMixin, ClientChunkCacheMixin, NoiseBasedChunkGeneratorMixin, PlayerChunkSenderMixin

### Community 67 - "net.minecraft.network.chat.Component"
Cohesion: 0.09
Nodes (3): GantryScreen, Cube, ModernGui

### Community 69 - "Ship"
Cohesion: 0.11
Nodes (5): Pose, Ship, Ride, Move, PoseTest

### Community 71 - "net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState"
Cohesion: 0.13
Nodes (3): ElectrolyzerRenderer, GantryRenderer, Frame

### Community 78 - "TankScreen.java"
Cohesion: 0.08
Nodes (4): SuitPanel, AvatarRenderStateModifier, TankScreen, Tab

### Community 81 - "Override"
Cohesion: 0.05
Nodes (8): MercuryMob, Burrower, WaterAvoidingRandomStrollGoal, Eater, FeedGoal, Snail, Spitter, Strider

### Community 82 - "ShipRenderer.java"
Cohesion: 0.10
Nodes (4): ShipRenderer, Draw, Mesh, Quad

### Community 84 - "org.spongepowered.asm.mixin.injection.Inject"
Cohesion: 0.13
Nodes (5): ClientLevelMixin, LevelExtractorMixin, ParticleMixin, PlayerListMixin, ServerLevelMixin

### Community 95 - ".toSphere"
Cohesion: 0.20
Nodes (3): SphereMap, OrbitTest, SphereMapTest

### Community 98 - "ClientShips.java"
Cohesion: 0.14
Nodes (3): ClientShips, Entry, MinecraftMixin

### Community 103 - "net.minecraft.world.level.block.Block"
Cohesion: 0.08
Nodes (7): OxygenCandleItem, OxygenGeneratorBlock, ServerPlayerGameModeMixin, PortBlock, FuelTankBlock, JumpDriveBlock, CleopatraAltarBlock

### Community 108 - "DustParticles.java"
Cohesion: 0.06
Nodes (15): DustParticles, Cloud, Grain, Swirl, DustStormFx, Devil, Howl, LavaParticles (+7 more)

### Community 115 - "org.jspecify.annotations.Nullable"
Cohesion: 0.09
Nodes (4): SolarPanelBlock, BlockEntity, NavComputerBlock, NavComputerBlockEntity

### Community 119 - "com.geckolib.animatable.instance.AnimatableInstanceCache"
Cohesion: 0.14
Nodes (3): Entity, JumpDriveBlockEntity, Entity

### Community 120 - ".SpaceRSClient"
Cohesion: 0.23
Nodes (3): SpaceRSClient, GeoEntityRenderer<T, EntityRenderState>, GeoBlockRenderer<T, BlockEntityRenderState>

### Community 122 - "net.minecraft.world.entity.LivingEntity"
Cohesion: 0.11
Nodes (3): AshClump, Ember, Shard

### Community 127 - "net.minecraft.core.BlockPos"
Cohesion: 0.06
Nodes (5): GeneratorBlock, RigBlock, CoreSummonerBlock, DustWebBlock, SealBlock

## Knowledge Gaps
- **168 isolated node(s):** `ACCENT`, `AIR`, `BARREL`, `BARS`, `BED_FOOT` (+163 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 534 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **82 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Content` connect `Content.java` to `net.minecraft.world.phys.Vec3`, `GantryBlockEntity`, `Override`, `ShieldFx.java`, `GantryRenderer.java`, `net.minecraft.util.RandomSource`, `net.minecraft.sounds.SoundEvent`, `identifier`, `Core`, `MercuryMob.java`, `net.minecraft.world.item.ItemStack`, `net.minecraft.network.codec.StreamCodec`, `ServerTests.java`, `Override`, `SpaceSuitItem.java`, `com.mojang.serialization.MapCodec`, `GeneratorBlockEntity.java`, `CleopatraGuardian`, `Override`, `Shipyard.java`, `AcidVentBlock.java`, `net.minecraft.world.entity.player.Inventory`, `ShipHud.java`, `net.minecraft.world.phys.shapes.VoxelShape`, `ElectrolyzerScreen`, `net.minecraft.world.level.Level`, `SpaceRSClient.java`, `net.minecraft.network.chat.Component`, `ElectrolyzerBlockEntity.java`, `SulfurMine.java`, `net.minecraft.world.entity.EntityType`, `Override`, `GantryBlock`, `net.neoforged.neoforge.registries.DeferredHolder`, `net.minecraft.world.level.material.Fluid`, `ClientShips.java`, `net.minecraft.world.level.block.Block`, `DustParticles.java`, `CrudeOilBlock.java`, `org.jspecify.annotations.Nullable`, `OxygenGeneratorBlockEntity.java`, `net.minecraft.world.entity.LivingEntity`, `de.spacers.life.SpaceSuitItem`, `net.minecraft.core.BlockPos`?**
  _High betweenness centrality (0.120) - this node is a cross-community bridge._
- **What connects `ACCENT`, `AIR`, `BARREL` to the rest of the system?**
  _168 weakly-connected nodes found - possible missing edges._
- **Should `Art` be split into smaller, more focused modules?**
  _Cohesion score 0.05263157894736842 - nodes in this community are weakly interconnected._
- **Why does `Art` connect `Art` to `assertequals`, `CloudStationLayout`?**
  _High betweenness centrality (0.030) - this node is a cross-community bridge._
- **Should `org.spongepowered.asm.mixin.Mixin` be split into smaller, more focused modules?**
  _Cohesion score 0.11290322580645161 - nodes in this community are weakly interconnected._
- **Why does `CloudStationLayout` connect `CloudStationLayout` to `Art`, `Art`, `.postProcess`, `IceStationLayout`?**
  _High betweenness centrality (0.020) - this node is a cross-community bridge._
- **Should `GantryBlockEntity` be split into smaller, more focused modules?**
  _Cohesion score 0.1282051282051282 - nodes in this community are weakly interconnected._