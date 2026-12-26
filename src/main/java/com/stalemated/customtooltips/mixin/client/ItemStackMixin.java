package com.stalemated.customtooltips.mixin.client;

import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
//? if <1.21.2 {
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import com.stalemated.customtooltips.core.ItemLines;
import net.minecraft.network.chat.Component;
//?}

@Mixin(value = ItemStack.class, priority = 1500)
public abstract class ItemStackMixin {

    //? if <1.21.2 {
    @WrapMethod(method = "getHoverName")
    private Component customtooltips$recordName(Operation<Component> original) {
        Component name = original.call();
        if (RenderSystem.isOnRenderThread()) ItemLines.recordName((ItemStack) (Object) this, name);
        return name;
    }
    //?}
}
