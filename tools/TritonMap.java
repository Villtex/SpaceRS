package de.spacers.world;

import java.awt.image.BufferedImage;
import java.io.File;
import java.util.stream.IntStream;

import javax.imageio.ImageIO;

/**
 * Triton from above, straight from {@link TritonTerrain}: tools/triton_map.png, from which tools/textures.py (planets()) paints the sphere. After a change of the terrain:
 *   CP=$(find ~/.gradle -name 'joml-1*.jar' -o -name 'jspecify-1*.jar' | tr '\n' ':'); javac -nowarn -cp $CP -d /tmp/tm -sourcepath src/main/java tools/TritonMap.java
 *   java -cp /tmp/tm:$CP de.spacers.world.TritonMap
 * With "x0 z0 x1 z1 step file.png" a piece of it at any scale.
 */
public class TritonMap {
    public static void main(String[] a) throws Exception {
        boolean all = a.length == 0;
        double x0 = all ? -9_250 : Double.parseDouble(a[0]), z0 = all ? -4_625 : Double.parseDouble(a[1]), x1 = all ? 9_250 : Double.parseDouble(a[2]), z1 = all ? 4_625 : Double.parseDouble(a[3]);
        double step = all ? 18_500.0 / 1_024 : Double.parseDouble(a[4]);
        int w = (int) Math.round((x1 - x0) / step), h = (int) Math.round((z1 - z0) / step), n = step < 4 ? 1 : 5; // samples across a pixel
        BufferedImage image = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
        IntStream.range(0, h).parallel().forEach(j -> {
            for (int i = 0; i < w; i++) {
                double[] sum = new double[3];
                for (int k = 0; k < n * n; k++) {
                    int x = (int) (x0 + (i + (k % n + 0.5) / n) * step), z = (int) (z0 + (j + (k / n + 0.5) / n) * step);
                    TritonTerrain.Column c = TritonTerrain.at(x, z, 42);
                    double lit = 0.94 + 0.08 * (2 * c.height() - TritonTerrain.at(x + 2, z, 42).height() - TritonTerrain.at(x, z + 2, 42).height());
                    int colour = switch (c.ground()) {
                        case NITROGEN -> 0xEBD9D4;
                        case CLEAR -> 0xA9A3A8;
                        case DUSTED -> 0x4A3833;
                        case THOLIN -> 0x46342F;
                        case ICE -> 0xA69B95;
                        case LAVA -> 0xC9D2CE;
                    };
                    for (int b = 0; b < 3; b++) sum[b] += (colour >> 16 - 8 * b & 255) * Math.clamp(lit, 0.6, 1.15);
                }
                int out = 0;
                for (double s : sum) out = out << 8 | (int) Math.min(255, s / n / n);
                image.setRGB(i, j, out);
            }
        });
        ImageIO.write(image, "png", new File(all ? "tools/triton_map.png" : a[5]));
    }
}
