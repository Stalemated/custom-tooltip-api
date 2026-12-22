package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.core.header.TitleSeparator;
import com.stalemated.lib.util.state.SharedTooltipState;
import net.minecraft.world.item.ItemStack;

public final class CurrentTooltip {
    private static TooltipLook itemLook;
    private static ItemStack itemStack;
    private static TitleSeparator separator;

    private CurrentTooltip() {
    }

    public static TooltipLook look() {
        return isItem() ? itemLook : TooltipLook.VANILLA;
    }

    public static boolean isItem() {
        return itemLook != null;
    }

    public static ItemStack stack() {
        return itemStack;
    }

    public static TitleSeparator separator() {
        return separator;
    }

    public static void recordBackground(int x, int width, TooltipPalette base) {
        separator = TitleSeparator.across(x, width, TooltipColors.palette(look(), base));
    }

    public static void renderItem(ItemStack stack, Runnable render) {
        render(TooltipLook.of(TooltipRegistry.activeEntries().match(stack, HoldKey.isDown()).shown()), stack, render);
    }

    public static void render(TooltipLook shownLook, ItemStack shownStack, Runnable render) {
        TooltipLook previousLook = itemLook;
        ItemStack previousStack = itemStack;
        itemLook = shownLook;
        itemStack = shownStack;
        separator = null;
        try {
            render.run();
        } finally {
            itemLook = previousLook;
            itemStack = previousStack;
            separator = null;
        }
    }

    public static Runnable drawLater(Runnable render) {
        TooltipLook shownLook = itemLook;
        ItemStack shownStack = itemStack;
        boolean customDimensions = SharedTooltipState.isCustomDimensionsRequested();
        return () -> render(shownLook, shownStack, customDimensions ? () -> SharedTooltipState.withCustomDimensions(render) : render);
    }
}
