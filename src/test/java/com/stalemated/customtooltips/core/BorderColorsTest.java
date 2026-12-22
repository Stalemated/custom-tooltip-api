package com.stalemated.customtooltips.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BorderColorsTest {
    @Test
    void aSingleColorFadesToHalfItsBrightnessLikeTheVanillaBorder() {
        assertEquals(new BorderColors(0xFFFFFF55, 0xFF7F7F2A), BorderColors.fadingFrom(0xFFFF55));
        assertEquals(TooltipPalette.VANILLA.borderBottom() & 0xFFFFFF, BorderColors.fadingFrom(TooltipPalette.VANILLA.borderTop()).bottom() & 0xFFFFFF);
    }
}
