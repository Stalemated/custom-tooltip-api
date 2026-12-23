package com.stalemated.customtooltips.compat.rei;

//? if rei {
import me.shedaniel.rei.api.common.entry.EntryStack;
import net.minecraft.world.item.ItemStack;

public final class ReiCompat {
    private ReiCompat() {
    }

    public static ItemStack itemOf(EntryStack<?> shown) {
        return shown.getValue() instanceof ItemStack item ? item : ItemStack.EMPTY;
    }
}
//?}
