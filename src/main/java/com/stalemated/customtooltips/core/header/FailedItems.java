package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import java.util.HashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

import static com.stalemated.customtooltips.CustomTooltips.LOGGER;

final class FailedItems {
    private final Set<Item> items = new HashSet<>();

    boolean draw(Item item, BooleanSupplier drawing) {
        if (this.items.contains(item)) return false;

        try {
            return drawing.getAsBoolean();
        } catch (RuntimeException | LinkageError failure) {
            this.items.add(item);
            LOGGER.warn("Tooltips show the icon of {} until you rejoin the world, its armor model failed", BuiltInRegistries.ITEM.getKey(item), failure);
            return false;
        }
    }
}
//?}
