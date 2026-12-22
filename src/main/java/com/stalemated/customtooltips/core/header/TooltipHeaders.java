package com.stalemated.customtooltips.core.header;

//? if <1.21.2 {
import com.stalemated.customtooltips.config.CustomTooltipsConfigRegistry;
import com.stalemated.customtooltips.core.CurrentTooltip;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

public final class TooltipHeaders {

    private TooltipHeaders() {
    }

    public static List<ClientTooltipComponent> addTo(List<ClientTooltipComponent> components) {
        if (!CurrentTooltip.isItem() || !CustomTooltipsConfigRegistry.CONFIG.get().title_separator) return components;
        return withHeader(components);
    }

    static List<ClientTooltipComponent> withHeader(List<ClientTooltipComponent> components) {
        if (components.size() < 2) return components;

        List<ClientTooltipComponent> withHeader = new ArrayList<>(components);
        withHeader.set(0, new ItemTooltipHeader(List.of(components.get(0))));
        return withHeader;
    }
}
//?}
