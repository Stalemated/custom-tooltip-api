package com.stalemated.customtooltips.api;

import java.util.List;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;

/**
 * First component of an item tooltip when the item model box or the separator is drawn.
 * Only used on Minecraft versions prior to 1.21.2.
 */
public interface TooltipHeader extends ClientTooltipComponent {

    /**
     * Returns the item name lines, one per component. May contain multiple entries.
     *
     * @return An unmodifiable list of title components.
     */
    List<ClientTooltipComponent> title();

    /**
     * Returns a new header with the given title and the same item model box and separator.
     * The original header is not modified.
     *
     * @param title The new title components.
     * @return A new {@link TooltipHeader} instance with the replaced title.
     */
    TooltipHeader withTitle(List<ClientTooltipComponent> title);

    /**
     * Returns the width in pixels occupied by the item model box to the left of the name.
     *
     * @return The model box width in pixels, or {@code 0} if there is no box.
     */
    int modelWidth();
}
