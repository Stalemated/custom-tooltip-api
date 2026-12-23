package com.stalemated.customtooltips.core;

import java.util.List;
import net.minecraft.world.item.ItemStack;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TooltipDecorationsTest {
    private static final ItemStack NO_STACK = null;
    private static final TooltipMod DRAWS_THE_SHADOW = (decoration, stack) -> decoration == TooltipDecoration.SHADOW;
    private static final TooltipMod TURNED_OFF = (decoration, stack) -> false;

    @AfterEach
    void removeOtherMods() {
        TooltipDecorations.shareWith(List.of(), List.of());
    }

    @Test
    void onlyWhatAnotherModDrawsIsLeftToIt() {
        TooltipDecorations.shareWith(List.of(TURNED_OFF, DRAWS_THE_SHADOW), List.of());

        CurrentTooltip.render(TooltipLook.VANILLA, NO_STACK, () -> {
            assertFalse(TooltipDecorations.isShown(TooltipDecoration.SHADOW));
            assertTrue(TooltipDecorations.isShown(TooltipDecoration.HEADER));
            assertTrue(TooltipDecorations.isShown(TooltipDecoration.FRAME));
            assertTrue(TooltipDecorations.isShown(TooltipDecoration.BORDER));
        });
    }

    @Test
    void aModThatDoesNotReachTierifyLeavesItsTooltipsAlone() {
        TooltipDecorations.shareWith(List.of(TooltipMod.WITHOUT_OPTIONS, DRAWS_THE_SHADOW), List.of(DRAWS_THE_SHADOW));

        CurrentTooltip.render(TooltipLook.VANILLA, NO_STACK, () -> {
            assertTrue(TooltipDecorations.isShownInTierify(TooltipDecoration.HEADER));
            assertFalse(TooltipDecorations.isShownInTierify(TooltipDecoration.SHADOW));
        });
    }

    @Test
    void outsideItemTooltipsNothingIsShown() {
        assertFalse(TooltipDecorations.isShown(TooltipDecoration.HEADER));
        assertFalse(TooltipDecorations.isShownInTierify(TooltipDecoration.HEADER));
    }
}
