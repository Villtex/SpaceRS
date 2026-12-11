package de.spacers.client;

import java.util.HashMap;
import java.util.Map;

import org.joml.Vector3d;

import de.spacers.Content;
import de.spacers.ship.EnginePayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.neoforged.neoforge.network.handling.IPayloadContext;

/**
 * The roar of a ship's burning engines ({@link EnginePayload}, sent every tick they burn): one looping sound per ship at
 * the centre of its burning engines, moving with the ship. Throttle raises the pitch and the range (16 to 48 blocks);
 * it fades out within a few ticks once the engines stop.
 */
final class EngineSound extends AbstractTickableSoundInstance {
    private static final Map<Integer, EngineSound> PLAYING = new HashMap<>();
    private static final int FADE = 6;

    private final int plot;
    private float throttle;
    private Vector3d local = new Vector3d();
    private int quiet;

    private EngineSound(int plot) {
        super(Content.ENGINE_SOUND.get(), SoundSource.BLOCKS, RandomSource.create());
        this.plot = plot;
        looping = true;
        delay = 0;
        volume = 0.01f;
    }

    static void receive(EnginePayload payload, IPayloadContext context) {
        EngineSound s = PLAYING.get(payload.plot());
        // isActive, not isStopped: a dimension change stops all sounds without calling stop() on ours
        if (s == null || !Minecraft.getInstance().getSoundManager().isActive(s)) {
            s = new EngineSound(payload.plot());
            PLAYING.put(payload.plot(), s);
            s.throttle = payload.throttle();
            s.local = new Vector3d(payload.local());
            s.place();
            Minecraft.getInstance().getSoundManager().play(s);
        }
        s.throttle = payload.throttle();
        s.local = new Vector3d(payload.local());
        s.quiet = 0;
    }

    @Override
    public boolean canStartSilent() {
        return true;
    }

    @Override
    public void tick() {
        if (++quiet > FADE || !place()) {
            stop();
            PLAYING.remove(plot, this);
            return;
        }
        float target = quiet > 1 ? 0 : 1 + 2 * throttle;
        volume += (target - volume) * 0.3f;
        pitch = 0.7f + 0.4f * throttle;
    }

    /** Moves the sound to the engines on the ship as it stands now; false if the ship is gone. */
    private boolean place() {
        ClientShips.Entry e = ClientShips.SHIPS.get(plot);
        if (e == null) return false;
        Vector3d w = e.cur.toWorld(local);
        x = w.x;
        y = w.y;
        z = w.z;
        return true;
    }
}
