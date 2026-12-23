package de.spacers.ship;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import de.spacers.Content;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/**
 * Target choice at the navigation computer, without slots: button 0 clears the target, button i + 1 picks body i of
 * {@link Nav#targets}; data slot 0 holds the current choice the same way.
 */
public class NavMenu extends AbstractContainerMenu {
    private final ContainerLevelAccess access;
    private final ContainerData data;

    /** Client side. */
    public NavMenu(int id, Inventory inv) {
        super(Content.NAV_MENU.get(), id);
        access = ContainerLevelAccess.NULL;
        data = new SimpleContainerData(1);
        addDataSlots(data);
    }

    NavMenu(int id, ContainerLevelAccess access, NavComputerBlockEntity be) {
        super(Content.NAV_MENU.get(), id);
        this.access = access;
        data = new ContainerData() {
            @Override
            public int get(int index) {
                return be.target() == null ? 0 : targets(be.getLevel()).indexOf(be.target()) + 1;
            }

            @Override
            public void set(int index, int value) {}

            @Override
            public int getCount() {
                return 1;
            }
        };
        addDataSlots(data);
    }

    /** 0 = none, else index + 1 in {@link #targets}. */
    public int choice() {
        return data.get(0);
    }

    /** Every body (a planet's ring counts to the planet), in the order of {@link Nav#order}: sun, planets by distance, each with its moons. */
    public static List<Identifier> targets(Level level) {
        Registry<CelestialBody> bodies = CelestialBody.all(level);
        Map<Identifier, Optional<Identifier>> parents = new HashMap<>();
        for (CelestialBody b : bodies) if (!b.isRing()) parents.put(bodies.getKey(b), b.parent());
        return Nav.order(parents, id -> bodies.getValue(id).distance());
    }

    /** Distance at which a ship has reached the body: its atmosphere sphere, or its surface without one, or the outer edge of its ring. */
    public static double reach(CelestialBody body) {
        return Math.max(body.atmosphere() > 0 ? body.atmosphere() : body.radius(), body.ring());
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        access.execute((level, pos) -> {
            List<Identifier> targets = targets(level);
            if (id >= 0 && id <= targets.size() && level.getBlockEntity(pos) instanceof NavComputerBlockEntity be)
                be.setTarget(id == 0 ? null : targets.get(id - 1));
        });
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slot) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, Content.NAV_COMPUTER.get());
    }
}
