package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import net.minecraft.util.Mth;
import org.joml.Vector2f;
import org.joml.Vector3f;

final class TexturedQuad {
    private static final int CORNERS = 4;
    private static final int MOST_STEPS = 64;

    private final Vector3f[] corners = new Vector3f[CORNERS];
    private final Vector2f[] texture = new Vector2f[CORNERS];
    private int filled;

    boolean fill(Vector3f corner, float u, float v) {
        this.corners[this.filled] = corner;
        this.texture[this.filled] = new Vector2f(u, v);
        this.filled = (this.filled + 1) % CORNERS;
        return this.filled == 0;
    }

    void addVisibleParts(Texels texels, Extent extent) {
        int across = steps(texels, this.texture[0], this.texture[1]);
        int down = steps(texels, this.texture[0], this.texture[3]);
        for (int row = 0; row < down; row++) {
            for (int column = 0; column < across; column++) {
                Vector2f middle = textureAt((column + 0.5f) / across, (row + 0.5f) / down);
                if (!texels.isVisible(middle.x, middle.y)) continue;
                extent.add(cornerAt((float) column / across, (float) row / down));
                extent.add(cornerAt((column + 1f) / across, (float) row / down));
                extent.add(cornerAt((float) column / across, (row + 1f) / down));
                extent.add(cornerAt((column + 1f) / across, (row + 1f) / down));
            }
        }
    }

    private static int steps(Texels texels, Vector2f from, Vector2f to) {
        float texelsBetween = Math.max(Math.abs(to.x - from.x) * texels.width(), Math.abs(to.y - from.y) * texels.height());
        return Mth.clamp(Math.round(texelsBetween), 1, MOST_STEPS);
    }

    private Vector2f textureAt(float across, float down) {
        Vector2f top = new Vector2f(this.texture[0]).lerp(this.texture[1], across);
        return top.lerp(new Vector2f(this.texture[3]).lerp(this.texture[2], across), down);
    }

    private Vector3f cornerAt(float across, float down) {
        Vector3f top = new Vector3f(this.corners[0]).lerp(this.corners[1], across);
        return top.lerp(new Vector3f(this.corners[3]).lerp(this.corners[2], across), down);
    }
}
//?}
