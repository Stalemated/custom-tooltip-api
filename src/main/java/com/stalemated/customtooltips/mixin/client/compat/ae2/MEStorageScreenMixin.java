package com.stalemated.customtooltips.mixin.client.compat.ae2;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if ae2 {
import appeng.menu.me.common.GridInventoryEntry;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.stalemated.customtooltips.compat.ae2.Ae2Compat;
import net.minecraft.client.gui.GuiGraphics;
//?}

@Pseudo
@RequiresMod("ae2")
@Mixin(targets = "appeng.client.gui.me.common.MEStorageScreen")
public abstract class MEStorageScreenMixin {

    //? if ae2 {
    @WrapMethod(method = "renderGridInventoryEntryTooltip*", require = 0)
    private void customtooltips$renderEntryTooltip(GuiGraphics guiGraphics, GridInventoryEntry entry, int x, int y, Operation<Void> original) {
        Ae2Compat.renderTooltip(entry.getWhat(), () -> original.call(guiGraphics, entry, x, y));
    }
    //?}
}
