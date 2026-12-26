package com.stalemated.customtooltips.mixin.client;

import net.minecraft.client.renderer.RenderBuffers;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.2 {
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.stalemated.customtooltips.core.header.MeasuringBuffers;
import net.minecraft.client.renderer.MultiBufferSource;
import org.spongepowered.asm.mixin.injection.At;
//?}

@Mixin(RenderBuffers.class)
public abstract class RenderBuffersMixin {

    //? if <1.21.2 {
    @ModifyReturnValue(method = "bufferSource", at = @At("RETURN"))
    private MultiBufferSource.BufferSource customtooltips$measureInstead(MultiBufferSource.BufferSource gameBuffers) {
        return MeasuringBuffers.insteadOf(gameBuffers);
    }
    //?}
}
