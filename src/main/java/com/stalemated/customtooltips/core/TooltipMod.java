package com.stalemated.customtooltips.core;

import net.minecraft.world.item.ItemStack;

@FunctionalInterface
public interface TooltipMod {
    TooltipMod WITHOUT_OPTIONS = (decoration, stack) -> true;

    boolean draws(TooltipDecoration decoration, ItemStack stack);
}
