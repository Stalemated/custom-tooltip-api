package com.stalemated.customtooltips.core;

//? if <1.21.2 {
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;

public final class RarityBorder {

    private RarityBorder() {
    }

    public static BorderColors of(ItemStack stack) {
        Rarity rarity = stack.getRarity();
        if (rarity == Rarity.COMMON) return null;

        TextColor color = nameStyle(rarity).getColor();
        return color == null ? null : BorderColors.fadingFrom(color.getValue());
    }

    private static Style nameStyle(Rarity rarity) {
        //? if fabric && >=1.20.5 {
        /*return Style.EMPTY.withColor(rarity.color());
        *///?} elif fabric {
        return Style.EMPTY.withColor(rarity.color);
        //?} else {
        /*return rarity.getStyleModifier().apply(Style.EMPTY);
        *///?}
    }
}
//?}
