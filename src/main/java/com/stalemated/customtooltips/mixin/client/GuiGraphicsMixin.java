package com.stalemated.customtooltips.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.customtooltips.core.CurrentTooltip;
import net.minecraft.client.gui.Font;
//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
//? if <1.21.2 {
import java.util.List;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
//?}
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
//? if >=1.21.6 {
/*import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.injection.At;
*///?}

//? if >=26.1 {
/*@Mixin(GuiGraphicsExtractor.class)
*///?} else {
@Mixin(GuiGraphics.class)
//?}
public abstract class GuiGraphicsMixin {

    //? if >=1.21.6 {
    /*@WrapMethod(method = "setTooltipForNextFrame(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V")
    private void customtooltips$renderWithEntry(Font font, ItemStack stack, int x, int y, Operation<Void> original) {
        CurrentTooltip.renderItem(stack, () -> original.call(font, stack, x, y));
    }
    *///?} else {
    @WrapMethod(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;II)V")
    private void customtooltips$renderWithEntry(Font font, ItemStack stack, int x, int y, Operation<Void> original) {
        CurrentTooltip.renderItem(stack, () -> original.call(font, stack, x, y));
    }
    //?}

    //? if <1.21.2 {
    @WrapMethod(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;Ljava/util/Optional;II)V")
    private void customtooltips$renderLinesWithEntry(Font font, List<Component> lines, Optional<TooltipComponent> image, int x, int y, Operation<Void> original) {
        CurrentTooltip.renderLines(lines, shown -> original.call(font, shown, image, x, y));
    }

    @WrapMethod(method = "renderTooltip(Lnet/minecraft/client/gui/Font;Lnet/minecraft/network/chat/Component;II)V")
    private void customtooltips$renderNameWithEntry(Font font, Component name, int x, int y, Operation<Void> original) {
        CurrentTooltip.renderName(name, shown -> original.call(font, shown, x, y));
    }

    @WrapMethod(method = "renderComponentTooltip(Lnet/minecraft/client/gui/Font;Ljava/util/List;II)V")
    private void customtooltips$renderComponentLinesWithEntry(Font font, List<Component> lines, int x, int y, Operation<Void> original) {
        CurrentTooltip.renderLines(lines, shown -> original.call(font, shown, x, y));
    }
    //?}

    //? if >=26.3 {
    /*@WrapOperation(method = "setTooltipForNextFrameInternal(Lnet/minecraft/client/gui/Font;Ljava/util/List;IILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;Lnet/minecraft/resources/ResourceLocation;ZZ)V", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;deferredTooltip:Ljava/lang/Runnable;", opcode = Opcodes.PUTFIELD))
    private void customtooltips$keepLookUntilDrawn(GuiGraphicsExtractor graphics, Runnable tooltip, Operation<Void> original) {
        original.call(graphics, CurrentTooltip.drawLater(tooltip));
    }
    *///?} elif >=26.1 {
    /*@WrapOperation(method = "setTooltipForNextFrameInternal", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;deferredTooltip:Ljava/lang/Runnable;", opcode = Opcodes.PUTFIELD))
    private void customtooltips$keepLookUntilDrawn(GuiGraphicsExtractor graphics, Runnable tooltip, Operation<Void> original) {
        original.call(graphics, CurrentTooltip.drawLater(tooltip));
    }
    *///?} elif >=1.21.6 {
    /*@WrapOperation(method = "setTooltipForNextFrameInternal", at = @At(value = "FIELD", target = "Lnet/minecraft/client/gui/GuiGraphics;deferredTooltip:Ljava/lang/Runnable;", opcode = Opcodes.PUTFIELD))
    private void customtooltips$keepLookUntilDrawn(GuiGraphics graphics, Runnable tooltip, Operation<Void> original) {
        original.call(graphics, CurrentTooltip.drawLater(tooltip));
    }
    *///?}
}
