package de.spacers.platform;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** One tank for any of some fluids, one at a time, in mB (1000 a bucket) on both loaders; pipes and buckets come through the loader's view of it ({@link Stores}). */
public final class FluidStore {
    /** Saved as NeoForge's own tank did, a list of one stack ({@code {}} if empty): worlds from before the Fabric port load. */
    private static final Codec<List<Optional<Held>>> CODEC = ExtraCodecs.optionalEmptyMap(RecordCodecBuilder.<Held>create(i -> i.group(
            BuiltInRegistries.FLUID.byNameCodec().fieldOf("id").forGetter(Held::fluid),
            ExtraCodecs.POSITIVE_INT.fieldOf("amount").forGetter(Held::amount)).apply(i, Held::new))).listOf();

    public record Held(Fluid fluid, int amount) {
        static final Held NONE = new Held(Fluids.EMPTY, 0);
    }

    public final int capacity;
    private final List<Fluid> fluids;
    private final Runnable changed;
    private Held held = Held.NONE;
    /** The loader's view, made once: two views of one tank would undo each other's transactions. */
    public @Nullable Object view;

    /** {@code changed} runs after each change that stays. */
    public FluidStore(int capacity, Runnable changed, Fluid... fluids) {
        this.capacity = capacity;
        this.changed = changed;
        this.fluids = List.of(fluids);
    }

    public Held held() {
        return held;
    }

    public int amount() {
        return held.amount;
    }

    /** What is in it, {@link Fluids#EMPTY} if nothing. */
    public Fluid fluid() {
        return held.fluid;
    }

    public boolean holds(Fluid fluid) {
        return held.fluid == fluid;
    }

    public void set(Fluid fluid, int mb) {
        setQuietly(new Held(fluid, mb));
        changed.run();
    }

    /** Whether it is a tank for {@code fluid} at all. */
    public boolean allows(Fluid fluid) {
        return fluids.contains(fluid);
    }

    /** How much of {@code mb} of {@code fluid} it takes now. */
    public int takes(Fluid fluid, int mb) {
        return allows(fluid) && (amount() == 0 || holds(fluid)) ? Math.max(0, Math.min(mb, capacity - amount())) : 0;
    }

    /** How much of {@code mb} of {@code fluid} it gives now. */
    public int gives(Fluid fluid, int mb) {
        return holds(fluid) ? Math.min(mb, amount()) : 0;
    }

    /** Puts in what fits; returns how much that was. */
    public int insert(Fluid fluid, int mb) {
        int n = takes(fluid, mb);
        if (n > 0) set(fluid, amount() + n);
        return n;
    }

    /** Takes out what is there; returns how much that was. */
    public int extract(Fluid fluid, int mb) {
        int n = gives(fluid, mb);
        if (n > 0) set(fluid, amount() - n);
        return n;
    }

    /** For the view, inside a transaction: {@link #changed} follows when it is through. */
    public void setQuietly(Held now) {
        held = now.amount == 0 ? Held.NONE : now;
    }

    public void changed() {
        changed.run();
    }

    public void save(ValueOutput out) {
        out.store("stacks", CODEC, List.of(amount() == 0 ? Optional.empty() : Optional.of(held)));
    }

    public void load(ValueInput in) {
        in.read("stacks", CODEC).ifPresent(l -> held = l.isEmpty() ? Held.NONE : l.getFirst().orElse(Held.NONE));
    }
}
