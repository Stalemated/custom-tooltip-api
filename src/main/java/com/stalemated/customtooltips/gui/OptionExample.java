package com.stalemated.customtooltips.gui;

//? if <1.21.2 {
import com.stalemated.customtooltips.CustomTooltips;
import com.stalemated.lib.util.ResourceIds;
import dev.isxander.yacl3.gui.image.ImageRenderer;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public record OptionExample(ResourceLocation texture) implements ImageRenderer {
    static final int WIDTH = 760;
    static final int HEIGHT = 320;

    public static OptionExample of(String option) {
        return new OptionExample(ResourceIds.of(CustomTooltips.ASSETS_NAMESPACE, "textures/gui/options/" + option + ".png"));
    }

    @Override
    public int render(GuiGraphics graphics, int x, int y, int renderWidth, float tickDelta) {
        int renderHeight = renderWidth * HEIGHT / WIDTH;
        graphics.blit(this.texture, x, y, renderWidth, renderHeight, 0, 0, WIDTH, HEIGHT, WIDTH, HEIGHT);
        return renderHeight;
    }

    @Override
    public void close() {
    }
}
//?}
