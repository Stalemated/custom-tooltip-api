package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.BitSet;
import java.util.Set;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import org.lwjgl.opengl.GL11;

record Texels(int width, int height, BitSet visible) {
    static final Texels OPAQUE = new Texels(1, 1, BitSet.valueOf(new long[] {1}));
    private static final Texels NONE = new Texels(1, 1, new BitSet());

    private static final int LARGEST = 1024 * 1024;
    private static final int CUTOUT_ALPHA = 26;

    static Texels of(RenderType type) {
        if (glints().contains(type)) return NONE;

        type.setupRenderState();
        try {
            return download(RenderSystem.getShaderTexture(0));
        } finally {
            type.clearRenderState();
        }
    }

    private static Set<RenderType> glints() {
        //? if <1.21 {
        return Set.of(RenderType.armorGlint(), RenderType.armorEntityGlint(), RenderType.entityGlint(), RenderType.entityGlintDirect());
        //?} else {
        /*return Set.of(RenderType.armorEntityGlint(), RenderType.entityGlint(), RenderType.entityGlintDirect());
        *///?}
    }

    private static Texels download(int textureId) {
        RenderSystem.bindTexture(textureId);
        int width = GlStateManager._getTexLevelParameter(GL11.GL_TEXTURE_2D, 0, GL11.GL_TEXTURE_WIDTH);
        int height = GlStateManager._getTexLevelParameter(GL11.GL_TEXTURE_2D, 0, GL11.GL_TEXTURE_HEIGHT);
        if (width < 1 || height < 1 || width * height > LARGEST) return OPAQUE;

        BitSet visible = new BitSet(width * height);
        try (NativeImage image = new NativeImage(width, height, false)) {
            image.downloadTexture(0, false);
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) visible.set(y * width + x, image.getPixelRGBA(x, y) >>> 24 >= CUTOUT_ALPHA);
            }
        }
        return new Texels(width, height, visible);
    }

    boolean isVisible(float u, float v) {
        int x = Mth.clamp((int) (u * this.width), 0, this.width - 1);
        int y = Mth.clamp((int) (v * this.height), 0, this.height - 1);
        return this.visible.get(y * this.width + x);
    }
}
//?}
