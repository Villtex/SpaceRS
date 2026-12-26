package de.spacers.world; // plans are package-private

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayDeque;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

/**
 * Looks at a building's plan (pure *Layout class) in seconds, without Minecraft: block colours, block light, fog. Edit {@link #cell} and the bounds for the building at hand
 * (here the hall of the god of the sea), then
 *   CP=$(find ~/.gradle -name 'joml-1*.jar' -o -name 'jspecify-1*.jar' | tr '\n' ':'); javac -nowarn -cp $CP -d /tmp/vv -sourcepath src/main/java tools/VoxelView.java
 *   java -cp /tmp/vv:$CP de.spacers.world.VoxelView gate.png 0 10 88 0 10 41 throne.png 0 12 30 0 10 -30     (file, eye x y z, looked at x y z, and again)
 */
public class VoxelView {
    static final int X0 = -70, X1 = 70, Y0 = -60, Y1 = 60, Z0 = -75, Z1 = 95, W = 960, H = 600;
    /** Colour of the fog, and how far one sees; 0 for a clear view with even light. */
    static final int FOG = 0x0D2654;
    static final double SIGHT = 60;

    /** 0 air, else colour; the highest byte is the light the block gives, 0 to 15 (a colour of 0 with light: an invisible lamp). */
    static int cell(int x, int y, int z) {
        return switch (ThroneHallLayout.kind(x, y, z)) {
            case NONE -> NeptuneIce.HALL.at(x, y - 17 + 0.5, z) == NeptuneIce.NONE ? 0 : 0x5A7A90;
            case AIR -> 0;
            case ICE -> 0x7FB6D8;
            case HEAVY -> 7 << 24 | 0x8FF4FF;
            case PALE -> 0xB9D6EE;
            case DEEP -> 0x4A78C8;
            case LIGHT -> 13 << 24;
        };
    }

    private static final int NY = Y1 - Y0 + 1, NZ = Z1 - Z0 + 1;
    private static final int[] CELLS = new int[(X1 - X0 + 1) * NY * NZ];
    private static final byte[] LIGHT = new byte[CELLS.length];

    private static int at(int x, int y, int z) {
        return x < X0 || x > X1 || y < Y0 || y > Y1 || z < Z0 || z > Z1 ? -1 : ((x - X0) * NZ + z - Z0) * NY + y - Y0;
    }

    public static void main(String[] a) throws Exception {
        IntStream.rangeClosed(X0, X1).parallel().forEach(x -> {
            for (int z = Z0; z <= Z1; z++) for (int y = Y0; y <= Y1; y++) CELLS[at(x, y, z)] = cell(x, y, z);
        });
        ArrayDeque<int[]> spread = new ArrayDeque<>();
        for (int x = X0; x <= X1; x++) for (int z = Z0; z <= Z1; z++) for (int y = Y0; y <= Y1; y++) if ((LIGHT[at(x, y, z)] = (byte) (CELLS[at(x, y, z)] >>> 24)) > 0) spread.add(new int[] {x, y, z});
        while (!spread.isEmpty()) {
            int[] c = spread.poll();
            for (int d = 0; d < 6; d++) {
                int[] n = c.clone();
                n[d / 2] += d % 2 * 2 - 1;
                int i = at(n[0], n[1], n[2]), l = LIGHT[at(c[0], c[1], c[2])] - 1;
                if (i < 0 || (CELLS[i] & 0xFFFFFF) != 0 || LIGHT[i] >= l) continue;
                LIGHT[i] = (byte) l;
                spread.add(n);
            }
        }
        for (int p = 0; p + 6 < a.length; p += 7) {
            double[] v = new double[6];
            for (int i = 0; i < 6; i++) v[i] = Double.parseDouble(a[p + 1 + i]) + 0.37; // never exactly along an edge
            double fx = v[3] - v[0], fy = v[4] - v[1], fz = v[5] - v[2], n = Math.sqrt(fx * fx + fy * fy + fz * fz), ax = fx / n, ay = fy / n, az = fz / n, flat = Math.hypot(ax, az), zoom = Math.tan(Math.toRadians(37));
            BufferedImage image = new BufferedImage(W, H, BufferedImage.TYPE_INT_RGB);
            IntStream.range(0, H).parallel().forEach(j -> {
                for (int i = 0; i < W; i++) {
                    double s = (2.0 * i / W - 1) * zoom * W / H, u = (1 - 2.0 * j / H) * zoom;
                    double[] d = {ax - az / flat * s - ay * ax / flat * u, ay + flat * u, az + ax / flat * s - ay * az / flat * u};
                    image.setRGB(i, j, ray(new double[] {v[0], v[1], v[2]}, d));
                }
            });
            ImageIO.write(image, "png", new File(a[p]));
        }
    }

    private static int ray(double[] eye, double[] d) {
        double size = Math.sqrt(d[0] * d[0] + d[1] * d[1] + d[2] * d[2]), far = 0;
        int[] c = new int[3], step = new int[3];
        double[] next = new double[3], each = new double[3];
        for (int k = 0; k < 3; k++) {
            c[k] = (int) Math.floor(eye[k]);
            step[k] = d[k] > 0 ? 1 : -1;
            each[k] = Math.abs(size / d[k]);
            next[k] = ((d[k] > 0 ? c[k] + 1 : c[k]) - eye[k]) * size / d[k];
        }
        while (far < 260) {
            int k = next[0] < next[1] && next[0] < next[2] ? 0 : next[1] < next[2] ? 1 : 2, before = at(c[0], c[1], c[2]);
            far = next[k];
            next[k] += each[k];
            c[k] += step[k];
            int i = at(c[0], c[1], c[2]), colour = i < 0 ? 0 : CELLS[i];
            if ((colour & 0xFFFFFF) == 0) continue;
            double shade = k == 1 ? step[1] < 0 ? 1 : 0.5 : k == 0 ? 0.65 : 0.8, light = Math.max(colour >>> 24, before < 0 ? 0 : LIGHT[before]) / 15.0;
            double bright = SIGHT == 0 ? shade : colour >>> 24 > 0 ? 1 : shade * (0.05 + 0.95 * Math.pow(light, 1.4)), clear = SIGHT == 0 ? 1 : Math.exp(-1.2 * far * far / SIGHT / SIGHT);
            int out = 0;
            for (int s = 16; s >= 0; s -= 8) out |= (int) Math.min(255, (colour >> s & 255) * bright * clear + (FOG >> s & 255) * (1 - clear)) << s;
            return out;
        }
        return FOG;
    }
}
