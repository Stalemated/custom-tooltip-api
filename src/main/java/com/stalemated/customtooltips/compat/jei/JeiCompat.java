package com.stalemated.customtooltips.compat.jei;

//? if jei {
import com.mojang.datafixers.util.Either;
import com.stalemated.customtooltips.core.CurrentTooltip;
import java.util.List;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;

public final class JeiCompat {

    private JeiCompat() {
    }

    public static void renderTooltip(ItemStack stack, List<Either<FormattedText, TooltipComponent>> elements, Runnable render) {
        elements.stream().findFirst().flatMap(element -> element.left()).ifPresent(CurrentTooltip::recordName);
        CurrentTooltip.renderItem(stack, render);
    }
}
//?}
