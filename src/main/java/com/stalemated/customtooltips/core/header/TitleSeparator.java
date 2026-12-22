package com.stalemated.customtooltips.core.header;

import com.stalemated.customtooltips.core.TooltipPalette;
//? if <1.21.2 {
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.gui.GuiGraphics;
//?}

public record TitleSeparator(int left, int right, int color) {
    private static final int DISTANCE_TO_BORDER = 2;

    public static TitleSeparator across(int x, int width, TooltipPalette palette) {
        return new TitleSeparator(x - DISTANCE_TO_BORDER, x + width + DISTANCE_TO_BORDER, palette.borderTop());
    }

    //? if <1.21.2 {
    void draw(GuiGraphics graphics, int y) {
        int center = (this.left + this.right) / 2;
        fadeOut(graphics, center, y, 90, center - this.left);
        fadeOut(graphics, center, y + 1, -90, this.right - center);
    }

    private void fadeOut(GuiGraphics graphics, int x, int y, int degrees, int length) {
        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.translate(x, y, 0);
        pose.mulPose(Axis.ZP.rotationDegrees(degrees));
        graphics.fillGradient(0, 0, 1, length, this.color, this.color & 0x00FFFFFF);
        pose.popPose();
    }
    //?}
}
