package de.spacers.platform;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

/** The power of one machine, FE. The machine itself uses {@link #set}; cables and other mods come through the loader's view of it ({@link Stores}). */
public class EnergyStore {
    public final int capacity;
    /** FE one call from outside puts in or takes out at most. */
    private final int maxIn, maxOut;
    private final Runnable changed;
    private int amount;
    /** The loader's view, made once: two views of one store would undo each other's transactions. */
    public @Nullable Object view;

    /** {@code changed} runs after each change that stays. */
    public EnergyStore(int capacity, int maxIn, int maxOut, Runnable changed) {
        this.capacity = capacity;
        this.maxIn = maxIn;
        this.maxOut = maxOut;
        this.changed = changed;
    }

    public int amount() {
        return amount;
    }

    public void set(int fe) {
        if (fe == amount) return;
        amount = fe;
        changed.run();
    }

    /** How much of {@code fe} offered from outside it takes now. */
    public int takes(int fe) {
        return Math.max(0, Math.min(capacity - amount, Math.min(fe, maxIn)));
    }

    /** How much of {@code fe} wanted from outside it gives now. */
    public int gives(int fe) {
        return Math.min(amount, Math.min(fe, maxOut));
    }

    /** Hands on what it may give at once to the block at {@code pos} through its {@code side}. */
    public void push(Level level, BlockPos pos, Direction side) {
        int n = Stores.get().insertEnergy(level, pos, side, gives(maxOut));
        set(Math.max(0, amount - n)); // read after the insert: the block may have drawn from here meanwhile
    }

    /** For the view, inside a transaction: {@link #changed} follows when it is through. */
    public void setQuietly(int fe) {
        amount = fe;
    }

    public void changed() {
        changed.run();
    }

    /** Saved as NeoForge's own energy handler did: worlds from before the Fabric port load. */
    public void save(ValueOutput out) {
        out.putInt("energy", amount);
    }

    public void load(ValueInput in) {
        amount = Math.max(0, in.getIntOr("energy", 0));
    }
}
