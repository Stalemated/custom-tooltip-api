package com.stalemated.customtooltips.mixin.client.compat.emi;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if emi {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.customtooltips.compat.emi.EmiCompat;
import dev.emi.emi.api.widget.SlotWidget;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
//?}

@Pseudo
@RequiresMod("emi")
@Mixin(targets = "dev.emi.emi.api.widget.SlotWidget")
public abstract class SlotWidgetMixin {

    //? if emi {
    @WrapMethod(method = "getTooltip(II)Ljava/util/List;", require = 0)
    private List<ClientTooltipComponent> customtooltips$recordSlot(int mouseX, int mouseY, Operation<List<ClientTooltipComponent>> original) {
        return EmiCompat.recordSlot(((SlotWidget) (Object) this).getStack(), original.call(mouseX, mouseY));
    }
    //?}
}
