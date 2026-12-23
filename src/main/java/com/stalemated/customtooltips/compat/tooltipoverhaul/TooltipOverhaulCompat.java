package com.stalemated.customtooltips.compat.tooltipoverhaul;

//? if tooltip_overhaul {
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipMod;
import dev.xylonity.tooltipoverhaul.client.frame.CustomFrameData;
import dev.xylonity.tooltipoverhaul.client.frame.CustomFrameManager;
import net.minecraft.world.item.ItemStack;

public final class TooltipOverhaulCompat implements TooltipMod {

    @Override
    public boolean draws(TooltipDecoration decoration, ItemStack stack) {
        return CustomFrameManager.of(stack).filter(CustomFrameData::shouldDisableTooltip).isEmpty();
    }
}
//?}
