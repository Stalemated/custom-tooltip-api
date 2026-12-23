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
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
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
        return paint(graphics, lookWithRarityBorder(config), x, y, width, height, z, base, wantsShadow(config));
    }

    static TooltipLook lookWithRarityBorder(TooltipConfig config) {
        TooltipLook look = CurrentTooltip.look();
        if (!config.rarity_border || !TooltipDecorations.isShown(TooltipDecoration.BORDER)) return look;
        return look.withDefaultBorder(RarityBorder.of(CurrentTooltip.stack()));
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
        boolean wantsShadow = config.tooltip_shadow && TooltipDecorations.isShownInTierify(TooltipDecoration.SHADOW);
        return paint(graphics, CurrentTooltip.look(), x, y, width, height, z, tierColors, wantsShadow);
    }

    //? if tierify {
    static boolean paintTierAtDepth(GuiGraphics graphics, int x, int y, int width, int height, int z, TierBorder tier, TooltipConfig config) {
        TooltipPalette colors = tier.colors();
        TooltipLook look = CurrentTooltip.look().withDefaultBorder(new BorderColors(colors.borderTop(), colors.borderBottom()));
        return paint(graphics, look, x, y, width, height, z, colors, wantsShadow(config));
    }
    //?}

    private static boolean wantsShadow(TooltipConfig config) {
        return config.tooltip_shadow && TooltipDecorations.isShown(TooltipDecoration.SHADOW);
    }

    private static boolean paint(GuiGraphics graphics, TooltipLook look, int x, int y, int width, int height, int z, TooltipPalette base, boolean wantsShadow) {
        if (wantsShadow) TooltipShadow.paintAtDepth(graphics, x, y, width, height, z);
        CurrentTooltip.recordBackground(x, width, TooltipColors.palette(look, base));
        return TooltipBackgroundPainter.paintAtDepth(graphics, look, x, y, width, height, z, base);
    }
}
//?}
