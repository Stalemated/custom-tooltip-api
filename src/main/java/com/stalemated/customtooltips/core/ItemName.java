package com.stalemated.customtooltips.core;

//? if <1.21.2 {
import net.minecraft.ChatFormatting;
//? if >=1.20.5 {
/*import net.minecraft.core.component.DataComponents;
*///?}
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;

final class ItemName {

    private ItemName() {
    }

    static Component inTooltip(ItemStack stack, Component name) {
        MutableComponent title = Component.empty().append(name).withStyle(RarityBorder.nameStyle(stack.getRarity()));
        if (wasRenamed(stack)) title.withStyle(ChatFormatting.ITALIC);
        return TooltipProcessor.processHeldItemName(stack, title);
    }

    private static boolean wasRenamed(ItemStack stack) {
        //? if >=1.20.5 {
        /*return stack.has(DataComponents.CUSTOM_NAME);
        *///?} else {
        return stack.hasCustomHoverName();
        //?}
    }
}
//?}
