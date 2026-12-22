package com.stalemated.customtooltips.core.background;

//? if <1.21.2 {
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.RarityBorder;
import com.stalemated.customtooltips.core.TooltipColors;
import com.stalemated.customtooltips.core.TooltipLook;
import com.stalemated.customtooltips.core.TooltipPalette;
import net.minecraft.client.gui.GuiGraphics;

public final class ItemTooltipBackground {

    private ItemTooltipBackground() {
    }

    public static boolean paintAtDepth(GuiGraphics graphics, int x, int y, int width, int height, int z, TooltipPalette base) {
        TooltipLook look = CurrentTooltip.look();
        if (CurrentTooltip.isItem()) {
            TooltipConfig config = CustomTooltipsConfigRegistry.CONFIG.get();
            if (config.tooltip_shadow) TooltipShadow.paintAtDepth(graphics, x, y, width, height, z);
            if (config.rarity_border) look = look.withDefaultBorder(RarityBorder.of(CurrentTooltip.stack()));
        }

        CurrentTooltip.recordBackground(x, width, TooltipColors.palette(look, base));
        return TooltipBackgroundPainter.paintAtDepth(graphics, look, x, y, width, height, z, base);
    }
}
//?}
