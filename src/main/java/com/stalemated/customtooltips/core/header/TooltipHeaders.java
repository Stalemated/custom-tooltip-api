package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.TooltipHeader;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.header.ItemTooltipHeader.Below;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.world.item.ItemStack;

public final class TooltipHeaders {
    private static volatile ItemModelRule itemModelRule = ItemModelRule.of(ItemModelMode.OFF, List.of());

    private TooltipHeaders() {
    }

    public static void reload(TooltipConfig config) {
        itemModelRule = ItemModelRule.of(config.item_model, config.item_model_targets);
    }

    public static List<ClientTooltipComponent> addTo(List<ClientTooltipComponent> components) {
        if (!CurrentTooltip.isItem()) return components;

        ItemStack stack = CurrentTooltip.stack();
        ItemModelBox model = itemModelRule.shows(stack, CurrentTooltip.look().itemModel()) ? new ItemModelBox(stack) : null;
        return withHeader(components, model, CustomTooltipsConfigRegistry.CONFIG.get().title_separator);
    }

    static List<ClientTooltipComponent> withHeader(List<ClientTooltipComponent> components, ItemModelBox model, boolean wantsSeparator) {
        if (components.isEmpty() || components.get(0) instanceof TooltipHeader) return components;

        Below below = belowName(components.size(), wantsSeparator);
        if (model == null && below != Below.SEPARATOR) return components;

        List<ClientTooltipComponent> withHeader = new ArrayList<>(components);
        withHeader.set(0, new ItemTooltipHeader(List.of(components.get(0)), model, below));
        return withHeader;
    }

    private static Below belowName(int lines, boolean wantsSeparator) {
        if (lines == 1) return Below.NOTHING;
        return wantsSeparator ? Below.SEPARATOR : Below.LINES;
    }
}
//?}
