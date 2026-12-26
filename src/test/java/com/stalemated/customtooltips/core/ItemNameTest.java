package com.stalemated.customtooltips.core;

//? if fabric && <1.21.2 {
import com.stalemated.customtooltips.api.CustomTooltipApi;
import com.stalemated.customtooltips.api.enums.TooltipPosition;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;

class ItemNameTest {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void aNameDrawnAloneHasTheColorOfItsRarity() {
        Component shown = shownNameOf(new ItemStack(Items.COMMAND_BLOCK), Component.literal("Command Block"));

        assertEquals("Command Block", shown.getString());
        assertEquals(TextColor.fromLegacyFormat(ChatFormatting.LIGHT_PURPLE), shown.getStyle().getColor());
    }

    @Test
    void aNameDrawnAloneIsReplacedByTheEntryThatRenamesTheItem() {
        CustomTooltipApi.builder("minecraft:recovery_compass").id("cta_test:renamed").addLine("Way Home").position(TooltipPosition.REPLACE_NAME).register();

        assertEquals("Way Home", shownNameOf(new ItemStack(Items.RECOVERY_COMPASS), Component.literal("Recovery Compass")).getString());
    }

    @Test
    void aListThatStartsWithTheNameKeepsItsOtherLines() {
        ItemStack stack = new ItemStack(Items.COMMAND_BLOCK);
        Component name = Component.literal("Command Block");
        Component stored = Component.literal("Stored: 3");
        ItemLines.recordName(stack, name);

        CurrentTooltip.renderLines(List.of(name, stored), lines -> {
            assertSame(stack, CurrentTooltip.stack());
            assertEquals(TextColor.fromLegacyFormat(ChatFormatting.LIGHT_PURPLE), lines.get(0).getStyle().getColor());
            assertSame(stored, lines.get(1));
        });
    }

    @Test
    void aTextThatIsNotAnItemNameIsDrawnAsItIs() {
        Component swap = Component.literal("Swap");
        ItemLines.recordName(new ItemStack(Items.COMMAND_BLOCK), Component.literal("Command Block"));

        CurrentTooltip.renderName(swap, shown -> {
            assertSame(swap, shown);
            assertFalse(CurrentTooltip.isStyled());
        });
    }

    private static Component shownNameOf(ItemStack stack, Component name) {
        Component[] shown = new Component[1];
        ItemLines.recordName(stack, name);
        CurrentTooltip.renderName(name, title -> {
            assertSame(stack, CurrentTooltip.stack());
            shown[0] = title;
        });
        return shown[0];
    }
}
//?}
