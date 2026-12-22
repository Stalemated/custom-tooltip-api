package com.stalemated.customtooltips.core;

import java.awt.Color;
import java.util.List;

import static com.stalemated.customtooltips.core.TooltipRuntimeCache.colorAt;
import static com.stalemated.lib.util.color.VanillaTooltipColors.BORDER;

public record BorderColors(int top, int bottom) {
    private static final int OPAQUE = 0xFF000000;
    private static final int HALF_BRIGHTNESS_BITS = 0x7F7F7F;

    static BorderColors of(List<Color> colors) {
        if (colors == null || colors.isEmpty()) return null;
        return new BorderColors(colorAt(colors, 0, BORDER.get(0)), colorAt(colors, 1, BORDER.get(1)));
    }

    static BorderColors fadingFrom(int rgb) {
        return new BorderColors(OPAQUE | rgb, OPAQUE | ((rgb >> 1) & HALF_BRIGHTNESS_BITS));
    }
}
