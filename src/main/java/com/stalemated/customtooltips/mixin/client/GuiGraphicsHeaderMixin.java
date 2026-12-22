package com.stalemated.customtooltips.mixin.client;

//? if >=26.1 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;
*///?} else {
import net.minecraft.client.gui.GuiGraphics;
//?}
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.2 {
import com.stalemated.customtooltips.core.header.TooltipHeaders;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
//?}

//? if >=26.1 {
/*@Mixin(value = GuiGraphicsExtractor.class, priority = 900)
*///?} else {
@Mixin(value = GuiGraphics.class, priority = 900)
//?}
public abstract class GuiGraphicsHeaderMixin {

    //? if <1.21.2 {
    @ModifyVariable(method = "renderTooltipInternal", at = @At("HEAD"), argsOnly = true)
    private List<ClientTooltipComponent> customtooltips$addHeader(List<ClientTooltipComponent> components) {
        return TooltipHeaders.addTo(components);
    }
    //?}
}
