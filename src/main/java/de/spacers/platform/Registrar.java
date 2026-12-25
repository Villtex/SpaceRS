package de.spacers.platform;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import de.spacers.SpaceRS;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * What one registry gets from us: noted down here and created when the loader says so, in the order noted. NeoForge
 * creates each registry's entries at its own event, Fabric one registrar of {@link #ALL} after the other.
 */
public class Registrar<R> {
    public static final List<Registrar<?>> ALL = new ArrayList<>();

    private final ResourceKey<? extends Registry<R>> key;
    private final List<Reg<? extends R>> entries = new ArrayList<>();

    public Registrar(ResourceKey<? extends Registry<R>> key) {
        this.key = key;
        ALL.add(this);
    }

    public ResourceKey<? extends Registry<R>> key() {
        return key;
    }

    public <T extends R> Reg<T> register(String name, Supplier<? extends T> factory) {
        return register(name, id -> factory.get());
    }

    public <T extends R> Reg<T> register(String name, Function<Identifier, ? extends T> factory) {
        Reg<T> entry = new Reg<>(Identifier.fromNamespaceAndPath(SpaceRS.MODID, name), factory);
        entries.add(entry);
        return entry;
    }

    /** Creates every entry and hands it to the loader's registry. */
    public void create(BiConsumer<Identifier, R> sink) {
        for (Reg<? extends R> entry : entries) sink.accept(entry.getId(), entry.create());
    }

    public List<Reg<? extends R>> entries() {
        return Collections.unmodifiableList(entries);
    }

    /** Blocks: their properties need the id before the block exists. */
    public static final class Blocks extends Registrar<Block> {
        public Blocks() {
            super(Registries.BLOCK);
        }

        public <B extends Block> Reg<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> factory,
                Supplier<BlockBehaviour.Properties> properties) {
            return register(name, id -> factory.apply(properties.get().setId(ResourceKey.create(Registries.BLOCK, id))));
        }

        public Reg<Block> registerSimpleBlock(String name, Supplier<BlockBehaviour.Properties> properties) {
            return registerBlock(name, Block::new, properties);
        }
    }

    /** Items: their properties need the id before the item exists. */
    public static final class Items extends Registrar<Item> {
        public Items() {
            super(Registries.ITEM);
        }

        private <I extends Item> Reg<I> item(String name, Function<Item.Properties, ? extends I> factory, Supplier<Item.Properties> properties) {
            return register(name, id -> factory.apply(properties.get().setId(ResourceKey.create(Registries.ITEM, id))));
        }

        public <I extends Item> Reg<I> registerItem(String name, Function<Item.Properties, ? extends I> factory) {
            return item(name, factory, Item.Properties::new);
        }

        public <I extends Item> Reg<I> registerItem(String name, Function<Item.Properties, ? extends I> factory, UnaryOperator<Item.Properties> change) {
            return item(name, factory, () -> change.apply(new Item.Properties()));
        }

        public Reg<Item> registerSimpleItem(String name) {
            return item(name, Item::new, Item.Properties::new);
        }

        public Reg<Item> registerSimpleItem(String name, Supplier<Item.Properties> properties) {
            return item(name, Item::new, properties);
        }

        /** The item that places the block, under the block's id and name. */
        public Reg<BlockItem> registerSimpleBlockItem(Reg<? extends Block> block) {
            return registerSimpleBlockItem(block, UnaryOperator.identity());
        }

        public Reg<BlockItem> registerSimpleBlockItem(Reg<? extends Block> block, UnaryOperator<Item.Properties> change) {
            return item(block.getId().getPath(), p -> new BlockItem(block.get(), p), () -> change.apply(new Item.Properties()).useBlockDescriptionPrefix());
        }
    }

    /** Data components of item stacks. */
    public static final class Components extends Registrar<DataComponentType<?>> {
        public Components() {
            super(Registries.DATA_COMPONENT_TYPE);
        }

        public <D> Reg<DataComponentType<D>> registerComponentType(String name, UnaryOperator<DataComponentType.Builder<D>> builder) {
            return register(name, () -> builder.apply(DataComponentType.builder()).build());
        }
    }
}
