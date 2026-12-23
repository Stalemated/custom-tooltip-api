package com.stalemated.customtooltips.mixin.client.compat.jei;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if jei {
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.util.Either;
import com.stalemated.customtooltips.compat.jei.JeiCompat;
import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.injection.At;
//?}

@Pseudo
@RequiresMod("jei")
//? if fabric {
@Mixin(targets = "mezz.jei.fabric.platform.RenderHelper")
//?} elif forge {
/*@Mixin(targets = "mezz.jei.forge.platform.RenderHelper")
*///?} else {
/*@Mixin(targets = "mezz.jei.neoforge.platform.RenderHelper")
*///?}
public abstract class JeiRenderHelperMixin {

    //? if jei {
    @WrapOperation(method = "renderTooltip*", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderTooltipInternal(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;)V"))
    private void customtooltips$renderItemTooltip(
            GuiGraphics guiGraphics, Font font, List<ClientTooltipComponent> list, int x, int y, ClientTooltipPositioner clientTooltipPositioner,
            Operation<Void> original, @Local(argsOnly = true) ItemStack stack, @Local(argsOnly = true) List<Either<FormattedText, TooltipComponent>> elements
    ) {
        JeiCompat.renderTooltip(stack, elements, () -> original.call(guiGraphics, font, list, x, y, clientTooltipPositioner));
    }
    //?}

    //? if jei && neoforge {
    /*@WrapOperation(method = "renderTooltip*", require = 0,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;renderComponentTooltipFromElements(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/world/item/ItemStack;)V"))
    private void customtooltips$renderItemTooltipFromElements(
            GuiGraphics guiGraphics, Font font, List<Either<FormattedText, TooltipComponent>> elements, int x, int y, ItemStack stack, Operation<Void> original
    ) {
        JeiCompat.renderTooltip(stack, elements, () -> original.call(guiGraphics, font, elements, x, y, stack));
    }
    *///?}
}
