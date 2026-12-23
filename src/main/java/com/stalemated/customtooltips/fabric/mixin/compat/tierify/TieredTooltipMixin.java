package com.stalemated.customtooltips.fabric.mixin.compat.tierify;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if <1.21.2 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.customtooltips.core.TooltipPalette;
import com.stalemated.customtooltips.core.background.ItemTooltipBackground;
import com.stalemated.customtooltips.core.header.TooltipHeaders;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
//?}

@Pseudo
@RequiresMod("tiered")
@Mixin(targets = "elocindev.tierify.util.TieredTooltip", priority = 900)
public abstract class TieredTooltipMixin {

    //? if <1.21.2 {
    @ModifyVariable(method = "renderTieredTooltipFromComponents", at = @At("HEAD"), argsOnly = true)
    private static List<ClientTooltipComponent> customtooltips$addHeader(List<ClientTooltipComponent> components) {
        return TooltipHeaders.addInTierify(components);
    }

    @WrapMethod(method = "renderTooltipBackground(Lnet/minecraft/client/gui/GuiGraphics;IIIIIIII)V")
    private static void customtooltips$paintBackground(
            GuiGraphics context, int x, int y, int width, int height, int z,
            int backgroundColor, int colorStart, int colorEnd, Operation<Void> original
    ) {
        TooltipPalette tierColors = new TooltipPalette(backgroundColor, backgroundColor, colorStart, colorEnd);
        boolean painted = ItemTooltipBackground.paintWithTierColors(context, x, y, width, height, z, tierColors);
        if (!painted) original.call(context, x, y, width, height, z, backgroundColor, colorStart, colorEnd);
    }
    //?}
}
