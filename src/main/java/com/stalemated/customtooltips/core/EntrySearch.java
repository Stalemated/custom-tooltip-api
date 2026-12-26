package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.lib.util.ResourceIds;
import java.util.Locale;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;

public record EntrySearch(String text, ItemStack item) {

    public static EntrySearch of(String typedText) {
        String text = typedText.toLowerCase(Locale.ROOT);
        return new EntrySearch(text, itemWithId(text.trim()));
    }

    private static ItemStack itemWithId(String id) {
        if (id.indexOf(':') < 0 || !ResourceIds.isValid(id)) return ItemStack.EMPTY;
        return BuiltInRegistries.ITEM.getOptional(ResourceIds.parse(id))
                //? if >=26.1 {
                /*.filter(item -> item.builtInRegistryHolder().areComponentsBound())
                *///?}
                .map(ItemStack::new)
                .orElse(ItemStack.EMPTY);
    }

    public boolean isForItem() {
        return !this.item.isEmpty();
    }

    public boolean matches(TooltipEntry entry) {
        if (this.isForItem()) return entry.matches(this.item);
        if (this.text.isEmpty() || contains(entry.target)) return true;
        if (entry.apiEntry && contains(entry.getIdentifier())) return true;
        return entry.text != null && entry.text.stream().anyMatch(this::contains);
    }

    private boolean contains(String searched) {
        return searched != null && searched.toLowerCase(Locale.ROOT).contains(this.text);
    }
}
