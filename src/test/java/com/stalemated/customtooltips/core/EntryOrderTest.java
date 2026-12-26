package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EntryOrderTest {
    private final TooltipEntry first = new TooltipEntry();
    private final TooltipEntry second = new TooltipEntry();
    private final TooltipEntry third = new TooltipEntry();
    private final TooltipEntry fourth = new TooltipEntry();

    @Test
    void aDuplicateGoesRightBelowItsOriginal() {
        assertEquals(2, EntryOrder.positionBelow(List.of(first, second, third), second));
    }

    @Test
    void aDuplicateOfAModEntryGoesToTheEndOfTheList() {
        assertEquals(2, EntryOrder.positionBelow(List.of(first, second), third));
    }

    @Test
    void movingAnEntryKeepsTheOrderOfTheOthers() {
        List<TooltipEntry> entries = new ArrayList<>(List.of(first, second, third, fourth));

        EntryOrder.move(entries, 3, 0);
        assertEquals(List.of(fourth, first, second, third), entries);

        EntryOrder.move(entries, 0, 2);
        assertEquals(List.of(first, second, fourth, third), entries);
    }

    @Test
    void anEntryDroppedFurtherDownLandsRightAboveTheRowBelowTheLine() {
        assertEquals(2, EntryOrder.indexAfterDrop(0, 3));
        assertEquals(1, EntryOrder.indexAfterDrop(3, 1));
    }

    @Test
    void anEntryDroppedNextToItselfStaysInPlace() {
        assertEquals(2, EntryOrder.indexAfterDrop(2, 2));
        assertEquals(2, EntryOrder.indexAfterDrop(2, 3));
    }

    @Test
    void aTypedPositionStaysInsideTheList() {
        assertEquals(OptionalInt.of(2), EntryOrder.typedIndex("3", 62));
        assertEquals(OptionalInt.of(0), EntryOrder.typedIndex("0", 62));
        assertEquals(OptionalInt.of(61), EntryOrder.typedIndex("999", 62));
        assertEquals(OptionalInt.empty(), EntryOrder.typedIndex("", 62));
    }
}
