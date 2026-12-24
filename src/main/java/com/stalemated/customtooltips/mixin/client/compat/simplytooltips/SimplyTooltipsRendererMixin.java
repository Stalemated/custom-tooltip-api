package com.stalemated.customtooltips.mixin.client.compat.simplytooltips;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if <1.21.2 {
import com.stalemated.customtooltips.core.header.TooltipHeaders;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
//?}

@Pseudo
@RequiresMod("simplytooltips")
@Mixin(targets = "net.sweenus.simplytooltips.client.render.TooltipRenderer")
public abstract class SimplyTooltipsRendererMixin {

    //? if <1.21.2 {
    @ModifyVariable(method = "render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;Ljava/util/List;Lnet/sweenus/simplytooltips/api/TooltipProvider;Ljava/util/List;IIII)V", at = @At("HEAD"), argsOnly = true, ordinal = 1, require = 0)
    private static List<ClientTooltipComponent> customtooltips$removeHeader(List<ClientTooltipComponent> nativeComponents) {
        return TooltipHeaders.withoutHeader(nativeComponents);
    }
    //?}
}
