package com.stalemated.customtooltips.core.background;

//? if <1.21.2 {
//? if tierify {
import com.stalemated.customtooltips.compat.tierify.TierBorder;
import com.stalemated.customtooltips.compat.tierify.TierifyCompat;
//?}
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.BorderColors;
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
        TooltipConfig config = CustomTooltipsConfigRegistry.CONFIG.get();
        //? if tierify {
        TierBorder tier = TierifyCompat.currentBorder();
        if (tier != null) return paintTierAtDepth(graphics, x, y, width, height, z, tier, config);
        //?}
        TooltipLook look = CurrentTooltip.look();
        if (CurrentTooltip.isItem() && config.rarity_border) look = look.withDefaultBorder(RarityBorder.of(CurrentTooltip.stack()));
        return paint(graphics, look, x, y, width, height, z, base, config);
    }

    public static void paintFrameAtDepth(GuiGraphics graphics, int x, int y, int width, int height, int z) {
        //? if tierify {
        TierBorder tier = TierifyCompat.currentBorder();
        if (tier != null) {
            TooltipFramePainter.paintAtDepth(graphics, tier.frame(), x, y, width, height, z);
            return;
        }
        //?}
        TooltipFramePainter.paintAtDepth(graphics, CurrentTooltip.look(), x, y, width, height, z);
    }

    public static boolean paintWithTierColors(GuiGraphics graphics, int x, int y, int width, int height, int z, TooltipPalette tierColors) {
        return paintWithTierColors(graphics, x, y, width, height, z, tierColors, CustomTooltipsConfigRegistry.CONFIG.get());
    }

    static boolean paintWithTierColors(GuiGraphics graphics, int x, int y, int width, int height, int z, TooltipPalette tierColors, TooltipConfig config) {
        return paint(graphics, CurrentTooltip.look(), x, y, width, height, z, tierColors, config);
    }

    //? if tierify {
    static boolean paintTierAtDepth(GuiGraphics graphics, int x, int y, int width, int height, int z, TierBorder tier, TooltipConfig config) {
        TooltipPalette colors = tier.colors();
        TooltipLook look = CurrentTooltip.look().withDefaultBorder(new BorderColors(colors.borderTop(), colors.borderBottom()));
        return paint(graphics, look, x, y, width, height, z, colors, config);
    }
    //?}

    private static boolean paint(GuiGraphics graphics, TooltipLook look, int x, int y, int width, int height, int z, TooltipPalette base, TooltipConfig config) {
        if (CurrentTooltip.isItem() && config.tooltip_shadow) TooltipShadow.paintAtDepth(graphics, x, y, width, height, z);
        CurrentTooltip.recordBackground(x, width, TooltipColors.palette(look, base));
        return TooltipBackgroundPainter.paintAtDepth(graphics, look, x, y, width, height, z, base);
    }
}
//?}
