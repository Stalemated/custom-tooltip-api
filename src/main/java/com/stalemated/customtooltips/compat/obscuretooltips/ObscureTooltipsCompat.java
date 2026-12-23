package com.stalemated.customtooltips.compat.obscuretooltips;

//? if obscure_tooltips {
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipMod;
import dev.obscuria.tooltips.config.ClientConfig;
import net.minecraft.world.item.ItemStack;

public final class ObscureTooltipsCompat implements TooltipMod {

    @Override
    public boolean draws(TooltipDecoration decoration, ItemStack stack) {
        return ClientConfig.ENABLED.get() && !ClientConfig.isIgnored(stack.getItem());
    }
}
//?}
