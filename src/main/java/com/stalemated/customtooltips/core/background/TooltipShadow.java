package com.stalemated.customtooltips.core.background;

//? if <1.21.2 {
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;

public final class TooltipShadow {
    private static final int COLOR = 0x44000000;
    private static final int OUTLINE = 4;

    private TooltipShadow() {
    }

    public static void paintAtDepth(GuiGraphics graphics, int x, int y, int width, int height, int z) {
        for (Strip strip : around(x, y, width, height)) {
            graphics.fill(strip.left(), strip.top(), strip.right(), strip.bottom(), z, COLOR);
        }
    }

    static List<Strip> around(int x, int y, int width, int height) {
        int left = x - OUTLINE;
        int top = y - OUTLINE;
        int right = x + width + OUTLINE;
        int bottom = y + height + OUTLINE;
        return List.of(
                new Strip(right, top + 2, right + 1, bottom + 2),
                new Strip(right + 1, top + 3, right + 2, bottom + 1),
                new Strip(left + 2, bottom, right, bottom + 1),
                new Strip(left + 3, bottom + 1, right, bottom + 2),
                new Strip(right - 1, bottom - 1, right, bottom));
    }

    record Strip(int left, int top, int right, int bottom) {
    }
}
//?}
