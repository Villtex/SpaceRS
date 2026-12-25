package de.spacers.oil;

import com.geckolib.animatable.GeoBlockEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;

import de.spacers.Content;
import de.spacers.platform.EnergyStore;
import de.spacers.platform.FluidStore;
import de.spacers.platform.Ports;
import java.util.List;

import org.jspecify.annotations.Nullable;

import de.spacers.power.ElectrolyzerBlock;
import de.spacers.power.Multiblock;
import net.minecraft.sounds.SoundSource;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/**
 * Pumpjack, refinery, seismic station or geothermal generator ({@link RigBlock}): power and a crude oil tank, the check of its structure, its running light and
 * its GeckoLib animation ("run" while {@code LIT}).
 */
public abstract class RigBlockEntity extends BlockEntity implements GeoBlockEntity {
    protected static final int CAPACITY = 8_000;
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("run");

    protected final EnergyStore energy = store();
    public final FluidStore oil = input();
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    protected RigBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    /** The machine's power store: takes power in unless it makes some. */
    protected EnergyStore store() {
        return store(200, 0);
    }

    protected final EnergyStore store(int in, int out) {
        return new EnergyStore(20_000, in, out, this::setChanged);
    }

    /** The tank of its oil port. */
    protected FluidStore input() {
        return tank(Content.CRUDE_OIL.get());
    }

    /** A tank for any of {@code fluids}, one at a time. */
    protected final FluidStore tank(Fluid... fluids) {
        return new FluidStore(CAPACITY, this::setChanged, fluids);
    }

    /** The name of what is in {@code tank}, of {@code usual} if it is empty. */
    static Component name(FluidStore tank, Fluid usual) {
        return (tank.amount() == 0 ? usual : tank.fluid()).defaultFluidState().createLegacyBlock().getBlock().getName();
    }

    /** Takes {@code cost} FE if there is that much. */
    protected boolean use(int cost) {
        int e = energy.amount();
        if (e < cost) return false;
        energy.set(e - cost);
        return true;
    }

    /** One tick of work of the formed machine; whether it ran. */
    protected abstract boolean work(ServerLevel level);

    /** What the formed machine holds, for its controller's overlay. */
    Component status() {
        return Component.empty();
    }

    /** Something used on the formed controller; whether it took it. */
    boolean insert(ItemStack stack, Player player) {
        return false;
    }

    /** Used with an empty hand on the formed controller: shows what it holds. */
    protected void open(ServerPlayer player) {
        player.sendOverlayMessage(status());
    }

    /** The layout letters of the ports. */
    protected abstract String ports();

    /** Its working sound, played again each time it ends (after {@link #soundTicks}) while the machine runs. */
    protected abstract SoundEvent sound();

    int soundTicks() {
        return 40;
    }

    static void tick(Level level, BlockPos pos, BlockState state, RigBlockEntity be) {
        state = ((RigBlock) state.getBlock()).shape.update(level, pos, state, be.ports(), true);
        boolean on = state.getValue(ElectrolyzerBlock.FORMED) && be.work((ServerLevel) level);
        // on at once, off only once a second: a machine short of power does not flicker
        if (state.getValue(BlockStateProperties.LIT) != on && (on || (level.getGameTime() + pos.hashCode()) % 20 == 0))
            level.setBlock(pos, state.setValue(BlockStateProperties.LIT, on), Block.UPDATE_CLIENTS);
        if (on && level.getGameTime() % be.soundTicks() == 0) level.playSound(null, pos, be.sound(), SoundSource.BLOCKS, 0.8f, 1);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<RigBlockEntity>("run", 5,
                test -> getBlockState().getValue(BlockStateProperties.LIT) ? test.setAndContinue(RUN) : PlayState.STOP));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    @Override
    protected void loadAdditional(ValueInput in) {
        super.loadAdditional(in);
        energy.load(in.childOrEmpty("energy"));
        oil.load(in.childOrEmpty("oil"));
    }

    @Override
    protected void saveAdditional(ValueOutput out) {
        super.saveAdditional(out);
        energy.save(out.child("energy"));
        oil.save(out.child("oil"));
    }

    /** Broken, the controller keeps its power and oil in the dropped item (loot copy_components). */
    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder b) {
        super.collectImplicitComponents(b);
        if (energy.amount() > 0) b.set(Content.STORED_ENERGY.get(), energy.amount());
        if (oil.amount() > 0) b.set(oil.holds(Content.METHANE.get()) ? Content.STORED_METHANE.get() : Content.STORED_OIL.get(), oil.amount());
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter in) {
        super.applyImplicitComponents(in);
        energy.set(in.getOrDefault(Content.STORED_ENERGY.get(), 0));
        oil.set(Content.CRUDE_OIL.get(), in.getOrDefault(Content.STORED_OIL.get(), 0));
        if (in.get(Content.STORED_METHANE.get()) != null) oil.set(Content.METHANE.get(), in.get(Content.STORED_METHANE.get()));
    }

    /** Ports of the machines: energy in (or out, geothermal generator), oil or methane in (refinery) or oil out (pumpjack), kerosene or hydrogen out (refinery). */
    public static void registerPorts(Ports p) {
        for (Multiblock shape : List.of(PumpjackBlockEntity.SHAPE, RefineryBlockEntity.SHAPE, SeismicBlockEntity.SHAPE, GeothermalBlockEntity.SHAPE)) {
            p.energyPort(Content.ENERGY_PORT.get(), (level, pos) -> at(level, pos, 'E', shape) instanceof RigBlockEntity m ? m.energy : null);
            p.fluidPort(Content.OIL_PORT.get(), (level, pos) -> at(level, pos, 'O', shape) instanceof RigBlockEntity m ? m.oil : null);
        }
        p.fluidPort(Content.FUEL_PORT.get(), (level, pos) -> at(level, pos, 'F', RefineryBlockEntity.SHAPE) instanceof RefineryBlockEntity m ? m.fuel : null);
    }

    private static @Nullable BlockEntity at(Level level, BlockPos pos, char port, Multiblock shape) {
        BlockPos c = shape.controller(level, pos, port);
        return c == null ? null : level.getBlockEntity(c);
    }
}
