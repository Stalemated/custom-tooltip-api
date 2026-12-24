package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.api.TooltipHeader;
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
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
        return addTo(components, CustomTooltipsConfigRegistry.CONFIG.get());
    }

    public static List<ClientTooltipComponent> addInTierify(List<ClientTooltipComponent> components) {
        return addInTierify(components, CustomTooltipsConfigRegistry.CONFIG.get());
    }

    static List<ClientTooltipComponent> addInTierify(List<ClientTooltipComponent> components, TooltipConfig config) {
        return TooltipDecorations.isShownInTierify(TooltipDecoration.HEADER) ? withItemHeader(components, config) : components;
    }

    static List<ClientTooltipComponent> addTo(List<ClientTooltipComponent> components, TooltipConfig config) {
        return TooltipDecorations.isShown(TooltipDecoration.HEADER) ? withItemHeader(components, config) : components;
    }

    private static List<ClientTooltipComponent> withItemHeader(List<ClientTooltipComponent> components, TooltipConfig config) {
        ItemStack stack = CurrentTooltip.stack();
        ItemModelBox model = itemModelRule.shows(stack, CurrentTooltip.look().itemModel()) ? new ItemModelBox(stack) : null;
        return withHeader(components, model, config.title_separator);
    }

    static List<ClientTooltipComponent> withHeader(List<ClientTooltipComponent> components, ItemModelBox model, boolean wantsSeparator) {
        if (components.isEmpty() || components.get(0) instanceof TooltipHeader) return components;
        if (model == null && !wantsSeparator) return components;

        TitledLines lines = TitledLines.of(components);
        Below below = belowTitle(lines.body(), wantsSeparator);
        if (model == null && below != Below.SEPARATOR) return components;

        List<ClientTooltipComponent> withHeader = new ArrayList<>(lines.body());
        withHeader.add(0, new ItemTooltipHeader(lines.title(), model, below));
        return withHeader;
    }

    public static List<ClientTooltipComponent> withoutHeader(List<ClientTooltipComponent> components) {
        if (components.isEmpty() || !(components.get(0) instanceof TooltipHeader header)) return components;

        List<ClientTooltipComponent> lines = new ArrayList<>(header.title());
        lines.addAll(components.subList(1, components.size()));
        return lines;
    }

    private static Below belowTitle(List<ClientTooltipComponent> body, boolean wantsSeparator) {
        if (body.isEmpty()) return Below.NOTHING;
        return wantsSeparator ? Below.SEPARATOR : Below.LINES;
    }
}
//?}
