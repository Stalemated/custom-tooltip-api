package com.stalemated.customtooltips.core.background;

import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
import com.stalemated.customtooltips.core.TooltipLook;
import com.stalemated.customtooltips.core.frame.TooltipFrame;
import com.stalemated.customtooltips.core.frame.TooltipFrames;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}

public final class TooltipFramePainter {
    private static final int OUTLINE = 4;
    private static final float OPAQUE = 1.0f;

    private TooltipFramePainter() {
    }

    //? if <1.21.6 {
    public static void paintAtDepth(GuiGraphics graphics, TooltipLook look, int x, int y, int width, int height, int z) {
        TooltipFrame frame = frameOf(look);
        if (frame != null) paintAtDepth(graphics, frame, x, y, width, height, z);
    }

    static void paintAtDepth(GuiGraphics graphics, TooltipFrame frame, int x, int y, int width, int height, int z) {
        graphics.pose().pushPose();
        graphics.pose().translate(0, 0, z);
        draw(graphics, frame, x, y, width, height);
        graphics.pose().popPose();
    }
    //?}

    //? if >=26.1 {
    /*public static void paint(GuiGraphicsExtractor graphics, TooltipLook look, int x, int y, int width, int height) {
    *///?} else {
    public static void paint(GuiGraphics graphics, TooltipLook look, int x, int y, int width, int height) {
    //?}
        TooltipFrame frame = frameOf(look);
        if (frame != null) draw(graphics, frame, x, y, width, height);
    }

    private static TooltipFrame frameOf(TooltipLook look) {
        if (look.frame() == null || !TooltipDecorations.isShown(TooltipDecoration.FRAME)) return null;
        return TooltipFrames.find(look.frame());
    }

    //? if >=26.1 {
    /*private static void draw(GuiGraphicsExtractor graphics, TooltipFrame frame, int x, int y, int width, int height) {
    *///?} else {
    private static void draw(GuiGraphics graphics, TooltipFrame frame, int x, int y, int width, int height) {
    //?}
        int outlineWidth = width + OUTLINE * 2;
        int outlineHeight = height + OUTLINE * 2;
        BackgroundTextureDrawer.draw(graphics, frame.texture(), OPAQUE, TextureQuads.frame(frame, x - OUTLINE, y - OUTLINE, outlineWidth, outlineHeight));
    }
}
