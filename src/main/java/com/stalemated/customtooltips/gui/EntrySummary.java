package com.stalemated.customtooltips.gui;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import com.stalemated.customtooltips.core.TooltipLook;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import static com.stalemated.customtooltips.core.TooltipColors.UNCHANGED_OPACITY;

public final class EntrySummary {

    private EntrySummary() {
    }

    public static String of(TooltipEntry entry) {
        List<String> parts = new ArrayList<>();
        if (entry.runtimeCache().targetMatcher() == null) {
            parts.add(ChatFormatting.RED + translated("customtooltips.tooltip_list_widget.invalid_target") + ChatFormatting.RESET);
        }
        parts.add(textOf(entry));

        List<String> look = lookOf(entry);
        if (!look.isEmpty()) parts.add(String.join(", ", look));
        return String.join("  -  ", parts);
    }

    private static String textOf(TooltipEntry entry) {
        if (entry.dynamicTextProvider != null) return translated("customtooltips.tooltip_list_widget.dynamic_text");

        List<String> lines = entry.getTextComponents(ItemStack.EMPTY).stream()
                .map(line -> Objects.requireNonNull(ChatFormatting.stripFormatting(line.getString())))
                .filter(line -> !line.isBlank())
                .toList();
        return lines.isEmpty() ? translated("customtooltips.tooltip_list_widget.no_text") : String.join(" / ", lines);
    }

    private static List<String> lookOf(TooltipEntry entry) {
        List<String> look = new ArrayList<>();
        if (entry.hasCustomBackground()) look.add(translated("customtooltips.group.background"));
        if (setsBorder(entry)) look.add(translated("customtooltips.group.border"));
        if (entry.dynamicFrame != null || entry.runtimeCache().frame() != null) look.add(translated("customtooltips.group.frame"));
        if (entry.itemModel != null && entry.itemModel != ItemModelDisplay.DEFAULT) look.add(translated("customtooltips.group.item_model"));
        return look;
    }

    private static boolean setsBorder(TooltipEntry entry) {
        return entry.dynamicBorderColors != null || TooltipLook.setsBorderColors(entry) || entry.borderOpacity != UNCHANGED_OPACITY;
    }

    private static String translated(String key) {
        return Component.translatable(key).getString();
    }
}
