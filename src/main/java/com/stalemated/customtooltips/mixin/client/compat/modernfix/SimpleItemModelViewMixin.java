package com.stalemated.customtooltips.mixin.client.compat.modernfix;

import com.stalemated.lib.mixin.RequiresMod;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
//? if <1.21.2 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.customtooltips.core.header.ItemModelBox;
import org.spongepowered.asm.mixin.injection.At;
//?}

@Pseudo
@RequiresMod("modernfix")
@Mixin(targets = "org.embeddedt.modernfix.render.SimpleItemModelView")
public abstract class SimpleItemModelViewMixin {

    //? if <1.21.2 {
    @ModifyReturnValue(method = "isCorrectDirectionForType*", at = @At("RETURN"), require = 0)
    private boolean customtooltips$keepHiddenFaces(boolean faceDrawn) {
        return faceDrawn || ItemModelBox.isTurningItem();
    }
    //?}
}
