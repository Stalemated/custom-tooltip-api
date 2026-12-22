package com.stalemated.customtooltips.core.header;

import com.stalemated.customtooltips.core.TooltipPalette;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TitleSeparatorTest {
    @Test
    void theSeparatorFillsTheSpaceBetweenTheBordersWithTheColorOfTheTopOne() {
        TooltipPalette palette = new TooltipPalette(0xF0100010, 0xF0100010, 0xFFC94316, 0xFFAD3B0E);

        assertEquals(new TitleSeparator(98, 152, 0xFFC94316), TitleSeparator.across(100, 50, palette));
    }
}
