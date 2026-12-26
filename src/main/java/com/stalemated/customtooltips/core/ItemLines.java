package com.stalemated.customtooltips.core;

//? if <1.21.2 {
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

public record ItemLines(ItemStack stack, List<Component> lines) {
    private static final ThreadLocal<ItemLines> LAST = ThreadLocal.withInitial(() -> new ItemLines(ItemStack.EMPTY, List.of()));

    public static void record(ItemStack stack, List<Component> lines) {
        LAST.set(new ItemLines(stack, lines));
    }

    public static ItemStack stackOf(List<Component> shown) {
        ItemLines last = LAST.get();
        boolean sameTooltip = !shown.isEmpty() && !last.lines.isEmpty() && shown.get(0) == last.lines.get(0);
        return sameTooltip ? last.stack : ItemStack.EMPTY;
    }
}
//?}
