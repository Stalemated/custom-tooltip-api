package com.stalemated.customtooltips.mixin.client.compat.emi;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if emi {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.customtooltips.compat.emi.EmiCompat;
import dev.emi.emi.runtime.EmiDrawContext;
import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipPositioner;
//?}

@Pseudo
@RequiresMod("emi")
@Mixin(targets = "dev.emi.emi.EmiRenderHelper")
public abstract class EmiRenderHelperMixin {

    //? if emi {
    @WrapMethod(method = "drawTooltip(Lnet/minecraft/client/gui/screens/Screen;Ldev/emi/emi/runtime/EmiDrawContext;Ljava/util/List;IIILnet/minecraft/client/gui/screens/inventory/tooltip/ClientTooltipPositioner;)V", require = 0)
    private static void customtooltips$renderItemTooltip(
            Screen screen, EmiDrawContext context, List<ClientTooltipComponent> components, int x, int y, int maxWidth,
            ClientTooltipPositioner positioner, Operation<Void> original
    ) {
        EmiCompat.renderTooltip(components, x, y, shown -> original.call(screen, context, shown, x, y, maxWidth, positioner));
    }
    //?}
}
