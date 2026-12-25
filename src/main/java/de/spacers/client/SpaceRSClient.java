package de.spacers.client;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import de.spacers.Content;
import de.spacers.mob.GanymedeMob;
import de.spacers.mob.IoMob;
import de.spacers.SpaceRS;
import de.spacers.ship.CockpitBlock;
import de.spacers.ship.HeatShieldPayload;
import de.spacers.ship.PilotPayload;
import de.spacers.ship.TransitionPayload;
import net.minecraft.client.renderer.block.FluidModel;
import com.geckolib.renderer.GeoBlockRenderer;
import com.geckolib.renderer.GeoEntityRenderer;
import de.spacers.world.CoreTrophyBlock;
import de.spacers.oil.RigBlockEntity;
import de.spacers.power.ElectrolyzerBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import com.geckolib.renderer.layer.GeoRenderLayer;
import com.geckolib.renderer.layer.builtin.AutoGlowingGeoLayer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import com.geckolib.animatable.GeoAnimatable;
import de.spacers.mob.Core;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import net.neoforged.neoforge.client.event.RegisterRenderPipelinesEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.fluid.FluidTintSource;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import de.spacers.ship.ShipsPayload;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ExtractBlockOutlineRenderStateEvent;
import net.neoforged.neoforge.client.event.ExtractLevelRenderStateEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.network.event.RegisterClientPayloadHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = SpaceRS.MODID, dist = Dist.CLIENT)
public class SpaceRSClient {
    public SpaceRSClient(IEventBus modBus) {
        modBus.addListener((RegisterClientPayloadHandlersEvent e) -> {
            e.register(ShipsPayload.TYPE, ClientShips::receive);
            e.register(PilotPayload.TYPE, ShipHud::receive);
            e.register(TransitionPayload.TYPE, ShipHud::receiveTransition);
            e.register(HeatShieldPayload.TYPE, ShieldFx::receive);
            e.register(de.spacers.world.HarbourLight.Payload.TYPE, HarbourLightFx::receive);
            e.register(de.spacers.ship.EnginePayload.TYPE, EngineSound::receive);
            e.register(de.spacers.ship.GantryPreviewPayload.TYPE, GantryHologram::receive);
            e.register(de.spacers.oil.SurveyPayload.TYPE, SurveyScreen::receive);
            e.register(de.spacers.power.MachinePayload.TYPE, MachineScreen::receive);
        });
        modBus.addListener((EntityRenderersEvent.RegisterRenderers e) -> {
            e.registerEntityRenderer(Content.SEAT.get(), NoopRenderer::new);
            e.registerEntityRenderer(Content.WINCH_CAGE.get(), ctx -> new WinchCageRenderer(ctx, Content.WINCH_CAGE.get()));
            e.registerEntityRenderer(Content.DIVING_BELL.get(), ctx -> new WinchCageRenderer(ctx, Content.DIVING_BELL.get()));
            e.registerEntityRenderer(Content.DRIFT_ROCK.get(), DriftRockRenderer::new);
            e.registerEntityRenderer(Content.SHARD.get(), ThrownItemRenderer::new);
            // moon dungeon (17l: lively like the Mars creatures)
            e.registerEntityRenderer(Content.REGOLITH_MITE.get(), ctx -> new LivelyRenderer<>(ctx, Content.REGOLITH_MITE.get(), "head", "body", false));
            e.registerEntityRenderer(Content.BASALT_GUARDIAN.get(), ctx -> new LivelyRenderer<>(ctx, Content.BASALT_GUARDIAN.get(), "head", "body", false));
            // the core and its satellites light themselves, so their plates show shape in the dark dome; the core flinches when hit
            e.registerEntityRenderer(Content.CORE.get(), ctx -> new LivelyRenderer<Core>(ctx, Content.CORE.get(), null, "body", false) {
                @Override
                protected int getBlockLightLevel(Core core, BlockPos pos) {
                    return 15;
                }
            });
            e.registerEntityRenderer(Content.SATELLITE.get(), ctx -> glowing(ctx, Content.SATELLITE.get(), true));
            e.registerEntityRenderer(Content.SHADOW_SHARD.get(), ctx -> new LivelyRenderer<>(ctx, Content.SHADOW_SHARD.get(), null, "body", false));
            e.registerBlockEntityRenderer(Content.CORE_TROPHY_BE.get(), SpaceRSClient::trophy);
            e.registerBlockEntityRenderer(Content.PUMPJACK_BE.get(), ctx -> rig(ctx, Content.PUMPJACK_BE.get()));
            e.registerBlockEntityRenderer(Content.REFINERY_BE.get(), ctx -> rig(ctx, Content.REFINERY_BE.get()));
            e.registerBlockEntityRenderer(Content.SEISMIC_STATION_BE.get(), ctx -> rig(ctx, Content.SEISMIC_STATION_BE.get()));
            e.registerBlockEntityRenderer(Content.GEOTHERMAL_GENERATOR_BE.get(), GeothermalRenderer::new);
            e.registerBlockEntityRenderer(Content.ELECTROLYZER_BE.get(), ElectrolyzerRenderer::new);
            e.registerBlockEntityRenderer(Content.GANTRY_BE.get(), GantryRenderer::new);
            e.registerBlockEntityRenderer(Content.JUMP_DRIVE_BE.get(), ctx -> new GeoBlockRenderer<>(ctx, Content.JUMP_DRIVE_BE.get()));
            e.registerBlockEntityRenderer(Content.COCKPIT_BE.get(), SpaceRSClient::cockpit);
            // the wisp's heart shines through its crystal, the wraith is half see-through dust
            e.registerEntityRenderer(Content.SELENITE_WISP.get(), ctx -> new LivelyRenderer<>(ctx, Content.SELENITE_WISP.get(), null, "core", true));
            e.registerEntityRenderer(Content.DUST_WRAITH.get(), ctx -> new LivelyRenderer<>(ctx, Content.DUST_WRAITH.get(), "head", "body", true));
            // Mars cave life (Teil 13c): heads follow, attacks snap, hits flinch; the rime drifter is see-through ice
            e.registerEntityRenderer(Content.RUST_CRAWLER.get(), ctx -> new LivelyRenderer<>(ctx, Content.RUST_CRAWLER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.TUBE_WORM.get(), ctx -> new LivelyRenderer<>(ctx, Content.TUBE_WORM.get(), "head", "seg1", false));
            e.registerEntityRenderer(Content.DUST_WEAVER.get(), ctx -> new LivelyRenderer<>(ctx, Content.DUST_WEAVER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.AIR_NEWT.get(), ctx -> new LivelyRenderer<>(ctx, Content.AIR_NEWT.get(), "head", "body", false));
            // after giving glowstone dust the moth's veins only smoulder
            e.registerEntityRenderer(Content.GLOW_MOTH.get(), ctx -> new LivelyRenderer<>(ctx, Content.GLOW_MOTH.get(), "head", "body", false,
                    moth -> moth.isSpent() ? "_dim" : ""));
            e.registerEntityRenderer(Content.RIME_DRIFTER.get(), ctx -> new LivelyRenderer<>(ctx, Content.RIME_DRIFTER.get(), null, "bell", true));
            // Phobos and Deimos (Teil 13f): the boulder roller turns its whole body, the hopper its head
            e.registerEntityRenderer(Content.BOULDER_ROLLER.get(), ctx -> new LivelyRenderer<>(ctx, Content.BOULDER_ROLLER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.DUST_HOPPER.get(), ctx -> new LivelyRenderer<>(ctx, Content.DUST_HOPPER.get(), "head", "body", false));
            // cooled down in the night: the embers between its bands only smoulder
            e.registerEntityRenderer(Content.GLOW_BURROWER.get(), ctx -> new LivelyRenderer<>(ctx, Content.GLOW_BURROWER.get(), "head", "body", false,
                    b -> b.isCooled() ? "_dim" : ""));
            e.registerEntityRenderer(Content.CLIFF_STRIDER.get(), ctx -> new LivelyRenderer<>(ctx, Content.CLIFF_STRIDER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.ASH_SPITTER.get(), ctx -> new LivelyRenderer<>(ctx, Content.ASH_SPITTER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.GRAPHITE_EATER.get(), ctx -> new LivelyRenderer<>(ctx, Content.GRAPHITE_EATER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.HOLLOW_SNAIL.get(), ctx -> new LivelyRenderer<>(ctx, Content.HOLLOW_SNAIL.get(), "head", "body", false));
            // Venus (Teil 13o): the jelly is see-through, the slinger's tongue reaches its prey, the hidden lurker lies square
            e.registerEntityRenderer(Content.CLOUD_JELLY.get(), ctx -> new LivelyRenderer<>(ctx, Content.CLOUD_JELLY.get(), null, "bell", true));
            e.registerEntityRenderer(Content.GLOW_RAY.get(), ctx -> new LivelyRenderer<>(ctx, Content.GLOW_RAY.get(), "head", "body", false));
            e.registerEntityRenderer(Content.LAVA_SLINGER.get(), SlingerRenderer::new);
            e.registerEntityRenderer(Content.CREVICE_LURKER.get(), ctx -> new LivelyRenderer<>(ctx, Content.CREVICE_LURKER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.ACID_RUNNER.get(), ctx -> new LivelyRenderer<>(ctx, Content.ACID_RUNNER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.RIFT_BROOD.get(), ctx -> new LivelyRenderer<>(ctx, Content.RIFT_BROOD.get(), "head", "body", false));
            e.registerEntityRenderer(Content.FROST_EATER.get(), ctx -> new LivelyRenderer<>(ctx, Content.FROST_EATER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.ASH_CLUMP.get(), ctx -> new ThrownItemRenderer<>(ctx, 1.2f, true));
            // the cracks glow stronger with each phase
            e.registerEntityRenderer(Content.COLOSSUS.get(), ctx -> new LivelyRenderer<>(ctx, Content.COLOSSUS.get(), "head", "body", false,
                    c -> c.getPhase() == 1 ? "_cool" : c.getPhase() == 3 ? "_hot" : ""));
            // drawn 1.6 times its model size: a giant mantis (tools/textures.py, cleopatra_guardian)
            e.registerEntityRenderer(Content.CLEOPATRA_GUARDIAN.get(), ctx -> new LivelyRenderer<>(ctx, Content.CLEOPATRA_GUARDIAN.get(), "head", "body", false).withScale(1.6f));
            // drawn 4 times its model size: a giant gas bag (tools/textures.py, floater)
            e.registerEntityRenderer(Content.FLOATER.get(), ctx -> new LivelyRenderer<>(ctx, Content.FLOATER.get(), null, "body", false).withScale(4f));
            e.registerEntityRenderer(Content.SINKLING.get(), ctx -> new LivelyRenderer<>(ctx, Content.SINKLING.get(), null, "body", true));
            e.registerEntityRenderer(Content.CLOUD_HUNTER.get(), ctx -> new LivelyRenderer<>(ctx, Content.CLOUD_HUNTER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.DEEP_EATER.get(), ctx -> new LivelyRenderer<>(ctx, Content.DEEP_EATER.get(), "head", "body", false));
            // uncharged the eel's stripes only smoulder (lightning_eel_dim.png)
            e.registerEntityRenderer(Content.LIGHTNING_EEL.get(), ctx -> new LivelyRenderer<>(ctx, Content.LIGHTNING_EEL.get(), "head", "body", false,
                    eel -> eel.isCharged() ? "" : "_dim"));
            e.registerEntityRenderer(Content.ICE_SWARMER.get(), ctx -> new LivelyRenderer<>(ctx, Content.ICE_SWARMER.get(), "head", "body", true));
            e.registerEntityRenderer(Content.AURORA_WRAITH.get(), ctx -> new LivelyRenderer<>(ctx, Content.AURORA_WRAITH.get(), "head", "body", true));
            // drawn 6 times its model size, wings far past its body box; the storm organs only smoulder before phase 3
            e.registerEntityRenderer(Content.STORM_LEVIATHAN.get(), ctx -> new LivelyRenderer<de.spacers.mob.StormLeviathan>(ctx, Content.STORM_LEVIATHAN.get(),
                    "head", "body", false, s -> s.getPhase() == 3 ? "" : "_dim") {
                @Override
                protected AABB getBoundingBoxForCulling(de.spacers.mob.StormLeviathan s, float partialTick) {
                    return super.getBoundingBoxForCulling(s, partialTick).inflate(14, 3, 14);
                }
            }.withScale(6f));
            e.registerEntityRenderer(Content.GAS_LEECH.get(), ctx -> new LivelyRenderer<>(ctx, Content.GAS_LEECH.get(), "head", "body", true));
            // Callisto (13zc): folded, the knob lurker's eyes are dark (knob_lurker_dim.png)
            e.registerEntityRenderer(Content.KNOB_LURKER.get(), ctx -> new LivelyRenderer<>(ctx, Content.KNOB_LURKER.get(), "head", "body", false,
                    k -> k.isFolded() ? "_dim" : ""));
            e.registerEntityRenderer(Content.MIRROR_BEETLE.get(), ctx -> new LivelyRenderer<>(ctx, Content.MIRROR_BEETLE.get(), "head", "body", false));
            e.registerEntityRenderer(Content.FROST_TICK.get(), ctx -> new LivelyRenderer<>(ctx, Content.FROST_TICK.get(), "head", "body", false));
            e.registerEntityRenderer(Content.CRATER_LEAPER.get(), ctx -> new LivelyRenderer<>(ctx, Content.CRATER_LEAPER.get(), "head", "body", false));
            e.registerEntityRenderer(Content.VENT_KRAKEN.get(), KrakenRenderer::new);
            e.registerEntityRenderer(Content.RIVETLING.get(), ctx -> new LivelyRenderer<>(ctx, Content.RIVETLING.get(), null, "head", false).pitching("body"));
            e.registerEntityRenderer(Content.FOLD_CRANE.get(), ctx -> tall(ctx, Content.FOLD_CRANE.get(), null, "keel", false, 2, 1).pitching("body").withScale(1.15f));
            e.registerEntityRenderer(Content.MIRROR_IMAGE.get(), ctx -> tall(ctx, Content.MIRROR_IMAGE.get(), null, "chest", false, 2.5, 0.5));
            e.registerEntityRenderer(Content.TOPPLER.get(), ctx -> tall(ctx, Content.TOPPLER.get(), "neck", "heart", false, 7, 4).rolling("roll", de.spacers.mob.Toppler::spin).withScale(2f));
            e.registerEntityRenderer(Content.ORGANIST.get(), OrganistRenderer::new);
            e.registerEntityRenderer(Content.ORGANIST_HAND.get(), ctx -> new LivelyRenderer<>(ctx, Content.ORGANIST_HAND.get(), null, "h0", false).withScale(3f));
            // Europa (13zi): the jelly goes dark in the kraken's ink, hunter and eel tip over along their way
            e.registerEntityRenderer(Content.LANTERN_JELLY.get(), ctx -> new LivelyRenderer<>(ctx, Content.LANTERN_JELLY.get(), null, "spin", true,
                    j -> j.isDark() ? "_dim" : ""));
            e.registerEntityRenderer(Content.VENT_CRAB.get(), ctx -> new LivelyRenderer<>(ctx, Content.VENT_CRAB.get(), null, "body", false));
            e.registerEntityRenderer(Content.ECHO_HUNTER.get(), ctx -> new LivelyRenderer<>(ctx, Content.ECHO_HUNTER.get(), null, "core", false).pitching("body"));
            e.registerEntityRenderer(Content.RIFT_EEL.get(), ctx -> new LivelyRenderer<>(ctx, Content.RIFT_EEL.get(), null, "chain", false).pitching("body"));
            e.registerEntityRenderer(Content.PLUME_COLONY.get(), ctx -> new LivelyRenderer<>(ctx, Content.PLUME_COLONY.get(), null, "mound", false));
            // Io (13zl): the raft's seams flare when it is hungry, a star gone cold is grey
            e.registerEntityRenderer(Content.CRUST_RAFT.get(), ctx -> new LivelyRenderer<>(ctx, Content.CRUST_RAFT.get(), null, "body", false, r -> r.flares() ? "_hot" : ""));
            e.registerEntityRenderer(Content.NEEDLE_WALKER.get(), NeedleRenderer::new);
            e.registerEntityRenderer(Content.EMBER_STAR.get(), ctx -> new LivelyRenderer<>(ctx, Content.EMBER_STAR.get(), null, "hub", false,
                    s -> s.state() == IoMob.EmberStar.STONE ? "_dim" : ""));
            e.registerEntityRenderer(Content.CINDER_HOOP.get(), ctx -> new LivelyRenderer<>(ctx, Content.CINDER_HOOP.get(), null, "body", false).rolling("wheel", IoMob.CinderHoop::turned));
            // Ganymede: lying in wait, a swarm's magnet and a slab's eyes hardly glow
            e.registerEntityRenderer(Content.RIFT_SPANNER.get(), SpannerRenderer::new);
            e.registerEntityRenderer(Content.FILING_SWARM.get(), ctx -> new LivelyRenderer<>(ctx, Content.FILING_SWARM.get(), null, "core", false,
                    s -> s.state() == GanymedeMob.FilingSwarm.HEAP ? "_dim" : "").pitching("body"));
            e.registerEntityRenderer(Content.TIPPING_SLAB.get(), ctx -> new LivelyRenderer<GanymedeMob.TippingSlab>(ctx, Content.TIPPING_SLAB.get(), null, "belly", false,
                    s -> s.state() == GanymedeMob.TippingSlab.LIE ? "_dim" : "") {
                @Override
                protected net.minecraft.world.phys.AABB getBoundingBoxForCulling(GanymedeMob.TippingSlab slab, float partialTick) {
                    return super.getBoundingBoxForCulling(slab, partialTick).inflate(4); // on its back it lies behind its place
                }
            });
            e.registerEntityRenderer(Content.LIGHT_KITE.get(), KiteRenderer::new);
            // Saturn's rings: a spent fan goes dark, the bolas turns as the server has it
            e.registerEntityRenderer(Content.SHEPHERD_MOON.get(), ctx -> new LivelyRenderer<de.spacers.mob.RingMob.ShepherdMoon>(ctx, Content.SHEPHERD_MOON.get(), "moon", "moon", true) {
                @Override
                protected net.minecraft.world.phys.AABB getBoundingBoxForCulling(de.spacers.mob.RingMob.ShepherdMoon m, float partialTick) {
                    return super.getBoundingBoxForCulling(m, partialTick).inflate(1.5); // its ring
                }
            }.withScale(0.8f));
            e.registerEntityRenderer(Content.BOLAS.get(), BolasRenderer::new);
            e.registerEntityRenderer(Content.SPOKE_FAN.get(), ctx -> new LivelyRenderer<de.spacers.mob.RingMob.SpokeFan>(ctx, Content.SPOKE_FAN.get(), null, "knob", false,
                    f -> f.state() == de.spacers.mob.RingMob.SpokeFan.SPENT ? "_dim" : "") {
                @Override
                protected net.minecraft.world.phys.AABB getBoundingBoxForCulling(de.spacers.mob.RingMob.SpokeFan f, float partialTick) {
                    return super.getBoundingBoxForCulling(f, partialTick).inflate(2);
                }
            });
            e.registerEntityRenderer(Content.HELMLING.get(), ctx -> new LivelyRenderer<>(ctx, Content.HELMLING.get(), "helmet", "body", true));
            // Titan: tall sails and horns are seen before the body is
            e.registerEntityRenderer(Content.DUNE_SKIFF.get(), ctx -> tall(ctx, Content.DUNE_SKIFF.get(), "neck", "hull", true, 1.5, 4.5));
            e.registerEntityRenderer(Content.SAMARA.get(), ctx -> tall(ctx, Content.SAMARA.get(), null, "seed", false, 3, 1).withScale(0.9f));
            e.registerEntityRenderer(Content.CANYON_PIPER.get(), ctx -> tall(ctx, Content.CANYON_PIPER.get(), null, "bag", false, 2, 4).withScale(1.25f));
            e.registerEntityRenderer(Content.MAGIC_ISLAND.get(), IslandRenderer::new);
            e.registerEntityRenderer(Content.SPARK_TRAIN.get(), TrainRenderer::new);
            e.registerEntityRenderer(Content.EMBER.get(), ctx -> new ThrownItemRenderer<>(ctx, 1.5f, true));
        });
        modBus.addListener(SuitPanel::register);
        modBus.addListener((EntityRenderersEvent.AddLayers e) -> {
            for (var skin : e.getSkins()) {
                AvatarRenderer<AbstractClientPlayer> r = e.getPlayerRenderer(skin);
                if (r != null) r.addLayer(new JetpackLayer(r));
            }
        });
        modBus.addListener((RegisterMenuScreensEvent e) -> {
            e.register(Content.NAV_MENU.get(), NavScreen::new);
            e.register(Content.TANK_MENU.get(), TankScreen::new);
            e.register(Content.ELECTROLYZER_MENU.get(), ElectrolyzerScreen::new);
        });
        modBus.addListener((RegisterKeyMappingsEvent e) -> {
            e.registerCategory(ShipHud.CATEGORY);
            e.register(ShipHud.ASSIST);
            e.register(ShipHud.TRAVEL);
            e.register(ShipHud.AUTOPILOT);
            e.register(ShipHud.JUMP);
            e.register(ShipHud.NOSE_DOWN);
            e.register(ShipHud.NOSE_UP);
            e.register(ShipHud.ROLL_LEFT);
            e.register(ShipHud.ROLL_RIGHT);
        });
        modBus.addListener((RegisterGuiLayersEvent e) -> {
            e.registerAbove(VanillaGuiLayers.EFFECTS, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "ship_hud"), ShipHud::render);
            e.registerAbove(VanillaGuiLayers.EFFECTS, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "oxygen"), ShipHud::renderOxygen);
            e.registerAboveAll(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "transition"), ShipHud::renderFade);
            e.registerAbove(VanillaGuiLayers.CAMERA_OVERLAYS, Identifier.fromNamespaceAndPath(SpaceRS.MODID, "dust_storm"), DustStormFx::overlay);
        });
        modBus.addListener((RegisterRenderPipelinesEvent e) -> {
            e.registerPipeline(DustParticles.PIPELINE);
            e.registerPipeline(LavaParticles.PIPELINE);
            e.registerPipeline(LavaParticles.ASH_PIPELINE);
            e.registerPipeline(LavaParticles.GAS_PIPELINE);
            e.registerPipeline(ShieldFx.PIPELINE);
            e.registerPipeline(SystemRenderer.PIPELINE);
            e.registerPipeline(SystemRenderer.DEPTH_PIPELINE);
            e.registerPipeline(SystemRenderer.GLOW_PIPELINE);
            e.registerOitPipelineSet(DustParticles.OIT);
            e.registerOitPipelineSet(LavaParticles.ASH_OIT);
        });
        modBus.addListener((RegisterParticleProvidersEvent e) -> {
            e.registerSpriteSet(Content.DUST_GRAIN.get(), DustParticles::grain);
            e.registerSpriteSet(Content.DUST_CLOUD.get(), DustParticles::cloud);
            e.registerSpriteSet(Content.DUST_SWIRL.get(), DustParticles::swirl);
            e.registerSpriteSet(Content.SPOKE_DUST.get(), DustParticles::spoke);
            e.registerSpriteSet(Content.METHANE_DROP.get(), TitanSkyFx::drop);
            e.registerSpriteSet(Content.HELIUM_DROP.get(), SaturnSkyFx::drop);
            e.registerSpriteSet(Content.CLOUD_SHRED.get(), DustParticles::shred);
            e.registerSpriteSet(Content.DIAMOND_DROP.get(), UranusSkyFx::gem);
            e.registerSpriteSet(Content.LAVA_BLOB.get(), LavaParticles::blob);
            e.registerSpecial(Content.LAVA_FOUNTAIN.get(), LavaParticles.FOUNTAIN);
            e.registerSpriteSet(Content.ASH_PLUME.get(), LavaParticles::plume);
            e.registerSpriteSet(Content.GAS_PLUME.get(), LavaParticles::umbrella);
        });
        modBus.addListener((RegisterFluidModelsEvent e) -> {
            e.register(fluid("fuel"), Content.FUEL, Content.FLOWING_FUEL);
            e.register(fluid("crude_oil"), Content.CRUDE_OIL, Content.FLOWING_CRUDE_OIL);
            e.register(fluid("hydrogen"), Content.HYDROGEN, Content.FLOWING_HYDROGEN);
            e.register(fluid("methane"), Content.METHANE, Content.FLOWING_METHANE);
            e.register(fluid("oxygen"), Content.LIQUID_OXYGEN, Content.FLOWING_OXYGEN);
        });
        NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post e) -> {
            ClientShips.tick();
            ShipHud.tick();
            DustStormFx.tick();
            VenusSkyFx.tick();
            SpokeFx.tick();
            TitanSkyFx.tick();
            SaturnSkyFx.tick();
            UranusSkyFx.tick();
            ShieldFx.tick();
            GantryHologram.tick();
        });
        NeoForge.EVENT_BUS.addListener(TankScreen::onInit);
        NeoForge.EVENT_BUS.addListener(SpaceRSClient::storedTooltip);
        NeoForge.EVENT_BUS.addListener(DustStormFx::fog);
        NeoForge.EVENT_BUS.addListener(DustStormFx::fogColor);
        NeoForge.EVENT_BUS.addListener(VenusSkyFx::fog);
        NeoForge.EVENT_BUS.addListener(VenusSkyFx::fogColor);
        NeoForge.EVENT_BUS.addListener(JupiterSkyFx::fog);
        NeoForge.EVENT_BUS.addListener(JupiterSkyFx::fogColor);
        NeoForge.EVENT_BUS.addListener(TitanSkyFx::fog);
        NeoForge.EVENT_BUS.addListener(TitanSkyFx::fogColor);
        NeoForge.EVENT_BUS.addListener(SaturnSkyFx::fog);
        NeoForge.EVENT_BUS.addListener(SaturnSkyFx::fogColor);
        NeoForge.EVENT_BUS.addListener(UranusSkyFx::fog);
        NeoForge.EVENT_BUS.addListener(UranusSkyFx::fogColor);
        NeoForge.EVENT_BUS.addListener(RingSky::fog);
        NeoForge.EVENT_BUS.addListener(SpokeFx::fog);
        NeoForge.EVENT_BUS.addListener(SpokeFx::fogColor);
        NeoForge.EVENT_BUS.addListener((ExtractLevelRenderStateEvent e) -> {
            ShipRenderer.extract(e);
            SystemRenderer.extract(e);
            JupiterSkyFx.extract(e);
            SaturnSkyFx.extract(e);
            ShieldFx.extract(e);
        });
        NeoForge.EVENT_BUS.addListener((SubmitCustomGeometryEvent e) -> {
            SystemRenderer.submit(e);
            TitanSkyFx.submit(e);
            UranusSkyFx.submit(e);
            JupiterSkyFx.submit(e);
            SaturnSkyFx.submit(e);
            SpokeFx.submit(e);
            ShipRenderer.submit(e);
            ShieldFx.submit(e);
            HarbourLightFx.submit(e);
            GantryHologram.submit(e);
        });
        NeoForge.EVENT_BUS.addListener((ExtractBlockOutlineRenderStateEvent e) -> ShipRenderer.outline(e));
    }

    private static FluidModel.Unbaked fluid(String name) {
        return new FluidModel.Unbaked(new Material(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "block/" + name + "_still"), false),
                new Material(Identifier.fromNamespaceAndPath(SpaceRS.MODID, "block/" + name + "_flow"), false), null,
                (FluidTintSource) state -> 0xFFFFFFFF);
    }

    /**
     * Formed pumpjack, refinery or seismic station: the whole machine from its controller (GeckoLib, turned by the controller's facing),
     * lights full bright (glow mask); visible while any part of the machine is on screen.
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    /** A creature that reaches far out of its box: {@code wide} blocks to all sides, {@code high} above. */
    private static <T extends net.minecraft.world.entity.LivingEntity & com.geckolib.animatable.GeoAnimatable> LivelyRenderer<T> tall(EntityRendererProvider.Context ctx,
            net.minecraft.world.entity.EntityType<? extends T> type, String head, String root, boolean translucent, double wide, double high) {
        return new LivelyRenderer<T>(ctx, type, head, root, translucent) {
            @Override
            protected net.minecraft.world.phys.AABB getBoundingBoxForCulling(T mob, float partialTick) {
                return super.getBoundingBoxForCulling(mob, partialTick).inflate(wide).expandTowards(0, high, 0);
            }
        };
    }

    private static <T extends RigBlockEntity> GeoBlockRenderer<T, BlockEntityRenderState> rig(BlockEntityRendererProvider.Context ctx, BlockEntityType<T> type) {
        var r = new GeoBlockRenderer<T, BlockEntityRenderState>(ctx, type) {
            @Override
            public AABB getRenderBoundingBox(T be) {
                return new AABB(be.getBlockPos()).inflate(3, 0, 3).expandTowards(0, 4, 0);
            }

            /** Only the formed machine: until then the controller and the casings are blocks of their own. */
            @Override
            public boolean shouldRender(T be, Vec3 camera) {
                return be.getBlockState().getValue(ElectrolyzerBlock.FORMED) && super.shouldRender(be, camera);
            }
        };
        return r.withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(r));
    }

    /** The cockpit's attitude ball, lit (glow mask); the rest of the cockpit is its block model. */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static GeoBlockRenderer<CockpitBlock.Entity, BlockEntityRenderState> cockpit(BlockEntityRendererProvider.Context ctx) {
        var r = new GeoBlockRenderer<CockpitBlock.Entity, BlockEntityRenderState>(ctx, Content.COCKPIT_BE.get());
        return r.withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(r));
    }

    /** Trophy of the core: GeckoLib block, joints and heart drawn full bright (textures/block/core_trophy_glowmask.png). */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static GeoBlockRenderer<CoreTrophyBlock.Entity, BlockEntityRenderState> trophy(BlockEntityRendererProvider.Context ctx) {
        var r = new GeoBlockRenderer<CoreTrophyBlock.Entity, BlockEntityRenderState>(ctx, Content.CORE_TROPHY_BE.get());
        return r.withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(r));
    }

    /**
     * GeckoLib mob whose glow mask (textures/entity/<id>_glowmask.png) is drawn full bright: the satellite.
     * Self-lit ones get block light 15 everywhere (like the blaze).
     */
    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <T extends Entity & GeoAnimatable> GeoEntityRenderer<T, EntityRenderState> glowing(EntityRendererProvider.Context ctx, EntityType<T> type, boolean lit) {
        var r = new GeoEntityRenderer<T, EntityRenderState>(ctx, type) {
            @Override
            protected int getBlockLightLevel(T entity, BlockPos pos) {
                return lit ? 15 : super.getBlockLightLevel(entity, pos);
            }
        };
        // raw: GeckoLib's mixin makes every render state a GeoRenderState at runtime, the compile classpath does not see it
        return r.withRenderLayer((GeoRenderLayer) new AutoGlowingGeoLayer(r));
    }

    /** What a broken tank, battery or machine still holds (its stored_* components), so full and empty items differ visibly; the gas scoop's hint. */
    private static void storedTooltip(ItemTooltipEvent e) {
        for (var c : List.of(Content.STORED_ENERGY, Content.STORED_WATER, Content.STORED_FUEL, Content.STORED_HYDROGEN, Content.STORED_OXYGEN, Content.STORED_OIL, Content.STORED_METHANE)) {
            Integer v = e.getItemStack().get(c.get());
            if (v != null) e.getToolTip().add(Component.translatable("tooltip.spacers." + c.getId().getPath(), String.format("%,d", v))
                    .withStyle(ChatFormatting.GRAY));
        }
        if (e.getItemStack().is(Content.KRAKEN_LURE.get())) e.getToolTip().add(Component.translatable("item.spacers.kraken_lure.tip").withStyle(ChatFormatting.GRAY));
        if (e.getItemStack().is(Content.GAS_SCOOP.asItem())) e.getToolTip().add(Component.translatable("block.spacers.gas_scoop.tip").withStyle(ChatFormatting.GRAY));
        if (e.getItemStack().is(Content.LIGHTNING_COLLECTOR.asItem())) e.getToolTip().add(Component.translatable("block.spacers.lightning_collector.tip").withStyle(ChatFormatting.GRAY));
    }
}
