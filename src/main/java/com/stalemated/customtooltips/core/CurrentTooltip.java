package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.core.header.TitleSeparator;
import com.stalemated.lib.util.state.SharedTooltipState;
import net.minecraft.world.item.ItemStack;

public final class CurrentTooltip {
    private static TooltipLook itemLook;
    private static TitleSeparator separator;

    private CurrentTooltip() {
    }

    public static TooltipLook look() {
        return isItem() ? itemLook : TooltipLook.VANILLA;
    }

    public static boolean isItem() {
        return itemLook != null;
    }

    public static TitleSeparator separator() {
        return separator;
    }

    public static TooltipLook lookFor(ItemStack stack) {
        return TooltipLook.of(TooltipRegistry.activeEntries().match(stack, HoldKey.isDown()).shown());
    }

    public static void recordBackground(int x, int width, TooltipPalette base) {
        separator = TitleSeparator.across(x, width, TooltipColors.palette(look(), base));
    }

    public static void render(TooltipLook shownLook, Runnable render) {
        TooltipLook previous = itemLook;
        itemLook = shownLook;
        separator = null;
        try {
            render.run();
        } finally {
            itemLook = previous;
            separator = null;
        }
    }

    public static Runnable drawLater(Runnable render) {
        TooltipLook shownLook = itemLook;
        boolean customDimensions = SharedTooltipState.isCustomDimensionsRequested();
        return () -> render(shownLook, customDimensions ? () -> SharedTooltipState.withCustomDimensions(render) : render);
    }
}
