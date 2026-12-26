package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.TooltipColors;
import com.stalemated.lib.client.ItemIcons;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public record ItemModelBox(ItemStack stack) {
    static final int WIDTH = 22;
    static final int HEIGHT = 20;

    private static final int MARGIN = 1;
    private static final int SIZE = 18;
    private static final int INSIDE = 0x66000000;
    private static final float BORDER_OPACITY = 0.5f;

    private static final int FULL_TURN = 360;
    private static final TurnClock TURN_CLOCK = new TurnClock();
    private static boolean turningItem;

    public static boolean isTurningItem() {
        return turningItem;
    }

    void draw(GuiGraphics graphics, int x, int y, int tooltipBorder) {
        int left = x + MARGIN;
        int top = y + MARGIN;
        graphics.fill(left + 1, top + 1, left + SIZE - 1, top + SIZE - 1, INSIDE);
        graphics.renderOutline(left, top, SIZE, SIZE, TooltipColors.scaleAlpha(tooltipBorder, BORDER_OPACITY));
        drawItem(graphics, left + 1, top + 1);
    }

    private void drawItem(GuiGraphics graphics, int x, int y) {
        TooltipConfig config = CustomTooltipsConfigRegistry.CONFIG.get();
        float degrees = degreesAfter(TURN_CLOCK.elapsedMillis(this.stack.getItem()), config.item_model_rotation_speed);
        if (config.item_model_worn_armor && WornArmor.draw(graphics, this.stack, x, y, degrees)) return;
        if (!ItemIcons.canDraw(this.stack)) return;

        turningItem = true;
        try {
            drawIcon(graphics, x, y, degrees);
        } finally {
            turningItem = false;
        }
    }

    private void drawIcon(GuiGraphics graphics, int x, int y, float degrees) {
        ModelCenter center = ModelCenters.of(this.stack);

        PoseStack pose = graphics.pose();
        pose.pushPose();
        pose.rotateAround(Axis.YP.rotationDegrees(degrees), x + center.x(), y, center.z());
        graphics.renderItem(this.stack, x, y);
        pose.popPose();
    }

    static float degreesAfter(long millis, int degreesPerSecond) {
        return millis * degreesPerSecond % (FULL_TURN * 1000L) / 1000f;
    }
}
//?}
