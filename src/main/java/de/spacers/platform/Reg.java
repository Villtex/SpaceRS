package de.spacers.platform;

import java.util.function.Function;
import java.util.function.Supplier;

import net.minecraft.resources.Identifier;

/**
 * One entry of a {@link Registrar}: its id at once, its value once the loader has it created. Not a {@code Holder}:
 * vanilla seals that interface.
 */
public final class Reg<T> implements Supplier<T> {
    private final Identifier id;
    private final Function<Identifier, ? extends T> factory;
    private T value;

    Reg(Identifier id, Function<Identifier, ? extends T> factory) {
        this.id = id;
        this.factory = factory;
    }

    T create() {
        return value = factory.apply(id);
    }

    @Override
    public T get() {
        if (value == null) throw new IllegalStateException(id + " is not registered yet");
        return value;
    }

    public Identifier getId() {
        return id;
    }
}
