package de.spacers.fabric;

import java.util.Map;

import de.spacers.platform.BodyPart;
import de.spacers.platform.Multipart;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;

/** Every {@link Level}: the parts of the creatures loaded in it, by their entity ids. Vanilla's own list takes nothing but parts of a dragon. */
public interface PartLevel {
    Map<Integer, BodyPart<?>> spacers$parts();

    static Map<Integer, BodyPart<?>> of(Level level) {
        return ((PartLevel) level).spacers$parts();
    }

    static void load(Entity entity, Level level) {
        if (entity instanceof Multipart m) for (BodyPart<?> p : m.getParts()) of(level).put(p.getId(), p);
    }

    static void unload(Entity entity, Level level) {
        if (entity instanceof Multipart m) for (BodyPart<?> p : m.getParts()) of(level).remove(p.getId());
    }
}
