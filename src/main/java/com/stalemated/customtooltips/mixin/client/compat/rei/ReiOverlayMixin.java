package com.stalemated.customtooltips.mixin.client.compat.rei;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if rei {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.customtooltips.compat.rei.ReiCompat;
import com.stalemated.customtooltips.core.CurrentTooltip;
import me.shedaniel.rei.api.client.gui.widgets.Tooltip;
import net.minecraft.client.gui.GuiGraphics;
//?}

@Pseudo
@RequiresMod("roughlyenoughitems")
@Mixin(targets = "me.shedaniel.rei.impl.client.gui.ScreenOverlayImpl")
public abstract class ReiOverlayMixin {

    //? if rei {
    @WrapMethod(method = "renderTooltip(Lnet/minecraft/client/gui/GuiGraphics;Lme/shedaniel/rei/api/client/gui/widgets/Tooltip;)V", require = 0)
    private void customtooltips$renderItemTooltip(GuiGraphics graphics, Tooltip tooltip, Operation<Void> original) {
        CurrentTooltip.renderItem(ReiCompat.itemOf(tooltip.getContextStack()), () -> original.call(graphics, tooltip));
    }
    //?}
}
