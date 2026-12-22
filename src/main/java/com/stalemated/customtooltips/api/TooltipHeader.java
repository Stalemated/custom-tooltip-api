package com.stalemated.customtooltips.api;

import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

public interface TooltipHeader extends ClientTooltipComponent {

    List<ClientTooltipComponent> title();

    TooltipHeader withTitle(List<ClientTooltipComponent> title);

    int modelWidth();
}
