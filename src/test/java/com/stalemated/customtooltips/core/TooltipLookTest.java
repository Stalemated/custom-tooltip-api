package com.stalemated.customtooltips.core;

import com.stalemated.customtooltips.TooltipEntry;
import com.stalemated.customtooltips.api.enums.ItemModelDisplay;
import com.stalemated.lib.util.ResourceIds;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.Test;

import java.awt.Color;
import java.util.List;

import static com.stalemated.customtooltips.core.TooltipColors.UNCHANGED_OPACITY;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TooltipLookTest {
    private static final ItemStack NO_STACK = null;

    @Test
    void anEntryThatOnlyAddsTextDoesNotDecideTheBackground() {
        TooltipEntry red = background(0xFFFF0000);
        TooltipEntry textOnly = new TooltipEntry();

        assertSame(red, TooltipLook.of(List.of(textOnly, red), NO_STACK).background());
        assertSame(red, TooltipLook.of(List.of(red, textOnly), NO_STACK).background());
    }

    @Test
    void theLastEntryThatSetsAPartWins() {
        TooltipEntry gold = background(0xFFFFD700);
        TooltipEntry blue = background(0xFF0000FF);

        assertSame(blue, TooltipLook.of(List.of(gold, blue), NO_STACK).background());
        assertSame(gold, TooltipLook.of(List.of(blue, gold), NO_STACK).background());
    }

    @Test
    void eachPartIsResolvedOnItsOwn() {
        TooltipEntry gold = background(0xFFFFD700);
        TooltipEntry halfOpacity = new TooltipEntry();
        halfOpacity.backgroundOpacity = 0.5f;
        TooltipEntry rarityBorder = new TooltipEntry();
        rarityBorder.borderColors = List.of(new Color(0xFFAA00FF, true), new Color(0xFF5500AA, true));

        TooltipLook look = TooltipLook.of(List.of(gold, halfOpacity, rarityBorder), NO_STACK);

        assertSame(gold, look.background());
        assertEquals(0.5f, look.backgroundOpacity());
        assertEquals(new BorderColors(0xFFAA00FF, 0xFF5500AA), look.border());
        assertEquals(UNCHANGED_OPACITY, look.borderOpacity());
        assertNull(TooltipLook.of(List.of(halfOpacity), NO_STACK).background());
    }

    @Test
    void theLastFrameWinsAndAFrameAloneKeepsTheVanillaBackground() {
        TooltipEntry rare = frame("custom_tooltip_api:rare");
        TooltipEntry molten = frame("prominent:molten");

        TooltipLook look = TooltipLook.of(List.of(rare, new TooltipEntry(), molten), NO_STACK);

        assertEquals(ResourceIds.parse("prominent:molten"), look.frame());
        assertTrue(look.keepsVanillaBackground());
    }

    @Test
    void theLastEntryThatShowsOrHidesTheModelWins() {
        TooltipEntry shows = new TooltipEntry();
        shows.itemModel = ItemModelDisplay.SHOW;
        TooltipEntry hides = new TooltipEntry();
        hides.itemModel = ItemModelDisplay.HIDE;

        assertEquals(ItemModelDisplay.HIDE, TooltipLook.of(List.of(shows, hides, new TooltipEntry()), NO_STACK).itemModel());
        assertEquals(ItemModelDisplay.DEFAULT, TooltipLook.of(List.of(new TooltipEntry()), NO_STACK).itemModel());
    }

    @Test
    void theDefaultBorderOnlyShowsWhereNoEntrySetsOne() {
        BorderColors epic = new BorderColors(0xFFFF55FF, 0xFF7F2A7F);
        TooltipEntry red = new TooltipEntry();
        red.borderColors = List.of(new Color(0xFFFF0000, true), new Color(0xFF800000, true));

        TooltipLook withoutEntries = TooltipLook.VANILLA.withDefaultBorder(epic);

        assertEquals(epic, withoutEntries.border());
        assertFalse(withoutEntries.keepsVanillaBackground());
        assertEquals(new BorderColors(0xFFFF0000, 0xFF800000), TooltipLook.of(List.of(red), NO_STACK).withDefaultBorder(epic).border());
        assertSame(TooltipLook.VANILLA, TooltipLook.VANILLA.withDefaultBorder(null));
    }

    @Test
    void aBorderAskedPerItemCompetesLikeAFixedOneAndNullLeavesItAsItWas() {
        TooltipEntry red = new TooltipEntry();
        red.borderColors = List.of(new Color(0xFFFF0000, true), new Color(0xFF800000, true));
        TooltipEntry mythic = new TooltipEntry();
        mythic.dynamicBorderColors = stack -> List.of(new Color(0xFFAA1616, true), new Color(0xFF5A0A0A, true));
        TooltipEntry untiered = new TooltipEntry();
        untiered.dynamicBorderColors = stack -> null;

        assertEquals(new BorderColors(0xFFAA1616, 0xFF5A0A0A), TooltipLook.of(List.of(red, mythic, untiered), NO_STACK).border());
        assertEquals(new BorderColors(0xFFFF0000, 0xFF800000), TooltipLook.of(List.of(mythic, red), NO_STACK).border());
        assertTrue(TooltipLook.of(List.of(untiered), NO_STACK).keepsVanillaBackground());
    }

    @Test
    void aFrameAskedPerItemCompetesLikeAFixedOneAndNullLeavesItAsItWas() {
        TooltipEntry mythic = new TooltipEntry();
        mythic.dynamicFrame = stack -> ResourceIds.parse("tiered:mythic");
        TooltipEntry untiered = new TooltipEntry();
        untiered.dynamicFrame = stack -> null;

        assertEquals(ResourceIds.parse("tiered:mythic"), TooltipLook.of(List.of(frame("prominent:molten"), mythic, untiered), NO_STACK).frame());
        assertNull(TooltipLook.of(List.of(untiered), NO_STACK).frame());
    }

    private static TooltipEntry frame(String frameId) {
        TooltipEntry entry = new TooltipEntry();
        entry.frame = frameId;
        return entry;
    }

    private static TooltipEntry background(int argb) {
        TooltipEntry entry = new TooltipEntry();
        entry.backgroundColors = List.of(new Color(argb, true));
        return entry;
    }
}
