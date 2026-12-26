package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EntryOrderTest {
    private final TooltipEntry first = new TooltipEntry();
    private final TooltipEntry second = new TooltipEntry();
    private final TooltipEntry third = new TooltipEntry();

    @Test
    void aDuplicateGoesRightBelowItsOriginal() {
        assertEquals(2, EntryOrder.positionBelow(List.of(first, second, third), second));
    }

    @Test
    void aDuplicateOfAModEntryGoesToTheEndOfTheList() {
        assertEquals(2, EntryOrder.positionBelow(List.of(first, second), third));
    }
}
