package com.stalemated.customtooltips.gui;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EntrySummaryTest {
    //? if fabric {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void twoEntriesForTheSameItemsShowTheirOwnText() {
        assertEquals("Wall Climbing", EntrySummary.of(entryWith("Wall Climbing")));
        assertEquals("Cobweb Walking / Set bonus", EntrySummary.of(entryWith("&cCobweb Walking", "", "Set bonus")));
    }

    @Test
    void anEntryWithoutTextShowsWhatItChanges() {
        TooltipEntry entry = entryWith();
        entry.borderColors.addAll(List.of(Color.RED, Color.RED));
        entry.frame = "prominent:molten";
        entry.itemModel = ItemModelDisplay.SHOW;

        assertEquals("customtooltips.tooltip_list_widget.no_text  -  customtooltips.group.border, customtooltips.group.frame, customtooltips.group.item_model", EntrySummary.of(entry));
    }

    @Test
    void anInvalidTargetIsTheFirstThingInTheSummary() {
        TooltipEntry entry = entryWith("Wall Climbing");
        entry.target = "regex:[";

        assertTrue(EntrySummary.of(entry).contains("customtooltips.tooltip_list_widget.invalid_target"));
    }

    @Test
    void textMadeFromTheItemIsNotAskedForWithoutOne() {
        TooltipEntry entry = entryWith();
        entry.dynamicTextProvider = stack -> {
            throw new IllegalStateException("asked for the text of " + stack);
        };

        assertEquals("customtooltips.tooltip_list_widget.dynamic_text", EntrySummary.of(entry));
    }

    private static TooltipEntry entryWith(String... lines) {
        TooltipEntry entry = new TooltipEntry();
        entry.target = "minecraft:stick";
        entry.text.addAll(List.of(lines));
        return entry;
    }
    //?}
}
