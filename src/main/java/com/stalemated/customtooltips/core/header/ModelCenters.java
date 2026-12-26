package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

final class ModelCenters {
    private static ItemStack lastStack = ItemStack.EMPTY;
    private static ModelCenter lastCenter = ModelCenter.OF_SLOT;

    private ModelCenters() {
    }

    static ModelCenter of(ItemStack stack) {
        if (!looksTheSame(lastStack, stack)) {
            lastCenter = measure(stack);
            lastStack = stack.copy();
        }
        return lastCenter;
    }

    static boolean looksTheSame(ItemStack last, ItemStack stack) {
        //? if >=1.20.5 {
        /*return ItemStack.isSameItemSameComponents(last, stack);
        *///?} else {
        return ItemStack.isSameItemSameTags(last, stack);
        //?}
    }

    private static ModelCenter measure(ItemStack stack) {
        ModelBounds bounds = new ModelBounds();
        new GuiGraphics(Minecraft.getInstance(), bounds).renderItem(stack, 0, 0);
        return bounds.center();
    }
}
//?}
