package com.stalemated.customtooltips.core.background;

//? if tierify {
import com.stalemated.customtooltips.compat.tierify.TierBorder;
import com.stalemated.customtooltips.compat.tierify.TierifyCompat;
import com.stalemated.customtooltips.config.TooltipConfig;
import com.stalemated.customtooltips.core.CurrentTooltip;
import com.stalemated.customtooltips.core.TooltipDecoration;
import com.stalemated.customtooltips.core.TooltipDecorations;
import com.stalemated.customtooltips.core.TooltipLook;
import com.stalemated.customtooltips.core.TooltipMod;
import com.stalemated.customtooltips.core.TooltipPalette;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TieredTooltipBackgroundTest {
    private static final int SHADOW = 0x44000000;
    private static final int MYTHIC_RED = 0xFFAA1616;
    private static final TooltipPalette MYTHIC = new TooltipPalette(0xF0100010, 0xF0100010, MYTHIC_RED, 0xFF5A0A0A);

    private final TooltipConfig config = new TooltipConfig();
    private final FilledColors graphics = new FilledColors();

    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @BeforeEach
    void startWithoutShadow() {
        this.config.tooltip_shadow = false;
    }

    @AfterEach
    void removeOtherMods() {
        TooltipDecorations.shareWith(List.of(), List.of());
    }

    @Test
    void aTieredTooltipGetsTheShadowOnlyWhenTheOptionIsOn() {
        paintTieredEpicItem();
        assertEquals(List.of(), this.graphics.colors);

        this.config.tooltip_shadow = true;
        paintTieredEpicItem();
        assertEquals(List.of(SHADOW, SHADOW, SHADOW, SHADOW, SHADOW), this.graphics.colors);
    }

    @Test
    void aTieredTooltipLosesTheShadowOnlyToAModThatReachesTierify() {
        this.config.tooltip_shadow = true;

        TooltipDecorations.shareWith(List.of(), List.of(TooltipMod.WITHOUT_OPTIONS));
        paintTieredEpicItem();
        assertEquals(List.of(), this.graphics.colors);

        TooltipDecorations.shareWith(List.of(TooltipMod.WITHOUT_OPTIONS), List.of());
        paintTieredEpicItem();
        assertEquals(List.of(SHADOW, SHADOW, SHADOW, SHADOW, SHADOW), this.graphics.colors);
    }

    @Test
    void theTierBorderIsLeftToAModThatColorsTheBorder() {
        TooltipDecorations.shareWith(List.of((decoration, stack) -> decoration == TooltipDecoration.BORDER), List.of());

        CurrentTooltip.render(TooltipLook.VANILLA, new ItemStack(Items.IRON_SWORD), () -> assertNull(TierifyCompat.currentBorder()));
    }

    @Test
    void theTierColorsWinOverTheRarityBorderAndColorTheSeparator() {
        this.config.rarity_border = true;

        CurrentTooltip.render(TooltipLook.VANILLA, new ItemStack(Items.COMMAND_BLOCK), () -> {
            assertFalse(ItemTooltipBackground.paintWithTierColors(this.graphics, 10, 10, 100, 50, 400, MYTHIC, this.config));
            assertEquals(MYTHIC_RED, CurrentTooltip.separator().color());
        });
        assertEquals(List.of(), this.graphics.colors);
    }

    @Test
    void whereTierifyDoesNotDrawTheTooltipTheBorderStillHasTheTierColors() {
        this.config.rarity_border = true;

        CurrentTooltip.render(TooltipLook.VANILLA, new ItemStack(Items.COMMAND_BLOCK), () -> {
            assertTrue(ItemTooltipBackground.paintTierAtDepth(this.graphics, 10, 10, 100, 50, 400, new TierBorder(MYTHIC, null), this.config));
            assertEquals(MYTHIC_RED, CurrentTooltip.separator().color());
        });
        assertEquals(List.of(0xF0100010, 0xF0100010, MYTHIC_RED, 0xFF5A0A0A), this.graphics.colors);
    }

    private void paintTieredEpicItem() {
        CurrentTooltip.render(TooltipLook.VANILLA, new ItemStack(Items.COMMAND_BLOCK),
                () -> ItemTooltipBackground.paintWithTierColors(this.graphics, 10, 10, 100, 50, 400, MYTHIC, this.config));
    }

    private static class FilledColors extends GuiGraphics {
        private final List<Integer> colors = new ArrayList<>();

        private FilledColors() {
            super(null, null);
        }

        @Override
        public void fill(int left, int top, int right, int bottom, int z, int color) {
            this.colors.add(color);
        }

        @Override
        public void fillGradient(int left, int top, int right, int bottom, int startColor, int endColor) {
        }
    }
}
//?}
